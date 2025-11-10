// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.EncryptedValue;
import org.bouncycastle.asn1.crmf.PKIPublicationInfo;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CertOrEncCert

public class CertifiedKeyPair extends ASN1Encodable
{

    private CertifiedKeyPair(ASN1Sequence asn1sequence)
    {
        certOrEncCert = CertOrEncCert.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() >= 2)
            if(asn1sequence.size() == 2)
            {
                ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(1));
                if(asn1taggedobject.getTagNo() == 0)
                    privateKey = EncryptedValue.getInstance(asn1taggedobject.getObject());
                else
                    publicationInfo = PKIPublicationInfo.getInstance(asn1taggedobject.getObject());
            } else
            {
                privateKey = EncryptedValue.getInstance(ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(1)));
                publicationInfo = PKIPublicationInfo.getInstance(ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(2)));
            }
    }

    public static CertifiedKeyPair getInstance(Object obj)
    {
        if(obj instanceof CertifiedKeyPair)
            return (CertifiedKeyPair)obj;
        if(obj instanceof ASN1Sequence)
            return new CertifiedKeyPair((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CertOrEncCert getCertOrEncCert()
    {
        return certOrEncCert;
    }

    public EncryptedValue getPrivateKey()
    {
        return privateKey;
    }

    public PKIPublicationInfo getPublicationInfo()
    {
        return publicationInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certOrEncCert);
        if(privateKey != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, privateKey));
        if(publicationInfo != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, publicationInfo));
        return new DERSequence(asn1encodablevector);
    }

    private CertOrEncCert certOrEncCert;
    private EncryptedValue privateKey;
    private PKIPublicationInfo publicationInfo;
}
