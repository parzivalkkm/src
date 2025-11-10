// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownDistributionChiSquareTest.java

package org.apache.commons.math.stat.inference;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.stat.inference:
//            ChiSquareTest

public interface UnknownDistributionChiSquareTest
    extends ChiSquareTest
{

    public abstract double chiSquareDataSetsComparison(long al[], long al1[])
        throws IllegalArgumentException;

    public abstract double chiSquareTestDataSetsComparison(long al[], long al1[])
        throws IllegalArgumentException, MathException;

    public abstract boolean chiSquareTestDataSetsComparison(long al[], long al1[], double d)
        throws IllegalArgumentException, MathException;
}
