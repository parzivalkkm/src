// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.image.BufferedImage;
import org.graphstream.graph.implementations.AbstractElement;
import org.graphstream.ui.graphicGraph.GraphicElement;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.swing.ImageCache$;
import scala.Option;
import scala.Some;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            TextBox$, TextBox, IconAndText

public final class IconAndText$
{

    public IconAndText apply(Style style, Camera camera, GraphicElement element)
    {
        BufferedImage icon;
        TextBox text;
        double padx;
        double pady;
        double offx;
        double offy;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode6;
        null;
        icon = null;
        text = TextBox$.MODULE$.apply(camera, style);
        Values padd = style.getPadding();
        Values off = style.getTextOffset();
        padx = camera.metrics().lengthToPx(padd, 0);
        pady = padd.size() <= 1 ? padx : camera.metrics().lengthToPx(padd, 1);
        offx = camera.metrics().lengthToPx(off, 0);
        offy = padd.size() <= 1 ? padx : camera.metrics().lengthToPx(off, 1);
        iconmode6 = style.getIconMode();
        iconmode6;
        iconmode6;
        iconmode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.NONE;
        JVM INSTR ifnonnull 125;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_116;
_L2:
        break MISSING_BLOCK_LABEL_125;
        JVM INSTR pop ;
        if(iconmode == null)
            break MISSING_BLOCK_LABEL_229;
        break MISSING_BLOCK_LABEL_133;
        iconmode;
        equals();
        JVM INSTR ifne 229;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_133;
_L4:
        break MISSING_BLOCK_LABEL_229;
        String url = style.getIcon();
        if(url.equals("dynamic"))
            if(element.hasLabel("ui.icon"))
            {
                url = element.getLabel("ui.icon").toString();
            } else
            {
                null;
                url = null;
            }
        if(url != null)
        {
            Option option = ImageCache$.MODULE$.loadImage(url);
            BufferedImage bufferedimage;
            if(option instanceof Some)
            {
                Some some = (Some)option;
                bufferedimage = (BufferedImage)some.get();
            } else
            {
                null;
                bufferedimage = null;
            }
            icon = bufferedimage;
        }
        if(icon != null) goto _L6; else goto _L5
_L5:
        new IconAndText.IconAndTextOnlyText(text, offx, offy, padx, pady);
          goto _L7
_L6:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode1 = style.getIconMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_LEFT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode2 = iconmode1;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_LEFT != null) goto _L9; else goto _L8
_L8:
        JVM INSTR pop ;
        if(iconmode2 == null) goto _L11; else goto _L10
_L9:
        iconmode2;
        equals();
        JVM INSTR ifeq 312;
           goto _L11 _L10
_L11:
        IconAndText.IconAtLeftAndText iconatleftandtext = new IconAndText.IconAtLeftAndText(icon, text, offx, offy, padx, pady);
          goto _L12
_L10:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_RIGHT;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode3 = iconmode1;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_RIGHT != null) goto _L14; else goto _L13
_L13:
        JVM INSTR pop ;
        if(iconmode3 == null) goto _L16; else goto _L15
_L14:
        iconmode3;
        equals();
        JVM INSTR ifeq 364;
           goto _L16 _L15
_L16:
        iconatleftandtext = new IconAndText.IconAtLeftAndText(icon, text, offx, offy, padx, pady);
          goto _L12
_L15:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.ABOVE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode4 = iconmode1;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.ABOVE != null) goto _L18; else goto _L17
_L17:
        JVM INSTR pop ;
        if(iconmode4 == null) goto _L20; else goto _L19
_L18:
        iconmode4;
        equals();
        JVM INSTR ifeq 416;
           goto _L20 _L19
_L20:
        iconatleftandtext = new IconAndText.IconAtLeftAndText(icon, text, offx, offy, padx, pady);
          goto _L12
_L19:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.UNDER;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconmode5 = iconmode1;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.UNDER != null) goto _L22; else goto _L21
_L21:
        JVM INSTR pop ;
        if(iconmode5 == null) goto _L24; else goto _L23
_L22:
        iconmode5;
        equals();
        JVM INSTR ifeq 468;
           goto _L24 _L23
_L24:
        iconatleftandtext = new IconAndText.IconAtLeftAndText(icon, text, offx, offy, padx, pady);
_L12:
        iconatleftandtext;
_L7:
        return;
_L23:
        throw new RuntimeException("WTF ?");
    }

    private IconAndText$()
    {
    }

    public static final IconAndText$ MODULE$ = this;

    static 
    {
        new IconAndText$();
    }
}
