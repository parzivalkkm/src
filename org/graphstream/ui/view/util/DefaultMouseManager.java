// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMouseManager.java

package org.graphstream.ui.view.util;

import java.awt.event.MouseEvent;
import java.util.Iterator;
import org.graphstream.graph.Node;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.view.View;

// Referenced classes of package org.graphstream.ui.view.util:
//            MouseManager

public class DefaultMouseManager
    implements MouseManager
{

    public DefaultMouseManager()
    {
    }

    public void init(GraphicGraph graph, View view)
    {
        this.view = view;
        this.graph = graph;
        view.addMouseListener(this);
        view.addMouseMotionListener(this);
    }

    public void release()
    {
        view.removeMouseListener(this);
        view.removeMouseMotionListener(this);
    }

    protected void mouseButtonPress(MouseEvent event)
    {
        view.requestFocus();
        if(!event.isShiftDown())
        {
            Iterator i$ = graph.iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Node node = (Node)i$.next();
                if(node.hasAttribute("ui.selected"))
                    node.removeAttribute("ui.selected");
            } while(true);
            i$ = graph.spriteSet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                GraphicSprite sprite = (GraphicSprite)i$.next();
                if(sprite.hasAttribute("ui.selected"))
                    sprite.removeAttribute("ui.selected");
            } while(true);
        }
    }

    protected void mouseButtonRelease(MouseEvent event, Iterable elementsInArea)
    {
        Iterator i$ = elementsInArea.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            GraphicElement element = (GraphicElement)i$.next();
            if(!element.hasAttribute("ui.selected"))
                element.addAttribute("ui.selected", new Object[0]);
        } while(true);
    }

    protected void mouseButtonPressOnElement(GraphicElement element, MouseEvent event)
    {
        view.freezeElement(element, true);
        if(event.getButton() == 3)
            element.addAttribute("ui.selected", new Object[0]);
        else
            element.addAttribute("ui.clicked", new Object[0]);
    }

    protected void elementMoving(GraphicElement element, MouseEvent event)
    {
        view.moveElementAtPx(element, event.getX(), event.getY());
    }

    protected void mouseButtonReleaseOffElement(GraphicElement element, MouseEvent event)
    {
        view.freezeElement(element, false);
        if(event.getButton() != 3)
            element.removeAttribute("ui.clicked");
    }

    public void mouseClicked(MouseEvent mouseevent)
    {
    }

    public void mousePressed(MouseEvent event)
    {
        curElement = view.findNodeOrSpriteAt(event.getX(), event.getY());
        if(curElement != null)
        {
            mouseButtonPressOnElement(curElement, event);
        } else
        {
            x1 = event.getX();
            y1 = event.getY();
            mouseButtonPress(event);
            view.beginSelectionAt(x1, y1);
        }
    }

    public void mouseDragged(MouseEvent event)
    {
        if(curElement != null)
            elementMoving(curElement, event);
        else
            view.selectionGrowsAt(event.getX(), event.getY());
    }

    public void mouseReleased(MouseEvent event)
    {
        if(curElement != null)
        {
            mouseButtonReleaseOffElement(curElement, event);
            curElement = null;
        } else
        {
            float x2 = event.getX();
            float y2 = event.getY();
            if(x1 > x2)
            {
                float t = x1;
                x1 = x2;
                x2 = t;
            }
            if(y1 > y2)
            {
                float t = y1;
                y1 = y2;
                y2 = t;
            }
            mouseButtonRelease(event, view.allNodesOrSpritesIn(x1, y1, x2, y2));
            view.endSelectionAt(x2, y2);
        }
    }

    public void mouseEntered(MouseEvent mouseevent)
    {
    }

    public void mouseExited(MouseEvent mouseevent)
    {
    }

    public void mouseMoved(MouseEvent mouseevent)
    {
    }

    protected View view;
    protected GraphicGraph graph;
    protected GraphicElement curElement;
    protected float x1;
    protected float y1;
}
