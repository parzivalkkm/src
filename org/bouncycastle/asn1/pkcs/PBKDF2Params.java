// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class PBKDF2Params extends ASN1Encodable
{

    public static PBKDF2Params getInstance(Object obj)
    {
        if(obj instanceof PBKDF2Params)
            return (PBKDF2Params)obj;
        if(obj instanceof ASN1Sequence)
            return new PBKDF2Params((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public PBKDF2Params(byte abyte0[], int i)
    {
        octStr = new DEROctetString(abyte0);
        iterationCount = new DERInteger(i);
    }

    public PBKDF2Params(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        octStr = (ASN1OctetString)enumeration.nextElement();
        iterationCount = (DERInteger)enumeration.nextElement();
        if(enumeration.hasMoreElements())
            keyLength = (DERInteger)enumeration.nextElement();
        else
            keyLength = null;
    }

    public byte[] getSalt()
    {
        return octStr.getOctets();
    }

    public BigInteger getIterationCount()
    {
        return iterationCount.getValue();
    }

    public BigInteger getKeyLength()
    {
        if(keyLength != null)
            return keyLength.getValue();
        else
            return null;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(octStr);
        asn1encodablevector.add(iterationCount);
        if(keyLength != null)
            asn1encodablevector.add(keyLength);
        return new DERSequence(asn1encodablevector);
    }

    ASN1OctetString octStr;
    DERInteger iterationCount;
    DERInteger keyLength;
}
