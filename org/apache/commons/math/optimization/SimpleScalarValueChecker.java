// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleScalarValueChecker.java

package org.apache.commons.math.optimization;


// Referenced classes of package org.apache.commons.math.optimization:
//            RealConvergenceChecker, RealPointValuePair

public class SimpleScalarValueChecker
    implements RealConvergenceChecker
{

    public SimpleScalarValueChecker()
    {
        relativeThreshold = 1.1102230246251565E-014D;
        absoluteThreshold = 2.2250738585072014E-306D;
    }

    public SimpleScalarValueChecker(double relativeThreshold, double absoluteThreshold)
    {
        this.relativeThreshold = relativeThreshold;
        this.absoluteThreshold = absoluteThreshold;
    }

    public boolean converged(int iteration, RealPointValuePair previous, RealPointValuePair current)
    {
        double p = previous.getValue();
        double c = current.getValue();
        double difference = Math.abs(p - c);
        double size = Math.max(Math.abs(p), Math.abs(c));
        return difference <= size * relativeThreshold || difference <= absoluteThreshold;
    }

    private static final double DEFAULT_RELATIVE_THRESHOLD = 1.1102230246251565E-014D;
    private static final double DEFAULT_ABSOLUTE_THRESHOLD = 2.2250738585072014E-306D;
    private final double relativeThreshold;
    private final double absoluteThreshold;
}
