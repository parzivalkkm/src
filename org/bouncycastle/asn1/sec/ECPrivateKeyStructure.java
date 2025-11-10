// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.sec;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class ECPrivateKeyStructure extends ASN1Encodable
{

    public ECPrivateKeyStructure(ASN1Sequence asn1sequence)
    {
        seq = asn1sequence;
    }

    public ECPrivateKeyStructure(BigInteger biginteger)
    {
        byte abyte0[] = biginteger.toByteArray();
        if(abyte0[0] == 0)
        {
            byte abyte1[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
            abyte0 = abyte1;
        }
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(1));
        asn1encodablevector.add(new DEROctetString(abyte0));
        seq = new DERSequence(asn1encodablevector);
    }

    public BigInteger getKey()
    {
        ASN1OctetString asn1octetstring = (ASN1OctetString)seq.getObjectAt(1);
        return new BigInteger(1, asn1octetstring.getOctets());
    }

    public DERBitString getPublicKey()
    {
        return (DERBitString)getObjectInTag(1);
    }

    public ASN1Object getParameters()
    {
        return getObjectInTag(0);
    }

    private ASN1Object getObjectInTag(int i)
    {
        for(Enumeration enumeration = seq.getObjects(); enumeration.hasMoreElements();)
        {
            DEREncodable derencodable = (DEREncodable)enumeration.nextElement();
            if(derencodable instanceof ASN1TaggedObject)
            {
                ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)derencodable;
                if(asn1taggedobject.getTagNo() == i)
                    return (ASN1Object)asn1taggedobject.getObject().getDERObject();
            }
        }

        return null;
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    private ASN1Sequence seq;
}
