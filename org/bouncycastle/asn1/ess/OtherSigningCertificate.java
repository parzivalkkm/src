// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.PolicyInformation;

// Referenced classes of package org.bouncycastle.asn1.ess:
//            OtherCertID

public class OtherSigningCertificate extends ASN1Encodable
{

    public static OtherSigningCertificate getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OtherSigningCertificate))
            return (OtherSigningCertificate)obj;
        if(obj instanceof ASN1Sequence)
            return new OtherSigningCertificate((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'OtherSigningCertificate' factory : " + obj.getClass().getName() + ".");
    }

    public OtherSigningCertificate(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        certs = ASN1Sequence.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            policies = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
    }

    public OtherSigningCertificate(OtherCertID othercertid)
    {
        certs = new DERSequence(othercertid);
    }

    public OtherCertID[] getCerts()
    {
        OtherCertID aothercertid[] = new OtherCertID[certs.size()];
        for(int i = 0; i != certs.size(); i++)
            aothercertid[i] = OtherCertID.getInstance(certs.getObjectAt(i));

        return aothercertid;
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
