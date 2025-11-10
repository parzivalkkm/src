// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSinkDGSUtility.java

package org.graphstream.stream.file;

import java.awt.Color;
import java.lang.reflect.Array;
import java.util.*;
import org.graphstream.graph.CompoundAttribute;

public class FileSinkDGSUtility
{

    public FileSinkDGSUtility()
    {
    }

    protected static String formatStringForQuoting(String str)
    {
        return str.replaceAll("(^|[^\\\\])\"", "$1\\\\\"");
    }

    protected static String attributeString(String key, Object value, boolean remove)
    {
        if(key == null || key.length() == 0)
            return null;
        if(remove)
            return String.format(" -\"%s\"", new Object[] {
                key
            });
        if(value != null && value.getClass().isArray())
            return String.format(" \"%s\":%s", new Object[] {
                key, arrayString(value)
            });
        else
            return String.format(" \"%s\":%s", new Object[] {
                key, valueString(value)
            });
    }

    protected static String arrayString(Object value)
    {
        if(value != null && value.getClass().isArray())
        {
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            if(Array.getLength(value) == 0)
                sb.append("\"\"");
            else
                sb.append(arrayString(Array.get(value, 0)));
            for(int i = 1; i < Array.getLength(value); i++)
                sb.append(String.format(",%s", new Object[] {
                    arrayString(Array.get(value, i))
                }));

            sb.append("}");
            return sb.toString();
        } else
        {
            return valueString(value);
        }
    }

    protected static String valueString(Object value)
    {
        if(value == null)
            return "\"\"";
        if(value instanceof CharSequence)
            if(value instanceof String)
                return String.format("\"%s\"", new Object[] {
                    formatStringForQuoting((String)value)
                });
            else
                return String.format("\"%s\"", new Object[] {
                    (CharSequence)value
                });
        if(value instanceof Number)
        {
            Number nval = (Number)value;
            if((value instanceof Integer) || (value instanceof Short) || (value instanceof Byte) || (value instanceof Long))
                return String.format(Locale.US, "%d", new Object[] {
                    Long.valueOf(nval.longValue())
                });
            else
                return String.format(Locale.US, "%f", new Object[] {
                    Double.valueOf(nval.doubleValue())
                });
        }
        if(value instanceof Boolean)
            return String.format(Locale.US, "%b", new Object[] {
                (Boolean)value
            });
        if(value instanceof Character)
            return String.format("\"%c\"", new Object[] {
                Character.valueOf(((Character)value).charValue())
            });
        if(value instanceof Object[])
        {
            Object array[] = (Object[])(Object[])value;
            int n = array.length;
            StringBuffer sb = new StringBuffer();
            if(array.length > 0)
                sb.append(valueString(array[0]));
            for(int i = 1; i < n; i++)
            {
                sb.append(",");
                sb.append(valueString(array[i]));
            }

            return sb.toString();
        }
        if((value instanceof HashMap) || (value instanceof CompoundAttribute))
        {
            HashMap hash;
            if(value instanceof CompoundAttribute)
                hash = ((CompoundAttribute)value).toHashMap();
            else
                hash = (HashMap)value;
            return hashToString(hash);
        }
        if(value instanceof Color)
        {
            Color c = (Color)value;
            return String.format("#%02X%02X%02X%02X", new Object[] {
                Integer.valueOf(c.getRed()), Integer.valueOf(c.getGreen()), Integer.valueOf(c.getBlue()), Integer.valueOf(c.getAlpha())
            });
        } else
        {
            return String.format("\"%s\"", new Object[] {
                value.toString()
            });
        }
    }

    protected static String hashToString(HashMap hash)
    {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        for(Iterator i$ = hash.keySet().iterator(); i$.hasNext(); sb.append(","))
        {
            Object key = i$.next();
            sb.append(attributeString(key.toString(), hash.get(key), false));
        }

        sb.append(']');
        return sb.toString();
    }
}
