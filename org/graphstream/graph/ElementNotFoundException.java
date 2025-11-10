// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementNotFoundException.java

package org.graphstream.graph;


public class ElementNotFoundException extends RuntimeException
{

    public ElementNotFoundException()
    {
        super("not found");
    }

    public transient ElementNotFoundException(String message, Object args[])
    {
        super(String.format(message, args));
    }

    private static final long serialVersionUID = 0x46a32a3b0161b34fL;
}
