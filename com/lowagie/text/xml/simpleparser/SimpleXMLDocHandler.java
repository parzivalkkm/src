// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml.simpleparser;

import java.util.HashMap;

public interface SimpleXMLDocHandler
{

    public abstract void startElement(String s, HashMap hashmap);

    public abstract void endElement(String s);

    public abstract void startDocument();

    public abstract void endDocument();

    public abstract void text(String s);
}
