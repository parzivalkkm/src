// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MessageFormatter.java

package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;

// Referenced classes of package org.slf4j.helpers:
//            FormattingTuple, NormalizedParameters, Util

public final class MessageFormatter
{

    public MessageFormatter()
    {
    }

    public static final FormattingTuple format(String messagePattern, Object arg)
    {
        return arrayFormat(messagePattern, new Object[] {
            arg
        });
    }

    public static final FormattingTuple format(String messagePattern, Object arg1, Object arg2)
    {
        return arrayFormat(messagePattern, new Object[] {
            arg1, arg2
        });
    }

    public static final FormattingTuple arrayFormat(String messagePattern, Object argArray[])
    {
        Throwable throwableCandidate = getThrowableCandidate(argArray);
        Object args[] = argArray;
        if(throwableCandidate != null)
            args = trimmedCopy(argArray);
        return arrayFormat(messagePattern, args, throwableCandidate);
    }

    public static final String basicArrayFormat(String messagePattern, Object argArray[])
    {
        FormattingTuple ft = arrayFormat(messagePattern, argArray, null);
        return ft.getMessage();
    }

    public static String basicArrayFormat(NormalizedParameters np)
    {
        return basicArrayFormat(np.getMessage(), np.getArguments());
    }

    public static final FormattingTuple arrayFormat(String messagePattern, Object argArray[], Throwable throwable)
    {
        if(messagePattern == null)
            return new FormattingTuple(null, argArray, throwable);
        if(argArray == null)
            return new FormattingTuple(messagePattern);
        int i = 0;
        StringBuilder sbuf = new StringBuilder(messagePattern.length() + 50);
        for(int L = 0; L < argArray.length; L++)
        {
            int j = messagePattern.indexOf("{}", i);
            if(j == -1)
                if(i == 0)
                {
                    return new FormattingTuple(messagePattern, argArray, throwable);
                } else
                {
                    sbuf.append(messagePattern, i, messagePattern.length());
                    return new FormattingTuple(sbuf.toString(), argArray, throwable);
                }
            if(isEscapedDelimeter(messagePattern, j))
            {
                if(!isDoubleEscaped(messagePattern, j))
                {
                    L--;
                    sbuf.append(messagePattern, i, j - 1);
                    sbuf.append('{');
                    i = j + 1;
                } else
                {
                    sbuf.append(messagePattern, i, j - 1);
                    deeplyAppendParameter(sbuf, argArray[L], new HashMap());
                    i = j + 2;
                }
            } else
            {
                sbuf.append(messagePattern, i, j);
                deeplyAppendParameter(sbuf, argArray[L], new HashMap());
                i = j + 2;
            }
        }

        sbuf.append(messagePattern, i, messagePattern.length());
        return new FormattingTuple(sbuf.toString(), argArray, throwable);
    }

    static final boolean isEscapedDelimeter(String messagePattern, int delimeterStartIndex)
    {
        if(delimeterStartIndex == 0)
            return false;
        char potentialEscape = messagePattern.charAt(delimeterStartIndex - 1);
        return potentialEscape == '\\';
    }

    static final boolean isDoubleEscaped(String messagePattern, int delimeterStartIndex)
    {
        return delimeterStartIndex >= 2 && messagePattern.charAt(delimeterStartIndex - 2) == '\\';
    }

    private static void deeplyAppendParameter(StringBuilder sbuf, Object o, Map seenMap)
    {
        if(o == null)
        {
            sbuf.append("null");
            return;
        }
        if(!o.getClass().isArray())
            safeObjectAppend(sbuf, o);
        else
        if(o instanceof boolean[])
            booleanArrayAppend(sbuf, (boolean[])o);
        else
        if(o instanceof byte[])
            byteArrayAppend(sbuf, (byte[])o);
        else
        if(o instanceof char[])
            charArrayAppend(sbuf, (char[])o);
        else
        if(o instanceof short[])
            shortArrayAppend(sbuf, (short[])o);
        else
        if(o instanceof int[])
            intArrayAppend(sbuf, (int[])o);
        else
        if(o instanceof long[])
            longArrayAppend(sbuf, (long[])o);
        else
        if(o instanceof float[])
            floatArrayAppend(sbuf, (float[])o);
        else
        if(o instanceof double[])
            doubleArrayAppend(sbuf, (double[])o);
        else
            objectArrayAppend(sbuf, (Object[])o, seenMap);
    }

    private static void safeObjectAppend(StringBuilder sbuf, Object o)
    {
        try
        {
            String oAsString = o.toString();
            sbuf.append(oAsString);
        }
        catch(Throwable t)
        {
            Util.report((new StringBuilder()).append("SLF4J: Failed toString() invocation on an object of type [").append(o.getClass().getName()).append("]").toString(), t);
            sbuf.append("[FAILED toString()]");
        }
    }

    private static void objectArrayAppend(StringBuilder sbuf, Object a[], Map seenMap)
    {
        sbuf.append('[');
        if(!seenMap.containsKey(((Object) (a))))
        {
            seenMap.put(((Object) (a)), null);
            int len = a.length;
            for(int i = 0; i < len; i++)
            {
                deeplyAppendParameter(sbuf, a[i], seenMap);
                if(i != len - 1)
                    sbuf.append(", ");
            }

            seenMap.remove(((Object) (a)));
        } else
        {
            sbuf.append("...");
        }
        sbuf.append(']');
    }

    private static void booleanArrayAppend(StringBuilder sbuf, boolean a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void byteArrayAppend(StringBuilder sbuf, byte a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void charArrayAppend(StringBuilder sbuf, char a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void shortArrayAppend(StringBuilder sbuf, short a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void intArrayAppend(StringBuilder sbuf, int a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void longArrayAppend(StringBuilder sbuf, long a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void floatArrayAppend(StringBuilder sbuf, float a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    private static void doubleArrayAppend(StringBuilder sbuf, double a[])
    {
        sbuf.append('[');
        int len = a.length;
        for(int i = 0; i < len; i++)
        {
            sbuf.append(a[i]);
            if(i != len - 1)
                sbuf.append(", ");
        }

        sbuf.append(']');
    }

    public static Throwable getThrowableCandidate(Object argArray[])
    {
        return NormalizedParameters.getThrowableCandidate(argArray);
    }

    public static Object[] trimmedCopy(Object argArray[])
    {
        return NormalizedParameters.trimmedCopy(argArray);
    }

    static final char DELIM_START = 123;
    static final char DELIM_STOP = 125;
    static final String DELIM_STR = "{}";
    private static final char ESCAPE_CHAR = 92;
}
