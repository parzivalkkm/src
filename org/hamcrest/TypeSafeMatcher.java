// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeSafeMatcher.java

package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

// Referenced classes of package org.hamcrest:
//            BaseMatcher, Description

public abstract class TypeSafeMatcher extends BaseMatcher
{

    protected TypeSafeMatcher()
    {
        this(TYPE_FINDER);
    }

    protected TypeSafeMatcher(Class expectedType)
    {
        this.expectedType = expectedType;
    }

    protected TypeSafeMatcher(ReflectiveTypeFinder typeFinder)
    {
        expectedType = typeFinder.findExpectedType(getClass());
    }

    protected abstract boolean matchesSafely(Object obj);

    protected void describeMismatchSafely(Object item, Description mismatchDescription)
    {
        super.describeMismatch(item, mismatchDescription);
    }

    public final boolean matches(Object item)
    {
        return item != null && expectedType.isInstance(item) && matchesSafely(item);
    }

    public final void describeMismatch(Object item, Description description)
    {
        if(item == null)
            super.describeMismatch(item, description);
        else
        if(!expectedType.isInstance(item))
            description.appendText("was a ").appendText(item.getClass().getName()).appendText(" (").appendValue(item).appendText(")");
        else
            describeMismatchSafely(item, description);
    }

    private static final ReflectiveTypeFinder TYPE_FINDER = new ReflectiveTypeFinder("matchesSafely", 1, 0);
    private final Class expectedType;

}
