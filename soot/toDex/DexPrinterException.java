// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexPrinterException.java

package soot.toDex;


public class DexPrinterException extends RuntimeException
{

    public DexPrinterException(String message)
    {
        super(message);
    }

    public DexPrinterException(Throwable cause)
    {
        super(cause);
    }

    public DexPrinterException(String message, Throwable cause)
    {
        super(message, cause);
    }
}
