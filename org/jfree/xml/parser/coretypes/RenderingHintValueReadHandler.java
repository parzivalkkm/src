// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RenderingHintValueReadHandler.java

package org.jfree.xml.parser.coretypes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.jfree.util.Log;
import org.jfree.xml.parser.AbstractXmlReadHandler;
import org.jfree.xml.parser.XmlReaderException;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class RenderingHintValueReadHandler extends AbstractXmlReadHandler
{

    public RenderingHintValueReadHandler()
    {
    }

    protected void startParsing(Attributes attrs)
        throws SAXException
    {
        String keyText = attrs.getValue("key");
        String valueText = attrs.getValue("value");
        key = stringToHintField(keyText);
        value = stringToHintField(valueText);
    }

    private Object stringToHintField(String name)
    {
        Field fields[];
        int i;
        fields = (java.awt.RenderingHints.class).getFields();
        i = 0;
_L3:
        if(i >= fields.length) goto _L2; else goto _L1
_L1:
        Field f;
        f = fields[i];
        if(!Modifier.isFinal(f.getModifiers()) || !Modifier.isPublic(f.getModifiers()) || !Modifier.isStatic(f.getModifiers()))
            continue; /* Loop/switch isn't completed */
        String fieldName = f.getName();
        if(fieldName.equals(name))
            return f.get(null);
        continue; /* Loop/switch isn't completed */
        Exception e;
        e;
        Log.info("Unable to write RenderingHint", e);
        i++;
          goto _L3
_L2:
        throw new IllegalArgumentException("Invalid value given");
    }

    public Object getObject()
        throws XmlReaderException
    {
        return ((Object) (new Object[] {
            key, value
        }));
    }

    public Object getKey()
    {
        return key;
    }

    public Object getValue()
    {
        return value;
    }

    private Object key;
    private Object value;
}
