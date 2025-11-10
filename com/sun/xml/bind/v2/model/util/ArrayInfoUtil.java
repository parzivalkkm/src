// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayInfoUtil.java

package com.sun.xml.bind.v2.model.util;

import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.WellKnownNamespace;
import javax.xml.namespace.QName;

public class ArrayInfoUtil
{

    private ArrayInfoUtil()
    {
    }

    public static QName calcArrayTypeName(QName n)
    {
        String uri;
        if(n.getNamespaceURI().equals("http://www.w3.org/2001/XMLSchema"))
        {
            TODO.checkSpec("this URI");
            uri = "http://jaxb.dev.java.net/array";
        } else
        {
            uri = n.getNamespaceURI();
        }
        return new QName(uri, (new StringBuilder()).append(n.getLocalPart()).append("Array").toString());
    }
}
