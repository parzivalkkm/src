// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinableMatcher.java

package org.hamcrest.core;

import java.util.ArrayList;
import org.hamcrest.*;

// Referenced classes of package org.hamcrest.core:
//            AllOf, AnyOf

public class CombinableMatcher extends TypeSafeDiagnosingMatcher
{
    public static final class CombinableEitherMatcher
    {

        public CombinableMatcher or(Matcher other)
        {
            return (new CombinableMatcher(first)).or(other);
        }

        private final Matcher first;

        public CombinableEitherMatcher(Matcher matcher)
        {
            first = matcher;
        }
    }

    public static final class CombinableBothMatcher
    {

        public CombinableMatcher and(Matcher other)
        {
            return (new CombinableMatcher(first)).and(other);
        }

        private final Matcher first;

        public CombinableBothMatcher(Matcher matcher)
        {
            first = matcher;
        }
    }


    public CombinableMatcher(Matcher matcher)
    {
        this.matcher = matcher;
    }

    protected boolean matchesSafely(Object item, Description mismatch)
    {
        if(!matcher.matches(item))
        {
            matcher.describeMismatch(item, mismatch);
            return false;
        } else
        {
            return true;
        }
    }

    public void describeTo(Description description)
    {
        description.appendDescriptionOf(matcher);
    }

    public CombinableMatcher and(Matcher other)
    {
        return new CombinableMatcher(new AllOf(templatedListWith(other)));
    }

    public CombinableMatcher or(Matcher other)
    {
        return new CombinableMatcher(new AnyOf(templatedListWith(other)));
    }

    private ArrayList templatedListWith(Matcher other)
    {
        ArrayList matchers = new ArrayList();
        matchers.add(matcher);
        matchers.add(other);
        return matchers;
    }

    public static CombinableBothMatcher both(Matcher matcher)
    {
        return new CombinableBothMatcher(matcher);
    }

    public static CombinableEitherMatcher either(Matcher matcher)
    {
        return new CombinableEitherMatcher(matcher);
    }

    private final Matcher matcher;
}
