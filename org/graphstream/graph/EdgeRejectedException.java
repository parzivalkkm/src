// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeRejectedException.java

package org.graphstream.graph;


public class EdgeRejectedException extends RuntimeException
{

    public EdgeRejectedException()
    {
        super("Edge rejected");
    }

    public EdgeRejectedException(String message)
    {
        super(message);
    }

    private static final long serialVersionUID = 0x44bc4640f9d3ca7bL;
}
