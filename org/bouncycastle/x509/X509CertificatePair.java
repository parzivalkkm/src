// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.security.cert.*;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.asn1.x509.X509CertificateStructure;
import org.bouncycastle.jce.provider.X509CertificateObject;

// Referenced classes of package org.bouncycastle.x509:
//            ExtCertificateEncodingException

public class X509CertificatePair
{

    public X509CertificatePair(X509Certificate x509certificate, X509Certificate x509certificate1)
    {
        forward = x509certificate;
        reverse = x509certificate1;
    }

    public X509CertificatePair(CertificatePair certificatepair)
        throws CertificateParsingException
    {
        if(certificatepair.getForward() != null)
            forward = new X509CertificateObject(certificatepair.getForward());
        if(certificatepair.getReverse() != null)
            reverse = new X509CertificateObject(certificatepair.getReverse());
    }

    public byte[] getEncoded()
        throws CertificateEncodingException
    {
        X509CertificateStructure x509certificatestructure;
        X509CertificateStructure x509certificatestructure1;
        x509certificatestructure = null;
        x509certificatestructure1 = null;
        if(forward != null)
            x509certificatestructure = X509CertificateStructure.getInstance((new ASN1InputStream(forward.getEncoded())).readObject());
        if(reverse != null)
            x509certificatestructure1 = X509CertificateStructure.getInstance((new ASN1InputStream(reverse.getEncoded())).readObject());
        return (new CertificatePair(x509certificatestructure, x509certificatestructure1)).getDEREncoded();
        Object obj;
        obj;
        throw new ExtCertificateEncodingException(((IllegalArgumentException) (obj)).toString(), ((Throwable) (obj)));
        obj;
        throw new ExtCertificateEncodingException(((IOException) (obj)).toString(), ((Throwable) (obj)));
    }

    public X509Certificate getForward()
    {
        return forward;
    }

    public X509Certificate getReverse()
    {
        return reverse;
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(!(obj instanceof X509CertificatePair))
            return false;
        X509CertificatePair x509certificatepair = (X509CertificatePair)obj;
        boolean flag = true;
        boolean flag1 = true;
        if(forward != null)
            flag1 = forward.equals(x509certificatepair.forward);
        else
        if(x509certificatepair.forward != null)
            flag1 = false;
        if(reverse != null)
            flag = reverse.equals(x509certificatepair.reverse);
        else
        if(x509certificatepair.reverse != null)
            flag = false;
        return flag1 && flag;
    }

    public int hashCode()
    {
        int i = 0;
        if(forward != null)
            i += forward.hashCode();
        if(reverse != null)
            i += reverse.hashCode();
        return i;
    }

    private X509Certificate forward;
    private X509Certificate reverse;
}
