// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwingBasicGraphRenderer.java

package org.graphstream.ui.swingViewer.basicRenderer;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import org.graphstream.graph.Element;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.geom.Vector3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.swingViewer.GraphRendererBase;
import org.graphstream.ui.swingViewer.LayerRenderer;
import org.graphstream.ui.swingViewer.util.*;
import org.graphstream.ui.view.Camera;
import org.graphstream.ui.view.Selection;

// Referenced classes of package org.graphstream.ui.swingViewer.basicRenderer:
//            NodeRenderer, EdgeRenderer, SpriteRenderer

public class SwingBasicGraphRenderer extends GraphRendererBase
{

    public SwingBasicGraphRenderer()
    {
        camera = null;
        nodeRenderer = new NodeRenderer();
        edgeRenderer = new EdgeRenderer();
        spriteRenderer = new SpriteRenderer();
        backRenderer = null;
        foreRenderer = null;
        fpsLog = null;
        T1 = 0L;
        steps = 0L;
        sumFps = 0.0D;
    }

    public void open(GraphicGraph graph, Container renderingSurface)
    {
        super.open(graph, renderingSurface);
        camera = new DefaultCamera(graph);
    }

    public void close()
    {
        if(fpsLog != null)
        {
            fpsLog.flush();
            fpsLog.close();
            fpsLog = null;
        }
        camera = null;
        super.close();
    }

    public Camera getCamera()
    {
        return camera;
    }

    public Collection allNodesOrSpritesIn(double x1, double y1, double x2, double y2)
    {
        return camera.allNodesOrSpritesIn(graph, x1, y1, x2, y2);
    }

    public GraphicElement findNodeOrSpriteAt(double x, double y)
    {
        return camera.findNodeOrSpriteAt(graph, x, y);
    }

    public void render(Graphics2D g, int x, int y, int width, int height)
    {
        if(graph != null && g != null && camera != null)
        {
            beginFrame();
            if(camera.getGraphViewport() == null && camera.getMetrics().diagonal == 0.0D && graph.getNodeCount() == 0 && graph.getSpriteCount() == 0)
            {
                displayNothingToDo(g, width, height);
            } else
            {
                camera.setPadding(graph);
                camera.setViewport(x, y, width, height);
                renderGraph(g);
                renderSelection(g);
            }
            endFrame();
        }
    }

    protected void beginFrame()
    {
        if(graph.hasLabel("ui.log") && fpsLog == null)
            try
            {
                fpsLog = new PrintStream(graph.getLabel("ui.log").toString());
            }
            catch(IOException e)
            {
                fpsLog = null;
                e.printStackTrace();
            }
        if(fpsLog != null)
            T1 = System.currentTimeMillis();
    }

    protected void endFrame()
    {
        if(fpsLog != null)
        {
            steps++;
            long T2 = System.currentTimeMillis();
            long time = T2 - T1;
            double fps = 1000D / (double)time;
            sumFps += fps;
            fpsLog.printf("%.3f   %d   %.3f%n", new Object[] {
                java.lang.Double.valueOf(fps), Long.valueOf(time), java.lang.Double.valueOf(sumFps / (double)steps)
            });
        }
    }

    public void moveElementAtPx(GraphicElement element, double x, double y)
    {
        Point3 p = camera.transformPxToGu(camera.getMetrics().viewport[0] + x, camera.getMetrics().viewport[1] + y);
        element.move(p.x, p.y, element.getZ());
    }

    protected void renderGraph(Graphics2D g)
    {
        StyleGroup style = graph.getStyle();
        setupGraphics(g);
        renderGraphBackground(g);
        renderBackLayer(g);
        camera.pushView(graph, g);
        renderGraphElements(g);
        if(style.getStrokeMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE && style.getStrokeWidth().value != 0.0D)
        {
            GraphMetrics metrics = camera.getMetrics();
            Rectangle2D rect = new java.awt.geom.Rectangle2D.Double();
            double px1 = metrics.px1;
            Value stroke = style.getShadowWidth();
            rect.setFrame(metrics.lo.x, metrics.lo.y + px1, metrics.size.data[0] - px1, metrics.size.data[1] - px1);
            g.setStroke(new BasicStroke((float)metrics.lengthToGu(stroke)));
            g.setColor(graph.getStyle().getStrokeColor(0));
            g.draw(rect);
        }
        camera.popView(g);
        renderForeLayer(g);
    }

    protected void setupGraphics(Graphics2D g)
    {
        if(graph.hasAttribute("ui.antialias"))
        {
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        } else
        {
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_DEFAULT);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        }
        if(graph.hasAttribute("ui.quality"))
        {
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
            g.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_SPEED);
            g.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED);
        } else
        {
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
            g.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        }
    }

    protected void renderGraphBackground(Graphics2D g)
    {
        StyleGroup group = graph.getStyle();
        if(group.getFillMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE)
        {
            g.setColor(group.getFillColor(0));
            g.fillRect(0, 0, (int)camera.getMetrics().viewport[2], (int)camera.getMetrics().viewport[3]);
        }
    }

    protected void renderGraphElements(Graphics2D g)
    {
        try
        {
            StyleGroupSet sgs = graph.getStyleGroups();
            if(sgs != null)
            {
                for(Iterator i$ = sgs.zIndex().iterator(); i$.hasNext();)
                {
                    HashSet groups = (HashSet)i$.next();
                    Iterator i$ = groups.iterator();
                    while(i$.hasNext()) 
                    {
                        StyleGroup group = (StyleGroup)i$.next();
                        renderGroup(g, group);
                    }
                }

            }
        }
        catch(Exception e)
        {
            logger.log(Level.WARNING, "Unexpected error during graph render.", e);
        }
    }

    protected void renderGroup(Graphics2D g, StyleGroup group)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type = new int[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$Selector$Type[org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.Selector.Type[group.getType().ordinal()])
        {
        case 1: // '\001'
            nodeRenderer.render(group, g, camera);
            break;

        case 2: // '\002'
            edgeRenderer.render(group, g, camera);
            break;

        case 3: // '\003'
            spriteRenderer.render(group, g, camera);
            break;
        }
    }

    protected void setupSpriteStyle(Graphics2D g, StyleGroup group)
    {
        g.setColor(group.getFillColor(0));
    }

    protected void renderSelection(Graphics2D g)
    {
        if(selection != null && selection.x1 != selection.x2 && selection.y1 != selection.y2)
        {
            double x1 = selection.x1;
            double y1 = selection.y1;
            double x2 = selection.x2;
            double y2 = selection.y2;
            double w = camera.getMetrics().getSize().data[0];
            double h = camera.getMetrics().getSize().data[1];
            if(x1 > x2)
            {
                double t = x1;
                x1 = x2;
                x2 = t;
            }
            if(y1 > y2)
            {
                double t = y1;
                y1 = y2;
                y2 = t;
            }
            java.awt.Stroke s = g.getStroke();
            g.setStroke(new BasicStroke(1.0F));
            g.setColor(new Color(50, 50, 200, 128));
            g.fillRect((int)x1, (int)y1, (int)(x2 - x1), (int)(y2 - y1));
            g.setColor(new Color(0, 0, 0, 128));
            g.drawLine(0, (int)y1, (int)w, (int)y1);
            g.drawLine(0, (int)y2, (int)w, (int)y2);
            g.drawLine((int)x1, 0, (int)x1, (int)h);
            g.drawLine((int)x2, 0, (int)x2, (int)h);
            g.setColor(new Color(50, 50, 200, 64));
            g.drawRect((int)x1, (int)y1, (int)(x2 - x1), (int)(y2 - y1));
            g.setStroke(s);
        }
    }

    protected void renderBackLayer(Graphics2D g)
    {
        if(backRenderer != null)
            renderLayer(g, backRenderer);
    }

    protected void renderForeLayer(Graphics2D g)
    {
        if(foreRenderer != null)
            renderLayer(g, foreRenderer);
    }

    protected void renderLayer(Graphics2D g, LayerRenderer renderer)
    {
        GraphMetrics metrics = camera.getMetrics();
        renderer.render(g, graph, metrics.ratioPx2Gu, (int)metrics.viewport[2], (int)metrics.viewport[3], metrics.loVisible.x, metrics.loVisible.y, metrics.hiVisible.x, metrics.hiVisible.y);
    }

    protected void debugVisibleArea(Graphics2D g)
    {
        Rectangle2D rect = new java.awt.geom.Rectangle2D.Double();
        GraphMetrics metrics = camera.getMetrics();
        double x = metrics.loVisible.x;
        double y = metrics.loVisible.y;
        double w = Math.abs(metrics.hiVisible.x - x);
        double h = Math.abs(metrics.hiVisible.y - y);
        rect.setFrame(x, y, w, h);
        g.setStroke(new BasicStroke((float)(metrics.px1 * 4D)));
        g.setColor(Color.RED);
        g.draw(rect);
        g.setColor(Color.BLUE);
        Ellipse2D ellipse = new java.awt.geom.Ellipse2D.Double();
        double px1 = metrics.px1;
        ellipse.setFrame(camera.getViewCenter().x - 3D * px1, camera.getViewCenter().y - 3D * px1, px1 * 6D, px1 * 6D);
        g.fill(ellipse);
        ellipse.setFrame(metrics.lo.x - 3D * px1, metrics.lo.y - 3D * px1, px1 * 6D, px1 * 6D);
        g.fill(ellipse);
        ellipse.setFrame(metrics.hi.x - 3D * px1, metrics.hi.y - 3D * px1, px1 * 6D, px1 * 6D);
        g.fill(ellipse);
    }

    public void screenshot(String filename, int width, int height)
    {
        if(graph != null)
            if(filename.endsWith("png") || filename.endsWith("PNG"))
            {
                BufferedImage img = new BufferedImage(width, height, 2);
                renderGraph(img.createGraphics());
                File file = new File(filename);
                try
                {
                    ImageIO.write(img, "png", file);
                }
                catch(IOException e)
                {
                    e.printStackTrace();
                }
            } else
            if(filename.endsWith("bmp") || filename.endsWith("BMP"))
            {
                BufferedImage img = new BufferedImage(width, height, 1);
                renderGraph(img.createGraphics());
                File file = new File(filename);
                try
                {
                    ImageIO.write(img, "bmp", file);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            } else
            if(filename.endsWith("jpg") || filename.endsWith("JPG") || filename.endsWith("jpeg") || filename.endsWith("JPEG"))
            {
                BufferedImage img = new BufferedImage(width, height, 1);
                renderGraph(img.createGraphics());
                File file = new File(filename);
                try
                {
                    ImageIO.write(img, "jpg", file);
                }
                catch(Exception e)
                {
                    e.printStackTrace();
                }
            } else
            if(filename.toLowerCase().endsWith("svg"))
                try
                {
                    String plugin = "org.graphstream.ui.batik.BatikGraphics2D";
                    Class c = Class.forName(plugin);
                    Object o = c.newInstance();
                    if(o instanceof Graphics2DOutput)
                    {
                        Graphics2DOutput out = (Graphics2DOutput)o;
                        Graphics2D g2 = out.getGraphics();
                        render(g2, (int)camera.getMetrics().viewport[0], (int)camera.getMetrics().viewport[1], (int)camera.getMetrics().viewport[2], (int)camera.getMetrics().viewport[3]);
                        out.outputTo(filename);
                    } else
                    {
                        logger.warning(String.format("Plugin %s is not an instance of Graphics2DOutput (%s).", new Object[] {
                            plugin, o.getClass().getName()
                        }));
                    }
                }
                catch(Exception e)
                {
                    logger.log(Level.WARNING, "Unexpected error during screen shot.", e);
                }
    }

    public void setBackLayerRenderer(LayerRenderer renderer)
    {
        backRenderer = renderer;
    }

    public void setForeLayoutRenderer(LayerRenderer renderer)
    {
        foreRenderer = renderer;
    }

    public void elementStyleChanged(Element element1, StyleGroup stylegroup, StyleGroup stylegroup1)
    {
    }

    private static final Logger logger = Logger.getLogger(org/graphstream/ui/swingViewer/basicRenderer/SwingBasicGraphRenderer.getName());
    protected DefaultCamera camera;
    protected NodeRenderer nodeRenderer;
    protected EdgeRenderer edgeRenderer;
    protected SpriteRenderer spriteRenderer;
    protected LayerRenderer backRenderer;
    protected LayerRenderer foreRenderer;
    protected PrintStream fpsLog;
    protected long T1;
    protected long steps;
    protected double sumFps;

}
