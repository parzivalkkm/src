// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.security.*;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.*;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.kisa.KISAObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.PrincipalUtil;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSPBEKey, CMSEnvelopedHelper

public class CMSEnvelopedGenerator
{
    protected class RecipientInf
    {

        RecipientInfo toRecipientInfo(SecretKey secretkey, String s)
            throws IOException, GeneralSecurityException
        {
            if(pubKey != null)
            {
                Cipher cipher3 = CMSEnvelopedGenerator.HELPER.createAsymmetricCipher(keyEncAlg.getObjectId().getId(), s);
                DEROctetString deroctetstring;
                try
                {
                    cipher3.init(3, pubKey);
                    deroctetstring = new DEROctetString(cipher3.wrap(secretkey));
                }
                catch(GeneralSecurityException generalsecurityexception)
                {
                    cipher3.init(1, pubKey);
                    deroctetstring = new DEROctetString(cipher3.doFinal(secretkey.getEncoded()));
                }
                catch(IllegalStateException illegalstateexception)
                {
                    cipher3.init(1, pubKey);
                    deroctetstring = new DEROctetString(cipher3.doFinal(secretkey.getEncoded()));
                }
                catch(UnsupportedOperationException unsupportedoperationexception)
                {
                    cipher3.init(1, secretkey);
                    deroctetstring = new DEROctetString(cipher3.doFinal(secretkey.getEncoded()));
                }
                if(cert != null)
                {
                    ASN1InputStream asn1inputstream = new ASN1InputStream(cert.getTBSCertificate());
                    TBSCertificateStructure tbscertificatestructure = TBSCertificateStructure.getInstance(asn1inputstream.readObject());
                    IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(tbscertificatestructure.getIssuer(), tbscertificatestructure.getSerialNumber().getValue());
                    return new RecipientInfo(new KeyTransRecipientInfo(new RecipientIdentifier(issuerandserialnumber), keyEncAlg, deroctetstring));
                } else
                {
                    return new RecipientInfo(new KeyTransRecipientInfo(new RecipientIdentifier(subKeyId), keyEncAlg, deroctetstring));
                }
            }
            if(originator != null)
            {
                Cipher cipher = CMSEnvelopedGenerator.HELPER.createAsymmetricCipher(DERObjectIdentifier.getInstance(ASN1Sequence.getInstance(keyEncAlg.getParameters()).getObjectAt(0)).getId(), s);
                cipher.init(3, secKey);
                DEROctetString deroctetstring1 = new DEROctetString(cipher.wrap(secretkey));
                RecipientEncryptedKey recipientencryptedkey = new RecipientEncryptedKey(new KeyAgreeRecipientIdentifier(new IssuerAndSerialNumber(PrincipalUtil.getIssuerX509Principal(cert), cert.getSerialNumber())), deroctetstring1);
                return new RecipientInfo(new KeyAgreeRecipientInfo(originator, ukm, keyEncAlg, new DERSequence(recipientencryptedkey)));
            }
            if(derivationAlg != null)
            {
                Cipher cipher1 = CMSEnvelopedGenerator.HELPER.createAsymmetricCipher(CMSEnvelopedGenerator.HELPER.getRFC3211WrapperName(secKey.getAlgorithm()), s);
                cipher1.init(3, secKey);
                DEROctetString deroctetstring2 = new DEROctetString(cipher1.wrap(secretkey));
                ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                asn1encodablevector.add(new DERObjectIdentifier(secKey.getAlgorithm()));
                asn1encodablevector.add(new DEROctetString(cipher1.getIV()));
                keyEncAlg = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_alg_PWRI_KEK, new DERSequence(asn1encodablevector));
                return new RecipientInfo(new PasswordRecipientInfo(derivationAlg, keyEncAlg, deroctetstring2));
            } else
            {
                Cipher cipher2 = CMSEnvelopedGenerator.HELPER.createAsymmetricCipher(keyEncAlg.getObjectId().getId(), s);
                cipher2.init(3, secKey);
                DEROctetString deroctetstring3 = new DEROctetString(cipher2.wrap(secretkey));
                return new RecipientInfo(new KEKRecipientInfo(secKeyId, keyEncAlg, deroctetstring3));
            }
        }

        X509Certificate cert;
        AlgorithmIdentifier keyEncAlg;
        PublicKey pubKey;
        ASN1OctetString subKeyId;
        SecretKey secKey;
        KEKIdentifier secKeyId;
        OriginatorIdentifierOrKey originator;
        ASN1OctetString ukm;
        AlgorithmIdentifier derivationAlg;

        RecipientInf(X509Certificate x509certificate)
        {
            cert = x509certificate;
            pubKey = x509certificate.getPublicKey();
            try
            {
                TBSCertificateStructure tbscertificatestructure = TBSCertificateStructure.getInstance(ASN1Object.fromByteArray(x509certificate.getTBSCertificate()));
                SubjectPublicKeyInfo subjectpublickeyinfo = tbscertificatestructure.getSubjectPublicKeyInfo();
                keyEncAlg = subjectpublickeyinfo.getAlgorithmId();
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("can't extract key algorithm from this cert");
            }
            catch(CertificateEncodingException certificateencodingexception)
            {
                throw new IllegalArgumentException("can't extract tbs structure from this cert");
            }
        }

        RecipientInf(PublicKey publickey, ASN1OctetString asn1octetstring)
        {
            pubKey = publickey;
            subKeyId = asn1octetstring;
            try
            {
                SubjectPublicKeyInfo subjectpublickeyinfo = SubjectPublicKeyInfo.getInstance(ASN1Object.fromByteArray(publickey.getEncoded()));
                keyEncAlg = subjectpublickeyinfo.getAlgorithmId();
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("can't extract key algorithm from this key");
            }
        }

        RecipientInf(SecretKey secretkey, KEKIdentifier kekidentifier)
        {
            secKey = secretkey;
            secKeyId = kekidentifier;
            if(secretkey.getAlgorithm().startsWith("DES"))
                keyEncAlg = new AlgorithmIdentifier(new DERObjectIdentifier("1.2.840.113549.1.9.16.3.6"), new DERNull());
            else
            if(secretkey.getAlgorithm().startsWith("RC2"))
                keyEncAlg = new AlgorithmIdentifier(new DERObjectIdentifier("1.2.840.113549.1.9.16.3.7"), new DERInteger(58));
            else
            if(secretkey.getAlgorithm().startsWith("AES"))
            {
                int i = secretkey.getEncoded().length * 8;
                DERObjectIdentifier derobjectidentifier;
                if(i == 128)
                    derobjectidentifier = NISTObjectIdentifiers.id_aes128_wrap;
                else
                if(i == 192)
                    derobjectidentifier = NISTObjectIdentifiers.id_aes192_wrap;
                else
                if(i == 256)
                    derobjectidentifier = NISTObjectIdentifiers.id_aes256_wrap;
                else
                    throw new IllegalArgumentException("illegal keysize in AES");
                keyEncAlg = new AlgorithmIdentifier(derobjectidentifier);
            } else
            if(secretkey.getAlgorithm().startsWith("SEED"))
                keyEncAlg = new AlgorithmIdentifier(KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap);
            else
            if(secretkey.getAlgorithm().startsWith("Camellia"))
            {
                int j = secretkey.getEncoded().length * 8;
                DERObjectIdentifier derobjectidentifier1;
                if(j == 128)
                    derobjectidentifier1 = NTTObjectIdentifiers.id_camellia128_wrap;
                else
                if(j == 192)
                    derobjectidentifier1 = NTTObjectIdentifiers.id_camellia192_wrap;
                else
                if(j == 256)
                    derobjectidentifier1 = NTTObjectIdentifiers.id_camellia256_wrap;
                else
                    throw new IllegalArgumentException("illegal keysize in Camellia");
                keyEncAlg = new AlgorithmIdentifier(derobjectidentifier1);
            } else
            {
                throw new IllegalArgumentException("unknown algorithm");
            }
        }

        public RecipientInf(SecretKey secretkey, String s, String s1, OriginatorIdentifierOrKey originatoridentifierorkey, X509Certificate x509certificate)
        {
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            asn1encodablevector.add(new DERObjectIdentifier(s1));
            asn1encodablevector.add(DERNull.INSTANCE);
            secKey = secretkey;
            keyEncAlg = new AlgorithmIdentifier(new DERObjectIdentifier(s), new DERSequence(asn1encodablevector));
            originator = originatoridentifierorkey;
            cert = x509certificate;
        }

        public RecipientInf(SecretKey secretkey, AlgorithmIdentifier algorithmidentifier)
        {
            secKey = secretkey;
            derivationAlg = algorithmidentifier;
        }
    }


    public CMSEnvelopedGenerator()
    {
        recipientInfs = new ArrayList();
        rand = new SecureRandom();
    }

    public void addKeyTransRecipient(X509Certificate x509certificate)
        throws IllegalArgumentException
    {
        recipientInfs.add(new RecipientInf(x509certificate));
    }

    public void addKeyTransRecipient(PublicKey publickey, byte abyte0[])
        throws IllegalArgumentException
    {
        recipientInfs.add(new RecipientInf(publickey, new DEROctetString(abyte0)));
    }

    public void addKEKRecipient(SecretKey secretkey, byte abyte0[])
    {
        recipientInfs.add(new RecipientInf(secretkey, new KEKIdentifier(abyte0, null, null)));
    }

    public void addPasswordRecipient(CMSPBEKey cmspbekey, String s)
    {
        PBKDF2Params pbkdf2params = new PBKDF2Params(cmspbekey.getSalt(), cmspbekey.getIterationCount());
        recipientInfs.add(new RecipientInf(new SecretKeySpec(cmspbekey.getEncoded(s), s), new AlgorithmIdentifier(PKCSObjectIdentifiers.id_PBKDF2, pbkdf2params)));
    }

    public void addKeyAgreementRecipient(String s, PrivateKey privatekey, PublicKey publickey, X509Certificate x509certificate, String s1, String s2)
        throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException
    {
        KeyAgreement keyagreement = KeyAgreement.getInstance(s, s2);
        keyagreement.init(privatekey);
        keyagreement.doPhase(x509certificate.getPublicKey(), true);
        try
        {
            SubjectPublicKeyInfo subjectpublickeyinfo = SubjectPublicKeyInfo.getInstance(ASN1Object.fromByteArray(publickey.getEncoded()));
            OriginatorIdentifierOrKey originatoridentifierorkey = new OriginatorIdentifierOrKey(new OriginatorPublicKey(new AlgorithmIdentifier(subjectpublickeyinfo.getAlgorithmId().getObjectId(), new DERNull()), subjectpublickeyinfo.getPublicKeyData().getBytes()));
            recipientInfs.add(new RecipientInf(keyagreement.generateSecret(s1), s, s1, originatoridentifierorkey, x509certificate));
        }
        catch(IOException ioexception)
        {
            throw new InvalidKeyException("cannot extract originator public key: " + ioexception);
        }
    }

    protected AlgorithmIdentifier getAlgorithmIdentifier(String s, AlgorithmParameters algorithmparameters)
        throws IOException
    {
        Object obj;
        if(algorithmparameters != null)
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(algorithmparameters.getEncoded("ASN.1"));
            obj = asn1inputstream.readObject();
        } else
        {
            obj = new DERNull();
        }
        AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier(s), ((org.bouncycastle.asn1.DEREncodable) (obj)));
        return algorithmidentifier;
    }

    protected AlgorithmParameters generateParameters(String s, SecretKey secretkey, String s1)
        throws NoSuchProviderException, CMSException
    {
        AlgorithmParameterGenerator algorithmparametergenerator;
        algorithmparametergenerator = AlgorithmParameterGenerator.getInstance(s, s1);
        if(s.equals(RC2_CBC))
        {
            byte abyte0[] = new byte[8];
            rand.setSeed(System.currentTimeMillis());
            rand.nextBytes(abyte0);
            try
            {
                algorithmparametergenerator.init(new RC2ParameterSpec(secretkey.getEncoded().length * 8, abyte0));
            }
            catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception)
            {
                throw new CMSException("parameters generation error: " + invalidalgorithmparameterexception, invalidalgorithmparameterexception);
            }
        }
        return algorithmparametergenerator.generateParameters();
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        return null;
    }

    public static final String DES_EDE3_CBC;
    public static final String RC2_CBC;
    public static final String IDEA_CBC = "1.3.6.1.4.1.188.7.1.1.2";
    public static final String CAST5_CBC = "1.2.840.113533.7.66.10";
    public static final String AES128_CBC;
    public static final String AES192_CBC;
    public static final String AES256_CBC;
    public static final String CAMELLIA128_CBC;
    public static final String CAMELLIA192_CBC;
    public static final String CAMELLIA256_CBC;
    public static final String SEED_CBC;
    public static final String DES_EDE3_WRAP;
    public static final String AES128_WRAP;
    public static final String AES192_WRAP;
    public static final String AES256_WRAP;
    public static final String CAMELLIA128_WRAP;
    public static final String CAMELLIA192_WRAP;
    public static final String CAMELLIA256_WRAP;
    public static final String SEED_WRAP;
    public static final String ECDH_SHA1KDF;
    private static final CMSEnvelopedHelper HELPER;
    List recipientInfs;
    SecureRandom rand;

    static 
    {
        DES_EDE3_CBC = PKCSObjectIdentifiers.des_EDE3_CBC.getId();
        RC2_CBC = PKCSObjectIdentifiers.RC2_CBC.getId();
        AES128_CBC = NISTObjectIdentifiers.id_aes128_CBC.getId();
        AES192_CBC = NISTObjectIdentifiers.id_aes192_CBC.getId();
        AES256_CBC = NISTObjectIdentifiers.id_aes256_CBC.getId();
        CAMELLIA128_CBC = NTTObjectIdentifiers.id_camellia128_cbc.getId();
        CAMELLIA192_CBC = NTTObjectIdentifiers.id_camellia192_cbc.getId();
        CAMELLIA256_CBC = NTTObjectIdentifiers.id_camellia256_cbc.getId();
        SEED_CBC = KISAObjectIdentifiers.id_seedCBC.getId();
        DES_EDE3_WRAP = PKCSObjectIdentifiers.id_alg_CMS3DESwrap.getId();
        AES128_WRAP = NISTObjectIdentifiers.id_aes128_wrap.getId();
        AES192_WRAP = NISTObjectIdentifiers.id_aes192_wrap.getId();
        AES256_WRAP = NISTObjectIdentifiers.id_aes256_wrap.getId();
        CAMELLIA128_WRAP = NTTObjectIdentifiers.id_camellia128_wrap.getId();
        CAMELLIA192_WRAP = NTTObjectIdentifiers.id_camellia192_wrap.getId();
        CAMELLIA256_WRAP = NTTObjectIdentifiers.id_camellia256_wrap.getId();
        SEED_WRAP = KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap.getId();
        ECDH_SHA1KDF = X9ObjectIdentifiers.dhSinglePass_stdDH_sha1kdf_scheme.getId();
        HELPER = CMSEnvelopedHelper.INSTANCE;
    }

}
