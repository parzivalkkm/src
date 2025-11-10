// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TagName.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.xml.bind.v2.runtime.Name;
import javax.xml.namespace.QName;
import org.xml.sax.Attributes;

public abstract class TagName
{

    public TagName()
    {
    }

    public final boolean matches(String nsUri, String local)
    {
        return uri == nsUri && this.local == local;
    }

    public final boolean matches(Name name)
    {
        return local == name.localName && uri == name.nsUri;
    }

    public String toString()
    {
        return (new StringBuilder()).append('{').append(uri).append('}').append(local).toString();
    }

    public abstract String getQname();

    public String getPrefix()
    {
        String qname = getQname();
        int idx = qname.indexOf(':');
        if(idx < 0)
            return "";
        else
            return qname.substring(0, idx);
    }

    public QName createQName()
    {
        return new QName(uri, local, getPrefix());
    }

    public String uri;
    public String local;
    public Attributes atts;
}
