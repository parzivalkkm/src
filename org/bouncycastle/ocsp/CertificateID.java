// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.ocsp.CertID;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jce.PrincipalUtil;
import org.bouncycastle.jce.X509Principal;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPException

public class CertificateID
{

    public CertificateID(CertID certid)
    {
        id = certid;
    }

    public CertificateID(String s, X509Certificate x509certificate, BigInteger biginteger, String s1)
        throws OCSPException
    {
        try
        {
            MessageDigest messagedigest = MessageDigest.getInstance(s, s1);
            AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier(s), new DERNull());
            X509Principal x509principal = PrincipalUtil.getSubjectX509Principal(x509certificate);
            messagedigest.update(x509principal.getEncoded());
            DEROctetString deroctetstring = new DEROctetString(messagedigest.digest());
            PublicKey publickey = x509certificate.getPublicKey();
            ASN1InputStream asn1inputstream = new ASN1InputStream(publickey.getEncoded());
            SubjectPublicKeyInfo subjectpublickeyinfo = SubjectPublicKeyInfo.getInstance(asn1inputstream.readObject());
            messagedigest.update(subjectpublickeyinfo.getPublicKeyData().getBytes());
            DEROctetString deroctetstring1 = new DEROctetString(messagedigest.digest());
            DERInteger derinteger = new DERInteger(biginteger);
            id = new CertID(algorithmidentifier, deroctetstring, deroctetstring1, derinteger);
        }
        catch(Exception exception)
        {
            throw new OCSPException("problem creating ID: " + exception, exception);
        }
    }

    public CertificateID(String s, X509Certificate x509certificate, BigInteger biginteger)
        throws OCSPException
    {
        this(s, x509certificate, biginteger, "BC");
    }

    public String getHashAlgOID()
    {
        return id.getHashAlgorithm().getObjectId().getId();
    }

    public byte[] getIssuerNameHash()
    {
        return id.getIssuerNameHash().getOctets();
    }

    public byte[] getIssuerKeyHash()
    {
        return id.getIssuerKeyHash().getOctets();
    }

    public BigInteger getSerialNumber()
    {
        return id.getSerialNumber().getValue();
    }

    public CertID toASN1Object()
    {
        return id;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof CertificateID))
        {
            return false;
        } else
        {
            CertificateID certificateid = (CertificateID)obj;
            return id.getDERObject().equals(certificateid.id.getDERObject());
        }
    }

    public int hashCode()
    {
        return id.getDERObject().hashCode();
    }

    public static final String HASH_SHA1 = "1.3.14.3.2.26";
    private CertID id;
}
