// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IllegalAnnotationException.java

package com.sun.xml.txw2;


// Referenced classes of package com.sun.xml.txw2:
//            TxwException

public class IllegalAnnotationException extends TxwException
{

    public IllegalAnnotationException(String message)
    {
        super(message);
    }

    public IllegalAnnotationException(Throwable cause)
    {
        super(cause);
    }

    public IllegalAnnotationException(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 1L;
}
