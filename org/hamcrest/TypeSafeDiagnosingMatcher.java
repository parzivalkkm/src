// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSafeDiagnosingMatcher.java

package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

// Referenced classes of package org.hamcrest:
//            BaseMatcher, Description

public abstract class TypeSafeDiagnosingMatcher extends BaseMatcher
{

    protected abstract boolean matchesSafely(Object obj, Description description);

    protected TypeSafeDiagnosingMatcher(Class expectedType)
    {
        this.expectedType = expectedType;
    }

    protected TypeSafeDiagnosingMatcher(ReflectiveTypeFinder typeFinder)
    {
        expectedType = typeFinder.findExpectedType(getClass());
    }

    protected TypeSafeDiagnosingMatcher()
    {
        this(TYPE_FINDER);
    }

    public final boolean matches(Object item)
    {
        return item != null && expectedType.isInstance(item) && matchesSafely(item, new Description.NullDescription());
    }

    public final void describeMismatch(Object item, Description mismatchDescription)
    {
        if(item == null || !expectedType.isInstance(item))
            super.describeMismatch(item, mismatchDescription);
        else
            matchesSafely(item, mismatchDescription);
    }

    private static final ReflectiveTypeFinder TYPE_FINDER = new ReflectiveTypeFinder("matchesSafely", 2, 0);
    private final Class expectedType;

}
