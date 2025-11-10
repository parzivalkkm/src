// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaintUtilities.java

package org.jfree.util;

import java.awt.*;
import java.awt.geom.Point2D;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

// Referenced classes of package org.jfree.util:
//            Log

public class PaintUtilities
{

    private PaintUtilities()
    {
    }

    public static boolean equal(Paint p1, Paint p2)
    {
        if(p1 == null)
            return p2 == null;
        if(p2 == null)
            return false;
        boolean result = false;
        if((p1 instanceof GradientPaint) && (p2 instanceof GradientPaint))
        {
            GradientPaint gp1 = (GradientPaint)p1;
            GradientPaint gp2 = (GradientPaint)p2;
            result = gp1.getColor1().equals(gp2.getColor1()) && gp1.getColor2().equals(gp2.getColor2()) && gp1.getPoint1().equals(gp2.getPoint1()) && gp1.getPoint2().equals(gp2.getPoint2()) && gp1.isCyclic() == gp2.isCyclic() && gp1.getTransparency() == gp1.getTransparency();
        } else
        {
            result = p1.equals(p2);
        }
        return result;
    }

    public static String colorToString(Color c)
    {
        Field fields[];
        int i;
        fields = (java.awt.Color.class).getFields();
        i = 0;
_L1:
        String name;
        Object oColor;
        if(i >= fields.length)
            break MISSING_BLOCK_LABEL_110;
        Field f = fields[i];
        if(!Modifier.isPublic(f.getModifiers()) || !Modifier.isFinal(f.getModifiers()) || !Modifier.isStatic(f.getModifiers()))
            break MISSING_BLOCK_LABEL_100;
        name = f.getName();
        oColor = f.get(null);
        if((oColor instanceof Color) && c.equals(oColor))
            return name;
        i++;
          goto _L1
        Exception e;
        e;
        String color = Integer.toHexString(c.getRGB() & 0xffffff);
        StringBuffer retval = new StringBuffer(7);
        retval.append("#");
        int fillUp = 6 - color.length();
        for(int i = 0; i < fillUp; i++)
            retval.append("0");

        retval.append(color);
        return retval.toString();
    }

    public static Color stringToColor(String value)
    {
        if(value == null)
            return Color.black;
        return Color.decode(value);
        NumberFormatException nfe;
        nfe;
        Field f = (java.awt.Color.class).getField(value);
        return (Color)f.get(null);
        Exception ce;
        ce;
        Log.info("No such Color : " + value);
        return Color.black;
    }
}
