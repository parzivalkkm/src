// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieDatasetHandler.java

package org.jfree.data.xml;

import java.util.Stack;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.general.PieDataset;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.data.xml:
//            RootHandler, ItemHandler, DatasetTags

public class PieDatasetHandler extends RootHandler
    implements DatasetTags
{

    public PieDatasetHandler()
    {
        dataset = null;
    }

    public PieDataset getDataset()
    {
        return dataset;
    }

    public void addItem(Comparable key, Number value)
    {
        dataset.setValue(key, value);
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        DefaultHandler current = getCurrentHandler();
        if(current != this)
            current.startElement(namespaceURI, localName, qName, atts);
        else
        if(qName.equals("PieDataset"))
            dataset = new DefaultPieDataset();
        else
        if(qName.equals("Item"))
        {
            ItemHandler subhandler = new ItemHandler(this, this);
            getSubHandlers().push(subhandler);
            subhandler.startElement(namespaceURI, localName, qName, atts);
        }
    }

    public void endElement(String namespaceURI, String localName, String qName)
        throws SAXException
    {
        DefaultHandler current = getCurrentHandler();
        if(current != this)
            current.endElement(namespaceURI, localName, qName);
    }

    private DefaultPieDataset dataset;
}
