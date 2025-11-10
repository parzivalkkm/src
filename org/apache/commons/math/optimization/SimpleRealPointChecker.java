// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleRealPointChecker.java

package org.apache.commons.math.optimization;


// Referenced classes of package org.apache.commons.math.optimization:
//            RealConvergenceChecker, RealPointValuePair

public class SimpleRealPointChecker
    implements RealConvergenceChecker
{

    public SimpleRealPointChecker()
    {
        relativeThreshold = 1.1102230246251565E-014D;
        absoluteThreshold = 2.2250738585072014E-306D;
    }

    public SimpleRealPointChecker(double relativeThreshold, double absoluteThreshold)
    {
        this.relativeThreshold = relativeThreshold;
        this.absoluteThreshold = absoluteThreshold;
    }

    public boolean converged(int iteration, RealPointValuePair previous, RealPointValuePair current)
    {
        double p[] = previous.getPoint();
        double c[] = current.getPoint();
        for(int i = 0; i < p.length; i++)
        {
            double difference = Math.abs(p[i] - c[i]);
            double size = Math.max(Math.abs(p[i]), Math.abs(c[i]));
            if(difference > size * relativeThreshold && difference > absoluteThreshold)
                return false;
        }

        return true;
    }

    private static final double DEFAULT_RELATIVE_THRESHOLD = 1.1102230246251565E-014D;
    private static final double DEFAULT_ABSOLUTE_THRESHOLD = 2.2250738585072014E-306D;
    private final double relativeThreshold;
    private final double absoluteThreshold;
}
