// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShapePaint.scala

package org.graphstream.ui.j2dviewer.renderer.shape.swing;

import java.awt.Color;
import org.graphstream.ui.graphicGraph.stylesheet.*;
import scala.*;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.collection.immutable.Range;
import scala.collection.mutable.Buffer;
import scala.runtime.*;

// Referenced classes of package org.graphstream.ui.j2dviewer.renderer.shape.swing:
//            ShapePaint

public final class ShapePaint$
{

    public ShapePaint apply(Style style)
    {
        return apply(style, false);
    }

    public ShapePaint apply(Style style, boolean forShadow)
    {
        if(!forShadow) goto _L2; else goto _L1
_L1:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode = style.getShadowMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_VERTICAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode1;
        shadowmode1 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_VERTICAL != null)
            break MISSING_BLOCK_LABEL_28;
        JVM INSTR pop ;
        if(shadowmode1 != null)
            break MISSING_BLOCK_LABEL_60;
        break MISSING_BLOCK_LABEL_36;
        shadowmode1;
        equals();
        JVM INSTR ifeq 60;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_36;
_L4:
        break MISSING_BLOCK_LABEL_60;
        Object obj;
        obj = new ShapePaint.ShapeVerticalGradientPaint(createColors(style, true), createFractions(style, true));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_HORIZONTAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode2;
        shadowmode2 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_HORIZONTAL != null)
            break MISSING_BLOCK_LABEL_79;
        JVM INSTR pop ;
        if(shadowmode2 != null)
            break MISSING_BLOCK_LABEL_111;
        break MISSING_BLOCK_LABEL_87;
        shadowmode2;
        equals();
        JVM INSTR ifeq 111;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_87;
_L6:
        break MISSING_BLOCK_LABEL_111;
        obj = new ShapePaint.ShapeHorizontalGradientPaint(createColors(style, true), createFractions(style, true));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode3;
        shadowmode3 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL1 != null)
            break MISSING_BLOCK_LABEL_130;
        JVM INSTR pop ;
        if(shadowmode3 != null)
            break MISSING_BLOCK_LABEL_162;
        break MISSING_BLOCK_LABEL_138;
        shadowmode3;
        equals();
        JVM INSTR ifeq 162;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_138;
_L8:
        break MISSING_BLOCK_LABEL_162;
        obj = new ShapePaint.ShapeDiagonal1GradientPaint(createColors(style, true), createFractions(style, true));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL2;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode4;
        shadowmode4 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL2 != null)
            break MISSING_BLOCK_LABEL_181;
        JVM INSTR pop ;
        if(shadowmode4 != null)
            break MISSING_BLOCK_LABEL_213;
        break MISSING_BLOCK_LABEL_189;
        shadowmode4;
        equals();
        JVM INSTR ifeq 213;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_189;
_L10:
        break MISSING_BLOCK_LABEL_213;
        obj = new ShapePaint.ShapeDiagonal2GradientPaint(createColors(style, true), createFractions(style, true));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_RADIAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode5;
        shadowmode5 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_RADIAL != null)
            break MISSING_BLOCK_LABEL_232;
        JVM INSTR pop ;
        if(shadowmode5 != null)
            break MISSING_BLOCK_LABEL_264;
        break MISSING_BLOCK_LABEL_240;
        shadowmode5;
        equals();
        JVM INSTR ifeq 264;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_240;
_L12:
        break MISSING_BLOCK_LABEL_264;
        obj = new ShapePaint.ShapeRadialGradientPaint(createColors(style, true), createFractions(style, true));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode6;
        shadowmode6 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.PLAIN != null)
            break MISSING_BLOCK_LABEL_283;
        JVM INSTR pop ;
        if(shadowmode6 != null)
            break MISSING_BLOCK_LABEL_308;
        break MISSING_BLOCK_LABEL_291;
        shadowmode6;
        equals();
        JVM INSTR ifeq 308;
           goto _L13 _L14
_L13:
        break MISSING_BLOCK_LABEL_291;
_L14:
        break MISSING_BLOCK_LABEL_308;
        obj = new ShapePaint.ShapePlainColorPaint(style.getShadowColor(0));
        break MISSING_BLOCK_LABEL_348;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowmode7;
        shadowmode7 = shadowmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE != null)
            break MISSING_BLOCK_LABEL_327;
        JVM INSTR pop ;
        if(shadowmode7 != null)
            break MISSING_BLOCK_LABEL_343;
        break MISSING_BLOCK_LABEL_335;
        shadowmode7;
        equals();
        JVM INSTR ifeq 343;
           goto _L15 _L16
_L15:
        break MISSING_BLOCK_LABEL_335;
_L16:
        break MISSING_BLOCK_LABEL_343;
        null;
        obj = null;
        break MISSING_BLOCK_LABEL_348;
        null;
        obj = null;
        obj;
          goto _L17
_L2:
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode = style.getFillMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        fillmode1 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL != null)
            break MISSING_BLOCK_LABEL_379;
        JVM INSTR pop ;
        if(fillmode1 != null)
            break MISSING_BLOCK_LABEL_411;
        break MISSING_BLOCK_LABEL_387;
        fillmode1;
        equals();
        JVM INSTR ifeq 411;
           goto _L18 _L19
_L18:
        break MISSING_BLOCK_LABEL_387;
_L19:
        break MISSING_BLOCK_LABEL_411;
        Object obj1;
        obj1 = new ShapePaint.ShapeVerticalGradientPaint(createColors(style, false), createFractions(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode2;
        fillmode2 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL != null)
            break MISSING_BLOCK_LABEL_431;
        JVM INSTR pop ;
        if(fillmode2 != null)
            break MISSING_BLOCK_LABEL_463;
        break MISSING_BLOCK_LABEL_439;
        fillmode2;
        equals();
        JVM INSTR ifeq 463;
           goto _L20 _L21
_L20:
        break MISSING_BLOCK_LABEL_439;
_L21:
        break MISSING_BLOCK_LABEL_463;
        obj1 = new ShapePaint.ShapeHorizontalGradientPaint(createColors(style, false), createFractions(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode3;
        fillmode3 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1 != null)
            break MISSING_BLOCK_LABEL_483;
        JVM INSTR pop ;
        if(fillmode3 != null)
            break MISSING_BLOCK_LABEL_515;
        break MISSING_BLOCK_LABEL_491;
        fillmode3;
        equals();
        JVM INSTR ifeq 515;
           goto _L22 _L23
_L22:
        break MISSING_BLOCK_LABEL_491;
_L23:
        break MISSING_BLOCK_LABEL_515;
        obj1 = new ShapePaint.ShapeDiagonal1GradientPaint(createColors(style, false), createFractions(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode4;
        fillmode4 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2 != null)
            break MISSING_BLOCK_LABEL_535;
        JVM INSTR pop ;
        if(fillmode4 != null)
            break MISSING_BLOCK_LABEL_567;
        break MISSING_BLOCK_LABEL_543;
        fillmode4;
        equals();
        JVM INSTR ifeq 567;
           goto _L24 _L25
_L24:
        break MISSING_BLOCK_LABEL_543;
_L25:
        break MISSING_BLOCK_LABEL_567;
        obj1 = new ShapePaint.ShapeDiagonal2GradientPaint(createColors(style, false), createFractions(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode5;
        fillmode5 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL != null)
            break MISSING_BLOCK_LABEL_587;
        JVM INSTR pop ;
        if(fillmode5 != null)
            break MISSING_BLOCK_LABEL_619;
        break MISSING_BLOCK_LABEL_595;
        fillmode5;
        equals();
        JVM INSTR ifeq 619;
           goto _L26 _L27
_L26:
        break MISSING_BLOCK_LABEL_595;
_L27:
        break MISSING_BLOCK_LABEL_619;
        obj1 = new ShapePaint.ShapeRadialGradientPaint(createColors(style, false), createFractions(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode6;
        fillmode6 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN != null)
            break MISSING_BLOCK_LABEL_639;
        JVM INSTR pop ;
        if(fillmode6 != null)
            break MISSING_BLOCK_LABEL_665;
        break MISSING_BLOCK_LABEL_647;
        fillmode6;
        equals();
        JVM INSTR ifeq 665;
           goto _L28 _L29
_L28:
        break MISSING_BLOCK_LABEL_647;
_L29:
        break MISSING_BLOCK_LABEL_665;
        obj1 = new ShapePaint.ShapeDynPlainColorPaint(createColors(style, false));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode7;
        fillmode7 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN != null)
            break MISSING_BLOCK_LABEL_685;
        JVM INSTR pop ;
        if(fillmode7 != null)
            break MISSING_BLOCK_LABEL_710;
        break MISSING_BLOCK_LABEL_693;
        fillmode7;
        equals();
        JVM INSTR ifeq 710;
           goto _L30 _L31
_L30:
        break MISSING_BLOCK_LABEL_693;
_L31:
        break MISSING_BLOCK_LABEL_710;
        obj1 = new ShapePaint.ShapePlainColorPaint(style.getFillColor(0));
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode8;
        fillmode8 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED != null)
            break MISSING_BLOCK_LABEL_730;
        JVM INSTR pop ;
        if(fillmode8 != null)
            break MISSING_BLOCK_LABEL_754;
        break MISSING_BLOCK_LABEL_738;
        fillmode8;
        equals();
        JVM INSTR ifeq 754;
           goto _L32 _L33
_L32:
        break MISSING_BLOCK_LABEL_738;
_L33:
        break MISSING_BLOCK_LABEL_754;
        obj1 = new ShapePaint.ShapeImageTiledPaint(style.getFillImage());
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode9;
        fillmode9 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED != null)
            break MISSING_BLOCK_LABEL_774;
        JVM INSTR pop ;
        if(fillmode9 != null)
            break MISSING_BLOCK_LABEL_798;
        break MISSING_BLOCK_LABEL_782;
        fillmode9;
        equals();
        JVM INSTR ifeq 798;
           goto _L34 _L35
_L34:
        break MISSING_BLOCK_LABEL_782;
_L35:
        break MISSING_BLOCK_LABEL_798;
        obj1 = new ShapePaint.ShapeImageScaledPaint(style.getFillImage());
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode10;
        fillmode10 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX != null)
            break MISSING_BLOCK_LABEL_818;
        JVM INSTR pop ;
        if(fillmode10 != null)
            break MISSING_BLOCK_LABEL_842;
        break MISSING_BLOCK_LABEL_826;
        fillmode10;
        equals();
        JVM INSTR ifeq 842;
           goto _L36 _L37
_L36:
        break MISSING_BLOCK_LABEL_826;
_L37:
        break MISSING_BLOCK_LABEL_842;
        obj1 = new ShapePaint.ShapeImageScaledRatioMaxPaint(style.getFillImage());
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode11;
        fillmode11 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN != null)
            break MISSING_BLOCK_LABEL_862;
        JVM INSTR pop ;
        if(fillmode11 != null)
            break MISSING_BLOCK_LABEL_886;
        break MISSING_BLOCK_LABEL_870;
        fillmode11;
        equals();
        JVM INSTR ifeq 886;
           goto _L38 _L39
_L38:
        break MISSING_BLOCK_LABEL_870;
_L39:
        break MISSING_BLOCK_LABEL_886;
        obj1 = new ShapePaint.ShapeImageScaledRatioMinPaint(style.getFillImage());
        break MISSING_BLOCK_LABEL_927;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode12;
        fillmode12 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE != null)
            break MISSING_BLOCK_LABEL_906;
        JVM INSTR pop ;
        if(fillmode12 != null)
            break MISSING_BLOCK_LABEL_922;
        break MISSING_BLOCK_LABEL_914;
        fillmode12;
        equals();
        JVM INSTR ifeq 922;
           goto _L40 _L41
_L40:
        break MISSING_BLOCK_LABEL_914;
_L41:
        break MISSING_BLOCK_LABEL_922;
        null;
        obj1 = null;
        break MISSING_BLOCK_LABEL_927;
        null;
        obj1 = null;
        obj1;
_L17:
        return;
    }

    public float[] createFractions(Style style, boolean forShadow)
    {
        return forShadow ? createFractions(style, style.getShadowColorCount()) : createFractions(style, style.getFillColorCount());
    }

    public float[] createFractions(Style style, int n)
    {
        if(n >= predefFractions.length) goto _L2; else goto _L1
_L1:
        predefFractions[n];
          goto _L3
_L2:
        float fractions[];
        fractions = new float[n];
        float div = 1.0F / (float)(n - 1);
        RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), n).foreach$mVc$sp(new Serializable(fractions, div) {

            public final void apply(int i)
            {
                apply$mcVI$sp(i);
            }

            public void apply$mcVI$sp(int i)
            {
                fractions$1[i] = div$1 * (float)i;
            }

            public final volatile Object apply(Object v1)
            {
                apply(BoxesRunTime.unboxToInt(v1));
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final float fractions$1[];
            private final float div$1;

            public 
            {
                this.fractions$1 = fractions$1;
                this.div$1 = div$1;
                super();
            }
        }
);
        fractions[0] = 0.0F;
        fractions[n - 1] = 1.0F;
        fractions;
_L3:
        return;
    }

    public Color[] createColors(Style style, boolean forShadow)
    {
        return forShadow ? createColors(style, style.getShadowColorCount(), style.getShadowColors()) : createColors(style, style.getFillColorCount(), style.getFillColors());
    }

    public Color[] createColors(Style style, int n, Colors theColors)
    {
        Color colors[] = new Color[n];
        IntRef i = new IntRef(0);
        JavaConversions$.MODULE$.asScalaBuffer(theColors).foreach(new Serializable(colors, i) {

            public final void apply(Color color)
            {
                colors$1[i$1.elem] = color;
                i$1.elem = i$1.elem + 1;
            }

            public final volatile Object apply(Object v1)
            {
                apply((Color)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Color colors$1[];
            private final IntRef i$1;

            public 
            {
                this.colors$1 = colors$1;
                this.i$1 = i$1;
                super();
            }
        }
);
        return colors;
    }

    public Color interpolateColor(Colors colors, double value)
    {
        int n = JavaConversions$.MODULE$.asScalaBuffer(colors).length();
        Color c = (Color)JavaConversions$.MODULE$.asScalaBuffer(colors).apply(0);
        if(n > 1)
        {
            double v = value >= (double)0 ? value <= (double)1 ? value : 1.0D : 0.0D;
            if(v == (double)1)
                c = (Color)JavaConversions$.MODULE$.asScalaBuffer(colors).apply(n - 1);
            else
            if(v != (double)0)
            {
                double div = 1.0D / (double)(n - 1);
                int col = (int)(value / div);
                div = (value - div * (double)col) / div;
                Color color0 = (Color)JavaConversions$.MODULE$.asScalaBuffer(colors).apply(col);
                Color color1 = (Color)JavaConversions$.MODULE$.asScalaBuffer(colors).apply(col + 1);
                double red = ((double)color0.getRed() * ((double)1 - div) + (double)color1.getRed() * div) / 255D;
                double green = ((double)color0.getGreen() * ((double)1 - div) + (double)color1.getGreen() * div) / 255D;
                double blue = ((double)color0.getBlue() * ((double)1 - div) + (double)color1.getBlue() * div) / 255D;
                double alpha = ((double)color0.getAlpha() * ((double)1 - div) + (double)color1.getAlpha() * div) / 255D;
                c = new Color((float)red, (float)green, (float)blue, (float)alpha);
            }
        }
        return c;
    }

    public Color interpolateColor(Color colors[], double value)
    {
        int n = colors.length;
        Color c = colors[0];
        if(n > 1)
        {
            double v = value >= (double)0 ? value <= (double)1 ? value : 1.0D : 0.0D;
            if(v == (double)1)
                c = colors[n - 1];
            else
            if(v != (double)0)
            {
                double div = 1.0D / (double)(n - 1);
                int col = (int)(value / div);
                div = (value - div * (double)col) / div;
                Color color0 = colors[col];
                Color color1 = colors[col + 1];
                double red = ((double)color0.getRed() * ((double)1 - div) + (double)color1.getRed() * div) / 255D;
                double green = ((double)color0.getGreen() * ((double)1 - div) + (double)color1.getGreen() * div) / 255D;
                double blue = ((double)color0.getBlue() * ((double)1 - div) + (double)color1.getBlue() * div) / 255D;
                double alpha = ((double)color0.getAlpha() * ((double)1 - div) + (double)color1.getAlpha() * div) / 255D;
                c = new Color((float)red, (float)green, (float)blue, (float)alpha);
            }
        }
        return c;
    }

    public String version()
    {
        return version;
    }

    public boolean version16()
    {
        return version16;
    }

    public void version16_$eq(boolean x$1)
    {
        version16 = x$1;
    }

    private ShapePaint$()
    {
        version16 = false;
        if(version().startsWith("1.") && version().length() >= 3)
        {
            String v = version().substring(2, 3);
            int n = Integer.parseInt(v);
            if(n >= 6)
                version16_$eq(true);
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

    public static final ShapePaint$ MODULE$ = this;
    private final float predefFractions[][] = new float[11][];
    private final float predefFractions2[] = {
        0.0F, 1.0F
    };
    private final float predefFractions3[] = {
        0.0F, 0.5F, 1.0F
    };
    private final float predefFractions4[] = {
        0.0F, 0.33F, 0.66F, 1.0F
    };
    private final float predefFractions5[] = {
        0.0F, 0.25F, 0.5F, 0.75F, 1.0F
    };
    private final float predefFractions6[] = {
        0.0F, 0.2F, 0.4F, 0.6F, 0.8F, 1.0F
    };
    private final float predefFractions7[] = {
        0.0F, 0.1666F, 0.3333F, 0.4999F, 0.6666F, 0.8333F, 1.0F
    };
    private final float predefFractions8[] = {
        0.0F, 0.1428F, 0.2856F, 0.4284F, 0.5712F, 0.714F, 0.8568F, 1.0F
    };
    private final float predefFractions9[] = {
        0.0F, 0.125F, 0.25F, 0.375F, 0.5F, 0.625F, 0.75F, 0.875F, 1.0F
    };
    private final float predefFractions10[] = {
        0.0F, 0.1111F, 0.2222F, 0.3333F, 0.4444F, 0.5555F, 0.6666F, 0.7777F, 0.8888F, 1.0F
    };
    private final String version = System.getProperty("java.version");
    private boolean version16;

    static 
    {
        new ShapePaint$();
    }
}
