// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.encodings.*;
import org.bouncycastle.crypto.engines.RSAEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.jce.provider:
//            WrapCipherSpi, RSAUtil

public class JCERSACipher extends WrapCipherSpi
{
    public static class ISO9796d1Padding extends JCERSACipher
    {

        public ISO9796d1Padding()
        {
            super(new ISO9796d1Encoding(new RSAEngine()));
        }
    }

    public static class OAEPPadding extends JCERSACipher
    {

        public OAEPPadding()
        {
            super(new OAEPEncoding(new RSAEngine()));
        }
    }

    public static class PKCS1v1_5Padding_PublicOnly extends JCERSACipher
    {

        public PKCS1v1_5Padding_PublicOnly()
        {
            super(true, false, new PKCS1Encoding(new RSAEngine()));
        }
    }

    public static class PKCS1v1_5Padding_PrivateOnly extends JCERSACipher
    {

        public PKCS1v1_5Padding_PrivateOnly()
        {
            super(false, true, new PKCS1Encoding(new RSAEngine()));
        }
    }

    public static class PKCS1v1_5Padding extends JCERSACipher
    {

        public PKCS1v1_5Padding()
        {
            super(new PKCS1Encoding(new RSAEngine()));
        }
    }

    public static class NoPadding extends JCERSACipher
    {

        public NoPadding()
        {
            super(new RSAEngine());
        }
    }


    public JCERSACipher(AsymmetricBlockCipher asymmetricblockcipher)
    {
        publicKeyOnly = false;
        privateKeyOnly = false;
        bOut = new ByteArrayOutputStream();
        cipher = asymmetricblockcipher;
    }

    public JCERSACipher(boolean flag, boolean flag1, AsymmetricBlockCipher asymmetricblockcipher)
    {
        publicKeyOnly = false;
        privateKeyOnly = false;
        bOut = new ByteArrayOutputStream();
        publicKeyOnly = flag;
        privateKeyOnly = flag1;
        cipher = asymmetricblockcipher;
    }

    protected int engineGetBlockSize()
    {
        return cipher.getInputBlockSize();
        NullPointerException nullpointerexception;
        nullpointerexception;
        throw new IllegalStateException("RSA Cipher not initialised");
    }

    protected byte[] engineGetIV()
    {
        return null;
    }

    protected int engineGetKeySize(Key key)
    {
        if(key instanceof RSAPrivateKey)
        {
            RSAPrivateKey rsaprivatekey = (RSAPrivateKey)key;
            return rsaprivatekey.getModulus().bitLength();
        }
        if(key instanceof RSAPublicKey)
        {
            RSAPublicKey rsapublickey = (RSAPublicKey)key;
            return rsapublickey.getModulus().bitLength();
        } else
        {
            throw new IllegalArgumentException("not an RSA key!");
        }
    }

    protected int engineGetOutputSize(int i)
    {
        return cipher.getOutputBlockSize();
        NullPointerException nullpointerexception;
        nullpointerexception;
        throw new IllegalStateException("RSA Cipher not initialised");
    }

    protected AlgorithmParameters engineGetParameters()
    {
        if(engineParams == null && paramSpec != null)
            try
            {
                engineParams = AlgorithmParameters.getInstance("OAEP", "BC");
                engineParams.init(paramSpec);
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.toString());
            }
        return engineParams;
    }

    protected void engineSetMode(String s)
        throws NoSuchAlgorithmException
    {
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("NONE") || s1.equals("ECB"))
            return;
        if(s1.equals("1"))
        {
            privateKeyOnly = true;
            publicKeyOnly = false;
            return;
        }
        if(s1.equals("2"))
        {
            privateKeyOnly = false;
            publicKeyOnly = true;
            return;
        } else
        {
            throw new NoSuchAlgorithmException("can't support mode " + s);
        }
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("NOPADDING"))
            cipher = new RSAEngine();
        else
        if(s1.equals("PKCS1PADDING"))
            cipher = new PKCS1Encoding(new RSAEngine());
        else
        if(s1.equals("OAEPPADDING"))
            cipher = new OAEPEncoding(new RSAEngine());
        else
        if(s1.equals("ISO9796-1PADDING"))
            cipher = new ISO9796d1Encoding(new RSAEngine());
        else
        if(s1.equals("OAEPWITHMD5ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new MD5Digest());
        else
        if(s1.equals("OAEPWITHSHA1ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new SHA1Digest());
        else
        if(s1.equals("OAEPWITHSHA224ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new SHA224Digest());
        else
        if(s1.equals("OAEPWITHSHA256ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new SHA256Digest());
        else
        if(s1.equals("OAEPWITHSHA384ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new SHA384Digest());
        else
        if(s1.equals("OAEPWITHSHA512ANDMGF1PADDING"))
            cipher = new OAEPEncoding(new RSAEngine(), new SHA512Digest());
        else
            throw new NoSuchPaddingException(s + " unavailable with RSA.");
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException
    {
        Object obj;
        if(algorithmparameterspec == null)
        {
            if(key instanceof RSAPublicKey)
            {
                if(privateKeyOnly)
                    throw new InvalidKeyException("mode 1 requires RSAPrivateKey");
                obj = RSAUtil.generatePublicKeyParameter((RSAPublicKey)key);
            } else
            if(key instanceof RSAPrivateKey)
            {
                if(publicKeyOnly)
                    throw new InvalidKeyException("mode 2 requires RSAPublicKey");
                obj = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey)key);
            } else
            {
                throw new InvalidKeyException("unknown key type passed to RSA");
            }
        } else
        {
            throw new IllegalArgumentException("unknown parameter type.");
        }
        if(!(cipher instanceof RSAEngine))
            if(securerandom != null)
                obj = new ParametersWithRandom(((org.bouncycastle.crypto.CipherParameters) (obj)), securerandom);
            else
                obj = new ParametersWithRandom(((org.bouncycastle.crypto.CipherParameters) (obj)), new SecureRandom());
        switch(i)
        {
        case 1: // '\001'
        case 3: // '\003'
            cipher.init(true, ((org.bouncycastle.crypto.CipherParameters) (obj)));
            break;

        case 2: // '\002'
        case 4: // '\004'
            cipher.init(false, ((org.bouncycastle.crypto.CipherParameters) (obj)));
            break;

        default:
            System.out.println("eeek!");
            break;
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        throw new InvalidAlgorithmParameterException("can't handle parameters in RSA");
    }

    protected void engineInit(int i, Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        bOut.write(abyte0, i, j);
        if(cipher instanceof RSAEngine)
        {
            if(bOut.size() > cipher.getInputBlockSize() + 1)
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else
        if(bOut.size() > cipher.getInputBlockSize())
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        return null;
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        bOut.write(abyte0, i, j);
        if(cipher instanceof RSAEngine)
        {
            if(bOut.size() > cipher.getInputBlockSize() + 1)
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else
        if(bOut.size() > cipher.getInputBlockSize())
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        return 0;
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
        throws IllegalBlockSizeException, BadPaddingException
    {
        if(abyte0 != null)
            bOut.write(abyte0, i, j);
        if(cipher instanceof RSAEngine)
        {
            if(bOut.size() > cipher.getInputBlockSize() + 1)
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else
        if(bOut.size() > cipher.getInputBlockSize())
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        byte abyte1[];
        abyte1 = bOut.toByteArray();
        bOut.reset();
        return cipher.processBlock(abyte1, 0, abyte1.length);
        InvalidCipherTextException invalidciphertextexception;
        invalidciphertextexception;
        throw new BadPaddingException(invalidciphertextexception.getMessage());
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws IllegalBlockSizeException, BadPaddingException
    {
        if(abyte0 != null)
            bOut.write(abyte0, i, j);
        if(cipher instanceof RSAEngine)
        {
            if(bOut.size() > cipher.getInputBlockSize() + 1)
                throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        } else
        if(bOut.size() > cipher.getInputBlockSize())
            throw new ArrayIndexOutOfBoundsException("too much data for RSA block");
        byte abyte2[];
        try
        {
            byte abyte3[] = bOut.toByteArray();
            bOut.reset();
            abyte2 = cipher.processBlock(abyte3, 0, abyte3.length);
        }
        catch(InvalidCipherTextException invalidciphertextexception)
        {
            throw new BadPaddingException(invalidciphertextexception.getMessage());
        }
        for(int l = 0; l != abyte2.length; l++)
            abyte1[k + l] = abyte2[l];

        return abyte2.length;
    }

    private AsymmetricBlockCipher cipher;
    private AlgorithmParameterSpec paramSpec;
    private AlgorithmParameters engineParams;
    private boolean publicKeyOnly;
    private boolean privateKeyOnly;
    private ByteArrayOutputStream bOut;
}
