// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.util.Selector;

public class X509CertStoreSelector extends X509CertSelector
    implements Selector
{

    public X509CertStoreSelector()
    {
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof Certificate))
            return false;
        else
            return super.match((Certificate)obj);
    }

    public X500Principal getSubject()
    {
        byte abyte0[] = getSubjectAsBytes();
        IOException ioexception;
        if(abyte0 != null)
            return new X500Principal(abyte0);
        else
            return null;
        ioexception;
        throw new IllegalStateException("badly encoded subject");
    }

    public X500Principal getIssuer()
    {
        byte abyte0[] = getIssuerAsBytes();
        IOException ioexception;
        if(abyte0 != null)
            return new X500Principal(abyte0);
        else
            return null;
        ioexception;
        throw new IllegalStateException("badly encoded issuer");
    }

    public static X509CertStoreSelector getInstance(X509CertSelector x509certselector)
    {
        if(x509certselector == null)
            throw new IllegalArgumentException("cannot create from null selector");
        X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
        x509certstoreselector.setAuthorityKeyIdentifier(x509certselector.getAuthorityKeyIdentifier());
        x509certstoreselector.setBasicConstraints(x509certselector.getBasicConstraints());
        x509certstoreselector.setCertificate(x509certselector.getCertificate());
        x509certstoreselector.setCertificateValid(x509certselector.getCertificateValid());
        try
        {
            x509certstoreselector.setExtendedKeyUsage(x509certselector.getExtendedKeyUsage());
            x509certstoreselector.setNameConstraints(x509certselector.getNameConstraints());
            x509certstoreselector.setPathToNames(x509certselector.getPathToNames());
            x509certstoreselector.setPolicy(x509certselector.getPolicy());
            x509certstoreselector.setSubjectPublicKeyAlgID(x509certselector.getSubjectPublicKeyAlgID());
            x509certstoreselector.setIssuer(x509certselector.getIssuerAsBytes());
            x509certstoreselector.setSubject(x509certselector.getSubjectAsBytes());
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException(ioexception.getMessage());
        }
        x509certstoreselector.setKeyUsage(x509certselector.getKeyUsage());
        x509certstoreselector.setMatchAllSubjectAltNames(x509certselector.getMatchAllSubjectAltNames());
        x509certstoreselector.setPrivateKeyValid(x509certselector.getPrivateKeyValid());
        x509certstoreselector.setSerialNumber(x509certselector.getSerialNumber());
        x509certstoreselector.setSubjectKeyIdentifier(x509certselector.getSubjectKeyIdentifier());
        x509certstoreselector.setSubjectPublicKey(x509certselector.getSubjectPublicKey());
        return x509certstoreselector;
    }
}
