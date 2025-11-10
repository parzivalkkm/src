// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultView.java

package org.graphstream.ui.swingViewer;

import java.awt.*;
import java.awt.event.*;
import java.util.Collection;
import javax.swing.JFrame;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.GraphicGraph;
import org.graphstream.ui.view.Camera;
import org.graphstream.ui.view.Viewer;
import org.graphstream.ui.view.util.*;

// Referenced classes of package org.graphstream.ui.swingViewer:
//            ViewPanel, GraphRenderer, LayerRenderer

public class DefaultView extends ViewPanel
    implements WindowListener, ComponentListener
{

    public DefaultView(Viewer viewer, String identifier, GraphRenderer renderer)
    {
        super(identifier);
        this.viewer = viewer;
        graph = viewer.getGraphicGraph();
        this.renderer = renderer;
        setOpaque(false);
        setDoubleBuffered(true);
        setMouseManager(null);
        setShortcutManager(null);
        renderer.open(graph, this);
    }

    public Camera getCamera()
    {
        return renderer.getCamera();
    }

    public void display(GraphicGraph graph, boolean graphChanged)
    {
        repaint();
    }

    public void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        checkTitle();
        Graphics2D g2 = (Graphics2D)g;
        render(g2);
    }

    protected void checkTitle()
    {
        if(frame != null)
        {
            String titleAttr = String.format("ui.%s.title", new Object[] {
                getId()
            });
            String title = graph.getLabel(titleAttr);
            if(title == null)
            {
                title = graph.getLabel("ui.default.title");
                if(title == null)
                    title = graph.getLabel("ui.title");
            }
            if(title != null)
                frame.setTitle(title);
        }
    }

    public void close(GraphicGraph graph)
    {
        renderer.close();
        graph.addAttribute("ui.viewClosed", new Object[] {
            getId()
        });
        removeKeyListener(shortcuts);
        shortcuts.release();
        mouseClicks.release();
        openInAFrame(false);
    }

    public void resizeFrame(int width, int height)
    {
        if(frame != null)
            frame.setSize(width, height);
    }

    public void openInAFrame(boolean on)
    {
        if(on)
        {
            if(frame == null)
            {
                frame = new JFrame("GraphStream");
                frame.setLayout(new BorderLayout());
                frame.add(this, "Center");
                frame.setSize(800, 600);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                frame.addWindowListener(this);
                frame.addComponentListener(this);
                frame.addKeyListener(shortcuts);
            } else
            {
                frame.setVisible(true);
            }
        } else
        if(frame != null)
        {
            frame.removeComponentListener(this);
            frame.removeWindowListener(this);
            frame.removeKeyListener(shortcuts);
            frame.remove(this);
            frame.setVisible(false);
            frame.dispose();
        }
    }

    public void render(Graphics2D g)
    {
        renderer.render(g, getX(), getY(), getWidth(), getHeight());
        String screenshot = graph.getLabel("ui.screenshot");
        if(screenshot != null)
        {
            graph.removeAttribute("ui.screenshot");
            renderer.screenshot(screenshot, getWidth(), getHeight());
        }
    }

    public void beginSelectionAt(double x1, double y1)
    {
        renderer.beginSelectionAt(x1, y1);
        repaint();
    }

    public void selectionGrowsAt(double x, double y)
    {
        renderer.selectionGrowsAt(x, y);
        repaint();
    }

    public void endSelectionAt(double x2, double y2)
    {
        renderer.endSelectionAt(x2, y2);
        repaint();
    }

    public void windowActivated(WindowEvent windowevent)
    {
    }

    public void windowClosed(WindowEvent windowevent)
    {
    }

    public void windowClosing(WindowEvent e)
    {
        graph.addAttribute("ui.viewClosed", new Object[] {
            getId()
        });
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$view$Viewer$CloseFramePolicy[];

            static 
            {
                $SwitchMap$org$graphstream$ui$view$Viewer$CloseFramePolicy = new int[org.graphstream.ui.view.Viewer.CloseFramePolicy.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$CloseFramePolicy[org.graphstream.ui.view.Viewer.CloseFramePolicy.CLOSE_VIEWER.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$CloseFramePolicy[org.graphstream.ui.view.Viewer.CloseFramePolicy.HIDE_ONLY.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$view$Viewer$CloseFramePolicy[org.graphstream.ui.view.Viewer.CloseFramePolicy.EXIT.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.view.Viewer.CloseFramePolicy[viewer.getCloseFramePolicy().ordinal()])
        {
        case 1: // '\001'
            viewer.removeView(getId());
            break;

        case 2: // '\002'
            if(frame != null)
                frame.setVisible(false);
            break;

        case 3: // '\003'
            System.exit(0);
            // fall through

        default:
            throw new RuntimeException(String.format("The %s view is not up to date, do not know %s CloseFramePolicy.", new Object[] {
                getClass().getName(), viewer.getCloseFramePolicy()
            }));
        }
    }

    public void windowDeactivated(WindowEvent windowevent)
    {
    }

    public void windowDeiconified(WindowEvent windowevent)
    {
    }

    public void windowIconified(WindowEvent windowevent)
    {
    }

    public void windowOpened(WindowEvent e)
    {
        graph.removeAttribute("ui.viewClosed");
    }

    public void componentHidden(ComponentEvent e)
    {
        repaint();
    }

    public void componentMoved(ComponentEvent e)
    {
        repaint();
    }

    public void componentResized(ComponentEvent e)
    {
        repaint();
    }

    public void componentShown(ComponentEvent e)
    {
        repaint();
    }

    public Collection allNodesOrSpritesIn(double x1, double y1, double x2, double y2)
    {
        return renderer.allNodesOrSpritesIn(x1, y1, x2, y2);
    }

    public GraphicElement findNodeOrSpriteAt(double x, double y)
    {
        return renderer.findNodeOrSpriteAt(x, y);
    }

    public void moveElementAtPx(GraphicElement element, double x, double y)
    {
        boolean on = graph.feedbackXYZ();
        graph.feedbackXYZ(true);
        renderer.moveElementAtPx(element, x, y);
        graph.feedbackXYZ(on);
    }

    public void freezeElement(GraphicElement element, boolean frozen)
    {
        if(frozen)
            element.addAttribute("layout.frozen", new Object[0]);
        else
            element.removeAttribute("layout.frozen");
    }

    public void setBackLayerRenderer(LayerRenderer renderer)
    {
        this.renderer.setBackLayerRenderer(renderer);
        repaint();
    }

    public void setForeLayoutRenderer(LayerRenderer renderer)
    {
        this.renderer.setForeLayoutRenderer(renderer);
        repaint();
    }

    public void setMouseManager(MouseManager manager)
    {
        if(mouseClicks != null)
            mouseClicks.release();
        if(manager == null)
            manager = new DefaultMouseManager();
        manager.init(graph, this);
        mouseClicks = manager;
    }

    public void setShortcutManager(ShortcutManager manager)
    {
        if(shortcuts != null)
            shortcuts.release();
        if(manager == null)
            manager = new DefaultShortcutManager();
        manager.init(graph, this);
        shortcuts = manager;
    }

    private static final long serialVersionUID = 0xc1b2254e004fae72L;
    protected Viewer viewer;
    protected GraphicGraph graph;
    protected JFrame frame;
    protected ShortcutManager shortcuts;
    protected MouseManager mouseClicks;
    protected GraphRenderer renderer;
}
