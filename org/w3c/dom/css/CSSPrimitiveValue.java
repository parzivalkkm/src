// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.css;

import org.w3c.dom.DOMException;

// Referenced classes of package org.w3c.dom.css:
//            CSSValue, Counter, Rect, RGBColor

public interface CSSPrimitiveValue
    extends CSSValue
{

    public abstract short getPrimitiveType();

    public abstract void setFloatValue(short word0, float f)
        throws DOMException;

    public abstract float getFloatValue(short word0)
        throws DOMException;

    public abstract void setStringValue(short word0, String s)
        throws DOMException;

    public abstract String getStringValue()
        throws DOMException;

    public abstract Counter getCounterValue()
        throws DOMException;

    public abstract Rect getRectValue()
        throws DOMException;

    public abstract RGBColor getRGBColorValue()
        throws DOMException;

    public static final short CSS_UNKNOWN = 0;
    public static final short CSS_NUMBER = 1;
    public static final short CSS_PERCENTAGE = 2;
    public static final short CSS_EMS = 3;
    public static final short CSS_EXS = 4;
    public static final short CSS_PX = 5;
    public static final short CSS_CM = 6;
    public static final short CSS_MM = 7;
    public static final short CSS_IN = 8;
    public static final short CSS_PT = 9;
    public static final short CSS_PC = 10;
    public static final short CSS_DEG = 11;
    public static final short CSS_RAD = 12;
    public static final short CSS_GRAD = 13;
    public static final short CSS_MS = 14;
    public static final short CSS_S = 15;
    public static final short CSS_HZ = 16;
    public static final short CSS_KHZ = 17;
    public static final short CSS_DIMENSION = 18;
    public static final short CSS_STRING = 19;
    public static final short CSS_URI = 20;
    public static final short CSS_IDENT = 21;
    public static final short CSS_ATTR = 22;
    public static final short CSS_COUNTER = 23;
    public static final short CSS_RECT = 24;
    public static final short CSS_RGBCOLOR = 25;
}
