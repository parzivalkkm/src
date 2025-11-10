// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientFactory.java

package org.graphstream.ui.swingViewer.util;

import java.awt.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;

public class GradientFactory
{

    public GradientFactory()
    {
    }

    public static Paint gradientInArea(int x0, int y0, int width, int height, Style style)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode = new int[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$FillMode[org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode[style.getFillMode().ordinal()])
        {
        case 1: // '\001'
            return linearGradientFromStyle(x0, y0, x0, y0 + height, style);

        case 2: // '\002'
            return linearGradientFromStyle(x0, y0, x0 + width, y0, style);

        case 3: // '\003'
            return linearGradientFromStyle(x0, y0, x0 + width, y0 + height, style);

        case 4: // '\004'
            return linearGradientFromStyle(x0 + width, y0, x0, y0 + height, style);

        case 5: // '\005'
            return radialGradientFromStyle(x0 + width / 2, y0 + height / 2, width <= height ? height / 2 : width / 2, style);
        }
        return null;
    }

    public static Paint linearGradientFromStyle(float x0, float y0, float x1, float y1, Style style)
    {
        Paint paint = null;
        if(style.getFillColorCount() > 1)
            switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode[style.getFillMode().ordinal()])
            {
            default:
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
                if(version16)
                    paint = new LinearGradientPaint(x0, y0, x1, y1, createFractions(style), createColors(style));
                else
                    paint = new GradientPaint(x0, y0, style.getFillColor(0), x1, y1, style.getFillColor(1));
                break;
            }
        return paint;
    }

    public static Paint radialGradientFromStyle(float cx, float cy, float radius, Style style)
    {
        return radialGradientFromStyle(cx, cy, radius, cx, cy, style);
    }

    public static Paint radialGradientFromStyle(float cx, float cy, float radius, float fx, float fy, Style style)
    {
        Paint paint = null;
        if(version16 && style.getFillColorCount() > 1 && style.getFillMode() == org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL)
        {
            float fractions[] = createFractions(style);
            Color colors[] = createColors(style);
            paint = new RadialGradientPaint(cx, cy, radius, fx, fy, fractions, colors, java.awt.MultipleGradientPaint.CycleMethod.REFLECT);
        }
        return paint;
    }

    protected static float[] createFractions(Style style)
    {
        int n = style.getFillColorCount();
        if(n < predefFractions.length)
            return predefFractions[n];
        float fractions[] = new float[n];
        float div = 1.0F / (float)(n - 1);
        for(int i = 1; i < n - 1; i++)
            fractions[i] = div * (float)i;

        fractions[0] = 0.0F;
        fractions[n - 1] = 1.0F;
        return fractions;
    }

    protected static Color[] createColors(Style style)
    {
        int n = style.getFillColorCount();
        Color colors[] = new Color[n];
        for(int i = 0; i < n; i++)
            colors[i] = style.getFillColor(i);

        return colors;
    }

    public static boolean version16 = false;
    public static float predefFractions[][];
    public static float predefFractions2[] = {
        0.0F, 1.0F
    };
    public static float predefFractions3[] = {
        0.0F, 0.5F, 1.0F
    };
    public static float predefFractions4[] = {
        0.0F, 0.33F, 0.66F, 1.0F
    };
    public static float predefFractions5[] = {
        0.0F, 0.25F, 0.5F, 0.75F, 1.0F
    };
    public static float predefFractions6[] = {
        0.0F, 0.2F, 0.4F, 0.6F, 0.8F, 1.0F
    };
    public static float predefFractions7[] = {
        0.0F, 0.1666F, 0.3333F, 0.4999F, 0.6666F, 0.8333F, 1.0F
    };
    public static float predefFractions8[] = {
        0.0F, 0.1428F, 0.2856F, 0.4284F, 0.5712F, 0.714F, 0.8568F, 1.0F
    };
    public static float predefFractions9[] = {
        0.0F, 0.125F, 0.25F, 0.375F, 0.5F, 0.625F, 0.75F, 0.875F, 1.0F
    };
    public static float predefFractions10[] = {
        0.0F, 0.1111F, 0.2222F, 0.3333F, 0.4444F, 0.5555F, 0.6666F, 0.7777F, 0.8888F, 1.0F
    };

    static 
    {
        predefFractions = new float[11][];
        String version = System.getProperty("java.version");
        if(version.startsWith("1.") && version.length() >= 3)
        {
            String v = version.substring(2, 3);
            int n = Integer.parseInt(v);
            if(n >= 6)
                version16 = true;
        }
        predefFractions[0] = null;
        predefFractions[1] = null;
        predefFractions[2] = predefFractions2;
        predefFractions[3] = predefFractions3;
        predefFractions[4] = predefFractions4;
        predefFractions[5] = predefFractions5;
        predefFractions[6] = predefFractions6;
        predefFractions[7] = predefFractions7;
        predefFractions[8] = predefFractions8;
        predefFractions[9] = predefFractions9;
        predefFractions[10] = predefFractions10;
    }
}
