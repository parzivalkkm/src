// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

public class AttCertValidityPeriod extends ASN1Encodable
{

    public static AttCertValidityPeriod getInstance(Object obj)
    {
        if(obj instanceof AttCertValidityPeriod)
            return (AttCertValidityPeriod)obj;
        if(obj instanceof ASN1Sequence)
            return new AttCertValidityPeriod((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AttCertValidityPeriod(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            notBeforeTime = DERGeneralizedTime.getInstance(asn1sequence.getObjectAt(0));
            notAfterTime = DERGeneralizedTime.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public AttCertValidityPeriod(DERGeneralizedTime dergeneralizedtime, DERGeneralizedTime dergeneralizedtime1)
    {
        notBeforeTime = dergeneralizedtime;
        notAfterTime = dergeneralizedtime1;
    }

    public DERGeneralizedTime getNotBeforeTime()
    {
        return notBeforeTime;
    }

    public DERGeneralizedTime getNotAfterTime()
    {
        return notAfterTime;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(notBeforeTime);
        asn1encodablevector.add(notAfterTime);
        return new DERSequence(asn1encodablevector);
    }

    DERGeneralizedTime notBeforeTime;
    DERGeneralizedTime notAfterTime;
}
