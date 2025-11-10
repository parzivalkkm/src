// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapeDecor.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.*;
import java.awt.font.TextLayout;
import java.awt.geom.*;
import org.graphstream.ui.j2dviewer.Backend;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            TextBox, TextBox$

public class SwingTextBox extends TextBox
{

    public Font font()
    {
        return font;
    }

    public Color textColor()
    {
        return textColor;
    }

    public Color bgColor()
    {
        return bgColor;
    }

    public boolean rounded()
    {
        return rounded;
    }

    public double padx()
    {
        return padx;
    }

    public double pady()
    {
        return pady;
    }

    public TextLayout text()
    {
        return text;
    }

    public void text_$eq(TextLayout x$1)
    {
        text = x$1;
    }

    public String textData()
    {
        return textData;
    }

    public void textData_$eq(String x$1)
    {
        textData = x$1;
    }

    public Rectangle2D bounds()
    {
        return bounds;
    }

    public void bounds_$eq(Rectangle2D x$1)
    {
        bounds = x$1;
    }

    public void setText(String text, Backend backend)
    {
        String s;
        String s1;
        if(text == null || text.length() <= 0)
            break MISSING_BLOCK_LABEL_86;
        if(textData() != text)
            break MISSING_BLOCK_LABEL_45;
        s1 = textData();
        s1;
        s1;
        s = text;
        JVM INSTR ifnonnull 38;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_30;
_L2:
        break MISSING_BLOCK_LABEL_38;
        JVM INSTR pop ;
        if(s == null)
            break MISSING_BLOCK_LABEL_115;
        break MISSING_BLOCK_LABEL_45;
        s;
        equals();
        JVM INSTR ifne 115;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_45;
_L4:
        break MISSING_BLOCK_LABEL_115;
        textData_$eq(text);
        text_$eq(new TextLayout(text, font(), TextBox$.MODULE$.defaultFontRenderContext()));
        bounds_$eq(text().getBounds());
        break MISSING_BLOCK_LABEL_115;
        null;
        textData_$eq(null);
        null;
        text_$eq(null);
        bounds_$eq(new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, 0.0D, 0.0D));
    }

    public double width()
    {
        return bounds() == null ? 0.0D : bounds().getWidth();
    }

    public double height()
    {
        return bounds() == null ? 0.0D : bounds().getHeight();
    }

    public double descent()
    {
        return text() == null ? 0.0D : text().getDescent();
    }

    public double ascent()
    {
        return text() == null ? 0.0D : text().getAscent();
    }

    public void render(Backend backend, double xLeft, double yBottom)
    {
        if(text() != null)
        {
            Graphics2D g = backend.graphics2D();
            if(bgColor() != null)
            {
                double a = ascent();
                double h = a + descent();
                g.setColor(bgColor());
                if(rounded())
                    g.fill(new java.awt.geom.RoundRectangle2D.Double(xLeft - padx(), yBottom - (a + pady()), width() + (double)1 + (padx() + padx()), h + (pady() + pady()), 6D, 6D));
                else
                    g.fill(new java.awt.geom.Rectangle2D.Double(xLeft - padx(), yBottom - (a + pady()), width() + (double)1 + (padx() + padx()), h + (pady() + pady())));
            }
            g.setColor(textColor());
            text().draw(g, (float)xLeft, (float)yBottom);
        }
    }

    public SwingTextBox(Font font, Color textColor, Color bgColor, boolean rounded, double padx, double pady)
    {
        this.font = font;
        this.textColor = textColor;
        this.bgColor = bgColor;
        this.rounded = rounded;
        this.padx = padx;
        this.pady = pady;
        super();
        Object _tmp = null;
        text = null;
        Object _tmp1 = null;
        textData = null;
        bounds = new java.awt.geom.Rectangle2D.Double(0.0D, 0.0D, 0.0D, 0.0D);
    }

    private final Font font;
    private final Color textColor;
    private final Color bgColor;
    private final boolean rounded;
    private final double padx;
    private final double pady;
    private TextLayout text;
    private String textData;
    private Rectangle2D bounds;
}
