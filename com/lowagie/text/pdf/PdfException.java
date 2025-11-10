// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;

public class PdfException extends DocumentException
{

    public PdfException(Exception exception)
    {
        super(exception);
    }

    PdfException()
    {
    }

    PdfException(String s)
    {
        super(s);
    }

    private static final long serialVersionUID = 0x5deac15503aa975fL;
}
