// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExpectedExceptionMatcherBuilder.java

package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.junit.matchers.JUnitMatchers;

class ExpectedExceptionMatcherBuilder
{

    ExpectedExceptionMatcherBuilder()
    {
    }

    void add(Matcher matcher)
    {
        matchers.add(matcher);
    }

    boolean expectsThrowable()
    {
        return !matchers.isEmpty();
    }

    Matcher build()
    {
        return JUnitMatchers.isThrowable(allOfTheMatchers());
    }

    private Matcher allOfTheMatchers()
    {
        if(matchers.size() == 1)
            return cast((Matcher)matchers.get(0));
        else
            return CoreMatchers.allOf(castedMatchers());
    }

    private List castedMatchers()
    {
        return new ArrayList(matchers);
    }

    private Matcher cast(Matcher singleMatcher)
    {
        return singleMatcher;
    }

    private final List matchers = new ArrayList();
}
