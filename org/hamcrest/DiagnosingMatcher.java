// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DiagnosingMatcher.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            BaseMatcher, Description

public abstract class DiagnosingMatcher extends BaseMatcher
{

    public DiagnosingMatcher()
    {
    }

    public final boolean matches(Object item)
    {
        return matches(item, Description.NONE);
    }

    public final void describeMismatch(Object item, Description mismatchDescription)
    {
        matches(item, mismatchDescription);
    }

    protected abstract boolean matches(Object obj, Description description);
}
