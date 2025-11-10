// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotatedBytes.java

package org.jf.dexlib2.util;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.jf.util.*;

public class AnnotatedBytes
{
    private static class AnnotationItem
    {

        public final int indentLevel;
        public final String annotation;

        public AnnotationItem(int indentLevel, String annotation)
        {
            this.indentLevel = indentLevel;
            this.annotation = annotation;
        }
    }

    private static class AnnotationEndpoint
    {

        public final List pointAnnotations;
        public AnnotationItem rangeAnnotation;

        private AnnotationEndpoint()
        {
            pointAnnotations = Lists.newArrayList();
            rangeAnnotation = null;
        }

    }


    public AnnotatedBytes(int width)
    {
        annotatations = Maps.newTreeMap();
        hexCols = 8;
        startLimit = -1;
        endLimit = -1;
        outputWidth = width;
    }

    public void moveTo(int offset)
    {
        cursor = offset;
    }

    public void moveBy(int offset)
    {
        cursor += offset;
    }

    public transient void annotateTo(int offset, String msg, Object formatArgs[])
    {
        annotate(offset - cursor, msg, formatArgs);
    }

    public transient void annotate(int length, String msg, Object formatArgs[])
    {
        if(startLimit != -1 && endLimit != -1 && (cursor < startLimit || cursor >= endLimit))
            throw new ExceptionWithContext("Annotating outside the parent bounds", new Object[0]);
        String formattedMsg;
        if(formatArgs != null && formatArgs.length > 0)
            formattedMsg = String.format(msg, formatArgs);
        else
            formattedMsg = msg;
        int exclusiveEndOffset = cursor + length;
        AnnotationEndpoint endPoint = null;
        AnnotationEndpoint startPoint = (AnnotationEndpoint)annotatations.get(Integer.valueOf(cursor));
        if(startPoint == null)
        {
            java.util.Map.Entry previousEntry = annotatations.lowerEntry(Integer.valueOf(cursor));
            if(previousEntry != null)
            {
                AnnotationEndpoint previousAnnotations = (AnnotationEndpoint)previousEntry.getValue();
                AnnotationItem previousRangeAnnotation = previousAnnotations.rangeAnnotation;
                if(previousRangeAnnotation != null)
                    throw new ExceptionWithContext("Cannot add annotation %s, due to existing annotation %s", new Object[] {
                        formatAnnotation(cursor, Integer.valueOf(cursor + length), formattedMsg), formatAnnotation(((Integer)previousEntry.getKey()).intValue(), previousRangeAnnotation.annotation)
                    });
            }
        } else
        if(length > 0)
        {
            AnnotationItem existingRangeAnnotation = startPoint.rangeAnnotation;
            if(existingRangeAnnotation != null)
                throw new ExceptionWithContext("Cannot add annotation %s, due to existing annotation %s", new Object[] {
                    formatAnnotation(cursor, Integer.valueOf(cursor + length), formattedMsg), formatAnnotation(cursor, existingRangeAnnotation.annotation)
                });
        }
        if(length > 0)
        {
            java.util.Map.Entry nextEntry = annotatations.higherEntry(Integer.valueOf(cursor));
            if(nextEntry != null)
            {
                int nextKey = ((Integer)nextEntry.getKey()).intValue();
                if(nextKey < exclusiveEndOffset)
                {
                    AnnotationEndpoint nextEndpoint = (AnnotationEndpoint)nextEntry.getValue();
                    AnnotationItem nextRangeAnnotation = nextEndpoint.rangeAnnotation;
                    if(nextRangeAnnotation != null)
                        throw new ExceptionWithContext("Cannot add annotation %s, due to existing annotation %s", new Object[] {
                            formatAnnotation(cursor, Integer.valueOf(cursor + length), formattedMsg), formatAnnotation(nextKey, nextRangeAnnotation.annotation)
                        });
                    if(nextEndpoint.pointAnnotations.size() > 0)
                        throw new ExceptionWithContext("Cannot add annotation %s, due to existing annotation %s", new Object[] {
                            formatAnnotation(cursor, Integer.valueOf(cursor + length), formattedMsg), formatAnnotation(nextKey, Integer.valueOf(nextKey), ((AnnotationItem)nextEndpoint.pointAnnotations.get(0)).annotation)
                        });
                    else
                        throw new ExceptionWithContext("Cannot add annotation %s, due to existing annotation endpoint at %d", new Object[] {
                            formatAnnotation(cursor, Integer.valueOf(cursor + length), formattedMsg), Integer.valueOf(nextKey)
                        });
                }
                if(nextKey == exclusiveEndOffset)
                    endPoint = (AnnotationEndpoint)nextEntry.getValue();
            }
        }
        if(startPoint == null)
        {
            startPoint = new AnnotationEndpoint();
            annotatations.put(Integer.valueOf(cursor), startPoint);
        }
        if(length == 0)
        {
            startPoint.pointAnnotations.add(new AnnotationItem(indentLevel, formattedMsg));
        } else
        {
            startPoint.rangeAnnotation = new AnnotationItem(indentLevel, formattedMsg);
            if(endPoint == null)
            {
                endPoint = new AnnotationEndpoint();
                annotatations.put(Integer.valueOf(exclusiveEndOffset), endPoint);
            }
        }
        cursor += length;
    }

    private String formatAnnotation(int offset, String annotationMsg)
    {
        Integer endOffset = (Integer)annotatations.higherKey(Integer.valueOf(offset));
        return formatAnnotation(offset, endOffset, annotationMsg);
    }

    private String formatAnnotation(int offset, Integer endOffset, String annotationMsg)
    {
        if(endOffset != null)
            return String.format("[0x%x, 0x%x) \"%s\"", new Object[] {
                Integer.valueOf(offset), endOffset, annotationMsg
            });
        else
            return String.format("[0x%x, ) \"%s\"", new Object[] {
                Integer.valueOf(offset), annotationMsg
            });
    }

    public void indent()
    {
        indentLevel++;
    }

    public void deindent()
    {
        indentLevel--;
        if(indentLevel < 0)
            indentLevel = 0;
    }

    public int getCursor()
    {
        return cursor;
    }

    public int getAnnotationWidth()
    {
        int leftWidth = 8 + hexCols * 2 + hexCols / 2;
        return outputWidth - leftWidth;
    }

    public void writeAnnotations(Writer out, byte data[], int offset)
        throws IOException
    {
        int rightWidth = getAnnotationWidth();
        int leftWidth = outputWidth - rightWidth - 1;
        String padding = Strings.repeat(" ", 1000);
        TwoColumnOutput twoc = new TwoColumnOutput(out, leftWidth, rightWidth, "|");
        Integer keys[] = new Integer[annotatations.size()];
        keys = (Integer[])annotatations.keySet().toArray(keys);
        AnnotationEndpoint values[] = new AnnotationEndpoint[annotatations.size()];
        values = (AnnotationEndpoint[])annotatations.values().toArray(values);
        for(int i = 0; i < keys.length - 1; i++)
        {
            int rangeStart = keys[i].intValue();
            int rangeEnd = keys[i + 1].intValue();
            AnnotationEndpoint annotations = values[i];
            AnnotationItem pointAnnotation;
            String paddingSub;
            for(Iterator iterator = annotations.pointAnnotations.iterator(); iterator.hasNext(); twoc.write("", (new StringBuilder()).append(paddingSub).append(pointAnnotation.annotation).toString()))
            {
                pointAnnotation = (AnnotationItem)iterator.next();
                paddingSub = padding.substring(0, pointAnnotation.indentLevel * 2);
            }

            AnnotationItem rangeAnnotation = annotations.rangeAnnotation;
            String right;
            if(rangeAnnotation != null)
            {
                right = padding.substring(0, rangeAnnotation.indentLevel * 2);
                right = (new StringBuilder()).append(right).append(rangeAnnotation.annotation).toString();
            } else
            {
                right = "";
            }
            String left = Hex.dump(data, rangeStart + offset, rangeEnd - rangeStart, rangeStart + offset, hexCols, 6);
            twoc.write(left, right);
        }

        int lastKey = keys[keys.length - 1].intValue();
        if(lastKey < data.length)
        {
            String left = Hex.dump(data, lastKey + offset, data.length - offset - lastKey, lastKey + offset, hexCols, 6);
            twoc.write(left, "");
        }
    }

    public void setLimit(int start, int end)
    {
        startLimit = start;
        endLimit = end;
    }

    public void clearLimit()
    {
        startLimit = -1;
        endLimit = -1;
    }

    private TreeMap annotatations;
    private int cursor;
    private int indentLevel;
    private int outputWidth;
    private int hexCols;
    private int startLimit;
    private int endLimit;
}
