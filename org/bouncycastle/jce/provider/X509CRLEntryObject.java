// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.x509.extension.X509ExtensionUtil;

public class X509CRLEntryObject extends X509CRLEntry
{

    public X509CRLEntryObject(org.bouncycastle.asn1.x509.TBSCertList.CRLEntry crlentry)
    {
        c = crlentry;
        certificateIssuer = loadCertificateIssuer();
    }

    public X509CRLEntryObject(org.bouncycastle.asn1.x509.TBSCertList.CRLEntry crlentry, boolean flag, X500Principal x500principal)
    {
        c = crlentry;
        isIndirect = flag;
        previousCertificateIssuer = x500principal;
        certificateIssuer = loadCertificateIssuer();
    }

    public boolean hasUnsupportedCriticalExtension()
    {
        Set set = getCriticalExtensionOIDs();
        return set != null && !set.isEmpty();
    }

    private X500Principal loadCertificateIssuer()
    {
        byte abyte0[];
        if(!isIndirect)
            return null;
        abyte0 = getExtensionValue(X509Extensions.CertificateIssuer.getId());
        if(abyte0 == null)
            return previousCertificateIssuer;
        GeneralName ageneralname[];
        int i;
        ageneralname = GeneralNames.getInstance(X509ExtensionUtil.fromExtensionValue(abyte0)).getNames();
        i = 0;
_L1:
        if(i >= ageneralname.length)
            break MISSING_BLOCK_LABEL_86;
        if(ageneralname[i].getTagNo() == 4)
            return new X500Principal(ageneralname[i].getName().getDERObject().getDEREncoded());
        i++;
          goto _L1
        return null;
        IOException ioexception;
        ioexception;
        return null;
    }

    public X500Principal getCertificateIssuer()
    {
        return certificateIssuer;
    }

    private Set getExtensionOIDs(boolean flag)
    {
        X509Extensions x509extensions = c.getExtensions();
        if(x509extensions != null)
        {
            HashSet hashset = new HashSet();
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
        X509Extensions x509extensions = c.getExtensions();
        if(x509extensions == null)
            break MISSING_BLOCK_LABEL_70;
        x509extension = x509extensions.getExtension(new DERObjectIdentifier(s));
        if(x509extension == null)
            break MISSING_BLOCK_LABEL_70;
        return x509extension.getValue().getEncoded();
        Exception exception;
        exception;
        throw new RuntimeException("error encoding " + exception.toString());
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

    public BigInteger getSerialNumber()
    {
        return c.getUserCertificate().getValue();
    }

    public Date getRevocationDate()
    {
        return c.getRevocationDate().getDate();
    }

    public boolean hasExtensions()
    {
        return c.getExtensions() != null;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("      userCertificate: ").append(getSerialNumber()).append(s);
        stringbuffer.append("       revocationDate: ").append(getRevocationDate()).append(s);
        stringbuffer.append("       certificateIssuer: ").append(getCertificateIssuer()).append(s);
        X509Extensions x509extensions = c.getExtensions();
        if(x509extensions != null)
        {
            Enumeration enumeration = x509extensions.oids();
            if(enumeration.hasMoreElements())
            {
                stringbuffer.append("   crlEntryExtensions:").append(s);
                while(enumeration.hasMoreElements()) 
                {
                    DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                    X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                    if(x509extension.getValue() != null)
                    {
                        byte abyte0[] = x509extension.getValue().getOctets();
                        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                        stringbuffer.append("                       critical(").append(x509extension.isCritical()).append(") ");
                        try
                        {
                            if(derobjectidentifier.equals(X509Extensions.ReasonCode))
                                stringbuffer.append(new CRLReason(DEREnumerated.getInstance(asn1inputstream.readObject()))).append(s);
                            else
                            if(derobjectidentifier.equals(X509Extensions.CertificateIssuer))
                            {
                                stringbuffer.append("Certificate issuer: ").append(new GeneralNames((ASN1Sequence)asn1inputstream.readObject())).append(s);
                            } else
                            {
                                stringbuffer.append(derobjectidentifier.getId());
                                stringbuffer.append(" value = ").append(ASN1Dump.dumpAsString(asn1inputstream.readObject())).append(s);
                            }
                        }
                        catch(Exception exception)
                        {
                            stringbuffer.append(derobjectidentifier.getId());
                            stringbuffer.append(" value = ").append("*****").append(s);
                        }
                    } else
                    {
                        stringbuffer.append(s);
                    }
                }
            }
        }
        return stringbuffer.toString();
    }

    private org.bouncycastle.asn1.x509.TBSCertList.CRLEntry c;
    private boolean isIndirect;
    private X500Principal previousCertificateIssuer;
    private X500Principal certificateIssuer;
}
