// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            AttributeCertificateInfo, AlgorithmIdentifier

public class AttributeCertificate extends ASN1Encodable
{

    public static AttributeCertificate getInstance(Object obj)
    {
        if(obj instanceof AttributeCertificate)
            return (AttributeCertificate)obj;
        if(obj instanceof ASN1Sequence)
            return new AttributeCertificate((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AttributeCertificate(AttributeCertificateInfo attributecertificateinfo, AlgorithmIdentifier algorithmidentifier, DERBitString derbitstring)
    {
        acinfo = attributecertificateinfo;
        signatureAlgorithm = algorithmidentifier;
        signatureValue = derbitstring;
    }

    public AttributeCertificate(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 3)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            acinfo = AttributeCertificateInfo.getInstance(asn1sequence.getObjectAt(0));
            signatureAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1));
            signatureValue = DERBitString.getInstance(asn1sequence.getObjectAt(2));
            return;
        }
    }

    public AttributeCertificateInfo getAcinfo()
    {
        return acinfo;
    }

    public AlgorithmIdentifier getSignatureAlgorithm()
    {
        return signatureAlgorithm;
    }

    public DERBitString getSignatureValue()
    {
        return signatureValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(acinfo);
        asn1encodablevector.add(signatureAlgorithm);
        asn1encodablevector.add(signatureValue);
        return new DERSequence(asn1encodablevector);
    }

    AttributeCertificateInfo acinfo;
    AlgorithmIdentifier signatureAlgorithm;
    DERBitString signatureValue;
}
