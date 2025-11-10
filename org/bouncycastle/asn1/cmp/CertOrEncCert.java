// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.crmf.EncryptedValue;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            CMPCertificate

public class CertOrEncCert extends ASN1Encodable
    implements ASN1Choice
{

    private CertOrEncCert(ASN1TaggedObject asn1taggedobject)
    {
        if(asn1taggedobject.getTagNo() == 0)
            certificate = CMPCertificate.getInstance(asn1taggedobject.getObject());
        else
        if(asn1taggedobject.getTagNo() == 1)
            encryptedCert = EncryptedValue.getInstance(asn1taggedobject.getObject());
        else
            throw new IllegalArgumentException("unknown tag: " + asn1taggedobject.getTagNo());
    }

    public static CertOrEncCert getInstance(Object obj)
    {
        if(obj instanceof CertOrEncCert)
            return (CertOrEncCert)obj;
        if(obj instanceof ASN1TaggedObject)
            return new CertOrEncCert((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public CMPCertificate getCertificate()
    {
        return certificate;
    }

    public EncryptedValue getEncryptedCert()
    {
        return encryptedCert;
    }

    public DERObject toASN1Object()
    {
        if(certificate != null)
            return new DERTaggedObject(true, 0, certificate);
        else
            return new DERTaggedObject(true, 1, encryptedCert);
    }

    private CMPCertificate certificate;
    private EncryptedValue encryptedCert;
}
