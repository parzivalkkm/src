// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.DigestInfo;

public class MacData extends ASN1Encodable
{

    public static MacData getInstance(Object obj)
    {
        if(obj instanceof MacData)
            return (MacData)obj;
        if(obj instanceof ASN1Sequence)
            return new MacData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public MacData(ASN1Sequence asn1sequence)
    {
        digInfo = DigestInfo.getInstance(asn1sequence.getObjectAt(0));
        salt = ((ASN1OctetString)asn1sequence.getObjectAt(1)).getOctets();
        if(asn1sequence.size() == 3)
            iterationCount = ((DERInteger)asn1sequence.getObjectAt(2)).getValue();
        else
            iterationCount = BigInteger.valueOf(1L);
    }

    public MacData(DigestInfo digestinfo, byte abyte0[], int i)
    {
        digInfo = digestinfo;
        salt = abyte0;
        iterationCount = BigInteger.valueOf(i);
    }

    public DigestInfo getMac()
    {
        return digInfo;
    }

    public byte[] getSalt()
    {
        return salt;
    }

    public BigInteger getIterationCount()
    {
        return iterationCount;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(digInfo);
        asn1encodablevector.add(new DEROctetString(salt));
        asn1encodablevector.add(new DERInteger(iterationCount));
        return new DERSequence(asn1encodablevector);
    }

    DigestInfo digInfo;
    byte salt[];
    BigInteger iterationCount;
}
