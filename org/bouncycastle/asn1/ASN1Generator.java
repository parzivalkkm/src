// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.OutputStream;

public abstract class ASN1Generator
{

    public ASN1Generator(OutputStream outputstream)
    {
        _out = outputstream;
    }

    public abstract OutputStream getRawOutputStream();

    protected OutputStream _out;
}
