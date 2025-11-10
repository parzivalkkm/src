// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeStroke.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapeStroke

public final class ShapeStroke$
{

    public ShapeStroke strokeForArea(Style style)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode = style.getStrokeMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1;
        strokemode1 = strokemode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN != null)
            break MISSING_BLOCK_LABEL_22;
        JVM INSTR pop ;
        if(strokemode1 != null)
            break MISSING_BLOCK_LABEL_41;
        break MISSING_BLOCK_LABEL_29;
        strokemode1;
        equals();
        JVM INSTR ifeq 41;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_29;
_L2:
        break MISSING_BLOCK_LABEL_41;
        Object obj;
        obj = new ShapeStroke.PlainShapeStroke();
        break MISSING_BLOCK_LABEL_163;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode2;
        strokemode2 = strokemode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS != null)
            break MISSING_BLOCK_LABEL_60;
        JVM INSTR pop ;
        if(strokemode2 != null)
            break MISSING_BLOCK_LABEL_80;
        break MISSING_BLOCK_LABEL_68;
        strokemode2;
        equals();
        JVM INSTR ifeq 80;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_68;
_L4:
        break MISSING_BLOCK_LABEL_80;
        obj = new ShapeStroke.DotsShapeStroke();
        break MISSING_BLOCK_LABEL_163;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode3;
        strokemode3 = strokemode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES != null)
            break MISSING_BLOCK_LABEL_99;
        JVM INSTR pop ;
        if(strokemode3 != null)
            break MISSING_BLOCK_LABEL_119;
        break MISSING_BLOCK_LABEL_107;
        strokemode3;
        equals();
        JVM INSTR ifeq 119;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_107;
_L6:
        break MISSING_BLOCK_LABEL_119;
        obj = new ShapeStroke.DashesShapeStroke();
        break MISSING_BLOCK_LABEL_163;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOUBLE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode4;
        strokemode4 = strokemode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOUBLE != null)
            break MISSING_BLOCK_LABEL_138;
        JVM INSTR pop ;
        if(strokemode4 != null)
            break MISSING_BLOCK_LABEL_158;
        break MISSING_BLOCK_LABEL_146;
        strokemode4;
        equals();
        JVM INSTR ifeq 158;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_146;
_L8:
        break MISSING_BLOCK_LABEL_158;
        obj = new ShapeStroke.DoubleShapeStroke();
        break MISSING_BLOCK_LABEL_163;
        null;
        obj = null;
        return ((ShapeStroke) (obj));
    }

    public ShapeStroke strokeForConnectorFill(Style style)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode = style.getFillMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        fillmode1 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN != null)
            break MISSING_BLOCK_LABEL_22;
        JVM INSTR pop ;
        if(fillmode1 != null)
            break MISSING_BLOCK_LABEL_41;
        break MISSING_BLOCK_LABEL_29;
        fillmode1;
        equals();
        JVM INSTR ifeq 41;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_29;
_L2:
        break MISSING_BLOCK_LABEL_41;
        ShapeStroke.PlainShapeStroke plainshapestroke;
        plainshapestroke = new ShapeStroke.PlainShapeStroke();
        break MISSING_BLOCK_LABEL_124;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode2;
        fillmode2 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN != null)
            break MISSING_BLOCK_LABEL_60;
        JVM INSTR pop ;
        if(fillmode2 != null)
            break MISSING_BLOCK_LABEL_80;
        break MISSING_BLOCK_LABEL_68;
        fillmode2;
        equals();
        JVM INSTR ifeq 80;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_68;
_L4:
        break MISSING_BLOCK_LABEL_80;
        plainshapestroke = new ShapeStroke.PlainShapeStroke();
        break MISSING_BLOCK_LABEL_124;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode3;
        fillmode3 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE != null)
            break MISSING_BLOCK_LABEL_99;
        JVM INSTR pop ;
        if(fillmode3 != null)
            break MISSING_BLOCK_LABEL_115;
        break MISSING_BLOCK_LABEL_107;
        fillmode3;
        equals();
        JVM INSTR ifeq 115;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_107;
_L6:
        break MISSING_BLOCK_LABEL_115;
        null;
        plainshapestroke = null;
        break MISSING_BLOCK_LABEL_124;
        plainshapestroke = new ShapeStroke.PlainShapeStroke();
        return plainshapestroke;
    }

    public ShapeStroke strokeForConnectorStroke(Style style)
    {
        return strokeForArea(style);
    }

    public Color strokeColor(Style style)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokemode1 = style.getStrokeMode();
        strokemode1;
        strokemode1;
        strokemode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
        JVM INSTR ifnonnull 20;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(strokemode == null) goto _L4; else goto _L3
_L2:
        strokemode;
        equals();
        JVM INSTR ifeq 33;
           goto _L4 _L3
_L4:
        null;
        null;
          goto _L5
_L3:
        style.getStrokeColor(0);
_L5:
        return;
    }

    private ShapeStroke$()
    {
    }

    public static final ShapeStroke$ MODULE$ = this;

    static 
    {
        new ShapeStroke$();
    }
}
