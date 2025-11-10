// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import com.lowagie.text.DocListener;
import java.util.HashMap;
import java.util.Properties;
import org.xml.sax.Attributes;

// Referenced classes of package com.lowagie.text.xml:
//            SAXiTextHandler, XmlPeer

public class SAXmyHandler extends SAXiTextHandler
{

    public SAXmyHandler(DocListener doclistener, HashMap hashmap)
    {
        super(doclistener, hashmap);
    }

    public void startElement(String s, String s1, String s2, Attributes attributes)
    {
        if(myTags.containsKey(s2))
        {
            XmlPeer xmlpeer = (XmlPeer)myTags.get(s2);
            handleStartingTags(xmlpeer.getTag(), xmlpeer.getAttributes(attributes));
        } else
        {
            Properties properties = new Properties();
            if(attributes != null)
            {
                for(int i = 0; i < attributes.getLength(); i++)
                {
                    String s3 = attributes.getQName(i);
                    properties.setProperty(s3, attributes.getValue(i));
                }

            }
            handleStartingTags(s2, properties);
        }
    }

    public void endElement(String s, String s1, String s2)
    {
        if(myTags.containsKey(s2))
        {
            XmlPeer xmlpeer = (XmlPeer)myTags.get(s2);
            handleEndingTags(xmlpeer.getTag());
        } else
        {
            handleEndingTags(s2);
        }
    }
}
