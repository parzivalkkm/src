// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorialConvergenceChecker.java

package org.apache.commons.math.optimization;


// Referenced classes of package org.apache.commons.math.optimization:
//            VectorialPointValuePair

public interface VectorialConvergenceChecker
{

    public abstract boolean converged(int i, VectorialPointValuePair vectorialpointvaluepair, VectorialPointValuePair vectorialpointvaluepair1);
}
