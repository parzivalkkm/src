// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import java.awt.font.FontRenderContext;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.j2dviewer.Backend;
import org.graphstream.ui.j2dviewer.Camera;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            TextBox$

public abstract class TextBox
{

    public static TextBox apply(String s, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle, int i, Color color, Color color1, boolean flag, double d, 
            double d1)
    {
        return TextBox$.MODULE$.apply(s, textstyle, i, color, color1, flag, d, d1);
    }

    public static TextBox apply(Camera camera, Style style)
    {
        return TextBox$.MODULE$.apply(camera, style);
    }

    public static FontRenderContext defaultFontRenderContext()
    {
        return TextBox$.MODULE$.defaultFontRenderContext();
    }

    public abstract double width();

    public abstract double height();

    public abstract double descent();

    public abstract double ascent();

    public abstract void render(Backend backend, double d, double d1);

    public abstract void setText(String s, Backend backend);

    public abstract String textData();

    public TextBox()
    {
    }
}
