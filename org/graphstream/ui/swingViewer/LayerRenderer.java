// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayerRenderer.java

package org.graphstream.ui.swingViewer;

import java.awt.Graphics2D;
import org.graphstream.ui.graphicGraph.GraphicGraph;

public interface LayerRenderer
{

    public abstract void render(Graphics2D graphics2d, GraphicGraph graphicgraph, double d, int i, int j, double d1, double d2, double d3, double d4);
}
