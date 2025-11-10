// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509.extension;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.PrincipalUtil;

// Referenced classes of package org.bouncycastle.x509.extension:
//            X509ExtensionUtil

public class AuthorityKeyIdentifierStructure extends AuthorityKeyIdentifier
{

    public AuthorityKeyIdentifierStructure(byte abyte0[])
        throws IOException
    {
        super((ASN1Sequence)X509ExtensionUtil.fromExtensionValue(abyte0));
    }

    private static ASN1Sequence fromCertificate(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        GeneralName generalname;
        SubjectPublicKeyInfo subjectpublickeyinfo;
        if(x509certificate.getVersion() == 3)
            break MISSING_BLOCK_LABEL_77;
        generalname = new GeneralName(PrincipalUtil.getIssuerX509Principal(x509certificate));
        subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(x509certificate.getPublicKey().getEncoded())).readObject());
        return (ASN1Sequence)(new AuthorityKeyIdentifier(subjectpublickeyinfo, new GeneralNames(generalname), x509certificate.getSerialNumber())).toASN1Object();
        Object obj;
        generalname = new GeneralName(PrincipalUtil.getIssuerX509Principal(x509certificate));
        byte abyte0[] = x509certificate.getExtensionValue(X509Extensions.SubjectKeyIdentifier.getId());
        if(abyte0 == null)
            break MISSING_BLOCK_LABEL_142;
        obj = (ASN1OctetString)X509ExtensionUtil.fromExtensionValue(abyte0);
        return (ASN1Sequence)(new AuthorityKeyIdentifier(((ASN1OctetString) (obj)).getOctets(), new GeneralNames(generalname), x509certificate.getSerialNumber())).toASN1Object();
        obj = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(x509certificate.getPublicKey().getEncoded())).readObject());
        return (ASN1Sequence)(new AuthorityKeyIdentifier(((SubjectPublicKeyInfo) (obj)), new GeneralNames(generalname), x509certificate.getSerialNumber())).toASN1Object();
        Exception exception;
        exception;
        throw new CertificateParsingException("Exception extracting certificate details: " + exception.toString());
    }

    private static ASN1Sequence fromKey(PublicKey publickey)
        throws InvalidKeyException
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(publickey.getEncoded())).readObject());
        return (ASN1Sequence)(new AuthorityKeyIdentifier(subjectpublickeyinfo)).toASN1Object();
        Exception exception;
        exception;
        throw new InvalidKeyException("can't process key: " + exception);
    }

    public AuthorityKeyIdentifierStructure(X509Certificate x509certificate)
        throws CertificateParsingException
    {
        super(fromCertificate(x509certificate));
    }

    public AuthorityKeyIdentifierStructure(PublicKey publickey)
        throws InvalidKeyException
    {
        super(fromKey(publickey));
    }
}
