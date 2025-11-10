// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeightedEvaluation.java

package org.apache.commons.math.stat.descriptive;


public interface WeightedEvaluation
{

    public abstract double evaluate(double ad[], double ad1[]);

    public abstract double evaluate(double ad[], double ad1[], int i, int j);
}
