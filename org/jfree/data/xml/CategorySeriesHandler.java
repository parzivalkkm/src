// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategorySeriesHandler.java

package org.jfree.data.xml;

import java.util.Iterator;
import java.util.List;
import org.jfree.data.DefaultKeyedValues;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.data.xml:
//            ItemHandler, CategoryDatasetHandler, DatasetTags, RootHandler

public class CategorySeriesHandler extends DefaultHandler
    implements DatasetTags
{

    public CategorySeriesHandler(RootHandler root)
    {
        this.root = root;
        values = new DefaultKeyedValues();
    }

    public void setSeriesKey(Comparable key)
    {
        seriesKey = key;
    }

    public void addItem(Comparable key, Number value)
    {
        values.addValue(key, value);
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        if(qName.equals("Series"))
        {
            setSeriesKey(atts.getValue("name"));
            ItemHandler subhandler = new ItemHandler(root, this);
            root.pushSubHandler(subhandler);
        } else
        if(qName.equals("Item"))
        {
            ItemHandler subhandler = new ItemHandler(root, this);
            root.pushSubHandler(subhandler);
            subhandler.startElement(namespaceURI, localName, qName, atts);
        } else
        {
            throw new SAXException("Expecting <Series> or <Item> tag...found " + qName);
        }
    }

    public void endElement(String namespaceURI, String localName, String qName)
    {
        if(root instanceof CategoryDatasetHandler)
        {
            CategoryDatasetHandler handler = (CategoryDatasetHandler)root;
            Comparable key;
            Number value;
            for(Iterator iterator = values.getKeys().iterator(); iterator.hasNext(); handler.addItem(seriesKey, key, value))
            {
                key = (Comparable)iterator.next();
                value = values.getValue(key);
            }

            root.popSubHandler();
        }
    }

    private RootHandler root;
    private Comparable seriesKey;
    private DefaultKeyedValues values;
}
