// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphBackgroundRenderer.scala

package org.graphstream.ui.j2dviewer.renderer;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import org.graphstream.ui.graphicGraph.*;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.swing.GradientFactory$;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.Option;
import scala.Some;
import scala.runtime.BoxedUnit;

public class GraphBackgroundRenderer
    implements org.graphstream.ui.graphicGraph.GraphicElement.SwingElementRenderer
{

    public GraphicGraph graph()
    {
        return graph;
    }

    public StyleGroup style()
    {
        return style;
    }

    public void displayNothingToDo(Backend bck, int w, int h)
    {
        String msg1 = "Graph width/height/depth is zero !!";
        String msg2 = "Place components using the 'xyz' attribute.";
        Graphics2D g = bck.graphics2D();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, w, h);
        g.setColor(Color.RED);
        g.drawLine(0, 0, w, h);
        g.drawLine(0, h, w, 0);
        int msg1length = g.getFontMetrics().stringWidth(msg1);
        int msg2length = g.getFontMetrics().stringWidth(msg2);
        int x = w / 2;
        int y = h / 2;
        g.setColor(Color.BLACK);
        g.drawString(msg1, x - msg1length / 2, y - 20);
        g.drawString(msg2, x - msg2length / 2, y + 20);
    }

    public void render(Backend bck, Camera camera, int w, int h)
    {
        if(camera.graphViewport() == null && camera.metrics().diagonal == (double)0 && graph().getNodeCount() == 0 && graph().getSpriteCount() == 0)
        {
            displayNothingToDo(bck, w, h);
        } else
        {
            renderGraphBackground(bck, camera);
            strokeGraph(bck, camera);
        }
    }

    public void renderGraphBackground(Backend bck, Camera camera)
    {
        Graphics2D g;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode;
        g = bck.graphics2D();
        fillmode = graph().getStyle().getFillMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        fillmode1 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE != null)
            break MISSING_BLOCK_LABEL_37;
        JVM INSTR pop ;
        if(fillmode1 != null)
            break MISSING_BLOCK_LABEL_53;
        break MISSING_BLOCK_LABEL_45;
        fillmode1;
        equals();
        JVM INSTR ifeq 53;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_45;
_L2:
        break MISSING_BLOCK_LABEL_53;
        BoxedUnit boxedunit = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode2;
        fillmode2 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED != null)
            break MISSING_BLOCK_LABEL_73;
        JVM INSTR pop ;
        if(fillmode2 != null)
            break MISSING_BLOCK_LABEL_95;
        break MISSING_BLOCK_LABEL_81;
        fillmode2;
        equals();
        JVM INSTR ifeq 95;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_81;
_L4:
        break MISSING_BLOCK_LABEL_95;
        fillImageTiled(g, camera);
        BoxedUnit boxedunit1 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode3;
        fillmode3 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED != null)
            break MISSING_BLOCK_LABEL_115;
        JVM INSTR pop ;
        if(fillmode3 != null)
            break MISSING_BLOCK_LABEL_138;
        break MISSING_BLOCK_LABEL_123;
        fillmode3;
        equals();
        JVM INSTR ifeq 138;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_123;
_L6:
        break MISSING_BLOCK_LABEL_138;
        fillImageScaled(g, camera, 0);
        BoxedUnit boxedunit2 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode4;
        fillmode4 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX != null)
            break MISSING_BLOCK_LABEL_158;
        JVM INSTR pop ;
        if(fillmode4 != null)
            break MISSING_BLOCK_LABEL_181;
        break MISSING_BLOCK_LABEL_166;
        fillmode4;
        equals();
        JVM INSTR ifeq 181;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_166;
_L8:
        break MISSING_BLOCK_LABEL_181;
        fillImageScaled(g, camera, 1);
        BoxedUnit boxedunit3 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode5;
        fillmode5 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN != null)
            break MISSING_BLOCK_LABEL_201;
        JVM INSTR pop ;
        if(fillmode5 != null)
            break MISSING_BLOCK_LABEL_224;
        break MISSING_BLOCK_LABEL_209;
        fillmode5;
        equals();
        JVM INSTR ifeq 224;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_209;
_L10:
        break MISSING_BLOCK_LABEL_224;
        fillImageScaled(g, camera, 2);
        BoxedUnit boxedunit4 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode6;
        fillmode6 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1 != null)
            break MISSING_BLOCK_LABEL_244;
        JVM INSTR pop ;
        if(fillmode6 != null)
            break MISSING_BLOCK_LABEL_266;
        break MISSING_BLOCK_LABEL_252;
        fillmode6;
        equals();
        JVM INSTR ifeq 266;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_252;
_L12:
        break MISSING_BLOCK_LABEL_266;
        fillGradient(g, camera);
        BoxedUnit boxedunit5 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode7;
        fillmode7 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2 != null)
            break MISSING_BLOCK_LABEL_286;
        JVM INSTR pop ;
        if(fillmode7 != null)
            break MISSING_BLOCK_LABEL_308;
        break MISSING_BLOCK_LABEL_294;
        fillmode7;
        equals();
        JVM INSTR ifeq 308;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_294;
_L14:
        break MISSING_BLOCK_LABEL_308;
        fillGradient(g, camera);
        BoxedUnit boxedunit6 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode8;
        fillmode8 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL != null)
            break MISSING_BLOCK_LABEL_328;
        JVM INSTR pop ;
        if(fillmode8 != null)
            break MISSING_BLOCK_LABEL_350;
        break MISSING_BLOCK_LABEL_336;
        fillmode8;
        equals();
        JVM INSTR ifeq 350;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_336;
_L16:
        break MISSING_BLOCK_LABEL_350;
        fillGradient(g, camera);
        BoxedUnit boxedunit7 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode9;
        fillmode9 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL != null)
            break MISSING_BLOCK_LABEL_370;
        JVM INSTR pop ;
        if(fillmode9 != null)
            break MISSING_BLOCK_LABEL_392;
        break MISSING_BLOCK_LABEL_378;
        fillmode9;
        equals();
        JVM INSTR ifeq 392;
           goto _L17 _L18
_L17:
        break MISSING_BLOCK_LABEL_378;
_L18:
        break MISSING_BLOCK_LABEL_392;
        fillGradient(g, camera);
        BoxedUnit boxedunit8 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode10;
        fillmode10 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL != null)
            break MISSING_BLOCK_LABEL_412;
        JVM INSTR pop ;
        if(fillmode10 != null)
            break MISSING_BLOCK_LABEL_434;
        break MISSING_BLOCK_LABEL_420;
        fillmode10;
        equals();
        JVM INSTR ifeq 434;
           goto _L19 _L20
_L19:
        break MISSING_BLOCK_LABEL_420;
_L20:
        break MISSING_BLOCK_LABEL_434;
        fillGradient(g, camera);
        BoxedUnit boxedunit9 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode11;
        fillmode11 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN != null)
            break MISSING_BLOCK_LABEL_454;
        JVM INSTR pop ;
        if(fillmode11 != null)
            break MISSING_BLOCK_LABEL_476;
        break MISSING_BLOCK_LABEL_462;
        fillmode11;
        equals();
        JVM INSTR ifeq 476;
           goto _L21 _L22
_L21:
        break MISSING_BLOCK_LABEL_462;
_L22:
        break MISSING_BLOCK_LABEL_476;
        fillBackground(g, camera);
        BoxedUnit boxedunit10 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_487;
        fillBackground(g, camera);
        BoxedUnit boxedunit11 = BoxedUnit.UNIT;
    }

    public void fillBackground(Graphics2D g, Camera camera)
    {
        GraphMetrics metrics = camera.metrics();
        g.setColor(style().getFillColor(0));
        g.fillRect(0, 0, (int)metrics.viewport[2], (int)metrics.viewport[3]);
    }

    public void fillCanvasBackground(Graphics2D g, Camera camera)
    {
        GraphMetrics metrics = camera.metrics();
        g.setColor(style().getCanvasColor(0));
        g.fillRect(0, 0, (int)metrics.viewport[2], (int)metrics.viewport[3]);
    }

    public void fillImageTiled(Graphics2D g, Camera camera)
    {
        GraphMetrics metrics = camera.metrics();
        double px2gu = metrics.ratioPx2Gu;
        Object _tmp = null;
        BufferedImage img = null;
        Option option = ImageCache$.MODULE$.loadImage(style().getFillImage());
        if(option instanceof Some)
        {
            Some some = (Some)option;
            img = (BufferedImage)some.get();
            BoxedUnit boxedunit = BoxedUnit.UNIT;
        } else
        {
            img = ImageCache$.MODULE$.dummyImage();
            BoxedUnit boxedunit1 = BoxedUnit.UNIT;
        }
        double gw = metrics.graphWidthGU() * px2gu;
        double gh = metrics.graphHeightGU() * px2gu;
        double x = metrics.viewport[2] / (double)2 - gw / (double)2;
        double y = metrics.viewport[3] - metrics.viewport[3] / (double)2 - gh / (double)2;
        TexturePaint paint = new TexturePaint(img, new java.awt.geom.Rectangle2D.Double(x, y, img.getWidth(), img.getHeight()));
        java.awt.geom.Rectangle2D.Double rect = new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, metrics.viewport[2], metrics.viewport[3]);
        g.setPaint(paint);
        g.fill(rect);
        Object _tmp1 = null;
        g.setPaint(null);
    }

    public void fillImageScaled(Graphics2D g, Camera camera, int mode)
    {
        GraphMetrics metrics = camera.metrics();
        double px2gu = metrics.ratioPx2Gu;
        Object _tmp = null;
        BufferedImage img = null;
        Option option = ImageCache$.MODULE$.loadImage(style().getFillImage());
        if(option instanceof Some)
        {
            Some some = (Some)option;
            img = (BufferedImage)some.get();
            BoxedUnit boxedunit = BoxedUnit.UNIT;
        } else
        {
            img = ImageCache$.MODULE$.dummyImage();
            BoxedUnit boxedunit1 = BoxedUnit.UNIT;
        }
        fillCanvasBackground(g, camera);
        double gw = metrics.graphWidthGU() * px2gu;
        double gh = metrics.graphHeightGU() * px2gu;
        double x = metrics.viewport[2] / (double)2 - gw / (double)2;
        double y = metrics.viewport[3] - metrics.viewport[3] / (double)2 - gh / (double)2;
        int i = mode;
        switch(i)
        {
        default:
        {
            throw new RuntimeException("WTF??");
        }

        case 2: // '\002'
        {
            double ratioi = (double)img.getWidth() / (double)img.getHeight();
            double ratiog = gw / gh;
            if(ratiog > ratioi)
            {
                double newgw = gh * ratioi;
                double newx = x + (gw - newgw) / (double)2;
                Object _tmp1 = null;
                g.drawImage(img, (int)newx, (int)y, (int)(newx + newgw), (int)(y + gh), 0, 0, img.getWidth(), img.getHeight(), null);
            } else
            {
                double newgh = gw / ratioi;
                double newy = y + (gh - newgh) / (double)2;
                Object _tmp2 = null;
                g.drawImage(img, (int)x, (int)newy, (int)(x + gw), (int)(newy + newgh), 0, 0, img.getWidth(), img.getHeight(), null);
            }
            break;
        }

        case 1: // '\001'
        {
            double ratioi = (double)img.getWidth() / (double)img.getHeight();
            double ratiog = gw / gh;
            if(ratioi > ratiog)
            {
                double newgw = gh * ratioi;
                double newx = x - (newgw - gw) / (double)2;
                Object _tmp3 = null;
                g.drawImage(img, (int)newx, (int)y, (int)(newx + newgw), (int)(y + gh), 0, 0, img.getWidth(), img.getHeight(), null);
            } else
            {
                double newgh = gw / ratioi;
                double newy = y - (newgh - gh) / (double)2;
                Object _tmp4 = null;
                g.drawImage(img, (int)x, (int)newy, (int)(x + gw), (int)(newy + newgh), 0, 0, img.getWidth(), img.getHeight(), null);
            }
            break;
        }

        case 0: // '\0'
        {
            Object _tmp5 = null;
            g.drawImage(img, (int)x, (int)y, (int)(x + gw), (int)(y + gh), 0, 0, img.getWidth(), img.getHeight(), null);
            break;
        }
        }
    }

    public void strokeGraph(Backend bck, Camera camera)
    {
        GraphMetrics metrics;
        Graphics2D g;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
        metrics = camera.metrics();
        g = bck.graphics2D();
        strokemode1 = style().getStrokeMode();
        strokemode1;
        strokemode1;
        strokemode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
        JVM INSTR ifnonnull 36;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_36;
        JVM INSTR pop ;
        if(strokemode == null)
            break MISSING_BLOCK_LABEL_179;
        break MISSING_BLOCK_LABEL_44;
        strokemode;
        equals();
        JVM INSTR ifne 179;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_44;
_L4:
        break MISSING_BLOCK_LABEL_179;
        if(style().getStrokeWidth().value > (double)0)
        {
            g.setColor(style().getStrokeColor(0));
            g.setStroke(new BasicStroke((float)metrics.lengthToGu(style().getStrokeWidth())));
            int padx = (int)metrics.lengthToPx(style().getPadding(), 0);
            int pady = style().getPadding().size() <= 1 ? padx : (int)metrics.lengthToPx(style().getPadding(), 1);
            g.drawRect(padx, pady, (int)metrics.viewport[2] - padx * 2, (int)metrics.viewport[3] - pady * 2);
        }
    }

    public void fillGradient(Graphics2D g, Camera camera)
    {
        GraphMetrics metrics = camera.metrics();
        if(style().getFillColors().size() < 2)
        {
            fillBackground(g, camera);
        } else
        {
            int w = (int)metrics.viewport[2];
            int h = (int)metrics.viewport[3];
            g.setPaint(GradientFactory$.MODULE$.gradientInArea(0, 0, w, h, style()));
            g.fillRect(0, 0, w, h);
            Object _tmp = null;
            g.setPaint(null);
        }
    }

    public GraphBackgroundRenderer(GraphicGraph graph, StyleGroup style)
    {
        this.graph = graph;
        this.style = style;
        super();
    }

    private final GraphicGraph graph;
    private final StyleGroup style;
}
