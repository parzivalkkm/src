// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CMPCertificate, CertResponse

public class CertRepMessage extends ASN1Encodable
{

    private CertRepMessage(ASN1Sequence asn1sequence)
    {
        int i = 0;
        if(asn1sequence.size() > 1)
            caPubs = ASN1Sequence.getInstance(asn1sequence.getObjectAt(i++));
        response = ASN1Sequence.getInstance(asn1sequence.getObjectAt(i));
    }

    public static CertRepMessage getInstance(Object obj)
    {
        if(obj instanceof CertRepMessage)
            return (CertRepMessage)obj;
        if(obj instanceof ASN1Sequence)
            return new CertRepMessage((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CMPCertificate[] getCaPubs()
    {
        if(caPubs == null)
            return null;
        CMPCertificate acmpcertificate[] = new CMPCertificate[caPubs.size()];
        for(int i = 0; i != acmpcertificate.length; i++)
            acmpcertificate[i] = CMPCertificate.getInstance(caPubs.getObjectAt(i));

        return acmpcertificate;
    }

    public CertResponse[] getResponse()
    {
        CertResponse acertresponse[] = new CertResponse[caPubs.size()];
        for(int i = 0; i != acertresponse.length; i++)
            acertresponse[i] = CertResponse.getInstance(caPubs.getObjectAt(i));

        return acertresponse;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(caPubs != null)
            asn1encodablevector.add(caPubs);
        asn1encodablevector.add(response);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Sequence caPubs;
    private ASN1Sequence response;
}
