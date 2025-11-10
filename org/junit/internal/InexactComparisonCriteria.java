// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InexactComparisonCriteria.java

package org.junit.internal;

import org.junit.Assert;

// Referenced classes of package org.junit.internal:
//            ComparisonCriteria

public class InexactComparisonCriteria extends ComparisonCriteria
{

    public InexactComparisonCriteria(double delta)
    {
        fDelta = Double.valueOf(delta);
    }

    public InexactComparisonCriteria(float delta)
    {
        fDelta = Float.valueOf(delta);
    }

    protected void assertElementsEqual(Object expected, Object actual)
    {
        if(expected instanceof Double)
            Assert.assertEquals(((Double)expected).doubleValue(), ((Double)actual).doubleValue(), ((Double)fDelta).doubleValue());
        else
            Assert.assertEquals(((Float)expected).floatValue(), ((Float)actual).floatValue(), ((Float)fDelta).floatValue());
    }

    public Object fDelta;
}
