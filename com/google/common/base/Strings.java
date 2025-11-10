// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Strings.java

package com.google.common.base;

import java.util.logging.Level;
import java.util.logging.Logger;

// Referenced classes of package com.google.common.base:
//            Platform, Preconditions

public final class Strings
{

    private Strings()
    {
    }

    public static String nullToEmpty(String string)
    {
        return Platform.nullToEmpty(string);
    }

    public static String emptyToNull(String string)
    {
        return Platform.emptyToNull(string);
    }

    public static boolean isNullOrEmpty(String string)
    {
        return Platform.stringIsNullOrEmpty(string);
    }

    public static String padStart(String string, int minLength, char padChar)
    {
        Preconditions.checkNotNull(string);
        if(string.length() >= minLength)
            return string;
        StringBuilder sb = new StringBuilder(minLength);
        for(int i = string.length(); i < minLength; i++)
            sb.append(padChar);

        sb.append(string);
        return sb.toString();
    }

    public static String padEnd(String string, int minLength, char padChar)
    {
        Preconditions.checkNotNull(string);
        if(string.length() >= minLength)
            return string;
        StringBuilder sb = new StringBuilder(minLength);
        sb.append(string);
        for(int i = string.length(); i < minLength; i++)
            sb.append(padChar);

        return sb.toString();
    }

    public static String repeat(String string, int count)
    {
        Preconditions.checkNotNull(string);
        if(count <= 1)
        {
            Preconditions.checkArgument(count >= 0, "invalid count: %s", count);
            return count != 0 ? string : "";
        }
        int len = string.length();
        long longSize = (long)len * (long)count;
        int size = (int)longSize;
        if((long)size != longSize)
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Required array size too large: ").append(longSize).toString());
        char array[] = new char[size];
        string.getChars(0, len, array, 0);
        int n;
        for(n = len; n < size - n; n <<= 1)
            System.arraycopy(array, 0, array, n, n);

        System.arraycopy(array, 0, array, n, size - n);
        return new String(array);
    }

    public static String commonPrefix(CharSequence a, CharSequence b)
    {
        Preconditions.checkNotNull(a);
        Preconditions.checkNotNull(b);
        int maxPrefixLength = Math.min(a.length(), b.length());
        int p;
        for(p = 0; p < maxPrefixLength && a.charAt(p) == b.charAt(p); p++);
        if(validSurrogatePairAt(a, p - 1) || validSurrogatePairAt(b, p - 1))
            p--;
        return a.subSequence(0, p).toString();
    }

    public static String commonSuffix(CharSequence a, CharSequence b)
    {
        Preconditions.checkNotNull(a);
        Preconditions.checkNotNull(b);
        int maxSuffixLength = Math.min(a.length(), b.length());
        int s;
        for(s = 0; s < maxSuffixLength && a.charAt(a.length() - s - 1) == b.charAt(b.length() - s - 1); s++);
        if(validSurrogatePairAt(a, a.length() - s - 1) || validSurrogatePairAt(b, b.length() - s - 1))
            s--;
        return a.subSequence(a.length() - s, a.length()).toString();
    }

    static boolean validSurrogatePairAt(CharSequence string, int index)
    {
        return index >= 0 && index <= string.length() - 2 && Character.isHighSurrogate(string.charAt(index)) && Character.isLowSurrogate(string.charAt(index + 1));
    }

    public static transient String lenientFormat(String template, Object args[])
    {
        template = String.valueOf(template);
        if(args == null)
        {
            args = (new Object[] {
                "(Object[])null"
            });
        } else
        {
            for(int i = 0; i < args.length; i++)
                args[i] = lenientToString(args[i]);

        }
        StringBuilder builder = new StringBuilder(template.length() + 16 * args.length);
        int templateStart = 0;
        int i = 0;
        do
        {
            if(i >= args.length)
                break;
            int placeholderStart = template.indexOf("%s", templateStart);
            if(placeholderStart == -1)
                break;
            builder.append(template, templateStart, placeholderStart);
            builder.append(args[i++]);
            templateStart = placeholderStart + 2;
        } while(true);
        builder.append(template, templateStart, template.length());
        if(i < args.length)
        {
            builder.append(" [");
            builder.append(args[i++]);
            while(i < args.length) 
            {
                builder.append(", ");
                builder.append(args[i++]);
            }
            builder.append(']');
        }
        return builder.toString();
    }

    private static String lenientToString(Object o)
    {
        try
        {
            return String.valueOf(o);
        }
        catch(Exception e)
        {
            String objectToString = (new StringBuilder()).append(o.getClass().getName()).append('@').append(Integer.toHexString(System.identityHashCode(o))).toString();
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, (new StringBuilder()).append("Exception during lenientFormat for ").append(objectToString).toString(), e);
            return (new StringBuilder()).append("<").append(objectToString).append(" threw ").append(e.getClass().getName()).append(">").toString();
        }
    }
}
