// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessModel.java

package org.apache.commons.math3.filter;

import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;

public interface ProcessModel
{

    public abstract RealMatrix getStateTransitionMatrix();

    public abstract RealMatrix getControlMatrix();

    public abstract RealMatrix getProcessNoise();

    public abstract RealVector getInitialStateEstimate();

    public abstract RealMatrix getInitialErrorCovariance();
}
