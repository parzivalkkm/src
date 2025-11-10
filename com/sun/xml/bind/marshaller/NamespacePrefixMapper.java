// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NamespacePrefixMapper.java

package com.sun.xml.bind.marshaller;


public abstract class NamespacePrefixMapper
{

    public NamespacePrefixMapper()
    {
    }

    public abstract String getPreferredPrefix(String s, String s1, boolean flag);

    public String[] getPreDeclaredNamespaceUris()
    {
        return EMPTY_STRING;
    }

    public String[] getPreDeclaredNamespaceUris2()
    {
        return EMPTY_STRING;
    }

    public String[] getContextualNamespaceDecls()
    {
        return EMPTY_STRING;
    }

    private static final String EMPTY_STRING[] = new String[0];

}
