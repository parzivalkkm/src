// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Preconditioner.java

package org.apache.commons.math3.optimization.general;


/**
 * @deprecated Interface Preconditioner is deprecated
 */

public interface Preconditioner
{

    public abstract double[] precondition(double ad[], double ad1[]);
}
