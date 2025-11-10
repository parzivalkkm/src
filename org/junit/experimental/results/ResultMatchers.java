// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultMatchers.java

package org.junit.experimental.results;

import org.hamcrest.*;

// Referenced classes of package org.junit.experimental.results:
//            PrintableResult

public class ResultMatchers
{

    public ResultMatchers()
    {
    }

    public static Matcher isSuccessful()
    {
        return failureCountIs(0);
    }

    public static Matcher failureCountIs(int count)
    {
        return new TypeSafeMatcher(count) {

            public void describeTo(Description description)
            {
                description.appendText((new StringBuilder()).append("has ").append(count).append(" failures").toString());
            }

            public boolean matchesSafely(PrintableResult item)
            {
                return item.failureCount() == count;
            }

            public volatile boolean matchesSafely(Object x0)
            {
                return matchesSafely((PrintableResult)x0);
            }

            final int val$count;

            
            {
                count = i;
                super();
            }
        }
;
    }

    public static Matcher hasSingleFailureContaining(String string)
    {
        return new BaseMatcher(string) {

            public boolean matches(Object item)
            {
                return item.toString().contains(string) && ResultMatchers.failureCountIs(1).matches(item);
            }

            public void describeTo(Description description)
            {
                description.appendText((new StringBuilder()).append("has single failure containing ").append(string).toString());
            }

            final String val$string;

            
            {
                string = s;
                super();
            }
        }
;
    }

    public static Matcher hasFailureContaining(String string)
    {
        return new BaseMatcher(string) {

            public boolean matches(Object item)
            {
                return item.toString().contains(string);
            }

            public void describeTo(Description description)
            {
                description.appendText((new StringBuilder()).append("has failure containing ").append(string).toString());
            }

            final String val$string;

            
            {
                string = s;
                super();
            }
        }
;
    }
}
