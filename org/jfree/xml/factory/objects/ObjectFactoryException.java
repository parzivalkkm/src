// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectFactoryException.java

package org.jfree.xml.factory.objects;

import org.jfree.util.StackableException;

public class ObjectFactoryException extends StackableException
{

    public ObjectFactoryException()
    {
    }

    public ObjectFactoryException(String message)
    {
        super(message);
    }

    public ObjectFactoryException(String message, Exception cause)
    {
        super(message, cause);
    }
}
