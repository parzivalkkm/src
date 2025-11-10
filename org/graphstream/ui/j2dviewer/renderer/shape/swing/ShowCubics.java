// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdvancedShapes.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Graphics2D;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.j2dviewer.renderer.ConnectorSkeleton;

public interface ShowCubics
{

    public abstract boolean showControlPolygon();

    public abstract void showControlPolygon_$eq(boolean flag);

    public abstract void showCtrlPoints(Graphics2D graphics2d, Camera camera, ConnectorSkeleton connectorskeleton);
}
