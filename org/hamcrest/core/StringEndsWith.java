// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringEndsWith.java

package org.hamcrest.core;

import org.hamcrest.Matcher;

// Referenced classes of package org.hamcrest.core:
//            SubstringMatcher

public class StringEndsWith extends SubstringMatcher
{

    public StringEndsWith(String substring)
    {
        super(substring);
    }

    protected boolean evalSubstringOf(String s)
    {
        return s.endsWith(substring);
    }

    protected String relationship()
    {
        return "ending with";
    }

    public static Matcher endsWith(String suffix)
    {
        return new StringEndsWith(suffix);
    }
}
