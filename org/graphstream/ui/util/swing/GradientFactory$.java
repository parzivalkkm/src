// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientFactory.scala

package org.graphstream.ui.util.swing;

import java.awt.*;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import scala.*;
import scala.collection.JavaConversions$;
import scala.collection.convert.WrapAsScala;
import scala.collection.immutable.Range;
import scala.collection.mutable.Buffer;
import scala.runtime.*;

/**
 * @deprecated Class GradientFactory$ is deprecated
 */

public final class GradientFactory$
{

    public Paint gradientInArea(int x0, int y0, int width, int height, Style style)
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode = style.getFillMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        fillmode1 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL != null)
            break MISSING_BLOCK_LABEL_27;
        JVM INSTR pop ;
        if(fillmode1 != null)
            break MISSING_BLOCK_LABEL_57;
        break MISSING_BLOCK_LABEL_35;
        fillmode1;
        equals();
        JVM INSTR ifeq 57;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_35;
_L2:
        break MISSING_BLOCK_LABEL_57;
        Paint paint;
        paint = linearGradientFromStyle(x0, y0 + height, x0, y0, style);
        break MISSING_BLOCK_LABEL_285;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode2;
        fillmode2 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL != null)
            break MISSING_BLOCK_LABEL_77;
        JVM INSTR pop ;
        if(fillmode2 != null)
            break MISSING_BLOCK_LABEL_106;
        break MISSING_BLOCK_LABEL_85;
        fillmode2;
        equals();
        JVM INSTR ifeq 106;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_85;
_L4:
        break MISSING_BLOCK_LABEL_106;
        paint = linearGradientFromStyle(x0, y0, x0 + width, y0, style);
        break MISSING_BLOCK_LABEL_285;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode3;
        fillmode3 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1 != null)
            break MISSING_BLOCK_LABEL_126;
        JVM INSTR pop ;
        if(fillmode3 != null)
            break MISSING_BLOCK_LABEL_158;
        break MISSING_BLOCK_LABEL_134;
        fillmode3;
        equals();
        JVM INSTR ifeq 158;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_134;
_L6:
        break MISSING_BLOCK_LABEL_158;
        paint = linearGradientFromStyle(x0, y0 + height, x0 + width, y0, style);
        break MISSING_BLOCK_LABEL_285;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode4;
        fillmode4 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2 != null)
            break MISSING_BLOCK_LABEL_178;
        JVM INSTR pop ;
        if(fillmode4 != null)
            break MISSING_BLOCK_LABEL_210;
        break MISSING_BLOCK_LABEL_186;
        fillmode4;
        equals();
        JVM INSTR ifeq 210;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_186;
_L8:
        break MISSING_BLOCK_LABEL_210;
        paint = linearGradientFromStyle(x0, y0, x0 + width, y0 + height, style);
        break MISSING_BLOCK_LABEL_285;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode5;
        fillmode5 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL != null)
            break MISSING_BLOCK_LABEL_230;
        JVM INSTR pop ;
        if(fillmode5 != null)
            break MISSING_BLOCK_LABEL_280;
        break MISSING_BLOCK_LABEL_238;
        fillmode5;
        equals();
        JVM INSTR ifeq 280;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_238;
_L10:
        break MISSING_BLOCK_LABEL_280;
        paint = radialGradientFromStyle(x0 + width / 2, y0 + height / 2, width <= height ? height / 2 : width / 2, style);
        break MISSING_BLOCK_LABEL_285;
        null;
        paint = null;
        return paint;
    }

    public Paint linearGradientFromStyle(double x0, double y0, double x1, double y1, Style style)
    {
        Paint paint;
        Function0 gradientPaint;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode;
        null;
        paint = null;
        gradientPaint = new Serializable(x0, y0, x1, y1, style) {

            public final Paint apply()
            {
                return ((Paint) (GradientFactory$.MODULE$.version16() ? new LinearGradientPaint((float)x0$1, (float)y0$1, (float)x1$1, (float)y1$1, GradientFactory$.MODULE$.createFractions(style$1), GradientFactory$.MODULE$.createColors(style$1)) : new GradientPaint((float)x0$1, (float)y0$1, style$1.getFillColor(0), (float)x1$1, (float)y1$1, style$1.getFillColor(1))));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final double x0$1;
            private final double y0$1;
            private final double x1$1;
            private final double y1$1;
            private final Style style$1;

            public 
            {
                this.x0$1 = x0$1;
                this.y0$1 = y0$1;
                this.x1$1 = x1$1;
                this.y1$1 = y1$1;
                this.style$1 = style$1;
                super();
            }
        }
;
        if(style.getFillColorCount() <= 1)
            break MISSING_BLOCK_LABEL_235;
        fillmode = style.getFillMode();
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        fillmode1 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1 != null)
            break MISSING_BLOCK_LABEL_58;
        JVM INSTR pop ;
        if(fillmode1 != null)
            break MISSING_BLOCK_LABEL_86;
        break MISSING_BLOCK_LABEL_66;
        fillmode1;
        equals();
        JVM INSTR ifeq 86;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_66;
_L2:
        break MISSING_BLOCK_LABEL_86;
        paint = (Paint)gradientPaint.apply();
        BoxedUnit boxedunit = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_235;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode2;
        fillmode2 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2 != null)
            break MISSING_BLOCK_LABEL_106;
        JVM INSTR pop ;
        if(fillmode2 != null)
            break MISSING_BLOCK_LABEL_134;
        break MISSING_BLOCK_LABEL_114;
        fillmode2;
        equals();
        JVM INSTR ifeq 134;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_114;
_L4:
        break MISSING_BLOCK_LABEL_134;
        paint = (Paint)gradientPaint.apply();
        BoxedUnit boxedunit1 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_235;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode3;
        fillmode3 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL != null)
            break MISSING_BLOCK_LABEL_154;
        JVM INSTR pop ;
        if(fillmode3 != null)
            break MISSING_BLOCK_LABEL_182;
        break MISSING_BLOCK_LABEL_162;
        fillmode3;
        equals();
        JVM INSTR ifeq 182;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_162;
_L6:
        break MISSING_BLOCK_LABEL_182;
        paint = (Paint)gradientPaint.apply();
        BoxedUnit boxedunit2 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_235;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode4;
        fillmode4 = fillmode;
        if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL != null)
            break MISSING_BLOCK_LABEL_202;
        JVM INSTR pop ;
        if(fillmode4 != null)
            break MISSING_BLOCK_LABEL_230;
        break MISSING_BLOCK_LABEL_210;
        fillmode4;
        equals();
        JVM INSTR ifeq 230;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_210;
_L8:
        break MISSING_BLOCK_LABEL_230;
        paint = (Paint)gradientPaint.apply();
        BoxedUnit boxedunit3 = BoxedUnit.UNIT;
        break MISSING_BLOCK_LABEL_235;
        BoxedUnit boxedunit4 = BoxedUnit.UNIT;
        return paint;
    }

    public Paint radialGradientFromStyle(double cx, double cy, double radius, Style style)
    {
        return radialGradientFromStyle(cx, cy, radius, cx, cy, style);
    }

    public Paint radialGradientFromStyle(double cx, double cy, double radius, double fx, double fy, Style style)
    {
        Paint paint;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode;
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillmode1;
        null;
        paint = null;
        if(!version16() || style.getFillColorCount() <= 1)
            break MISSING_BLOCK_LABEL_97;
        fillmode1 = style.getFillMode();
        fillmode1;
        fillmode1;
        fillmode = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL;
        JVM INSTR ifnonnull 44;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_35;
_L2:
        break MISSING_BLOCK_LABEL_44;
        JVM INSTR pop ;
        if(fillmode != null)
            break MISSING_BLOCK_LABEL_97;
        break MISSING_BLOCK_LABEL_52;
        fillmode;
        equals();
        JVM INSTR ifeq 97;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_52;
_L4:
        break MISSING_BLOCK_LABEL_97;
        float fractions[] = createFractions(style);
        Color colors[] = createColors(style);
        paint = new RadialGradientPaint((float)cx, (float)cy, (float)radius, (float)fx, (float)fy, fractions, colors, java.awt.MultipleGradientPaint.CycleMethod.NO_CYCLE);
        return paint;
    }

    public float[] createFractions(Style style)
    {
        int n = style.getFillColorCount();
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

    public Color[] createColors(Style style)
    {
        Color colors[] = new Color[style.getFillColorCount()];
        IntRef i = new IntRef(0);
        JavaConversions$.MODULE$.asScalaBuffer(style.getFillColors()).foreach(new Serializable(colors, i) {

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

    private GradientFactory$()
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

    public static final GradientFactory$ MODULE$ = this;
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
        new GradientFactory$();
    }
}
