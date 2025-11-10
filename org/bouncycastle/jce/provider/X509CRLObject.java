// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.x509.extension.X509ExtensionUtil;

// Referenced classes of package org.bouncycastle.jce.provider:
//            X509CRLEntryObject, ExtCRLException, X509SignatureUtil

public class X509CRLObject extends X509CRL
{

    public X509CRLObject(CertificateList certificatelist)
        throws CRLException
    {
        c = certificatelist;
        try
        {
            sigAlgName = X509SignatureUtil.getSignatureName(certificatelist.getSignatureAlgorithm());
            if(certificatelist.getSignatureAlgorithm().getParameters() != null)
                sigAlgParams = ((ASN1Encodable)certificatelist.getSignatureAlgorithm().getParameters()).getDEREncoded();
            else
                sigAlgParams = null;
            isIndirect = isIndirectCRL();
        }
        catch(Exception exception)
        {
            throw new CRLException("CRL contents invalid: " + exception);
        }
    }

    public boolean hasUnsupportedCriticalExtension()
    {
        Set set = getCriticalExtensionOIDs();
        return set != null && !set.isEmpty();
    }

    private Set getExtensionOIDs(boolean flag)
    {
        if(getVersion() == 2)
        {
            HashSet hashset = new HashSet();
            X509Extensions x509extensions = c.getTBSCertList().getExtensions();
            Enumeration enumeration = x509extensions.oids();
            do
            {
                if(!enumeration.hasMoreElements())
                    break;
                DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                if(flag == x509extension.isCritical())
                    hashset.add(derobjectidentifier.getId());
            } while(true);
            return hashset;
        } else
        {
            return null;
        }
    }

    public Set getCriticalExtensionOIDs()
    {
        return getExtensionOIDs(true);
    }

    public Set getNonCriticalExtensionOIDs()
    {
        return getExtensionOIDs(false);
    }

    public byte[] getExtensionValue(String s)
    {
        X509Extension x509extension;
        X509Extensions x509extensions = c.getTBSCertList().getExtensions();
        if(x509extensions == null)
            break MISSING_BLOCK_LABEL_73;
        x509extension = x509extensions.getExtension(new DERObjectIdentifier(s));
        if(x509extension == null)
            break MISSING_BLOCK_LABEL_73;
        return x509extension.getValue().getEncoded();
        Exception exception;
        exception;
        throw new IllegalStateException("error parsing " + exception.toString());
        return null;
    }

    public byte[] getEncoded()
        throws CRLException
    {
        ByteArrayOutputStream bytearrayoutputstream;
        DEROutputStream deroutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(c);
        return bytearrayoutputstream.toByteArray();
        IOException ioexception;
        ioexception;
        throw new CRLException(ioexception.toString());
    }

    public void verify(PublicKey publickey)
        throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException
    {
        verify(publickey, "BC");
    }

    public void verify(PublicKey publickey, String s)
        throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException
    {
        if(!c.getSignatureAlgorithm().equals(c.getTBSCertList().getSignature()))
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        Signature signature = Signature.getInstance(getSigAlgName(), s);
        signature.initVerify(publickey);
        signature.update(getTBSCertList());
        if(!signature.verify(getSignature()))
            throw new SignatureException("CRL does not verify with supplied public key.");
        else
            return;
    }

    public int getVersion()
    {
        return c.getVersion();
    }

    public Principal getIssuerDN()
    {
        return new X509Principal(c.getIssuer());
    }

    public X500Principal getIssuerX500Principal()
    {
        ByteArrayOutputStream bytearrayoutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(c.getIssuer());
        return new X500Principal(bytearrayoutputstream.toByteArray());
        IOException ioexception;
        ioexception;
        throw new IllegalStateException("can't encode issuer DN");
    }

    public Date getThisUpdate()
    {
        return c.getThisUpdate().getDate();
    }

    public Date getNextUpdate()
    {
        if(c.getNextUpdate() != null)
            return c.getNextUpdate().getDate();
        else
            return null;
    }

    public X509CRLEntry getRevokedCertificate(BigInteger biginteger)
    {
        org.bouncycastle.asn1.x509.TBSCertList.CRLEntry acrlentry[] = c.getRevokedCertificates();
        if(acrlentry != null)
        {
            X500Principal x500principal = getIssuerX500Principal();
            for(int i = 0; i < acrlentry.length; i++)
            {
                X509CRLEntryObject x509crlentryobject = new X509CRLEntryObject(acrlentry[i], isIndirect, x500principal);
                x500principal = x509crlentryobject.getCertificateIssuer();
                if(x509crlentryobject.getSerialNumber().equals(biginteger))
                    return x509crlentryobject;
            }

        }
        return null;
    }

    public Set getRevokedCertificates()
    {
        org.bouncycastle.asn1.x509.TBSCertList.CRLEntry acrlentry[] = c.getRevokedCertificates();
        if(acrlentry != null)
        {
            HashSet hashset = new HashSet();
            X500Principal x500principal = getIssuerX500Principal();
            for(int i = 0; i < acrlentry.length; i++)
            {
                X509CRLEntryObject x509crlentryobject = new X509CRLEntryObject(acrlentry[i], isIndirect, x500principal);
                hashset.add(x509crlentryobject);
                x500principal = x509crlentryobject.getCertificateIssuer();
            }

            return hashset;
        } else
        {
            return null;
        }
    }

    public byte[] getTBSCertList()
        throws CRLException
    {
        return c.getTBSCertList().getEncoded("DER");
        IOException ioexception;
        ioexception;
        throw new CRLException(ioexception.toString());
    }

    public byte[] getSignature()
    {
        return c.getSignature().getBytes();
    }

    public String getSigAlgName()
    {
        return sigAlgName;
    }

    public String getSigAlgOID()
    {
        return c.getSignatureAlgorithm().getObjectId().getId();
    }

    public byte[] getSigAlgParams()
    {
        if(sigAlgParams != null)
        {
            byte abyte0[] = new byte[sigAlgParams.length];
            System.arraycopy(sigAlgParams, 0, abyte0, 0, abyte0.length);
            return abyte0;
        } else
        {
            return null;
        }
    }

    public String toString()
    {
        return "X.509 CRL";
    }

    public boolean isRevoked(Certificate certificate)
    {
        if(!certificate.getType().equals("X.509"))
            throw new RuntimeException("X.509 CRL used with non X.509 Cert");
        org.bouncycastle.asn1.x509.TBSCertList.CRLEntry acrlentry[] = c.getRevokedCertificates();
        if(acrlentry != null)
        {
            BigInteger biginteger = ((X509Certificate)certificate).getSerialNumber();
            for(int i = 0; i < acrlentry.length; i++)
                if(acrlentry[i].getUserCertificate().getValue().equals(biginteger))
                    return true;

        }
        return false;
    }

    private boolean isIndirectCRL()
        throws CRLException
    {
        byte abyte0[] = getExtensionValue(X509Extensions.IssuingDistributionPoint.getId());
        boolean flag = false;
        try
        {
            if(abyte0 != null)
                flag = IssuingDistributionPoint.getInstance(X509ExtensionUtil.fromExtensionValue(abyte0)).isIndirectCRL();
        }
        catch(IOException ioexception)
        {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", ioexception);
        }
        return flag;
    }

    private CertificateList c;
    private String sigAlgName;
    private byte sigAlgParams[];
    private boolean isIndirect;
}
