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
import org.bouncycastle.asn1.misc.*;
import org.bouncycastle.asn1.util.ASN1Dump;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.encoders.Hex;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PKCS12BagAttributeCarrierImpl, JDKKeyFactory, X509SignatureUtil

public class X509CertificateObject extends X509Certificate
    implements PKCS12BagAttributeCarrier
{

    public X509CertificateObject(X509CertificateStructure x509certificatestructure)
        throws CertificateParsingException
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        c = x509certificatestructure;
        try
        {
            byte abyte0[] = getExtensionBytes("2.5.29.19");
            if(abyte0 != null)
                basicConstraints = BasicConstraints.getInstance(ASN1Object.fromByteArray(abyte0));
        }
        catch(Exception exception)
        {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + exception);
        }
        try
        {
            byte abyte1[] = getExtensionBytes("2.5.29.15");
            if(abyte1 != null)
            {
                DERBitString derbitstring = DERBitString.getInstance(ASN1Object.fromByteArray(abyte1));
                abyte1 = derbitstring.getBytes();
                int i = abyte1.length * 8 - derbitstring.getPadBits();
                keyUsage = new boolean[i >= 9 ? i : 9];
                for(int j = 0; j != i; j++)
                    keyUsage[j] = (abyte1[j / 8] & 128 >>> j % 8) != 0;

            } else
            {
                keyUsage = null;
            }
        }
        catch(Exception exception1)
        {
            throw new CertificateParsingException("cannot construct KeyUsage: " + exception1);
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
        if(date.getTime() > getNotAfter().getTime())
            throw new CertificateExpiredException("certificate expired on " + c.getEndDate().getTime());
        if(date.getTime() < getNotBefore().getTime())
            throw new CertificateNotYetValidException("certificate not valid till " + c.getStartDate().getTime());
        else
            return;
    }

    public int getVersion()
    {
        return c.getVersion();
    }

    public BigInteger getSerialNumber()
    {
        return c.getSerialNumber().getValue();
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

    public Principal getSubjectDN()
    {
        return new X509Principal(c.getSubject());
    }

    public X500Principal getSubjectX500Principal()
    {
        ByteArrayOutputStream bytearrayoutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(c.getSubject());
        return new X500Principal(bytearrayoutputstream.toByteArray());
        IOException ioexception;
        ioexception;
        throw new IllegalStateException("can't encode issuer DN");
    }

    public Date getNotBefore()
    {
        return c.getStartDate().getDate();
    }

    public Date getNotAfter()
    {
        return c.getEndDate().getDate();
    }

    public byte[] getTBSCertificate()
        throws CertificateEncodingException
    {
        ByteArrayOutputStream bytearrayoutputstream;
        DEROutputStream deroutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(c.getTBSCertificate());
        return bytearrayoutputstream.toByteArray();
        IOException ioexception;
        ioexception;
        throw new CertificateEncodingException(ioexception.toString());
    }

    public byte[] getSignature()
    {
        return c.getSignature().getBytes();
    }

    public String getSigAlgName()
    {
        Provider provider = Security.getProvider("BC");
        if(provider != null)
        {
            String s = provider.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if(s != null)
                return s;
        }
        Provider aprovider[] = Security.getProviders();
        for(int i = 0; i != aprovider.length; i++)
        {
            String s1 = aprovider[i].getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if(s1 != null)
                return s1;
        }

        return getSigAlgOID();
    }

    public String getSigAlgOID()
    {
        return c.getSignatureAlgorithm().getObjectId().getId();
    }

    public byte[] getSigAlgParams()
    {
        if(c.getSignatureAlgorithm().getParameters() != null)
            return c.getSignatureAlgorithm().getParameters().getDERObject().getDEREncoded();
        else
            return null;
    }

    public boolean[] getIssuerUniqueID()
    {
        DERBitString derbitstring = c.getTBSCertificate().getIssuerUniqueId();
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

    public boolean[] getSubjectUniqueID()
    {
        DERBitString derbitstring = c.getTBSCertificate().getSubjectUniqueId();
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

    public boolean[] getKeyUsage()
    {
        return keyUsage;
    }

    public List getExtendedKeyUsage()
        throws CertificateParsingException
    {
        byte abyte0[];
        abyte0 = getExtensionBytes("2.5.29.37");
        if(abyte0 == null)
            break MISSING_BLOCK_LABEL_92;
        ArrayList arraylist;
        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        arraylist = new ArrayList();
        for(int i = 0; i != asn1sequence.size(); i++)
            arraylist.add(((DERObjectIdentifier)asn1sequence.getObjectAt(i)).getId());

        return Collections.unmodifiableList(arraylist);
        Exception exception;
        exception;
        throw new CertificateParsingException("error processing extended key usage extension");
        return null;
    }

    public int getBasicConstraints()
    {
        if(basicConstraints != null)
        {
            if(basicConstraints.isCA())
            {
                if(basicConstraints.getPathLenConstraint() == null)
                    return 0x7fffffff;
                else
                    return basicConstraints.getPathLenConstraint().intValue();
            } else
            {
                return -1;
            }
        } else
        {
            return -1;
        }
    }

    public Set getCriticalExtensionOIDs()
    {
        if(getVersion() == 3)
        {
            HashSet hashset = new HashSet();
            X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
            if(x509extensions != null)
            {
                Enumeration enumeration = x509extensions.oids();
                do
                {
                    if(!enumeration.hasMoreElements())
                        break;
                    DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                    X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                    if(x509extension.isCritical())
                        hashset.add(derobjectidentifier.getId());
                } while(true);
                return hashset;
            }
        }
        return null;
    }

    private byte[] getExtensionBytes(String s)
    {
        X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
        if(x509extensions != null)
        {
            X509Extension x509extension = x509extensions.getExtension(new DERObjectIdentifier(s));
            if(x509extension != null)
                return x509extension.getValue().getOctets();
        }
        return null;
    }

    public byte[] getExtensionValue(String s)
    {
        X509Extension x509extension;
        X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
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

    public Set getNonCriticalExtensionOIDs()
    {
        if(getVersion() == 3)
        {
            HashSet hashset = new HashSet();
            X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
            if(x509extensions != null)
            {
                Enumeration enumeration = x509extensions.oids();
                do
                {
                    if(!enumeration.hasMoreElements())
                        break;
                    DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                    X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                    if(!x509extension.isCritical())
                        hashset.add(derobjectidentifier.getId());
                } while(true);
                return hashset;
            }
        }
        return null;
    }

    public boolean hasUnsupportedCriticalExtension()
    {
label0:
        {
            if(getVersion() != 3)
                break label0;
            X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
            if(x509extensions == null)
                break label0;
            Enumeration enumeration = x509extensions.oids();
            X509Extension x509extension;
            do
            {
                DERObjectIdentifier derobjectidentifier;
                do
                {
                    if(!enumeration.hasMoreElements())
                        break label0;
                    derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                } while(derobjectidentifier.getId().equals("2.5.29.15") || derobjectidentifier.getId().equals("2.5.29.19"));
                x509extension = x509extensions.getExtension(derobjectidentifier);
            } while(!x509extension.isCritical());
            return true;
        }
        return false;
    }

    public PublicKey getPublicKey()
    {
        return JDKKeyFactory.createPublicKeyFromPublicKeyInfo(c.getSubjectPublicKeyInfo());
    }

    public byte[] getEncoded()
        throws CertificateEncodingException
    {
        ByteArrayOutputStream bytearrayoutputstream;
        DEROutputStream deroutputstream;
        bytearrayoutputstream = new ByteArrayOutputStream();
        deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(c);
        return bytearrayoutputstream.toByteArray();
        IOException ioexception;
        ioexception;
        throw new CertificateEncodingException(ioexception.toString());
    }

    public boolean equals(Object obj)
    {
        Certificate certificate;
        if(obj == this)
            return true;
        if(!(obj instanceof Certificate))
            return false;
        certificate = (Certificate)obj;
        byte abyte0[];
        byte abyte1[];
        abyte0 = getEncoded();
        abyte1 = certificate.getEncoded();
        return Arrays.areEqual(abyte0, abyte1);
        CertificateEncodingException certificateencodingexception;
        certificateencodingexception;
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
        CertificateEncodingException certificateencodingexception;
        certificateencodingexception;
        return 0;
    }

    public void setBagAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        attrCarrier.setBagAttribute(derobjectidentifier, derencodable);
    }

    public DEREncodable getBagAttribute(DERObjectIdentifier derobjectidentifier)
    {
        return attrCarrier.getBagAttribute(derobjectidentifier);
    }

    public Enumeration getBagAttributeKeys()
    {
        return attrCarrier.getBagAttributeKeys();
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("  [0]         Version: ").append(getVersion()).append(s);
        stringbuffer.append("         SerialNumber: ").append(getSerialNumber()).append(s);
        stringbuffer.append("             IssuerDN: ").append(getIssuerDN()).append(s);
        stringbuffer.append("           Start Date: ").append(getNotBefore()).append(s);
        stringbuffer.append("           Final Date: ").append(getNotAfter()).append(s);
        stringbuffer.append("            SubjectDN: ").append(getSubjectDN()).append(s);
        stringbuffer.append("           Public Key: ").append(getPublicKey()).append(s);
        stringbuffer.append("  Signature Algorithm: ").append(getSigAlgName()).append(s);
        byte abyte0[] = getSignature();
        stringbuffer.append("            Signature: ").append(new String(Hex.encode(abyte0, 0, 20))).append(s);
        for(int i = 20; i < abyte0.length; i += 20)
            if(i < abyte0.length - 20)
                stringbuffer.append("                       ").append(new String(Hex.encode(abyte0, i, 20))).append(s);
            else
                stringbuffer.append("                       ").append(new String(Hex.encode(abyte0, i, abyte0.length - i))).append(s);

        X509Extensions x509extensions = c.getTBSCertificate().getExtensions();
        if(x509extensions != null)
        {
            Enumeration enumeration = x509extensions.oids();
            if(enumeration.hasMoreElements())
                stringbuffer.append("       Extensions: \n");
            while(enumeration.hasMoreElements()) 
            {
                DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                if(x509extension.getValue() != null)
                {
                    byte abyte1[] = x509extension.getValue().getOctets();
                    ASN1InputStream asn1inputstream = new ASN1InputStream(abyte1);
                    stringbuffer.append("                       critical(").append(x509extension.isCritical()).append(") ");
                    try
                    {
                        if(derobjectidentifier.equals(X509Extensions.BasicConstraints))
                            stringbuffer.append(new BasicConstraints((ASN1Sequence)asn1inputstream.readObject())).append(s);
                        else
                        if(derobjectidentifier.equals(X509Extensions.KeyUsage))
                            stringbuffer.append(new KeyUsage((DERBitString)asn1inputstream.readObject())).append(s);
                        else
                        if(derobjectidentifier.equals(MiscObjectIdentifiers.netscapeCertType))
                            stringbuffer.append(new NetscapeCertType((DERBitString)asn1inputstream.readObject())).append(s);
                        else
                        if(derobjectidentifier.equals(MiscObjectIdentifiers.netscapeRevocationURL))
                            stringbuffer.append(new NetscapeRevocationURL((DERIA5String)asn1inputstream.readObject())).append(s);
                        else
                        if(derobjectidentifier.equals(MiscObjectIdentifiers.verisignCzagExtension))
                        {
                            stringbuffer.append(new VerisignCzagExtension((DERIA5String)asn1inputstream.readObject())).append(s);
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
        return stringbuffer.toString();
    }

    public final void verify(PublicKey publickey)
        throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException
    {
        String s = X509SignatureUtil.getSignatureName(c.getSignatureAlgorithm());
        Signature signature;
        try
        {
            signature = Signature.getInstance(s, "BC");
        }
        catch(Exception exception)
        {
            signature = Signature.getInstance(s);
        }
        checkSignature(publickey, signature);
    }

    public final void verify(PublicKey publickey, String s)
        throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException
    {
        String s1 = X509SignatureUtil.getSignatureName(c.getSignatureAlgorithm());
        Signature signature = Signature.getInstance(s1, s);
        checkSignature(publickey, signature);
    }

    private void checkSignature(PublicKey publickey, Signature signature)
        throws CertificateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        if(!c.getSignatureAlgorithm().equals(c.getTBSCertificate().getSignature()))
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        DEREncodable derencodable = c.getSignatureAlgorithm().getParameters();
        X509SignatureUtil.setSignatureParameters(signature, derencodable);
        signature.initVerify(publickey);
        signature.update(getTBSCertificate());
        if(!signature.verify(getSignature()))
            throw new InvalidKeyException("Public key presented not for certificate signature");
        else
            return;
    }

    private X509CertificateStructure c;
    private BasicConstraints basicConstraints;
    private boolean keyUsage[];
    private PKCS12BagAttributeCarrier attrCarrier;
}
