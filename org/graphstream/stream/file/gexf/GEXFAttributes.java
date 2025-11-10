// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFAttributes.java

package org.graphstream.stream.file.gexf;

import java.net.URI;
import java.net.URL;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.graphstream.stream.AttributeSink;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            GEXFAttribute, GEXFElement, GEXF, SmartXMLWriter

public class GEXFAttributes
    implements GEXFElement, AttributeSink
{

    public GEXFAttributes(GEXF root, GEXFElement.ClassType type)
    {
        this.root = root;
        this.type = type;
        mode = GEXFElement.Mode.STATIC;
        attributes = new HashMap();
        root.addAttributeSink(this);
    }

    protected void checkAttribute(String key, Object value)
    {
        GEXFElement.AttrType type = detectType(value);
        if(!attributes.containsKey(key))
        {
            attributes.put(key, new GEXFAttribute(root, key, type));
        } else
        {
            GEXFAttribute a = (GEXFAttribute)attributes.get(key);
            if(a.type != type && value != null)
                a.type = GEXFElement.AttrType.STRING;
        }
    }

    protected GEXFElement.AttrType detectType(Object value)
    {
        if(value == null)
            return GEXFElement.AttrType.STRING;
        if((value instanceof Integer) || (value instanceof Short))
            return GEXFElement.AttrType.INTEGER;
        if(value instanceof Long)
            return GEXFElement.AttrType.LONG;
        if(value instanceof Float)
            return GEXFElement.AttrType.FLOAT;
        if(value instanceof Double)
            return GEXFElement.AttrType.DOUBLE;
        if(value instanceof Boolean)
            return GEXFElement.AttrType.BOOLEAN;
        if((value instanceof URL) || (value instanceof URI))
            return GEXFElement.AttrType.ANYURI;
        if(value.getClass().isArray() || (value instanceof Collection))
            return GEXFElement.AttrType.LISTSTRING;
        else
            return GEXFElement.AttrType.STRING;
    }

    public void export(SmartXMLWriter stream)
        throws XMLStreamException
    {
        if(attributes.size() == 0)
            return;
        stream.startElement("attributes");
        stream.stream.writeAttribute("class", type.qname);
        GEXFAttribute attribute;
        for(Iterator i$ = attributes.values().iterator(); i$.hasNext(); attribute.export(stream))
            attribute = (GEXFAttribute)i$.next();

        stream.endElement();
    }

    public void nodeAttributeAdded(String sourceId, long timeId, String nodeId, String attribute, Object value)
    {
        if(type == GEXFElement.ClassType.NODE)
            checkAttribute(attribute, value);
    }

    public void nodeAttributeChanged(String sourceId, long timeId, String nodeId, String attribute, Object oldValue, Object newValue)
    {
        if(type == GEXFElement.ClassType.NODE)
            checkAttribute(attribute, newValue);
    }

    public void edgeAttributeAdded(String sourceId, long timeId, String edgeId, String attribute, Object value)
    {
        if(type == GEXFElement.ClassType.EDGE)
            checkAttribute(attribute, value);
    }

    public void edgeAttributeChanged(String sourceId, long timeId, String edgeId, String attribute, Object oldValue, Object newValue)
    {
        if(type == GEXFElement.ClassType.EDGE)
            checkAttribute(attribute, newValue);
    }

    public void nodeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    public void graphAttributeAdded(String s, long l, String s1, Object obj)
    {
    }

    public void graphAttributeChanged(String s, long l, String s1, Object obj, Object obj1)
    {
    }

    public void graphAttributeRemoved(String s, long l, String s1)
    {
    }

    public void edgeAttributeRemoved(String s, long l, String s1, String s2)
    {
    }

    GEXF root;
    GEXFElement.ClassType type;
    GEXFElement.Mode mode;
    HashMap attributes;
}
