// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.exception;

import java.security.cert.CertificateEncodingException;

// Referenced classes of package org.bouncycastle.jce.exception:
//            ExtException

public class ExtCertificateEncodingException extends CertificateEncodingException
    implements ExtException
{

    public ExtCertificateEncodingException(String s, Throwable throwable)
    {
        super(s);
        cause = throwable;
    }

    public Throwable getCause()
    {
        return cause;
    }

    private Throwable cause;
}
