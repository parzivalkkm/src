// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.text.ParseException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.util.Arrays;

// Referenced classes of package org.bouncycastle.x509:
//            AttributeCertificateHolder, AttributeCertificateIssuer, X509Attribute, X509AttributeCertificate

public class X509V2AttributeCertificate
    implements X509AttributeCertificate
{

    public X509V2AttributeCertificate(InputStream inputstream)
        throws IOException
    {
        this(AttributeCertificate.getInstance((new ASN1InputStream(inputstream)).readObject()));
    }

    public X509V2AttributeCertificate(byte abyte0[])
        throws IOException
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    X509V2AttributeCertificate(AttributeCertificate attributecertificate)
        throws IOException
    {
        cert = attributecertificate;
        try
        {
            notAfter = attributecertificate.getAcinfo().getAttrCertValidityPeriod().getNotAfterTime().getDate();
            notBefore = attributecertificate.getAcinfo().getAttrCertValidityPeriod().getNotBeforeTime().getDate();
        }
        catch(ParseException parseexception)
        {
            throw new IOException("invalid data structure in certificate!");
        }
    }

    public int getVersion()
    {
        return cert.getAcinfo().getVersion().getValue().intValue();
    }

    public BigInteger getSerialNumber()
    {
        return cert.getAcinfo().getSerialNumber().getValue();
    }

    public AttributeCertificateHolder getHolder()
    {
        return new AttributeCertificateHolder((ASN1Sequence)cert.getAcinfo().getHolder().toASN1Object());
    }

    public AttributeCertificateIssuer getIssuer()
    {
        return new AttributeCertificateIssuer(cert.getAcinfo().getIssuer());
    }

    public Date getNotBefore()
    {
        return notBefore;
    }

    public Date getNotAfter()
    {
        return notAfter;
    }

    public boolean[] getIssuerUniqueID()
    {
        DERBitString derbitstring = cert.getAcinfo().getIssuerUniqueID();
        if(derbitstring != null)
        {
            byte abyte0[] = derbitstring.getBytes();
            boolean aflag[] = new boolean[abyte0.length * 8 - derbitstring.getPadBits()];
            for(int i = 0; i != aflag.length; i++)
                aflag[i] = (abyte0[i / 8] & 128 >>> i % 8) != 0;

            return aflag;
        } else
        {
            return null;
        }
    }

    public void checkValidity()
        throws CertificateExpiredException, CertificateNotYetValidException
    {
        checkValidity(new Date());
    }

    public void checkValidity(Date date)
        throws CertificateExpiredException, CertificateNotYetValidException
    {
        if(date.after(getNotAfter()))
            throw new CertificateExpiredException("certificate expired on " + getNotAfter());
        if(date.before(getNotBefore()))
            throw new CertificateNotYetValidException("certificate not valid till " + getNotBefore());
        else
            return;
    }

    public byte[] getSignature()
    {
        return cert.getSignatureValue().getBytes();
    }

    public final void verify(PublicKey publickey, String s)
        throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException
    {
        Signature signature = null;
        if(!cert.getSignatureAlgorithm().equals(cert.getAcinfo().getSignature()))
            throw new CertificateException("Signature algorithm in certificate info not same as outer certificate");
        signature = Signature.getInstance(cert.getSignatureAlgorithm().getObjectId().getId(), s);
        signature.initVerify(publickey);
        try
        {
            signature.update(cert.getAcinfo().getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new SignatureException("Exception encoding certificate info object");
        }
        if(!signature.verify(getSignature()))
            throw new InvalidKeyException("Public key presented not for certificate signature");
        else
            return;
    }

    public byte[] getEncoded()
        throws IOException
    {
        return cert.getEncoded();
    }

    public byte[] getExtensionValue(String s)
    {
        X509Extension x509extension;
        ByteArrayOutputStream bytearrayoutputstream;
        DEROutputStream deroutputstream;
        X509Extensions x509extensions = cert.getAcinfo().getExtensions();
        if(x509extensions == null)
            break MISSING_BLOCK_LABEL_100;
        x509extension = x509extensions.getExtension(new DERObjectIdentifier(s));
        if(x509extension == null)
            break MISSING_BLOCK_LABEL_100;
        bytearrayoutputstream = new ByteArrayOutputStream();
        deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(x509extension.getValue());
        return bytearrayoutputstream.toByteArray();
        Exception exception;
        exception;
        throw new RuntimeException("error encoding " + exception.toString());
        return null;
    }

    private Set getExtensionOIDs(boolean flag)
    {
        X509Extensions x509extensions = cert.getAcinfo().getExtensions();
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
                if(x509extension.isCritical() == flag)
                    hashset.add(derobjectidentifier.getId());
            } while(true);
            return hashset;
        } else
        {
            return null;
        }
    }

    public Set getNonCriticalExtensionOIDs()
    {
        return getExtensionOIDs(false);
    }

    public Set getCriticalExtensionOIDs()
    {
        return getExtensionOIDs(true);
    }

    public boolean hasUnsupportedCriticalExtension()
    {
        Set set = getCriticalExtensionOIDs();
        return set != null && !set.isEmpty();
    }

    public X509Attribute[] getAttributes()
    {
        ASN1Sequence asn1sequence = cert.getAcinfo().getAttributes();
        X509Attribute ax509attribute[] = new X509Attribute[asn1sequence.size()];
        for(int i = 0; i != asn1sequence.size(); i++)
            ax509attribute[i] = new X509Attribute((ASN1Encodable)asn1sequence.getObjectAt(i));

        return ax509attribute;
    }

    public X509Attribute[] getAttributes(String s)
    {
        ASN1Sequence asn1sequence = cert.getAcinfo().getAttributes();
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            X509Attribute x509attribute = new X509Attribute((ASN1Encodable)asn1sequence.getObjectAt(i));
            if(x509attribute.getOID().equals(s))
                arraylist.add(x509attribute);
        }

        if(arraylist.size() == 0)
            return null;
        else
            return (X509Attribute[])arraylist.toArray(new X509Attribute[arraylist.size()]);
    }

    public boolean equals(Object obj)
    {
        X509AttributeCertificate x509attributecertificate;
        if(obj == this)
            return true;
        if(!(obj instanceof X509AttributeCertificate))
            return false;
        x509attributecertificate = (X509AttributeCertificate)obj;
        byte abyte0[];
        byte abyte1[];
        abyte0 = getEncoded();
        abyte1 = x509attributecertificate.getEncoded();
        return Arrays.areEqual(abyte0, abyte1);
        IOException ioexception;
        ioexception;
        return false;
    }

    public int hashCode()
    {
        int i;
        byte abyte0[] = getEncoded();
        i = 0;
        for(int j = 0; j != abyte0.length; j++)
            i ^= (abyte0[j] & 0xff) << j % 4;

        return i;
        IOException ioexception;
        ioexception;
        return 0;
    }

    private AttributeCertificate cert;
    private Date notBefore;
    private Date notAfter;
}
