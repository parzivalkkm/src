// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Matcher.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            SelfDescribing, Description

public interface Matcher
    extends SelfDescribing
{

    public abstract boolean matches(Object obj);

    public abstract void describeMismatch(Object obj, Description description);

    /**
     * @deprecated Method _dont_implement_Matcher___instead_extend_BaseMatcher_ is deprecated
     */

    public abstract void _dont_implement_Matcher___instead_extend_BaseMatcher_();
}
