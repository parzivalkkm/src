// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   G2TextMeasurer.java

package org.jfree.text;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

// Referenced classes of package org.jfree.text:
//            TextMeasurer, TextUtilities

public class G2TextMeasurer
    implements TextMeasurer
{

    public G2TextMeasurer(Graphics2D g2)
    {
        this.g2 = g2;
    }

    public float getStringWidth(String text, int start, int end)
    {
        java.awt.FontMetrics fm = g2.getFontMetrics();
        Rectangle2D bounds = TextUtilities.getTextBounds(text.substring(start, end), g2, fm);
        float result = (float)bounds.getWidth();
        return result;
    }

    private Graphics2D g2;
}
