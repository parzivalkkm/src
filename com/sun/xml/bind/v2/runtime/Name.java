// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Name.java

package com.sun.xml.bind.v2.runtime;

import javax.xml.namespace.QName;

public final class Name
    implements Comparable
{

    Name(int qNameIndex, int nsUriIndex, String nsUri, int localIndex, String localName, boolean isAttribute)
    {
        this.qNameIndex = (short)qNameIndex;
        this.nsUri = nsUri;
        this.localName = localName;
        this.nsUriIndex = (short)nsUriIndex;
        localNameIndex = (short)localIndex;
        this.isAttribute = isAttribute;
    }

    public String toString()
    {
        return (new StringBuilder()).append('{').append(nsUri).append('}').append(localName).toString();
    }

    public QName toQName()
    {
        return new QName(nsUri, localName);
    }

    public boolean equals(String nsUri, String localName)
    {
        return localName.equals(this.localName) && nsUri.equals(this.nsUri);
    }

    public int compareTo(Name that)
    {
        int r = nsUri.compareTo(that.nsUri);
        if(r != 0)
            return r;
        else
            return localName.compareTo(that.localName);
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((Name)obj);
    }

    public final String nsUri;
    public final String localName;
    public final short nsUriIndex;
    public final short localNameIndex;
    public final short qNameIndex;
    public final boolean isAttribute;
}
