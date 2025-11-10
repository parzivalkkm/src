// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.OutputStream;

/**
 * @deprecated Class Asn1Generator is deprecated
 */

public abstract class Asn1Generator
{

    public Asn1Generator(OutputStream outputstream)
    {
        _out = outputstream;
    }

    public abstract OutputStream getRawOutputStream();

    protected OutputStream _out;
}
