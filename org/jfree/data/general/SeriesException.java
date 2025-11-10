// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeriesException.java

package org.jfree.data.general;

import java.io.Serializable;

public class SeriesException extends RuntimeException
    implements Serializable
{

    public SeriesException(String message)
    {
        super(message);
    }

    private static final long serialVersionUID = 0xcd1c06eb9ddcc8b4L;
}
