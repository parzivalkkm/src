// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMatcher.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            Matcher, Description, StringDescription

public abstract class BaseMatcher
    implements Matcher
{

    public BaseMatcher()
    {
    }

    /**
     * @deprecated Method _dont_implement_Matcher___instead_extend_BaseMatcher_ is deprecated
     */

    public final void _dont_implement_Matcher___instead_extend_BaseMatcher_()
    {
    }

    public void describeMismatch(Object item, Description description)
    {
        description.appendText("was ").appendValue(item);
    }

    public String toString()
    {
        return StringDescription.toString(this);
    }
}
