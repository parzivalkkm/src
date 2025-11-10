// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphParseException.java

package org.graphstream.stream;


public class GraphParseException extends Exception
{

    public GraphParseException()
    {
        super("graph parse error");
    }

    public GraphParseException(String message)
    {
        super(message);
    }

    private static final long serialVersionUID = 0x75892d86e9421f55L;
}
