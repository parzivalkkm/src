// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLStreamException2.java

package com.sun.istack;

import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;

public class XMLStreamException2 extends XMLStreamException
{

    public XMLStreamException2(String msg)
    {
        super(msg);
    }

    public XMLStreamException2(Throwable th)
    {
        super(th);
    }

    public XMLStreamException2(String msg, Throwable th)
    {
        super(msg, th);
    }

    public XMLStreamException2(String msg, Location location)
    {
        super(msg, location);
    }

    public XMLStreamException2(String msg, Location location, Throwable th)
    {
        super(msg, location, th);
    }

    public Throwable getCause()
    {
        return getNestedException();
    }
}
