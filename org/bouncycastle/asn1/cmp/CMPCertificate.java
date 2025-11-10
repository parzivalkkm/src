// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509CertificateStructure;

public class CMPCertificate extends ASN1Encodable
    implements ASN1Choice
{

    public CMPCertificate(X509CertificateStructure x509certificatestructure)
    {
        if(x509certificatestructure.getVersion() != 2)
        {
            throw new IllegalArgumentException("only version 3 certificates allowed");
        } else
        {
            x509v3PKCert = x509certificatestructure;
            return;
        }
    }

    public static CMPCertificate getInstance(Object obj)
    {
        if(obj instanceof CMPCertificate)
            return (CMPCertificate)obj;
        if(obj instanceof X509CertificateStructure)
            return new CMPCertificate((X509CertificateStructure)obj);
        if(obj instanceof ASN1Sequence)
            return new CMPCertificate(X509CertificateStructure.getInstance(obj));
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public X509CertificateStructure getX509v3PKCert()
    {
        return x509v3PKCert;
    }

    public DERObject toASN1Object()
    {
        return x509v3PKCert.toASN1Object();
    }

    private X509CertificateStructure x509v3PKCert;
}
