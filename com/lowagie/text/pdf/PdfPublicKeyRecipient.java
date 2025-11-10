// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.security.cert.Certificate;

public class PdfPublicKeyRecipient
{

    public PdfPublicKeyRecipient(Certificate certificate1, int i)
    {
        certificate = null;
        permission = 0;
        cms = null;
        certificate = certificate1;
        permission = i;
    }

    public Certificate getCertificate()
    {
        return certificate;
    }

    public int getPermission()
    {
        return permission;
    }

    protected void setCms(byte abyte0[])
    {
        cms = abyte0;
    }

    protected byte[] getCms()
    {
        return cms;
    }

    private Certificate certificate;
    private int permission;
    protected byte cms[];
}
