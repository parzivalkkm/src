// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.*;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.TBSCertList;
import org.bouncycastle.asn1.x509.TBSCertificateStructure;

// Referenced classes of package org.bouncycastle.jce:
//            X509Principal

public class PrincipalUtil
{

    public PrincipalUtil()
    {
    }

    public static X509Principal getIssuerX509Principal(X509Certificate x509certificate)
        throws CertificateEncodingException
    {
        TBSCertificateStructure tbscertificatestructure;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(x509certificate.getTBSCertificate());
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        tbscertificatestructure = new TBSCertificateStructure((ASN1Sequence)asn1inputstream.readObject());
        return new X509Principal(tbscertificatestructure.getIssuer());
        IOException ioexception;
        ioexception;
        throw new CertificateEncodingException(ioexception.toString());
    }

    public static X509Principal getSubjectX509Principal(X509Certificate x509certificate)
        throws CertificateEncodingException
    {
        TBSCertificateStructure tbscertificatestructure;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(x509certificate.getTBSCertificate());
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        tbscertificatestructure = new TBSCertificateStructure((ASN1Sequence)asn1inputstream.readObject());
        return new X509Principal(tbscertificatestructure.getSubject());
        IOException ioexception;
        ioexception;
        throw new CertificateEncodingException(ioexception.toString());
    }

    public static X509Principal getIssuerX509Principal(X509CRL x509crl)
        throws CRLException
    {
        TBSCertList tbscertlist;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(x509crl.getTBSCertList());
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        tbscertlist = new TBSCertList((ASN1Sequence)asn1inputstream.readObject());
        return new X509Principal(tbscertlist.getIssuer());
        IOException ioexception;
        ioexception;
        throw new CRLException(ioexception.toString());
    }
}
