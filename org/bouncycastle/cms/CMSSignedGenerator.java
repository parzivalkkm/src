// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.RSAPrivateKey;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.AttributeCertificate;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509Store;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSUtils, SignerInformationStore

public class CMSSignedGenerator
{

    protected CMSSignedGenerator()
    {
        _certs = new ArrayList();
        _crls = new ArrayList();
        _signers = new ArrayList();
        _digests = new HashMap();
    }

    protected String getEncOID(PrivateKey privatekey, String s)
    {
        String s1 = null;
        if((privatekey instanceof RSAPrivateKey) || "RSA".equalsIgnoreCase(privatekey.getAlgorithm()))
            s1 = ENCRYPTION_RSA;
        else
        if((privatekey instanceof DSAPrivateKey) || "DSA".equalsIgnoreCase(privatekey.getAlgorithm()))
        {
            s1 = ENCRYPTION_DSA;
            if(!s.equals(DIGEST_SHA1))
                throw new IllegalArgumentException("can't mix DSA with anything but SHA1");
        } else
        if("ECDSA".equalsIgnoreCase(privatekey.getAlgorithm()) || "EC".equalsIgnoreCase(privatekey.getAlgorithm()))
        {
            s1 = (String)EC_ALGORITHMS.get(s);
            if(s1 == null)
                throw new IllegalArgumentException("can't mix ECDSA with anything but SHA family digests");
        } else
        if((privatekey instanceof GOST3410PrivateKey) || "GOST3410".equalsIgnoreCase(privatekey.getAlgorithm()))
            s1 = ENCRYPTION_GOST3410;
        else
        if("ECGOST3410".equalsIgnoreCase(privatekey.getAlgorithm()))
            s1 = ENCRYPTION_ECGOST3410;
        return s1;
    }

    protected AlgorithmIdentifier getEncAlgorithmIdentifier(String s)
    {
        if(NO_PARAMS.contains(s))
            return new AlgorithmIdentifier(new DERObjectIdentifier(s));
        else
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), new DERNull());
    }

    protected Map getBaseParameters(DERObjectIdentifier derobjectidentifier, AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        HashMap hashmap = new HashMap();
        hashmap.put("contentType", derobjectidentifier);
        hashmap.put("digestAlgID", algorithmidentifier);
        if(abyte0 != null)
            hashmap.put("digest", abyte0.clone());
        return hashmap;
    }

    protected ASN1Set getAttributeSet(AttributeTable attributetable)
    {
        if(attributetable != null)
            return new DERSet(attributetable.toASN1EncodableVector());
        else
            return null;
    }

    public void addCertificatesAndCRLs(CertStore certstore)
        throws CertStoreException, CMSException
    {
        _certs.addAll(CMSUtils.getCertificatesFromStore(certstore));
        _crls.addAll(CMSUtils.getCRLsFromStore(certstore));
    }

    public void addAttributeCertificates(X509Store x509store)
        throws CMSException
    {
        try
        {
            X509AttributeCertificate x509attributecertificate;
            for(Iterator iterator = x509store.getMatches(null).iterator(); iterator.hasNext(); _certs.add(new DERTaggedObject(false, 2, AttributeCertificate.getInstance(ASN1Object.fromByteArray(x509attributecertificate.getEncoded())))))
                x509attributecertificate = (X509AttributeCertificate)iterator.next();

        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw new CMSException("error processing attribute certs", illegalargumentexception);
        }
        catch(IOException ioexception)
        {
            throw new CMSException("error processing attribute certs", ioexception);
        }
    }

    public void addSigners(SignerInformationStore signerinformationstore)
    {
        for(Iterator iterator = signerinformationstore.getSigners().iterator(); iterator.hasNext(); _signers.add(iterator.next()));
    }

    public Map getGeneratedDigests()
    {
        return new HashMap(_digests);
    }

    public static final String DATA;
    public static final String DIGEST_SHA1;
    public static final String DIGEST_SHA224;
    public static final String DIGEST_SHA256;
    public static final String DIGEST_SHA384;
    public static final String DIGEST_SHA512;
    public static final String DIGEST_MD5;
    public static final String DIGEST_GOST3411;
    public static final String DIGEST_RIPEMD128;
    public static final String DIGEST_RIPEMD160;
    public static final String DIGEST_RIPEMD256;
    public static final String ENCRYPTION_RSA;
    public static final String ENCRYPTION_DSA;
    public static final String ENCRYPTION_ECDSA;
    public static final String ENCRYPTION_RSA_PSS;
    public static final String ENCRYPTION_GOST3410;
    public static final String ENCRYPTION_ECGOST3410;
    private static final String ENCRYPTION_ECDSA_WITH_SHA1;
    private static final String ENCRYPTION_ECDSA_WITH_SHA224;
    private static final String ENCRYPTION_ECDSA_WITH_SHA256;
    private static final String ENCRYPTION_ECDSA_WITH_SHA384;
    private static final String ENCRYPTION_ECDSA_WITH_SHA512;
    private static final Set NO_PARAMS;
    private static final Map EC_ALGORITHMS;
    protected List _certs;
    protected List _crls;
    protected List _signers;
    protected Map _digests;

    static 
    {
        DATA = PKCSObjectIdentifiers.data.getId();
        DIGEST_SHA1 = OIWObjectIdentifiers.idSHA1.getId();
        DIGEST_SHA224 = NISTObjectIdentifiers.id_sha224.getId();
        DIGEST_SHA256 = NISTObjectIdentifiers.id_sha256.getId();
        DIGEST_SHA384 = NISTObjectIdentifiers.id_sha384.getId();
        DIGEST_SHA512 = NISTObjectIdentifiers.id_sha512.getId();
        DIGEST_MD5 = PKCSObjectIdentifiers.md5.getId();
        DIGEST_GOST3411 = CryptoProObjectIdentifiers.gostR3411.getId();
        DIGEST_RIPEMD128 = TeleTrusTObjectIdentifiers.ripemd128.getId();
        DIGEST_RIPEMD160 = TeleTrusTObjectIdentifiers.ripemd160.getId();
        DIGEST_RIPEMD256 = TeleTrusTObjectIdentifiers.ripemd256.getId();
        ENCRYPTION_RSA = PKCSObjectIdentifiers.rsaEncryption.getId();
        ENCRYPTION_DSA = X9ObjectIdentifiers.id_dsa_with_sha1.getId();
        ENCRYPTION_ECDSA = X9ObjectIdentifiers.ecdsa_with_SHA1.getId();
        ENCRYPTION_RSA_PSS = PKCSObjectIdentifiers.id_RSASSA_PSS.getId();
        ENCRYPTION_GOST3410 = CryptoProObjectIdentifiers.gostR3410_94.getId();
        ENCRYPTION_ECGOST3410 = CryptoProObjectIdentifiers.gostR3410_2001.getId();
        ENCRYPTION_ECDSA_WITH_SHA1 = X9ObjectIdentifiers.ecdsa_with_SHA1.getId();
        ENCRYPTION_ECDSA_WITH_SHA224 = X9ObjectIdentifiers.ecdsa_with_SHA224.getId();
        ENCRYPTION_ECDSA_WITH_SHA256 = X9ObjectIdentifiers.ecdsa_with_SHA256.getId();
        ENCRYPTION_ECDSA_WITH_SHA384 = X9ObjectIdentifiers.ecdsa_with_SHA384.getId();
        ENCRYPTION_ECDSA_WITH_SHA512 = X9ObjectIdentifiers.ecdsa_with_SHA512.getId();
        NO_PARAMS = new HashSet();
        EC_ALGORITHMS = new HashMap();
        NO_PARAMS.add(ENCRYPTION_DSA);
        NO_PARAMS.add(ENCRYPTION_ECDSA);
        NO_PARAMS.add(ENCRYPTION_ECDSA_WITH_SHA1);
        NO_PARAMS.add(ENCRYPTION_ECDSA_WITH_SHA224);
        NO_PARAMS.add(ENCRYPTION_ECDSA_WITH_SHA256);
        NO_PARAMS.add(ENCRYPTION_ECDSA_WITH_SHA384);
        NO_PARAMS.add(ENCRYPTION_ECDSA_WITH_SHA512);
        EC_ALGORITHMS.put(DIGEST_SHA1, ENCRYPTION_ECDSA_WITH_SHA1);
        EC_ALGORITHMS.put(DIGEST_SHA224, ENCRYPTION_ECDSA_WITH_SHA224);
        EC_ALGORITHMS.put(DIGEST_SHA256, ENCRYPTION_ECDSA_WITH_SHA256);
        EC_ALGORITHMS.put(DIGEST_SHA384, ENCRYPTION_ECDSA_WITH_SHA384);
        EC_ALGORITHMS.put(DIGEST_SHA512, ENCRYPTION_ECDSA_WITH_SHA512);
    }
}
