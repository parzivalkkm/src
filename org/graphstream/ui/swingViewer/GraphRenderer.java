// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphRenderer.java

package org.graphstream.ui.swingViewer;

import java.awt.Container;
import java.awt.Graphics2D;
import java.util.Collection;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.view.Camera;

// Referenced classes of package org.graphstream.ui.swingViewer:
//            LayerRenderer

public interface GraphRenderer
{

    public abstract void open(GraphicGraph graphicgraph, Container container);

    public abstract void close();

    public abstract Camera getCamera();

    public abstract GraphicElement findNodeOrSpriteAt(double d, double d1);

    public abstract Collection allNodesOrSpritesIn(double d, double d1, double d2, double d3);

    public abstract void render(Graphics2D graphics2d, int i, int j, int k, int l);

    public abstract void beginSelectionAt(double d, double d1);

    public abstract void selectionGrowsAt(double d, double d1);

    public abstract void endSelectionAt(double d, double d1);

    public abstract void moveElementAtPx(GraphicElement graphicelement, double d, double d1);

    public abstract void screenshot(String s, int i, int j);

    public abstract void setBackLayerRenderer(LayerRenderer layerrenderer);

    public abstract void setForeLayoutRenderer(LayerRenderer layerrenderer);
}
