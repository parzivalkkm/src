// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            IconAndText$, ShapeDecor, IconAndText

public final class ShapeDecor$
{

    public IconAndText iconAndText(Style style, Camera camera, GraphicElement element)
    {
        return IconAndText$.MODULE$.apply(style, camera, element);
    }

    public ShapeDecor apply(Style style)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode textmode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode textmode1 = style.getTextMode();
        textmode1;
        textmode1;
        textmode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode.HIDDEN;
        JVM INSTR ifnonnull 20;
           goto _L1 _L2
_L1:
        JVM INSTR pop ;
        if(textmode == null) goto _L4; else goto _L3
_L2:
        textmode;
        equals();
        JVM INSTR ifeq 37;
           goto _L4 _L3
_L4:
        new ShapeDecor.EmptyShapeDecor();
          goto _L5
_L3:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment = style.getTextAlignment();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment1;
        textalignment1 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER != null)
            break MISSING_BLOCK_LABEL_61;
        JVM INSTR pop ;
        if(textalignment1 != null)
            break MISSING_BLOCK_LABEL_81;
        break MISSING_BLOCK_LABEL_69;
        textalignment1;
        equals();
        JVM INSTR ifeq 81;
           goto _L6 _L7
_L6:
        break MISSING_BLOCK_LABEL_69;
_L7:
        break MISSING_BLOCK_LABEL_81;
        Object obj;
        obj = new ShapeDecor.CenteredShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment2;
        textalignment2 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT != null)
            break MISSING_BLOCK_LABEL_100;
        JVM INSTR pop ;
        if(textalignment2 != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_108;
        textalignment2;
        equals();
        JVM INSTR ifeq 120;
           goto _L8 _L9
_L8:
        break MISSING_BLOCK_LABEL_108;
_L9:
        break MISSING_BLOCK_LABEL_120;
        obj = new ShapeDecor.LeftShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment3;
        textalignment3 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT != null)
            break MISSING_BLOCK_LABEL_139;
        JVM INSTR pop ;
        if(textalignment3 != null)
            break MISSING_BLOCK_LABEL_159;
        break MISSING_BLOCK_LABEL_147;
        textalignment3;
        equals();
        JVM INSTR ifeq 159;
           goto _L10 _L11
_L10:
        break MISSING_BLOCK_LABEL_147;
_L11:
        break MISSING_BLOCK_LABEL_159;
        obj = new ShapeDecor.RightShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment4;
        textalignment4 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT != null)
            break MISSING_BLOCK_LABEL_178;
        JVM INSTR pop ;
        if(textalignment4 != null)
            break MISSING_BLOCK_LABEL_198;
        break MISSING_BLOCK_LABEL_186;
        textalignment4;
        equals();
        JVM INSTR ifeq 198;
           goto _L12 _L13
_L12:
        break MISSING_BLOCK_LABEL_186;
_L13:
        break MISSING_BLOCK_LABEL_198;
        obj = new ShapeDecor.AtLeftShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment5;
        textalignment5 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT != null)
            break MISSING_BLOCK_LABEL_217;
        JVM INSTR pop ;
        if(textalignment5 != null)
            break MISSING_BLOCK_LABEL_237;
        break MISSING_BLOCK_LABEL_225;
        textalignment5;
        equals();
        JVM INSTR ifeq 237;
           goto _L14 _L15
_L14:
        break MISSING_BLOCK_LABEL_225;
_L15:
        break MISSING_BLOCK_LABEL_237;
        obj = new ShapeDecor.AtRightShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment6;
        textalignment6 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER != null)
            break MISSING_BLOCK_LABEL_256;
        JVM INSTR pop ;
        if(textalignment6 != null)
            break MISSING_BLOCK_LABEL_276;
        break MISSING_BLOCK_LABEL_264;
        textalignment6;
        equals();
        JVM INSTR ifeq 276;
           goto _L16 _L17
_L16:
        break MISSING_BLOCK_LABEL_264;
_L17:
        break MISSING_BLOCK_LABEL_276;
        obj = new ShapeDecor.UnderShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment7;
        textalignment7 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE != null)
            break MISSING_BLOCK_LABEL_295;
        JVM INSTR pop ;
        if(textalignment7 != null)
            break MISSING_BLOCK_LABEL_315;
        break MISSING_BLOCK_LABEL_303;
        textalignment7;
        equals();
        JVM INSTR ifeq 315;
           goto _L18 _L19
_L18:
        break MISSING_BLOCK_LABEL_303;
_L19:
        break MISSING_BLOCK_LABEL_315;
        obj = new ShapeDecor.AboveShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment8;
        textalignment8 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY != null)
            break MISSING_BLOCK_LABEL_334;
        JVM INSTR pop ;
        if(textalignment8 != null)
            break MISSING_BLOCK_LABEL_354;
        break MISSING_BLOCK_LABEL_342;
        textalignment8;
        equals();
        JVM INSTR ifeq 354;
           goto _L20 _L21
_L20:
        break MISSING_BLOCK_LABEL_342;
_L21:
        break MISSING_BLOCK_LABEL_354;
        obj = new ShapeDecor.CenteredShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textalignment9;
        textalignment9 = textalignment;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG != null)
            break MISSING_BLOCK_LABEL_373;
        JVM INSTR pop ;
        if(textalignment9 != null)
            break MISSING_BLOCK_LABEL_393;
        break MISSING_BLOCK_LABEL_381;
        textalignment9;
        equals();
        JVM INSTR ifeq 393;
           goto _L22 _L23
_L22:
        break MISSING_BLOCK_LABEL_381;
_L23:
        break MISSING_BLOCK_LABEL_393;
        obj = new ShapeDecor.AlongShapeDecor();
        break MISSING_BLOCK_LABEL_398;
        null;
        obj = null;
        obj;
_L5:
        return;
    }

    private ShapeDecor$()
    {
    }

    public static final ShapeDecor$ MODULE$ = this;

    static 
    {
        new ShapeDecor$();
    }
}
