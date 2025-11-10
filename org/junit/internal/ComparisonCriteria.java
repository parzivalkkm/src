// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComparisonCriteria.java

package org.junit.internal;

import java.lang.reflect.Array;
import java.util.Arrays;
import org.junit.Assert;

// Referenced classes of package org.junit.internal:
//            ArrayComparisonFailure

public abstract class ComparisonCriteria
{

    public ComparisonCriteria()
    {
    }

    public void arrayEquals(String message, Object expecteds, Object actuals)
        throws ArrayComparisonFailure
    {
        if(expecteds == actuals || Arrays.deepEquals(new Object[] {
    expecteds
}, new Object[] {
    actuals
}))
            return;
        String header = message != null ? (new StringBuilder()).append(message).append(": ").toString() : "";
        int expectedsLength = assertArraysAreSameLength(expecteds, actuals, header);
        for(int i = 0; i < expectedsLength; i++)
        {
            Object expected = Array.get(expecteds, i);
            Object actual = Array.get(actuals, i);
            if(isArray(expected) && isArray(actual))
                try
                {
                    arrayEquals(message, expected, actual);
                    continue;
                }
                catch(ArrayComparisonFailure e)
                {
                    e.addDimension(i);
                    throw e;
                }
            try
            {
                assertElementsEqual(expected, actual);
            }
            catch(AssertionError e)
            {
                throw new ArrayComparisonFailure(header, e, i);
            }
        }

    }

    private boolean isArray(Object expected)
    {
        return expected != null && expected.getClass().isArray();
    }

    private int assertArraysAreSameLength(Object expecteds, Object actuals, String header)
    {
        if(expecteds == null)
            Assert.fail((new StringBuilder()).append(header).append("expected array was null").toString());
        if(actuals == null)
            Assert.fail((new StringBuilder()).append(header).append("actual array was null").toString());
        int actualsLength = Array.getLength(actuals);
        int expectedsLength = Array.getLength(expecteds);
        if(actualsLength != expectedsLength)
            Assert.fail((new StringBuilder()).append(header).append("array lengths differed, expected.length=").append(expectedsLength).append(" actual.length=").append(actualsLength).toString());
        return expectedsLength;
    }

    protected abstract void assertElementsEqual(Object obj, Object obj1);
}
