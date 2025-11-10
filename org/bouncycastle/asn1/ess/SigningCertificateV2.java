// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.PolicyInformation;

// Referenced classes of package org.bouncycastle.asn1.ess:
//            ESSCertIDv2

public class SigningCertificateV2 extends ASN1Encodable
{

    public static SigningCertificateV2 getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SigningCertificateV2))
            return (SigningCertificateV2)obj;
        if(obj instanceof ASN1Sequence)
            return new SigningCertificateV2((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'SigningCertificateV2' factory : " + obj.getClass().getName() + ".");
    }

    public SigningCertificateV2(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        certs = ASN1Sequence.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            policies = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
    }

    public SigningCertificateV2(ESSCertIDv2 aesscertidv2[])
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i < aesscertidv2.length; i++)
            asn1encodablevector.add(aesscertidv2[i]);

        certs = new DERSequence(asn1encodablevector);
    }

    public SigningCertificateV2(ESSCertIDv2 aesscertidv2[], PolicyInformation apolicyinformation[])
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i < aesscertidv2.length; i++)
            asn1encodablevector.add(aesscertidv2[i]);

        certs = new DERSequence(asn1encodablevector);
        if(apolicyinformation != null)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            for(int j = 0; j < apolicyinformation.length; j++)
                asn1encodablevector1.add(apolicyinformation[j]);

            policies = new DERSequence(asn1encodablevector1);
        }
    }

    public ESSCertIDv2[] getCerts()
    {
        ESSCertIDv2 aesscertidv2[] = new ESSCertIDv2[certs.size()];
        for(int i = 0; i != certs.size(); i++)
            aesscertidv2[i] = ESSCertIDv2.getInstance(certs.getObjectAt(i));

        return aesscertidv2;
    }

    public PolicyInformation[] getPolicies()
    {
        if(policies == null)
            return null;
        PolicyInformation apolicyinformation[] = new PolicyInformation[policies.size()];
        for(int i = 0; i != policies.size(); i++)
            apolicyinformation[i] = PolicyInformation.getInstance(policies.getObjectAt(i));

        return apolicyinformation;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certs);
        if(policies != null)
            asn1encodablevector.add(policies);
        return new DERSequence(asn1encodablevector);
    }

    ASN1Sequence certs;
    ASN1Sequence policies;
}
