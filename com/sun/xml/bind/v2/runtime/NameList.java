// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameList.java

package com.sun.xml.bind.v2.runtime;


public final class NameList
{

    public NameList(String namespaceURIs[], boolean nsUriCannotBeDefaulted[], String localNames[], int numberElementNames, int numberAttributeNames)
    {
        this.namespaceURIs = namespaceURIs;
        this.nsUriCannotBeDefaulted = nsUriCannotBeDefaulted;
        this.localNames = localNames;
        numberOfElementNames = numberElementNames;
        numberOfAttributeNames = numberAttributeNames;
    }

    public final String namespaceURIs[];
    public final boolean nsUriCannotBeDefaulted[];
    public final String localNames[];
    public final int numberOfElementNames;
    public final int numberOfAttributeNames;
}
