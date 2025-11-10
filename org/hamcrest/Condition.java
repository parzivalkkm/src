// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Condition.java

package org.hamcrest;


// Referenced classes of package org.hamcrest:
//            Matcher, Description

public abstract class Condition
{
    private static final class NotMatched extends Condition
    {

        public boolean matching(Matcher match, String message)
        {
            return false;
        }

        public Condition and(Step mapping)
        {
            return notMatched();
        }

        private NotMatched()
        {
        }

    }

    private static final class Matched extends Condition
    {

        public boolean matching(Matcher matcher, String message)
        {
            if(matcher.matches(theValue))
            {
                return true;
            } else
            {
                mismatch.appendText(message);
                matcher.describeMismatch(theValue, mismatch);
                return false;
            }
        }

        public Condition and(Step next)
        {
            return next.apply(theValue, mismatch);
        }

        private final Object theValue;
        private final Description mismatch;

        private Matched(Object theValue, Description mismatch)
        {
            this.theValue = theValue;
            this.mismatch = mismatch;
        }

    }

    public static interface Step
    {

        public abstract Condition apply(Object obj, Description description);
    }


    private Condition()
    {
    }

    public abstract boolean matching(Matcher matcher, String s);

    public abstract Condition and(Step step);

    public final boolean matching(Matcher match)
    {
        return matching(match, "");
    }

    public final Condition then(Step mapping)
    {
        return and(mapping);
    }

    public static Condition notMatched()
    {
        return NOT_MATCHED;
    }

    public static Condition matched(Object theValue, Description mismatch)
    {
        return new Matched(theValue, mismatch);
    }


    public static final NotMatched NOT_MATCHED = new NotMatched();

}
