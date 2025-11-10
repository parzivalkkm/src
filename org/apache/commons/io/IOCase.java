// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOCase.java

package org.apache.commons.io;

import java.util.Objects;

// Referenced classes of package org.apache.commons.io:
//            FilenameUtils

public final class IOCase extends Enum
{

    public static IOCase[] values()
    {
        return (IOCase[])$VALUES.clone();
    }

    public static IOCase valueOf(String name)
    {
        return (IOCase)Enum.valueOf(org/apache/commons/io/IOCase, name);
    }

    public static IOCase forName(String name)
    {
        IOCase aiocase[] = values();
        int i = aiocase.length;
        for(int j = 0; j < i; j++)
        {
            IOCase ioCase = aiocase[j];
            if(ioCase.getName().equals(name))
                return ioCase;
        }

        throw new IllegalArgumentException((new StringBuilder()).append("Invalid IOCase name: ").append(name).toString());
    }

    private IOCase(String s, int i, String name, boolean sensitive)
    {
        super(s, i);
        this.name = name;
        this.sensitive = sensitive;
    }

    private Object readResolve()
    {
        return forName(name);
    }

    public String getName()
    {
        return name;
    }

    public boolean isCaseSensitive()
    {
        return sensitive;
    }

    public int checkCompareTo(String str1, String str2)
    {
        Objects.requireNonNull(str1, "str1");
        Objects.requireNonNull(str2, "str2");
        return sensitive ? str1.compareTo(str2) : str1.compareToIgnoreCase(str2);
    }

    public boolean checkEquals(String str1, String str2)
    {
        Objects.requireNonNull(str1, "str1");
        Objects.requireNonNull(str2, "str2");
        return sensitive ? str1.equals(str2) : str1.equalsIgnoreCase(str2);
    }

    public boolean checkStartsWith(String str, String start)
    {
        return str.regionMatches(!sensitive, 0, start, 0, start.length());
    }

    public boolean checkEndsWith(String str, String end)
    {
        int endLen = end.length();
        return str.regionMatches(!sensitive, str.length() - endLen, end, 0, endLen);
    }

    public int checkIndexOf(String str, int strStartIndex, String search)
    {
        int endIndex = str.length() - search.length();
        if(endIndex >= strStartIndex)
        {
            for(int i = strStartIndex; i <= endIndex; i++)
                if(checkRegionMatches(str, i, search))
                    return i;

        }
        return -1;
    }

    public boolean checkRegionMatches(String str, int strStartIndex, String search)
    {
        return str.regionMatches(!sensitive, strStartIndex, search, 0, search.length());
    }

    public String toString()
    {
        return name;
    }

    public static final IOCase SENSITIVE;
    public static final IOCase INSENSITIVE;
    public static final IOCase SYSTEM;
    private static final long serialVersionUID = 0xa7f889439aec7931L;
    private final String name;
    private final transient boolean sensitive;
    private static final IOCase $VALUES[];

    static 
    {
        SENSITIVE = new IOCase("SENSITIVE", 0, "Sensitive", true);
        INSENSITIVE = new IOCase("INSENSITIVE", 1, "Insensitive", false);
        SYSTEM = new IOCase("SYSTEM", 2, "System", !FilenameUtils.isSystemWindows());
        $VALUES = (new IOCase[] {
            SENSITIVE, INSENSITIVE, SYSTEM
        });
    }
}
