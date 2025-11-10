// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Is.java

package org.hamcrest.core;

import org.hamcrest.*;

// Referenced classes of package org.hamcrest.core:
//            IsEqual, IsInstanceOf

public class Is extends BaseMatcher
{

    public Is(Matcher matcher)
    {
        this.matcher = matcher;
    }

    public boolean matches(Object arg)
    {
        return matcher.matches(arg);
    }

    public void describeTo(Description description)
    {
        description.appendText("is ").appendDescriptionOf(matcher);
    }

    public void describeMismatch(Object item, Description mismatchDescription)
    {
        matcher.describeMismatch(item, mismatchDescription);
    }

    public static Matcher is(Matcher matcher)
    {
        return new Is(matcher);
    }

    public static Matcher is(Object value)
    {
        return is(IsEqual.equalTo(value));
    }

    /**
     * @deprecated Method is is deprecated
     */

    public static Matcher is(Class type)
    {
        Matcher typeMatcher = IsInstanceOf.instanceOf(type);
        return is(typeMatcher);
    }

    public static Matcher isA(Class type)
    {
        Matcher typeMatcher = IsInstanceOf.instanceOf(type);
        return is(typeMatcher);
    }

    private final Matcher matcher;
}
