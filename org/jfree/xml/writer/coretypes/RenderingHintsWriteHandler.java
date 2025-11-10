// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RenderingHintsWriteHandler.java

package org.jfree.xml.writer.coretypes;

import java.awt.RenderingHints;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.Set;
import org.jfree.util.Log;
import org.jfree.xml.writer.*;

public class RenderingHintsWriteHandler extends AbstractXmlWriteHandler
{

    public RenderingHintsWriteHandler()
    {
    }

    public void write(String tagName, Object object, XMLWriter writer, String mPlexAttribute, String mPlexValue)
        throws IOException, XMLWriterException
    {
        writer.writeTag(tagName, mPlexAttribute, mPlexValue, false);
        writer.allowLineBreak();
        RenderingHints hints = (RenderingHints)object;
        for(Iterator it = hints.keySet().iterator(); it.hasNext(); writer.allowLineBreak())
        {
            java.awt.RenderingHints.Key key = (java.awt.RenderingHints.Key)it.next();
            String keyname = hintFieldToString(key);
            String value = hintFieldToString(hints.get(key));
            AttributeList attribs = new AttributeList();
            attribs.setAttribute("key", keyname);
            attribs.setAttribute("value", value);
            writer.writeTag("entry", attribs, true);
        }

        writer.writeCloseTag(tagName);
        writer.allowLineBreak();
    }

    private String hintFieldToString(Object o)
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
        Object value = f.get(null);
        if(o.equals(value))
            return f.getName();
        continue; /* Loop/switch isn't completed */
        Exception e;
        e;
        Log.info("Unable to write RenderingHint", e);
        i++;
          goto _L3
_L2:
        throw new IllegalArgumentException("Invalid value given");
    }
}
