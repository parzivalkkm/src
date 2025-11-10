// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.lang.reflect.Constructor;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PBE, JCEPBEKey

public class JCESecretKeyFactory extends SecretKeyFactorySpi
    implements PBE
{
    public static class PBEWithMD5And256BitAESCBCOpenSSL extends PBEKeyFactory
    {

        public PBEWithMD5And256BitAESCBCOpenSSL()
        {
            super("PBEWithMD5And256BitAES-CBC-OpenSSL", null, true, 3, 0, 256, 128);
        }
    }

    public static class PBEWithMD5And192BitAESCBCOpenSSL extends PBEKeyFactory
    {

        public PBEWithMD5And192BitAESCBCOpenSSL()
        {
            super("PBEWithMD5And192BitAES-CBC-OpenSSL", null, true, 3, 0, 192, 128);
        }
    }

    public static class PBEWithMD5And128BitAESCBCOpenSSL extends PBEKeyFactory
    {

        public PBEWithMD5And128BitAESCBCOpenSSL()
        {
            super("PBEWithMD5And128BitAES-CBC-OpenSSL", null, true, 3, 0, 128, 128);
        }
    }

    public static class PBEWithSHA256And256BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHA256And256BitAESBC()
        {
            super("PBEWithSHA256And256BitAES-CBC-BC", null, true, 2, 4, 256, 128);
        }
    }

    public static class PBEWithSHA256And192BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHA256And192BitAESBC()
        {
            super("PBEWithSHA256And192BitAES-CBC-BC", null, true, 2, 4, 192, 128);
        }
    }

    public static class PBEWithSHA256And128BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHA256And128BitAESBC()
        {
            super("PBEWithSHA256And128BitAES-CBC-BC", null, true, 2, 4, 128, 128);
        }
    }

    public static class PBEWithSHAAnd256BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHAAnd256BitAESBC()
        {
            super("PBEWithSHA1And256BitAES-CBC-BC", null, true, 2, 1, 256, 128);
        }
    }

    public static class PBEWithSHAAnd192BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHAAnd192BitAESBC()
        {
            super("PBEWithSHA1And192BitAES-CBC-BC", null, true, 2, 1, 192, 128);
        }
    }

    public static class PBEWithSHAAnd128BitAESBC extends PBEKeyFactory
    {

        public PBEWithSHAAnd128BitAESBC()
        {
            super("PBEWithSHA1And128BitAES-CBC-BC", null, true, 2, 1, 128, 128);
        }
    }

    public static class PBEWithTiger extends PBEKeyFactory
    {

        public PBEWithTiger()
        {
            super("PBEwithHmacTiger", null, false, 2, 3, 192, 0);
        }
    }

    public static class PBEWithSHA extends PBEKeyFactory
    {

        public PBEWithSHA()
        {
            super("PBEwithHmacSHA", null, false, 2, 1, 160, 0);
        }
    }

    public static class PBEWithRIPEMD160 extends PBEKeyFactory
    {

        public PBEWithRIPEMD160()
        {
            super("PBEwithHmacRIPEMD160", null, false, 2, 2, 160, 0);
        }
    }

    public static class PBEWithSHAAnd40BitRC4 extends PBEKeyFactory
    {

        public PBEWithSHAAnd40BitRC4()
        {
            super("PBEWithSHAAnd128BitRC4", PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, true, 2, 1, 40, 0);
        }
    }

    public static class PBEWithSHAAnd128BitRC4 extends PBEKeyFactory
    {

        public PBEWithSHAAnd128BitRC4()
        {
            super("PBEWithSHAAnd128BitRC4", PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, true, 2, 1, 128, 0);
        }
    }

    public static class PBEWithSHAAndIDEA extends PBEKeyFactory
    {

        public PBEWithSHAAndIDEA()
        {
            super("PBEwithSHAandIDEA-CBC", null, true, 2, 1, 128, 64);
        }
    }

    public static class PBEWithSHAAndTwofish extends PBEKeyFactory
    {

        public PBEWithSHAAndTwofish()
        {
            super("PBEwithSHAandTwofish-CBC", null, true, 2, 1, 256, 128);
        }
    }

    public static class PBEWithSHAAnd40BitRC2 extends PBEKeyFactory
    {

        public PBEWithSHAAnd40BitRC2()
        {
            super("PBEwithSHAand40BitRC2-CBC", PKCSObjectIdentifiers.pbewithSHAAnd40BitRC2_CBC, true, 2, 1, 40, 64);
        }
    }

    public static class PBEWithSHAAnd128BitRC2 extends PBEKeyFactory
    {

        public PBEWithSHAAnd128BitRC2()
        {
            super("PBEwithSHAand128BitRC2-CBC", PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC2_CBC, true, 2, 1, 128, 64);
        }
    }

    public static class PBEWithSHAAndDES2Key extends PBEKeyFactory
    {

        public PBEWithSHAAndDES2Key()
        {
            super("PBEwithSHAandDES2Key-CBC", PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC, true, 2, 1, 128, 64);
        }
    }

    public static class PBEWithSHAAndDES3Key extends PBEKeyFactory
    {

        public PBEWithSHAAndDES3Key()
        {
            super("PBEwithSHAandDES3Key-CBC", PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, true, 2, 1, 192, 64);
        }
    }

    public static class PBEWithSHA1AndRC2 extends PBEKeyFactory
    {

        public PBEWithSHA1AndRC2()
        {
            super("PBEwithSHA1andRC2", null, true, 0, 1, 64, 64);
        }
    }

    public static class PBEWithSHA1AndDES extends PBEKeyFactory
    {

        public PBEWithSHA1AndDES()
        {
            super("PBEwithSHA1andDES", null, true, 0, 1, 64, 64);
        }
    }

    public static class PBEWithMD5AndRC2 extends PBEKeyFactory
    {

        public PBEWithMD5AndRC2()
        {
            super("PBEwithMD5andRC2", null, true, 0, 0, 64, 64);
        }
    }

    public static class PBEWithMD5AndDES extends DESPBEKeyFactory
    {

        public PBEWithMD5AndDES()
        {
            super("PBEwithMD5andDES", null, true, 0, 0, 64, 64);
        }
    }

    public static class DESede extends JCESecretKeyFactory
    {

        protected KeySpec engineGetKeySpec(SecretKey secretkey, Class class1)
            throws InvalidKeySpecException
        {
            byte abyte0[];
            if(class1 == null)
                throw new InvalidKeySpecException("keySpec parameter is null");
            if(secretkey == null)
                throw new InvalidKeySpecException("key parameter is null");
            if((JCESecretKeyFactory.class$javax$crypto$spec$SecretKeySpec != null ? JCESecretKeyFactory.class$javax$crypto$spec$SecretKeySpec : (JCESecretKeyFactory.class$javax$crypto$spec$SecretKeySpec = JCESecretKeyFactory._mthclass$("javax.crypto.spec.SecretKeySpec"))).isAssignableFrom(class1))
                return new SecretKeySpec(secretkey.getEncoded(), algName);
            if(!(JCESecretKeyFactory.class$javax$crypto$spec$DESedeKeySpec != null ? JCESecretKeyFactory.class$javax$crypto$spec$DESedeKeySpec : (JCESecretKeyFactory.class$javax$crypto$spec$DESedeKeySpec = JCESecretKeyFactory._mthclass$("javax.crypto.spec.DESedeKeySpec"))).isAssignableFrom(class1))
                break MISSING_BLOCK_LABEL_177;
            abyte0 = secretkey.getEncoded();
            byte abyte1[];
            if(abyte0.length != 16)
                break MISSING_BLOCK_LABEL_153;
            abyte1 = new byte[24];
            System.arraycopy(abyte0, 0, abyte1, 0, 16);
            System.arraycopy(abyte0, 0, abyte1, 16, 8);
            return new DESedeKeySpec(abyte1);
            return new DESedeKeySpec(abyte0);
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            throw new InvalidKeySpecException("Invalid KeySpec");
        }

        protected SecretKey engineGenerateSecret(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(keyspec instanceof DESedeKeySpec)
            {
                DESedeKeySpec desedekeyspec = (DESedeKeySpec)keyspec;
                return new SecretKeySpec(desedekeyspec.getKey(), "DESede");
            } else
            {
                return engineGenerateSecret(keyspec);
            }
        }

        public DESede()
        {
            super("DESede", null);
        }
    }

    public static class DES extends JCESecretKeyFactory
    {

        protected SecretKey engineGenerateSecret(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(keyspec instanceof DESKeySpec)
            {
                DESKeySpec deskeyspec = (DESKeySpec)keyspec;
                return new SecretKeySpec(deskeyspec.getKey(), "DES");
            } else
            {
                return engineGenerateSecret(keyspec);
            }
        }

        public DES()
        {
            super("DES", null);
        }
    }

    public static class DESPBEKeyFactory extends JCESecretKeyFactory
    {

        protected SecretKey engineGenerateSecret(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(keyspec instanceof PBEKeySpec)
            {
                PBEKeySpec pbekeyspec = (PBEKeySpec)keyspec;
                if(pbekeyspec.getSalt() == null)
                    return new JCEPBEKey(algName, algOid, scheme, digest, keySize, ivSize, pbekeyspec, null);
                org.bouncycastle.crypto.CipherParameters cipherparameters;
                if(forCipher)
                    cipherparameters = PBE.Util.makePBEParameters(pbekeyspec, scheme, digest, keySize, ivSize);
                else
                    cipherparameters = PBE.Util.makePBEMacParameters(pbekeyspec, scheme, digest, keySize);
                if(cipherparameters instanceof ParametersWithIV)
                {
                    KeyParameter keyparameter = (KeyParameter)((ParametersWithIV)cipherparameters).getParameters();
                    DESParameters.setOddParity(keyparameter.getKey());
                } else
                {
                    KeyParameter keyparameter1 = (KeyParameter)cipherparameters;
                    DESParameters.setOddParity(keyparameter1.getKey());
                }
                return new JCEPBEKey(algName, algOid, scheme, digest, keySize, ivSize, pbekeyspec, cipherparameters);
            } else
            {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
        }

        private boolean forCipher;
        private int scheme;
        private int digest;
        private int keySize;
        private int ivSize;

        public DESPBEKeyFactory(String s, DERObjectIdentifier derobjectidentifier, boolean flag, int i, int j, int k, int l)
        {
            super(s, derobjectidentifier);
            forCipher = flag;
            scheme = i;
            digest = j;
            keySize = k;
            ivSize = l;
        }
    }

    public static class PBEKeyFactory extends JCESecretKeyFactory
    {

        protected SecretKey engineGenerateSecret(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(keyspec instanceof PBEKeySpec)
            {
                PBEKeySpec pbekeyspec = (PBEKeySpec)keyspec;
                if(pbekeyspec.getSalt() == null)
                    return new JCEPBEKey(algName, algOid, scheme, digest, keySize, ivSize, pbekeyspec, null);
                org.bouncycastle.crypto.CipherParameters cipherparameters;
                if(forCipher)
                    cipherparameters = PBE.Util.makePBEParameters(pbekeyspec, scheme, digest, keySize, ivSize);
                else
                    cipherparameters = PBE.Util.makePBEMacParameters(pbekeyspec, scheme, digest, keySize);
                return new JCEPBEKey(algName, algOid, scheme, digest, keySize, ivSize, pbekeyspec, cipherparameters);
            } else
            {
                throw new InvalidKeySpecException("Invalid KeySpec");
            }
        }

        private boolean forCipher;
        private int scheme;
        private int digest;
        private int keySize;
        private int ivSize;

        public PBEKeyFactory(String s, DERObjectIdentifier derobjectidentifier, boolean flag, int i, int j, int k, int l)
        {
            super(s, derobjectidentifier);
            forCipher = flag;
            scheme = i;
            digest = j;
            keySize = k;
            ivSize = l;
        }
    }


    protected JCESecretKeyFactory(String s, DERObjectIdentifier derobjectidentifier)
    {
        algName = s;
        algOid = derobjectidentifier;
    }

    protected SecretKey engineGenerateSecret(KeySpec keyspec)
        throws InvalidKeySpecException
    {
        if(keyspec instanceof SecretKeySpec)
            return (SecretKey)keyspec;
        else
            throw new InvalidKeySpecException("Invalid KeySpec");
    }

    protected KeySpec engineGetKeySpec(SecretKey secretkey, Class class1)
        throws InvalidKeySpecException
    {
        if(class1 == null)
            throw new InvalidKeySpecException("keySpec parameter is null");
        if(secretkey == null)
            throw new InvalidKeySpecException("key parameter is null");
        if((javax.crypto.spec.SecretKeySpec.class).isAssignableFrom(class1))
            return new SecretKeySpec(secretkey.getEncoded(), algName);
        Constructor constructor;
        Object aobj[];
        Class aclass[] = {
            byte[].class
        };
        constructor = class1.getConstructor(aclass);
        aobj = new Object[1];
        aobj[0] = secretkey.getEncoded();
        return (KeySpec)constructor.newInstance(aobj);
        Exception exception;
        exception;
        throw new InvalidKeySpecException(exception.toString());
    }

    protected SecretKey engineTranslateKey(SecretKey secretkey)
        throws InvalidKeyException
    {
        if(secretkey == null)
            throw new InvalidKeyException("key parameter is null");
        if(!secretkey.getAlgorithm().equalsIgnoreCase(algName))
            throw new InvalidKeyException("Key not of type " + algName + ".");
        else
            return new SecretKeySpec(secretkey.getEncoded(), algName);
    }

    protected String algName;
    protected DERObjectIdentifier algOid;
    static Class class$javax$crypto$spec$DESedeKeySpec; /* synthetic field */
}
