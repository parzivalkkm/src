// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            DocumentException

public class BadElementException extends DocumentException
{

    public BadElementException(Exception exception)
    {
        super(exception);
    }

    BadElementException()
    {
    }

    public BadElementException(String s)
    {
        super(s);
    }

    private static final long serialVersionUID = 0xf4e95c3f954fcd52L;
}
