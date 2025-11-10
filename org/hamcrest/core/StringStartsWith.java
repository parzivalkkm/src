// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringStartsWith.java

package org.hamcrest.core;

import org.hamcrest.Matcher;

// Referenced classes of package org.hamcrest.core:
//            SubstringMatcher

public class StringStartsWith extends SubstringMatcher
{

    public StringStartsWith(String substring)
    {
        super(substring);
    }

    protected boolean evalSubstringOf(String s)
    {
        return s.startsWith(substring);
    }

    protected String relationship()
    {
        return "starting with";
    }

    public static Matcher startsWith(String prefix)
    {
        return new StringStartsWith(prefix);
    }
}
