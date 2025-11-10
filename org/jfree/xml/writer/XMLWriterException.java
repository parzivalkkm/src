// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLWriterException.java

package org.jfree.xml.writer;

import org.jfree.xml.util.ObjectDescriptionException;

public class XMLWriterException extends ObjectDescriptionException
{

    public XMLWriterException()
    {
    }

    public XMLWriterException(String message)
    {
        super(message);
    }

    public XMLWriterException(String message, Exception ex)
    {
        super(message, ex);
    }
}
