// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphRendererBase.java

package org.graphstream.ui.swingViewer;

import java.awt.*;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.view.Selection;

// Referenced classes of package org.graphstream.ui.swingViewer:
//            GraphRenderer

public abstract class GraphRendererBase
    implements GraphRenderer, StyleGroupListener
{

    public GraphRendererBase()
    {
        selection = null;
    }

    public void open(GraphicGraph graph, Container renderingSurface)
    {
        if(this.graph != null)
        {
            throw new RuntimeException("renderer already open, cannot open twice");
        } else
        {
            this.graph = graph;
            this.renderingSurface = renderingSurface;
            this.graph.getStyleGroups().addListener(this);
            return;
        }
    }

    public void close()
    {
        if(graph != null)
        {
            graph.getStyleGroups().removeListener(this);
            graph = null;
        }
    }

    public Container getRenderingSurface()
    {
        return renderingSurface;
    }

    public void beginSelectionAt(double x1, double y1)
    {
        if(selection == null)
            selection = new Selection();
        selection.x1 = x1;
        selection.y1 = y1;
        selection.x2 = x1;
        selection.y2 = y1;
    }

    public void selectionGrowsAt(double x, double y)
    {
        selection.x2 = x;
        selection.y2 = y;
    }

    public void endSelectionAt(double x2, double y2)
    {
        selection = null;
    }

    protected void displayNothingToDo(Graphics2D g, int w, int h)
    {
        String msg1 = "Graph width/height/depth is zero !!";
        String msg2 = "Place components using the 'xyz' attribute.";
        g.setColor(Color.RED);
        g.drawLine(0, 0, w, h);
        g.drawLine(0, h, w, 0);
        double msg1length = g.getFontMetrics().stringWidth(msg1);
        double msg2length = g.getFontMetrics().stringWidth(msg2);
        double x = w / 2;
        double y = h / 2;
        g.setColor(Color.BLACK);
        g.drawString(msg1, (float)(x - msg1length / 2D), (float)(y - 20D));
        g.drawString(msg2, (float)(x - msg2length / 2D), (float)(y + 20D));
    }

    protected GraphicGraph graph;
    protected Selection selection;
    protected Container renderingSurface;
}
