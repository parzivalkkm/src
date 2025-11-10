// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.java

package com.sun.xml.txw2;


final class Attribute
{

    Attribute(String nsUri, String localName)
    {
        if(!$assertionsDisabled && (nsUri == null || localName == null))
        {
            throw new AssertionError();
        } else
        {
            this.nsUri = nsUri;
            this.localName = localName;
            return;
        }
    }

    boolean hasName(String nsUri, String localName)
    {
        return this.localName.equals(localName) && this.nsUri.equals(nsUri);
    }

    final String nsUri;
    final String localName;
    Attribute next;
    final StringBuilder value = new StringBuilder();
    static final boolean $assertionsDisabled = !com/sun/xml/txw2/Attribute.desiredAssertionStatus();

}
