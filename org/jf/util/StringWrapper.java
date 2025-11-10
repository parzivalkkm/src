// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringWrapper.java

package org.jf.util;

import java.io.PrintStream;
import java.text.BreakIterator;
import java.util.Iterator;

public class StringWrapper
{

    public StringWrapper()
    {
    }

    public static Iterable wrapStringOnBreaks(final String string, final int maxWidth)
    {
        final BreakIterator breakIterator = BreakIterator.getLineInstance();
        breakIterator.setText(string);
        return new Iterable() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        if(!nextLineSet)
                            calculateNext();
                        return nextLine != null;
                    }

                    private void calculateNext()
                    {
                        int lineEnd = currentLineStart;
                        do
                        {
                            lineEnd = breakIterator.following(lineEnd);
                            if(lineEnd == -1)
                            {
                                lineEnd = breakIterator.last();
                                if(lineEnd <= currentLineStart)
                                {
                                    nextLine = null;
                                    nextLineSet = true;
                                    return;
                                }
                                break;
                            }
                            if(lineEnd - currentLineStart > maxWidth)
                            {
                                lineEnd = breakIterator.preceding(lineEnd);
                                if(lineEnd <= currentLineStart)
                                    lineEnd = currentLineStart + maxWidth;
                                break;
                            }
                            if(string.charAt(lineEnd - 1) == '\n')
                            {
                                nextLine = string.substring(currentLineStart, lineEnd - 1);
                                nextLineSet = true;
                                currentLineStart = lineEnd;
                                return;
                            }
                        } while(true);
                        nextLine = string.substring(currentLineStart, lineEnd);
                        nextLineSet = true;
                        currentLineStart = lineEnd;
                    }

                    public String next()
                    {
                        String ret = nextLine;
                        nextLine = null;
                        nextLineSet = false;
                        return ret;
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    public volatile Object next()
                    {
                        return next();
                    }

                    private int currentLineStart;
                    private boolean nextLineSet;
                    private String nextLine;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                        currentLineStart = 0;
                        nextLineSet = false;
                    }
                }
;
            }

            final BreakIterator val$breakIterator;
            final int val$maxWidth;
            final String val$string;

            
            {
                breakIterator = breakiterator;
                maxWidth = i;
                string = s;
                super();
            }
        }
;
    }

    public static String[] wrapString(String str, int maxWidth, String output[])
    {
        if(output == null)
            output = new String[(int)((double)(str.length() / maxWidth) * 1.5D + 1.0D)];
        int lineStart = 0;
        int arrayIndex = 0;
        int i;
        for(i = 0; i < str.length(); i++)
        {
            char c = str.charAt(i);
            if(c == '\n')
            {
                output = addString(output, str.substring(lineStart, i), arrayIndex++);
                lineStart = i + 1;
                continue;
            }
            if(i - lineStart == maxWidth)
            {
                output = addString(output, str.substring(lineStart, i), arrayIndex++);
                lineStart = i;
            }
        }

        if(lineStart != i || i == 0)
            output = addString(output, str.substring(lineStart), arrayIndex++, output.length + 1);
        if(arrayIndex < output.length)
            output[arrayIndex] = null;
        return output;
    }

    private static String[] addString(String arr[], String str, int index)
    {
        if(index >= arr.length)
            arr = enlargeArray(arr, (int)Math.ceil((double)(arr.length + 1) * 1.5D));
        arr[index] = str;
        return arr;
    }

    private static String[] addString(String arr[], String str, int index, int newLength)
    {
        if(index >= arr.length)
            arr = enlargeArray(arr, newLength);
        arr[index] = str;
        return arr;
    }

    private static String[] enlargeArray(String arr[], int newLength)
    {
        String newArr[] = new String[newLength];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        return newArr;
    }

    public static void printWrappedString(PrintStream stream, String string, int maxWidth)
    {
        String str;
        for(Iterator iterator = wrapStringOnBreaks(string, maxWidth).iterator(); iterator.hasNext(); stream.println(str))
            str = (String)iterator.next();

    }
}
