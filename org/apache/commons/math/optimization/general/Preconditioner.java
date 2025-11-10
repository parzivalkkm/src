// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Preconditioner.java

package org.apache.commons.math.optimization.general;

import org.apache.commons.math.FunctionEvaluationException;

public interface Preconditioner
{

    public abstract double[] precondition(double ad[], double ad1[])
        throws FunctionEvaluationException, IllegalArgumentException;
}
