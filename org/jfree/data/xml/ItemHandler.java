// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ItemHandler.java

package org.jfree.data.xml;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.data.xml:
//            KeyHandler, ValueHandler, PieDatasetHandler, CategorySeriesHandler, 
//            DatasetTags, RootHandler

public class ItemHandler extends DefaultHandler
    implements DatasetTags
{

    public ItemHandler(RootHandler root, DefaultHandler parent)
    {
        this.root = root;
        this.parent = parent;
        key = null;
        value = null;
    }

    public Comparable getKey()
    {
        return key;
    }

    public void setKey(Comparable key)
    {
        this.key = key;
    }

    public Number getValue()
    {
        return value;
    }

    public void setValue(Number value)
    {
        this.value = value;
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        if(qName.equals("Item"))
        {
            KeyHandler subhandler = new KeyHandler(root, this);
            root.pushSubHandler(subhandler);
        } else
        if(qName.equals("Value"))
        {
            ValueHandler subhandler = new ValueHandler(root, this);
            root.pushSubHandler(subhandler);
        } else
        {
            throw new SAXException("Expected <Item> or <Value>...found " + qName);
        }
    }

    public void endElement(String namespaceURI, String localName, String qName)
    {
        if(parent instanceof PieDatasetHandler)
        {
            PieDatasetHandler handler = (PieDatasetHandler)parent;
            handler.addItem(key, value);
            root.popSubHandler();
        } else
        if(parent instanceof CategorySeriesHandler)
        {
            CategorySeriesHandler handler = (CategorySeriesHandler)parent;
            handler.addItem(key, value);
            root.popSubHandler();
        }
    }

    private RootHandler root;
    private DefaultHandler parent;
    private Comparable key;
    private Number value;
}
