// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Layout.java

package org.graphstream.ui.layout;

import org.graphstream.stream.Pipe;
import org.graphstream.ui.geom.Point3;

public interface Layout
    extends Pipe
{

    public abstract String getLayoutAlgorithmName();

    public abstract int getNodeMovedCount();

    public abstract double getStabilization();

    public abstract double getStabilizationLimit();

    public abstract Point3 getLowPoint();

    public abstract Point3 getHiPoint();

    public abstract int getSteps();

    public abstract long getLastStepTime();

    public abstract double getQuality();

    public abstract double getForce();

    public abstract void clear();

    public abstract void setForce(double d);

    public abstract void setStabilizationLimit(double d);

    public abstract void setQuality(double d);

    public abstract void setSendNodeInfos(boolean flag);

    public abstract void shake();

    public abstract void moveNode(String s, double d, double d1, double d2);

    public abstract void freezeNode(String s, boolean flag);

    public abstract void compute();
}
