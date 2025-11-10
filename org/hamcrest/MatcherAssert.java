// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MatcherAssert.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            StringDescription, Matcher, Description

public class MatcherAssert
{

    public MatcherAssert()
    {
    }

    public static void assertThat(Object actual, Matcher matcher)
    {
        assertThat("", actual, matcher);
    }

    public static void assertThat(String reason, Object actual, Matcher matcher)
    {
        if(!matcher.matches(actual))
        {
            Description description = new StringDescription();
            description.appendText(reason).appendText("\nExpected: ").appendDescriptionOf(matcher).appendText("\n     but: ");
            matcher.describeMismatch(actual, description);
            throw new AssertionError(description.toString());
        } else
        {
            return;
        }
    }

    public static void assertThat(String reason, boolean assertion)
    {
        if(!assertion)
            throw new AssertionError(reason);
        else
            return;
    }
}
