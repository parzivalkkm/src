// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortcutCombination.java

package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.*;

abstract class ShortcutCombination extends BaseMatcher
{

    public ShortcutCombination(Iterable matchers)
    {
        this.matchers = matchers;
    }

    public abstract boolean matches(Object obj);

    public abstract void describeTo(Description description);

    protected boolean matches(Object o, boolean shortcut)
    {
        for(Iterator i$ = matchers.iterator(); i$.hasNext();)
        {
            Matcher matcher = (Matcher)i$.next();
            if(matcher.matches(o) == shortcut)
                return shortcut;
        }

        return !shortcut;
    }

    public void describeTo(Description description, String operator)
    {
        description.appendList("(", (new StringBuilder()).append(" ").append(operator).append(" ").toString(), ")", matchers);
    }

    private final Iterable matchers;
}
