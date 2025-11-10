// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullAttributeException.java

package org.graphstream.graph;


public class NullAttributeException extends RuntimeException
{

    public NullAttributeException()
    {
        super("Attribute does not exist or is not of the expected type");
    }

    public NullAttributeException(String message)
    {
        super((new StringBuilder()).append("Attribute does not exist or is not of the expected type: ").append(message).toString());
    }

    private static final long serialVersionUID = 0x722e6123075e903fL;
}
