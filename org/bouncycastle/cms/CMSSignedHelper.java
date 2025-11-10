// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.x509.*;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSSignedDataGenerator

class CMSSignedHelper
{

    CMSSignedHelper()
    {
    }

    String getDigestAlgName(String s)
    {
        String s1 = (String)digestAlgs.get(s);
        if(s1 != null)
            return s1;
        else
            return s;
    }

    String[] getDigestAliases(String s)
    {
        String as[] = (String[])digestAliases.get(s);
        if(as != null)
            return as;
        else
            return new String[0];
    }

    String getEncryptionAlgName(String s)
    {
        String s1 = (String)encryptionAlgs.get(s);
        if(s1 != null)
            return s1;
        else
            return s;
    }

    MessageDigest getDigestInstance(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        return createDigestInstance(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String as[];
        int i;
        as = getDigestAliases(s);
        i = 0;
_L2:
        if(i == as.length)
            break; /* Loop/switch isn't completed */
        return createDigestInstance(as[i], s1);
        NoSuchAlgorithmException nosuchalgorithmexception1;
        nosuchalgorithmexception1;
        i++;
        if(true) goto _L2; else goto _L1
_L1:
        if(s1 != null)
            return getDigestInstance(s, null);
        else
            throw nosuchalgorithmexception;
    }

    private MessageDigest createDigestInstance(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException
    {
        if(s1 != null)
            return MessageDigest.getInstance(s, s1);
        else
            return MessageDigest.getInstance(s);
    }

    Signature getSignatureInstance(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        if(s1 != null)
            return Signature.getInstance(s, s1);
        else
            return Signature.getInstance(s);
    }

    X509Store createAttributeStore(String s, String s1, ASN1Set asn1set)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        ArrayList arraylist;
        arraylist = new ArrayList();
        if(asn1set != null)
        {
            for(Enumeration enumeration = asn1set.getObjects(); enumeration.hasMoreElements();)
                try
                {
                    DERObject derobject = ((DEREncodable)enumeration.nextElement()).getDERObject();
                    if(derobject instanceof ASN1TaggedObject)
                    {
                        ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)derobject;
                        if(asn1taggedobject.getTagNo() == 2)
                            arraylist.add(new X509V2AttributeCertificate(ASN1Sequence.getInstance(asn1taggedobject, false).getEncoded()));
                    }
                }
                catch(IOException ioexception)
                {
                    throw new CMSException("can't re-encode attribute certificate!", ioexception);
                }

        }
        return X509Store.getInstance("AttributeCertificate/" + s, new X509CollectionStoreParameters(arraylist), s1);
        IllegalArgumentException illegalargumentexception;
        illegalargumentexception;
        throw new CMSException("can't setup the X509Store", illegalargumentexception);
    }

    X509Store createCertificateStore(String s, String s1, ASN1Set asn1set)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        ArrayList arraylist;
        arraylist = new ArrayList();
        if(asn1set != null)
            addCertsFromSet(arraylist, asn1set, s1);
        return X509Store.getInstance("Certificate/" + s, new X509CollectionStoreParameters(arraylist), s1);
        IllegalArgumentException illegalargumentexception;
        illegalargumentexception;
        throw new CMSException("can't setup the X509Store", illegalargumentexception);
    }

    X509Store createCRLsStore(String s, String s1, ASN1Set asn1set)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        ArrayList arraylist;
        arraylist = new ArrayList();
        if(asn1set != null)
            addCRLsFromSet(arraylist, asn1set, s1);
        return X509Store.getInstance("CRL/" + s, new X509CollectionStoreParameters(arraylist), s1);
        IllegalArgumentException illegalargumentexception;
        illegalargumentexception;
        throw new CMSException("can't setup the X509Store", illegalargumentexception);
    }

    CertStore createCertStore(String s, String s1, ASN1Set asn1set, ASN1Set asn1set1)
        throws NoSuchProviderException, CMSException, NoSuchAlgorithmException
    {
        ArrayList arraylist;
        arraylist = new ArrayList();
        if(asn1set != null)
            addCertsFromSet(arraylist, asn1set, s1);
        if(asn1set1 != null)
            addCRLsFromSet(arraylist, asn1set1, s1);
        if(s1 != null)
            return CertStore.getInstance(s, new CollectionCertStoreParameters(arraylist), s1);
        return CertStore.getInstance(s, new CollectionCertStoreParameters(arraylist));
        InvalidAlgorithmParameterException invalidalgorithmparameterexception;
        invalidalgorithmparameterexception;
        throw new CMSException("can't setup the CertStore", invalidalgorithmparameterexception);
    }

    private void addCertsFromSet(List list, ASN1Set asn1set, String s)
        throws NoSuchProviderException, CMSException
    {
        CertificateFactory certificatefactory;
        try
        {
            if(s != null)
                certificatefactory = CertificateFactory.getInstance("X.509", s);
            else
                certificatefactory = CertificateFactory.getInstance("X.509");
        }
        catch(CertificateException certificateexception)
        {
            throw new CMSException("can't get certificate factory.", certificateexception);
        }
        for(Enumeration enumeration = asn1set.getObjects(); enumeration.hasMoreElements();)
            try
            {
                DERObject derobject = ((DEREncodable)enumeration.nextElement()).getDERObject();
                if(derobject instanceof ASN1Sequence)
                    list.add(certificatefactory.generateCertificate(new ByteArrayInputStream(derobject.getEncoded())));
            }
            catch(IOException ioexception)
            {
                throw new CMSException("can't re-encode certificate!", ioexception);
            }
            catch(CertificateException certificateexception1)
            {
                throw new CMSException("can't re-encode certificate!", certificateexception1);
            }

    }

    private void addCRLsFromSet(List list, ASN1Set asn1set, String s)
        throws NoSuchProviderException, CMSException
    {
        CertificateFactory certificatefactory;
        try
        {
            if(s != null)
                certificatefactory = CertificateFactory.getInstance("X.509", s);
            else
                certificatefactory = CertificateFactory.getInstance("X.509");
        }
        catch(CertificateException certificateexception)
        {
            throw new CMSException("can't get certificate factory.", certificateexception);
        }
        for(Enumeration enumeration = asn1set.getObjects(); enumeration.hasMoreElements();)
            try
            {
                DERObject derobject = ((DEREncodable)enumeration.nextElement()).getDERObject();
                list.add(certificatefactory.generateCRL(new ByteArrayInputStream(derobject.getEncoded())));
            }
            catch(IOException ioexception)
            {
                throw new CMSException("can't re-encode CRL!", ioexception);
            }
            catch(CRLException crlexception)
            {
                throw new CMSException("can't re-encode CRL!", crlexception);
            }

    }

    private boolean anyCertHasTypeOther()
    {
        return false;
    }

    private boolean anyCertHasV1Attribute()
    {
        return false;
    }

    private boolean anyCertHasV2Attribute()
    {
        return false;
    }

    private boolean anyCrlHasTypeOther()
    {
        return false;
    }

    static final CMSSignedHelper INSTANCE = new CMSSignedHelper();
    private static final Map encryptionAlgs;
    private static final Map digestAlgs;
    private static final Map digestAliases;

    static 
    {
        encryptionAlgs = new HashMap();
        digestAlgs = new HashMap();
        digestAliases = new HashMap();
        encryptionAlgs.put(X9ObjectIdentifiers.id_dsa_with_sha1.getId(), "DSA");
        encryptionAlgs.put(X9ObjectIdentifiers.id_dsa.getId(), "DSA");
        encryptionAlgs.put(OIWObjectIdentifiers.dsaWithSHA1.getId(), "DSA");
        encryptionAlgs.put(PKCSObjectIdentifiers.rsaEncryption.getId(), "RSA");
        encryptionAlgs.put(PKCSObjectIdentifiers.sha1WithRSAEncryption.getId(), "RSA");
        encryptionAlgs.put(OIWObjectIdentifiers.sha1WithRSA.getId(), "RSA");
        encryptionAlgs.put("1.3.36.3.3.1", "RSA");
        encryptionAlgs.put(X509ObjectIdentifiers.id_ea_rsa.getId(), "RSA");
        encryptionAlgs.put(CMSSignedDataGenerator.ENCRYPTION_ECDSA, "ECDSA");
        encryptionAlgs.put(X9ObjectIdentifiers.ecdsa_with_SHA2.getId(), "ECDSA");
        encryptionAlgs.put(X9ObjectIdentifiers.ecdsa_with_SHA224.getId(), "ECDSA");
        encryptionAlgs.put(X9ObjectIdentifiers.ecdsa_with_SHA256.getId(), "ECDSA");
        encryptionAlgs.put(X9ObjectIdentifiers.ecdsa_with_SHA384.getId(), "ECDSA");
        encryptionAlgs.put(X9ObjectIdentifiers.ecdsa_with_SHA512.getId(), "ECDSA");
        encryptionAlgs.put(CMSSignedDataGenerator.ENCRYPTION_RSA_PSS, "RSAandMGF1");
        encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3410_94.getId(), "GOST3410");
        encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3410_2001.getId(), "ECGOST3410");
        encryptionAlgs.put("1.3.6.1.4.1.5849.1.6.2", "ECGOST3410");
        encryptionAlgs.put("1.3.6.1.4.1.5849.1.1.5", "GOST3410");
        digestAlgs.put(PKCSObjectIdentifiers.md5.getId(), "MD5");
        digestAlgs.put(OIWObjectIdentifiers.idSHA1.getId(), "SHA1");
        digestAlgs.put(NISTObjectIdentifiers.id_sha224.getId(), "SHA224");
        digestAlgs.put(NISTObjectIdentifiers.id_sha256.getId(), "SHA256");
        digestAlgs.put(NISTObjectIdentifiers.id_sha384.getId(), "SHA384");
        digestAlgs.put(NISTObjectIdentifiers.id_sha512.getId(), "SHA512");
        digestAlgs.put(PKCSObjectIdentifiers.sha1WithRSAEncryption.getId(), "SHA1");
        digestAlgs.put(PKCSObjectIdentifiers.sha224WithRSAEncryption.getId(), "SHA224");
        digestAlgs.put(PKCSObjectIdentifiers.sha256WithRSAEncryption.getId(), "SHA256");
        digestAlgs.put(PKCSObjectIdentifiers.sha384WithRSAEncryption.getId(), "SHA384");
        digestAlgs.put(PKCSObjectIdentifiers.sha512WithRSAEncryption.getId(), "SHA512");
        digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd128.getId(), "RIPEMD128");
        digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd160.getId(), "RIPEMD160");
        digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd256.getId(), "RIPEMD256");
        digestAlgs.put(CryptoProObjectIdentifiers.gostR3411.getId(), "GOST3411");
        digestAlgs.put("1.3.6.1.4.1.5849.1.2.1", "GOST3411");
        digestAliases.put("SHA1", new String[] {
            "SHA-1"
        });
        digestAliases.put("SHA224", new String[] {
            "SHA-224"
        });
        digestAliases.put("SHA256", new String[] {
            "SHA-256"
        });
        digestAliases.put("SHA384", new String[] {
            "SHA-384"
        });
        digestAliases.put("SHA512", new String[] {
            "SHA-512"
        });
    }
}
