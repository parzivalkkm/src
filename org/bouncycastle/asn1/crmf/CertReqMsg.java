// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            AttributeTypeAndValue, CertRequest, ProofOfPossession

public class CertReqMsg extends ASN1Encodable
{

    private CertReqMsg(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        certReq = CertRequest.getInstance(enumeration.nextElement());
        while(enumeration.hasMoreElements()) 
        {
            Object obj = enumeration.nextElement();
            if(obj instanceof ASN1TaggedObject)
                pop = ProofOfPossession.getInstance(obj);
            else
                regInfo = ASN1Sequence.getInstance(obj);
        }
    }

    public static CertReqMsg getInstance(Object obj)
    {
        if(obj instanceof CertReqMsg)
            return (CertReqMsg)obj;
        if(obj instanceof ASN1Sequence)
            return new CertReqMsg((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertRequest getCertReq()
    {
        return certReq;
    }

    public ProofOfPossession getPop()
    {
        return pop;
    }

    public AttributeTypeAndValue[] getRegInfo()
    {
        if(regInfo == null)
            return null;
        AttributeTypeAndValue aattributetypeandvalue[] = new AttributeTypeAndValue[regInfo.size()];
        for(int i = 0; i != aattributetypeandvalue.length; i++)
            aattributetypeandvalue[i] = AttributeTypeAndValue.getInstance(regInfo.getObjectAt(i));

        return aattributetypeandvalue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certReq);
        addOptional(asn1encodablevector, pop);
        addOptional(asn1encodablevector, regInfo);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(asn1encodable);
    }

    private CertRequest certReq;
    private ProofOfPossession pop;
    private ASN1Sequence regInfo;
}
