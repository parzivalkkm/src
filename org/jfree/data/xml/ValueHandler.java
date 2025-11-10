// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueHandler.java

package org.jfree.data.xml;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package org.jfree.data.xml:
//            DatasetTags, ItemHandler, RootHandler

public class ValueHandler extends DefaultHandler
    implements DatasetTags
{

    public ValueHandler(RootHandler rootHandler, ItemHandler itemHandler)
    {
        this.rootHandler = rootHandler;
        this.itemHandler = itemHandler;
        currentText = new StringBuffer();
    }

    public void startElement(String namespaceURI, String localName, String qName, Attributes atts)
        throws SAXException
    {
        if(qName.equals("Value"))
            clearCurrentText();
        else
            throw new SAXException("Expecting <Value> but found " + qName);
    }

    public void endElement(String namespaceURI, String localName, String qName)
        throws SAXException
    {
        if(qName.equals("Value"))
        {
            Number value;
            try
            {
                value = Double.valueOf(currentText.toString());
                if(((Double)value).isNaN())
                    value = null;
            }
            catch(NumberFormatException e1)
            {
                value = null;
            }
            itemHandler.setValue(value);
            rootHandler.popSubHandler();
        } else
        {
            throw new SAXException("Expecting </Value> but found " + qName);
        }
    }

    public void characters(char ch[], int start, int length)
    {
        if(currentText != null)
            currentText.append(String.copyValueOf(ch, start, length));
    }

    protected String getCurrentText()
    {
        return currentText.toString();
    }

    protected void clearCurrentText()
    {
        currentText.delete(0, currentText.length());
    }

    private RootHandler rootHandler;
    private ItemHandler itemHandler;
    private StringBuffer currentText;
}
