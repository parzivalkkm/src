// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdAlreadyInUseException.java

package org.graphstream.graph;


public class IdAlreadyInUseException extends RuntimeException
{

    public IdAlreadyInUseException()
    {
        super("singleton exception");
    }

    public IdAlreadyInUseException(String message)
    {
        super((new StringBuilder()).append("singleton exception: ").append(message).toString());
    }

    private static final long serialVersionUID = 0xd65b1f79ddf8aac2L;
}
