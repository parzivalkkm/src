// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectDescriptionException.java

package org.jfree.xml.util;

import org.jfree.util.StackableException;

public class ObjectDescriptionException extends StackableException
{

    public ObjectDescriptionException()
    {
    }

    public ObjectDescriptionException(String message, Exception ex)
    {
        super(message, ex);
    }

    public ObjectDescriptionException(String message)
    {
        super(message);
    }
}
