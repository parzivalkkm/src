// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IllegalSignatureException.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            TxwException

public class IllegalSignatureException extends TxwException
{

    public IllegalSignatureException(String message)
    {
        super(message);
    }

    public IllegalSignatureException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public IllegalSignatureException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 1L;
}
