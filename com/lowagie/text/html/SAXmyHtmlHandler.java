// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import com.lowagie.text.*;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.xml.SAXiTextHandler;
import com.lowagie.text.xml.XmlPeer;
import java.util.*;
import org.xml.sax.Attributes;

// Referenced classes of package com.lowagie.text.html:
//            HtmlTagMap

public class SAXmyHtmlHandler extends SAXiTextHandler
{

    public SAXmyHtmlHandler(DocListener doclistener)
    {
        super(doclistener, new HtmlTagMap());
        bodyAttributes = new Properties();
        tableBorder = false;
    }

    public SAXmyHtmlHandler(DocListener doclistener, BaseFont basefont)
    {
        super(doclistener, new HtmlTagMap(), basefont);
        bodyAttributes = new Properties();
        tableBorder = false;
    }

    public SAXmyHtmlHandler(DocListener doclistener, HashMap hashmap)
    {
        super(doclistener, hashmap);
        bodyAttributes = new Properties();
        tableBorder = false;
    }

    public void startElement(String s, String s1, String s2, Attributes attributes)
    {
        s2 = s2.toLowerCase();
        if(HtmlTagMap.isHtml(s2))
            return;
        if(HtmlTagMap.isHead(s2))
            return;
        if(HtmlTagMap.isTitle(s2))
            return;
        if(HtmlTagMap.isMeta(s2))
        {
            String s3 = null;
            String s4 = null;
            if(attributes != null)
            {
                for(int j = 0; j < attributes.getLength(); j++)
                {
                    String s7 = attributes.getQName(j);
                    if(s7.equalsIgnoreCase("content"))
                    {
                        s4 = attributes.getValue(j);
                        continue;
                    }
                    if(s7.equalsIgnoreCase("name"))
                        s3 = attributes.getValue(j);
                }

            }
            if(s3 != null && s4 != null)
                bodyAttributes.put(s3, s4);
            return;
        }
        if(HtmlTagMap.isLink(s2))
            return;
        if(HtmlTagMap.isBody(s2))
        {
            XmlPeer xmlpeer = new XmlPeer("itext", s2);
            xmlpeer.addAlias("top", "topmargin");
            xmlpeer.addAlias("bottom", "bottommargin");
            xmlpeer.addAlias("right", "rightmargin");
            xmlpeer.addAlias("left", "leftmargin");
            bodyAttributes.putAll(xmlpeer.getAttributes(attributes));
            handleStartingTags(xmlpeer.getTag(), bodyAttributes);
            return;
        }
        if(myTags.containsKey(s2))
        {
            XmlPeer xmlpeer1 = (XmlPeer)myTags.get(s2);
            if("table".equals(xmlpeer1.getTag()) || "cell".equals(xmlpeer1.getTag()))
            {
                Properties properties1 = xmlpeer1.getAttributes(attributes);
                String s5;
                if("table".equals(xmlpeer1.getTag()) && (s5 = properties1.getProperty("borderwidth")) != null && Float.parseFloat(s5 + "f") > 0.0F)
                    tableBorder = true;
                if(tableBorder)
                {
                    properties1.put("left", String.valueOf(true));
                    properties1.put("right", String.valueOf(true));
                    properties1.put("top", String.valueOf(true));
                    properties1.put("bottom", String.valueOf(true));
                }
                handleStartingTags(xmlpeer1.getTag(), properties1);
                return;
            } else
            {
                handleStartingTags(xmlpeer1.getTag(), xmlpeer1.getAttributes(attributes));
                return;
            }
        }
        Properties properties = new Properties();
        if(attributes != null)
        {
            for(int i = 0; i < attributes.getLength(); i++)
            {
                String s6 = attributes.getQName(i).toLowerCase();
                properties.setProperty(s6, attributes.getValue(i).toLowerCase());
            }

        }
        handleStartingTags(s2, properties);
    }

    public void endElement(String s, String s1, String s2)
    {
        s2 = s2.toLowerCase();
        if("paragraph".equals(s2))
            try
            {
                document.add((Element)stack.pop());
                return;
            }
            catch(DocumentException documentexception)
            {
                throw new ExceptionConverter(documentexception);
            }
        if(HtmlTagMap.isHead(s2))
            return;
        if(HtmlTagMap.isTitle(s2))
        {
            if(currentChunk != null)
                bodyAttributes.put("title", currentChunk.getContent());
            return;
        }
        if(HtmlTagMap.isMeta(s2))
            return;
        if(HtmlTagMap.isLink(s2))
            return;
        if(HtmlTagMap.isBody(s2))
            return;
        if(myTags.containsKey(s2))
        {
            XmlPeer xmlpeer = (XmlPeer)myTags.get(s2);
            if("table".equals(xmlpeer.getTag()))
                tableBorder = false;
            super.handleEndingTags(xmlpeer.getTag());
            return;
        } else
        {
            handleEndingTags(s2);
            return;
        }
    }

    private Properties bodyAttributes;
    private boolean tableBorder;
}
