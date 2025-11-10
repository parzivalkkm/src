// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DistanceMeasure.java

package org.apache.commons.math3.ml.distance;

import java.io.Serializable;

public interface DistanceMeasure
    extends Serializable
{

    public abstract double compute(double ad[], double ad1[]);
}
