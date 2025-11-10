// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsNot.java

package org.hamcrest.core;

import org.hamcrest.*;

// Referenced classes of package org.hamcrest.core:
//            IsEqual

public class IsNot extends BaseMatcher
{

    public IsNot(Matcher matcher)
    {
        this.matcher = matcher;
    }

    public boolean matches(Object arg)
    {
        return !matcher.matches(arg);
    }

    public void describeTo(Description description)
    {
        description.appendText("not ").appendDescriptionOf(matcher);
    }

    public static Matcher not(Matcher matcher)
    {
        return new IsNot(matcher);
    }

    public static Matcher not(Object value)
    {
        return not(IsEqual.equalTo(value));
    }

    private final Matcher matcher;
}
