// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.*;

public class IDEACBCPar extends ASN1Encodable
{

    public static IDEACBCPar getInstance(Object obj)
    {
        if(obj instanceof IDEACBCPar)
            return (IDEACBCPar)obj;
        if(obj instanceof ASN1Sequence)
            return new IDEACBCPar((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in IDEACBCPar factory");
    }

    public IDEACBCPar(byte abyte0[])
    {
        iv = new DEROctetString(abyte0);
    }

    public IDEACBCPar(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() == 1)
            iv = (ASN1OctetString)asn1sequence.getObjectAt(0);
        else
            iv = null;
    }

    public byte[] getIV()
    {
        if(iv != null)
            return iv.getOctets();
        else
            return null;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(iv != null)
            asn1encodablevector.add(iv);
        return new DERSequence(asn1encodablevector);
    }

    ASN1OctetString iv;
}
