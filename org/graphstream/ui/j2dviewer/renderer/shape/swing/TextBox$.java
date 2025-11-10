// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import org.graphstream.ui.j2dviewer.Camera;
import org.graphstream.ui.swingViewer.util.GraphMetrics;
import org.graphstream.ui.util.swing.FontCache$;
import scala.MatchError;
import scala.runtime.BoxedUnit;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            SwingTextBox, TextBox

public final class TextBox$
{

    public FontRenderContext defaultFontRenderContext()
    {
        return defaultFontRenderContext;
    }

    public TextBox apply(Camera camera, Style style)
    {
        String fontName;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle fontStyle;
        Value fontSize;
        Color textColor;
        Color bgColor;
        boolean rounded;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textbackgroundmode;
        fontName = style.getTextFont();
        fontStyle = style.getTextStyle();
        fontSize = style.getTextSize();
        textColor = style.getTextColor(0);
        null;
        bgColor = null;
        rounded = false;
        textbackgroundmode = style.getTextBackgroundMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textbackgroundmode1;
        textbackgroundmode1 = textbackgroundmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.NONE != null)
            break MISSING_BLOCK_LABEL_58;
        JVM INSTR pop ;
        if(textbackgroundmode1 != null)
            break MISSING_BLOCK_LABEL_74;
        break MISSING_BLOCK_LABEL_66;
        textbackgroundmode1;
        equals();
        JVM INSTR ifeq 74;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_66;
_L2:
        break MISSING_BLOCK_LABEL_74;
        BoxedUnit boxedunit = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_163;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textbackgroundmode2;
        textbackgroundmode2 = textbackgroundmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.PLAIN != null)
            break MISSING_BLOCK_LABEL_94;
        JVM INSTR pop ;
        if(textbackgroundmode2 != null)
            break MISSING_BLOCK_LABEL_120;
        break MISSING_BLOCK_LABEL_102;
        textbackgroundmode2;
        equals();
        JVM INSTR ifeq 120;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_102;
_L4:
        break MISSING_BLOCK_LABEL_120;
        rounded = false;
        bgColor = style.getTextBackgroundColor(0);
        BoxedUnit boxedunit1 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_163;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.ROUNDEDBOX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textbackgroundmode3;
        textbackgroundmode3 = textbackgroundmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.ROUNDEDBOX != null)
            break MISSING_BLOCK_LABEL_140;
        JVM INSTR pop ;
        if(textbackgroundmode3 != null)
            break MISSING_BLOCK_LABEL_231;
        break MISSING_BLOCK_LABEL_148;
        textbackgroundmode3;
        equals();
        JVM INSTR ifeq 231;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_148;
_L6:
        break MISSING_BLOCK_LABEL_231;
        rounded = true;
        bgColor = style.getTextBackgroundColor(0);
        BoxedUnit boxedunit2 = BoxedUnit.UNIT;
        Values padding = style.getTextPadding();
        double padx = camera.metrics().lengthToPx(padding, 0);
        double pady = padding.size() <= 1 ? padx : camera.metrics().lengthToPx(padding, 1);
        return apply(fontName, fontStyle, (int)fontSize.value, textColor, bgColor, rounded, padx, pady);
        throw new MatchError(textbackgroundmode);
    }

    public TextBox apply(String fontName, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int fontSize, Color textColor, Color bgColor, boolean rounded, double padx, double pady)
    {
        return new SwingTextBox(FontCache$.MODULE$.getFont(fontName, style, fontSize), textColor, bgColor, rounded, padx, pady);
    }

    private TextBox$()
    {
    }

    public static final TextBox$ MODULE$ = this;
    private final FontRenderContext defaultFontRenderContext = new FontRenderContext(new AffineTransform(), true, true);

    static 
    {
        new TextBox$();
    }
}
