// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            CertTemplate, Controls

public class CertRequest extends ASN1Encodable
{

    private CertRequest(ASN1Sequence asn1sequence)
    {
        certReqId = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        certTemplate = CertTemplate.getInstance(asn1sequence.getObjectAt(1));
        controls = Controls.getInstance(asn1sequence.getObjectAt(2));
    }

    public static CertRequest getInstance(Object obj)
    {
        if(obj instanceof CertRequest)
            return (CertRequest)obj;
        if(obj instanceof ASN1Sequence)
            return new CertRequest((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger getCertReqId()
    {
        return certReqId;
    }

    public CertTemplate getCertTemplate()
    {
        return certTemplate;
    }

    public Controls getControls()
    {
        return controls;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certReqId);
        asn1encodablevector.add(certTemplate);
        if(controls != null)
            asn1encodablevector.add(controls);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger certReqId;
    private CertTemplate certTemplate;
    private Controls controls;
}
