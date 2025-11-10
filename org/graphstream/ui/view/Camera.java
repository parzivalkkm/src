// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Camera.java

package org.graphstream.ui.view;

import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.swingViewer.util.GraphMetrics;

public interface Camera
{

    public abstract Point3 getViewCenter();

    public abstract void setViewCenter(double d, double d1, double d2);

    public abstract double getViewPercent();

    public abstract void setViewPercent(double d);

    public abstract double getViewRotation();

    public abstract void setViewRotation(double d);

    public abstract double getGraphDimension();

    public abstract void removeGraphViewport();

    public abstract void setGraphViewport(double d, double d1, double d2, double d3);

    public abstract void resetView();

    public abstract void setBounds(double d, double d1, double d2, double d3, double d4, double d5);

    public abstract GraphMetrics getMetrics();

    public abstract void setAutoFitView(boolean flag);

    public abstract Point3 transformGuToPx(double d, double d1, double d2);

    public abstract Point3 transformPxToGu(double d, double d1);

    public abstract boolean isVisible(GraphicElement graphicelement);
}
