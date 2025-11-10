// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringContains.java

package org.hamcrest.core;

import org.hamcrest.Matcher;

// Referenced classes of package org.hamcrest.core:
//            SubstringMatcher

public class StringContains extends SubstringMatcher
{

    public StringContains(String substring)
    {
        super(substring);
    }

    protected boolean evalSubstringOf(String s)
    {
        return s.indexOf(substring) >= 0;
    }

    protected String relationship()
    {
        return "containing";
    }

    public static Matcher containsString(String substring)
    {
        return new StringContains(substring);
    }
}
