// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509.extension;

import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package org.bouncycastle.x509.extension:
//            X509ExtensionUtil

public class SubjectKeyIdentifierStructure extends SubjectKeyIdentifier
{

    public SubjectKeyIdentifierStructure(byte abyte0[])
        throws IOException
    {
        super((ASN1OctetString)X509ExtensionUtil.fromExtensionValue(abyte0));
    }

    private static ASN1OctetString fromPublicKey(PublicKey publickey)
        throws CertificateParsingException
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(publickey.getEncoded())).readObject());
        return (ASN1OctetString)(new SubjectKeyIdentifier(subjectpublickeyinfo)).toASN1Object();
        Exception exception;
        exception;
        throw new CertificateParsingException("Exception extracting certificate details: " + exception.toString());
    }

    public SubjectKeyIdentifierStructure(PublicKey publickey)
        throws CertificateParsingException
    {
        super(fromPublicKey(publickey));
    }

    private AuthorityKeyIdentifier authKeyID;
}
