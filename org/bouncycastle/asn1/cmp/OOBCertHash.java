// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.CertId;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OOBCertHash extends ASN1Encodable
{

    private OOBCertHash(ASN1Sequence asn1sequence)
    {
        int i = asn1sequence.size() - 1;
        hashVal = DERBitString.getInstance(asn1sequence.getObjectAt(i--));
        for(int j = i; j >= 0; j--)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(j);
            if(asn1taggedobject.getTagNo() == 0)
                hashAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, true);
            else
                certId = CertId.getInstance(asn1taggedobject, true);
        }

    }

    public static OOBCertHash getInstance(Object obj)
    {
        if(obj instanceof OOBCertHash)
            return (OOBCertHash)obj;
        if(obj instanceof ASN1Sequence)
            return new OOBCertHash((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public AlgorithmIdentifier getHashAlg()
    {
        return hashAlg;
    }

    public CertId getCertId()
    {
        return certId;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        addOptional(asn1encodablevector, 0, hashAlg);
        addOptional(asn1encodablevector, 1, certId);
        asn1encodablevector.add(hashVal);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(true, i, asn1encodable));
    }

    private AlgorithmIdentifier hashAlg;
    private CertId certId;
    private DERBitString hashVal;
}
