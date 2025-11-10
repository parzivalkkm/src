// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import com.lowagie.text.xml.XmlPeer;
import java.util.Properties;
import org.xml.sax.Attributes;

public class HtmlPeer extends XmlPeer
{

    public HtmlPeer(String s, String s1)
    {
        super(s, s1.toLowerCase());
    }

    public void addAlias(String s, String s1)
    {
        attributeAliases.put(s1.toLowerCase(), s);
    }

    public Properties getAttributes(Attributes attributes)
    {
        Properties properties = new Properties();
        properties.putAll(attributeValues);
        if(defaultContent != null)
            properties.put("itext", defaultContent);
        if(attributes != null)
        {
            for(int i = 0; i < attributes.getLength(); i++)
            {
                String s = getName(attributes.getQName(i).toLowerCase());
                String s1 = attributes.getValue(i);
                properties.setProperty(s, s1);
            }

        }
        return properties;
    }
}
