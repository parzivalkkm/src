// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import java.util.Properties;
import org.xml.sax.Attributes;

public class XmlPeer
{

    public XmlPeer(String s, String s1)
    {
        attributeAliases = new Properties();
        attributeValues = new Properties();
        defaultContent = null;
        tagname = s;
        customTagname = s1;
    }

    public String getTag()
    {
        return tagname;
    }

    public String getAlias()
    {
        return customTagname;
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
                String s = getName(attributes.getQName(i));
                properties.setProperty(s, attributes.getValue(i));
            }

        }
        return properties;
    }

    public void addAlias(String s, String s1)
    {
        attributeAliases.put(s1, s);
    }

    public void addValue(String s, String s1)
    {
        attributeValues.put(s, s1);
    }

    public void setContent(String s)
    {
        defaultContent = s;
    }

    public String getName(String s)
    {
        String s1;
        if((s1 = attributeAliases.getProperty(s)) != null)
            return s1;
        else
            return s;
    }

    public Properties getDefaultValues()
    {
        return attributeValues;
    }

    protected String tagname;
    protected String customTagname;
    protected Properties attributeAliases;
    protected Properties attributeValues;
    protected String defaultContent;
}
