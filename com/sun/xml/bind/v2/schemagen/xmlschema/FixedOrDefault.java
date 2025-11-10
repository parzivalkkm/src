// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixedOrDefault.java

package com.sun.xml.bind.v2.schemagen.xmlschema;

import com.sun.xml.txw2.TypedXmlWriter;

public interface FixedOrDefault
    extends TypedXmlWriter
{

    public abstract FixedOrDefault _default(String s);

    public abstract FixedOrDefault fixed(String s);
}
