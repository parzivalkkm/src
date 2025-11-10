// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.InputStream;

/**
 * @deprecated Class Asn1Object is deprecated
 */

public abstract class Asn1Object
{

    protected Asn1Object(int i, int j, InputStream inputstream)
    {
        _baseTag = i;
        _tagNumber = j;
        _contentStream = inputstream;
    }

    public boolean isConstructed()
    {
        return (_baseTag & 0x20) != 0;
    }

    public int getTagNumber()
    {
        return _tagNumber;
    }

    public InputStream getRawContentStream()
    {
        return _contentStream;
    }

    protected int _baseTag;
    protected int _tagNumber;
    protected InputStream _contentStream;
}
