// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.security.*;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException, CMSEnvelopedGenerator

class CMSEnvelopedHelper
{

    CMSEnvelopedHelper()
    {
    }

    private String getAsymmetricEncryptionAlgName(String s)
    {
        if(PKCSObjectIdentifiers.rsaEncryption.getId().equals(s))
            return "RSA/ECB/PKCS1Padding";
        else
            return s;
    }

    Cipher createAsymmetricCipher(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException
    {
        return createCipher(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        return createCipher(getAsymmetricEncryptionAlgName(s), s1);
    }

    KeyGenerator createSymmetricKeyGenerator(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        return createKeyGenerator(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String s2 = (String)BASE_CIPHER_NAMES.get(s);
        if(s2 != null)
            return createKeyGenerator(s2, s1);
        break MISSING_BLOCK_LABEL_40;
        NoSuchAlgorithmException nosuchalgorithmexception1;
        nosuchalgorithmexception1;
        if(s1 != null)
            return createSymmetricKeyGenerator(s, null);
        else
            throw nosuchalgorithmexception;
    }

    AlgorithmParameters createAlgorithmParameters(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        return createAlgorithmParams(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String s2 = (String)BASE_CIPHER_NAMES.get(s);
        if(s2 != null)
            return createAlgorithmParams(s2, s1);
        break MISSING_BLOCK_LABEL_40;
        NoSuchAlgorithmException nosuchalgorithmexception1;
        nosuchalgorithmexception1;
        throw nosuchalgorithmexception;
    }

    String getRFC3211WrapperName(String s)
    {
        String s1 = (String)BASE_CIPHER_NAMES.get(s);
        if(s1 == null)
            throw new IllegalArgumentException("no name for " + s);
        else
            return s1 + "RFC3211Wrap";
    }

    int getKeySize(String s)
    {
        Integer integer = (Integer)KEYSIZES.get(s);
        if(integer == null)
            throw new IllegalArgumentException("no keysize for " + s);
        else
            return integer.intValue();
    }

    private Cipher createCipher(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException, NoSuchPaddingException
    {
        if(s1 != null)
            return Cipher.getInstance(s, s1);
        else
            return Cipher.getInstance(s);
    }

    private AlgorithmParameters createAlgorithmParams(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        if(s1 != null)
            return AlgorithmParameters.getInstance(s, s1);
        else
            return AlgorithmParameters.getInstance(s);
    }

    private KeyGenerator createKeyGenerator(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        if(s1 != null)
            return KeyGenerator.getInstance(s, s1);
        else
            return KeyGenerator.getInstance(s);
    }

    Cipher getSymmetricCipher(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException, NoSuchPaddingException
    {
        return createCipher(s, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String s2 = (String)CIPHER_ALG_NAMES.get(s);
        return createCipher(s2, s1);
        NoSuchAlgorithmException nosuchalgorithmexception1;
        nosuchalgorithmexception1;
        if(s1 != null)
            return getSymmetricCipher(s, null);
        else
            throw nosuchalgorithmexception;
    }

    AlgorithmParameters getEncryptionAlgorithmParameters(String s, byte abyte0[], String s1)
        throws CMSException, NoSuchProviderException
    {
        if(abyte0 == null)
            return null;
        AlgorithmParameters algorithmparameters;
        algorithmparameters = createAlgorithmParameters(s, s1);
        algorithmparameters.init(abyte0, "ASN.1");
        return algorithmparameters;
        Object obj;
        obj;
        throw new CMSException("can't find parameters for algorithm", ((Exception) (obj)));
        obj;
        throw new CMSException("can't find parse parameters", ((Exception) (obj)));
    }

    String getSymmetricCipherName(String s)
    {
        String s1 = (String)BASE_CIPHER_NAMES.get(s);
        if(s1 != null)
            return s1;
        else
            return s;
    }

    static final CMSEnvelopedHelper INSTANCE = new CMSEnvelopedHelper();
    private static final Map KEYSIZES;
    private static final Map BASE_CIPHER_NAMES;
    private static final Map CIPHER_ALG_NAMES;

    static 
    {
        KEYSIZES = new HashMap();
        BASE_CIPHER_NAMES = new HashMap();
        CIPHER_ALG_NAMES = new HashMap();
        KEYSIZES.put(CMSEnvelopedGenerator.DES_EDE3_CBC, new Integer(192));
        KEYSIZES.put(CMSEnvelopedGenerator.AES128_CBC, new Integer(128));
        KEYSIZES.put(CMSEnvelopedGenerator.AES192_CBC, new Integer(192));
        KEYSIZES.put(CMSEnvelopedGenerator.AES256_CBC, new Integer(256));
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.DES_EDE3_CBC, "DESEDE");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES128_CBC, "AES");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES192_CBC, "AES");
        BASE_CIPHER_NAMES.put(CMSEnvelopedGenerator.AES256_CBC, "AES");
        CIPHER_ALG_NAMES.put(CMSEnvelopedGenerator.DES_EDE3_CBC, "DESEDE/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(CMSEnvelopedGenerator.AES128_CBC, "AES/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(CMSEnvelopedGenerator.AES192_CBC, "AES/CBC/PKCS5Padding");
        CIPHER_ALG_NAMES.put(CMSEnvelopedGenerator.AES256_CBC, "AES/CBC/PKCS5Padding");
    }
}
