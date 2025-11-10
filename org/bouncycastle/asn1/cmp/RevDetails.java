// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.CertTemplate;
import org.bouncycastle.asn1.x509.X509Extensions;

public class RevDetails extends ASN1Encodable
{

    private RevDetails(ASN1Sequence asn1sequence)
    {
        certDetails = CertTemplate.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            crlEntryDetails = X509Extensions.getInstance(asn1sequence.getObjectAt(1));
    }

    public static RevDetails getInstance(Object obj)
    {
        if(obj instanceof RevDetails)
            return (RevDetails)obj;
        if(obj instanceof ASN1Sequence)
            return new RevDetails((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertTemplate getCertDetails()
    {
        return certDetails;
    }

    public X509Extensions getCrlEntryDetails()
    {
        return crlEntryDetails;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certDetails);
        if(crlEntryDetails != null)
            asn1encodablevector.add(crlEntryDetails);
        return new DERSequence(asn1encodablevector);
    }

    private CertTemplate certDetails;
    private X509Extensions crlEntryDetails;
}
