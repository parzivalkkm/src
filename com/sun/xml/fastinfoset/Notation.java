// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Notation.java

package com.sun.xml.fastinfoset;


public class Notation
{

    public Notation(String _name, String _systemIdentifier, String _publicIdentifier)
    {
        name = _name;
        systemIdentifier = _systemIdentifier;
        publicIdentifier = _publicIdentifier;
    }

    public final String name;
    public final String systemIdentifier;
    public final String publicIdentifier;
}
