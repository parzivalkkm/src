// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExactComparisonCriteria.java

package org.junit.internal;

import org.junit.Assert;

// Referenced classes of package org.junit.internal:
//            ComparisonCriteria

public class ExactComparisonCriteria extends ComparisonCriteria
{

    public ExactComparisonCriteria()
    {
    }

    protected void assertElementsEqual(Object expected, Object actual)
    {
        Assert.assertEquals(expected, actual);
    }
}
