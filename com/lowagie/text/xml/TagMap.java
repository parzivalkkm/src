// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import com.lowagie.text.ExceptionConverter;
import java.io.*;
import java.util.HashMap;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.helpers.DefaultHandler;

// Referenced classes of package com.lowagie.text.xml:
//            XmlPeer

public class TagMap extends HashMap
{
    class AttributeHandler extends DefaultHandler
    {

        public void startElement(String s, String s1, String s2, Attributes attributes)
        {
            String s3 = attributes.getValue("name");
            String s4 = attributes.getValue("alias");
            String s5 = attributes.getValue("value");
            if(s3 != null)
                if("tag".equals(s2))
                    currentPeer = new XmlPeer(s3, s4);
                else
                if("attribute".equals(s2))
                {
                    if(s4 != null)
                        currentPeer.addAlias(s3, s4);
                    if(s5 != null)
                        currentPeer.addValue(s3, s5);
                }
            s5 = attributes.getValue("content");
            if(s5 != null)
                currentPeer.setContent(s5);
        }

        public void ignorableWhitespace(char ac[], int i, int j)
        {
        }

        public void characters(char ac[], int i, int j)
        {
        }

        public void endElement(String s, String s1, String s2)
        {
            if("tag".equals(s2))
                tagMap.put(currentPeer.getAlias(), currentPeer);
        }

        public static final String TAG = "tag";
        public static final String ATTRIBUTE = "attribute";
        public static final String NAME = "name";
        public static final String ALIAS = "alias";
        public static final String VALUE = "value";
        public static final String CONTENT = "content";
        private HashMap tagMap;
        private XmlPeer currentPeer;

        public AttributeHandler(HashMap hashmap)
        {
            super();
            tagMap = hashmap;
        }
    }


    public TagMap(String s)
    {
        try
        {
            init((com.lowagie.text.xml.TagMap.class).getClassLoader().getResourceAsStream(s));
        }
        catch(Exception exception)
        {
            try
            {
                init(new FileInputStream(s));
            }
            catch(FileNotFoundException filenotfoundexception)
            {
                throw new ExceptionConverter(filenotfoundexception);
            }
        }
    }

    public TagMap(InputStream inputstream)
    {
        init(inputstream);
    }

    protected void init(InputStream inputstream)
    {
        try
        {
            SAXParser saxparser = SAXParserFactory.newInstance().newSAXParser();
            saxparser.parse(new InputSource(inputstream), new AttributeHandler(this));
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    private static final long serialVersionUID = 0xa18035e7e1130b1cL;
}
