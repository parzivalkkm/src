// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicStrokeReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.awt.BasicStroke;
import java.util.StringTokenizer;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class BasicStrokeReadHandler extends AbstractXmlReadHandler
{

    public BasicStrokeReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        int endCap = Integer.parseInt(attrs.getValue("endCap"));
        int lineJoin = Integer.parseInt(attrs.getValue("lineJoin"));
        float lineWidth = Float.parseFloat(attrs.getValue("lineWidth"));
        float miterLimit = Float.parseFloat(attrs.getValue("miterLimit"));
        String dashArrayAttrib = attrs.getValue("dashArray");
        if(dashArrayAttrib != null)
        {
            float dashArray[] = parseDashArray(dashArrayAttrib);
            float dashPhase = Float.parseFloat(attrs.getValue("dashPhase"));
            stroke = new BasicStroke(lineWidth, endCap, lineJoin, miterLimit, dashArray, dashPhase);
        } else
        {
            stroke = new BasicStroke(lineWidth, endCap, lineJoin, miterLimit);
        }
    }

    private float[] parseDashArray(String string)
    {
        StringTokenizer tokenizer = new StringTokenizer(string, ",");
        float retVal[] = new float[tokenizer.countTokens()];
        for(int i = 0; i < retVal.length; i++)
            retVal[i] = Float.parseFloat(tokenizer.nextToken());

        return retVal;
    }

    public Object getObject()
    {
        return stroke;
    }

    private BasicStroke stroke;
}
