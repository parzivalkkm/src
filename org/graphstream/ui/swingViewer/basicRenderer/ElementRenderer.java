// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementRenderer.java

package org.graphstream.ui.swingViewer.basicRenderer;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Iterator;
import org.graphstream.graph.Element;
import org.graphstream.ui.geom.Point3;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.Value;
import org.graphstream.ui.swingViewer.util.*;
import org.graphstream.ui.view.Camera;

public abstract class ElementRenderer
{

    public ElementRenderer()
    {
        hadEvents = false;
    }

    public void render(StyleGroup group, Graphics2D g, Camera camera)
    {
        setupRenderingPass(group, g, camera);
        pushStyle(group, g, camera);
        for(Iterator i$ = group.bulkElements().iterator(); i$.hasNext();)
        {
            Element e = (Element)i$.next();
            GraphicElement ge = (GraphicElement)e;
            if(camera.isVisible(ge))
                renderElement(group, g, camera, ge);
            else
                elementInvisible(group, g, camera, ge);
        }

        if(group.hasDynamicElements())
        {
            Iterator i$ = group.dynamicElements().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Element e = (Element)i$.next();
                GraphicElement ge = (GraphicElement)e;
                if(camera.isVisible(ge))
                {
                    if(!group.elementHasEvents(ge))
                    {
                        pushDynStyle(group, g, camera, ge);
                        renderElement(group, g, camera, ge);
                    }
                } else
                {
                    elementInvisible(group, g, camera, ge);
                }
            } while(true);
        }
        if(group.hasEventElements())
        {
            for(Iterator i$ = group.elementsEvents().iterator(); i$.hasNext();)
            {
                org.graphstream.ui.graphicGraph.StyleGroup.ElementEvents event = (org.graphstream.ui.graphicGraph.StyleGroup.ElementEvents)i$.next();
                GraphicElement ge = (GraphicElement)event.getElement();
                if(camera.isVisible(ge))
                {
                    event.activate();
                    pushStyle(group, g, camera);
                    renderElement(group, g, camera, ge);
                    event.deactivate();
                } else
                {
                    elementInvisible(group, g, camera, ge);
                }
            }

            hadEvents = true;
        } else
        {
            hadEvents = false;
        }
    }

    protected abstract void setupRenderingPass(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera);

    protected abstract void pushStyle(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera);

    protected abstract void pushDynStyle(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera, GraphicElement graphicelement);

    protected abstract void renderElement(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera, GraphicElement graphicelement);

    protected abstract void elementInvisible(StyleGroup stylegroup, Graphics2D graphics2d, Camera camera, GraphicElement graphicelement);

    protected void configureText(StyleGroup group, Camera camera)
    {
        String fontName = group.getTextFont();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textStyle = group.getTextStyle();
        textSize = (int)group.getTextSize().value;
        textColor = group.getTextColor(0);
        textFont = FontCache.defaultFontCache().getFont(fontName, textStyle, textSize);
    }

    protected void renderText(StyleGroup group, Graphics2D g, Camera camera, GraphicElement element)
    {
        String label = element.getLabel();
        if(label != null && group.getTextMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode.HIDDEN && group.getTextVisibilityMode() != org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.HIDDEN)
        {
            Point3 p = null;
            GraphicSprite s = null;
            java.awt.geom.Point2D.Double pos = null;
            if(element instanceof GraphicSprite)
            {
                s = (GraphicSprite)element;
                pos = ((DefaultCamera)camera).getSpritePosition(s, new java.awt.geom.Point2D.Double(), org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU);
            }
            if(pos != null && s.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX)
            {
                double w = camera.getMetrics().lengthToPx(group.getSize(), 0);
                p = camera.transformGuToPx(pos.x, pos.y, 0.0D);
                p.x += w / 2D;
            } else
            if(s != null && s.getUnits() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS)
            {
                double w = camera.getMetrics().lengthToPx(group.getSize(), 0);
                p = camera.transformGuToPx(camera.getMetrics().viewport[2] * pos.x, camera.getMetrics().viewport[3] * pos.y, 0.0D);
                p.x += w / 2D;
            } else
            {
                double w = camera.getMetrics().lengthToGu(group.getSize(), 0);
                p = camera.transformGuToPx(element.getX() + w / 2D, element.getY(), 0.0D);
            }
            AffineTransform Tx = g.getTransform();
            Color c = g.getColor();
            g.setColor(textColor);
            g.setFont(textFont);
            g.setTransform(new AffineTransform());
            g.drawString(label, (float)p.x, (float)(p.y + (double)(textSize / 3)));
            g.setTransform(Tx);
            g.setColor(c);
        }
    }

    protected Color interpolateColor(StyleGroup group, GraphicElement element)
    {
        Color color = group.getFillColor(0);
        int n = group.getFillColorCount();
        if(n > 1)
        {
            if(element.hasNumber("ui.color") && n > 1)
            {
                double value = element.getNumber("ui.color");
                if(value < 0.0D)
                    value = 0.0D;
                else
                if(value > 1.0D)
                    value = 1.0D;
                if(value == 1.0D)
                    color = group.getFillColor(n - 1);
                else
                if(value != 0.0D)
                {
                    double div = 1.0F / (float)(n - 1);
                    int col = (int)(value / div);
                    div = (value - div * (double)col) / div;
                    Color color0 = group.getFillColor(col);
                    Color color1 = group.getFillColor(col + 1);
                    double red = ((double)color0.getRed() * (1.0D - div) + (double)color1.getRed() * div) / 255D;
                    double green = ((double)color0.getGreen() * (1.0D - div) + (double)color1.getGreen() * div) / 255D;
                    double blue = ((double)color0.getBlue() * (1.0D - div) + (double)color1.getBlue() * div) / 255D;
                    double alpha = ((double)color0.getAlpha() * (1.0D - div) + (double)color1.getAlpha() * div) / 255D;
                    color = new Color((float)red, (float)green, (float)blue, (float)alpha);
                }
            } else
            if(element.hasAttribute("ui.color", java/awt/Color))
                color = (Color)element.getAttribute("ui.color");
        } else
        if(element.hasAttribute("ui.color", java/awt/Color))
            color = (Color)element.getAttribute("ui.color");
        return color;
    }

    protected boolean hadEvents;
    protected Font textFont;
    protected Color textColor;
    protected int textSize;
}
