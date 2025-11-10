// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserUtil.java

package org.jfree.xml;

import java.awt.*;
import java.awt.geom.Rectangle2D;
import java.lang.reflect.Field;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class ParserUtil
{

    public ParserUtil()
    {
    }

    public static int parseInt(String text, String message)
        throws SAXException
    {
        if(text == null)
            throw new SAXException(message);
        return Integer.parseInt(text);
        NumberFormatException nfe;
        nfe;
        throw new SAXException("NumberFormatError: " + message);
    }

    public static int parseInt(String text, int defaultVal)
    {
        if(text == null)
            return defaultVal;
        return Integer.parseInt(text);
        NumberFormatException nfe;
        nfe;
        return defaultVal;
    }

    public static float parseFloat(String text, String message)
        throws SAXException
    {
        if(text == null)
            throw new SAXException(message);
        return java.lang.Float.parseFloat(text);
        NumberFormatException nfe;
        nfe;
        throw new SAXException("NumberFormatError: " + message);
    }

    public static float parseFloat(String text, float defaultVal)
    {
        if(text == null)
            return defaultVal;
        return java.lang.Float.parseFloat(text);
        NumberFormatException nfe;
        nfe;
        return defaultVal;
    }

    public static boolean parseBoolean(String text, boolean defaultVal)
    {
        if(text == null)
            return defaultVal;
        else
            return text.equalsIgnoreCase("true");
    }

    public static String parseString(String text, String defaultVal)
    {
        if(text == null)
            return defaultVal;
        else
            return text;
    }

    public static Stroke parseStroke(String weight)
    {
        Float w;
        if(weight == null)
            break MISSING_BLOCK_LABEL_29;
        w = new Float(weight);
        return new BasicStroke(w.floatValue());
        NumberFormatException nfe;
        nfe;
        return new BasicStroke(1.0F);
    }

    public static Color parseColor(String color)
    {
        return parseColor(color, Color.black);
    }

    public static Color parseColor(String color, Color defaultValue)
    {
        if(color == null)
            return defaultValue;
        return Color.decode(color);
        NumberFormatException nfe;
        nfe;
        Field f = (java.awt.Color.class).getField(color);
        return (Color)f.get(null);
        Exception ce;
        ce;
        return defaultValue;
    }

    public static float parseRelativeFloat(String value, String exceptionMessage)
        throws SAXException
    {
        if(value == null)
            throw new SAXException(exceptionMessage);
        String tvalue = value.trim();
        if(tvalue.endsWith("%"))
        {
            String number = tvalue.substring(0, tvalue.indexOf("%"));
            float f = parseFloat(number, exceptionMessage) * -1F;
            return f;
        } else
        {
            return parseFloat(tvalue, exceptionMessage);
        }
    }

    public static Rectangle2D getElementPosition(Attributes atts)
        throws SAXException
    {
        float x = parseRelativeFloat(atts.getValue("x"), "Element x not specified");
        float y = parseRelativeFloat(atts.getValue("y"), "Element y not specified");
        float w = parseRelativeFloat(atts.getValue("width"), "Element width not specified");
        float h = parseRelativeFloat(atts.getValue("height"), "Element height not specified");
        java.awt.geom.Rectangle2D.Float retval = new java.awt.geom.Rectangle2D.Float(x, y, w, h);
        return retval;
    }
}
