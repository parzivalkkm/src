// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleVectorialPointChecker.java

package org.apache.commons.math.optimization;


// Referenced classes of package org.apache.commons.math.optimization:
//            VectorialConvergenceChecker, VectorialPointValuePair

public class SimpleVectorialPointChecker
    implements VectorialConvergenceChecker
{

    public SimpleVectorialPointChecker()
    {
        relativeThreshold = 1.1102230246251565E-014D;
        absoluteThreshold = 2.2250738585072014E-306D;
    }

    public SimpleVectorialPointChecker(double relativeThreshold, double absoluteThreshold)
    {
        this.relativeThreshold = relativeThreshold;
        this.absoluteThreshold = absoluteThreshold;
    }

    public boolean converged(int iteration, VectorialPointValuePair previous, VectorialPointValuePair current)
    {
        double p[] = previous.getPointRef();
        double c[] = current.getPointRef();
        for(int i = 0; i < p.length; i++)
        {
            double pi = p[i];
            double ci = c[i];
            double difference = Math.abs(pi - ci);
            double size = Math.max(Math.abs(pi), Math.abs(ci));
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
