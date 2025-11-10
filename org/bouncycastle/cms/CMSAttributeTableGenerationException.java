// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;


// Referenced classes of package org.bouncycastle.cms:
//            CMSRuntimeException

public class CMSAttributeTableGenerationException extends CMSRuntimeException
{

    public CMSAttributeTableGenerationException(String s)
    {
        super(s);
    }

    public CMSAttributeTableGenerationException(String s, Exception exception)
    {
        super(s);
        e = exception;
    }

    public Exception getUnderlyingException()
    {
        return e;
    }

    public Throwable getCause()
    {
        return e;
    }

    Exception e;
}
