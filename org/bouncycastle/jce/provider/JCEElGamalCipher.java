// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import javax.crypto.interfaces.DHKey;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.encodings.*;
import org.bouncycastle.crypto.engines.ElGamalEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.jce.interfaces.*;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.jce.provider:
//            WrapCipherSpi, ElGamalUtil

public class JCEElGamalCipher extends WrapCipherSpi
{
    public static class PKCS1v1_5Padding extends JCEElGamalCipher
    {

        public PKCS1v1_5Padding()
        {
            super(new PKCS1Encoding(new ElGamalEngine()));
        }
    }

    public static class NoPadding extends JCEElGamalCipher
    {

        public NoPadding()
        {
            super(new ElGamalEngine());
        }
    }


    public JCEElGamalCipher(AsymmetricBlockCipher asymmetricblockcipher)
    {
        cipher = new BufferedAsymmetricBlockCipher(asymmetricblockcipher);
    }

    protected int engineGetBlockSize()
    {
        return cipher.getInputBlockSize();
    }

    protected byte[] engineGetIV()
    {
        return null;
    }

    protected int engineGetKeySize(Key key)
    {
        if(key instanceof ElGamalKey)
        {
            ElGamalKey elgamalkey = (ElGamalKey)key;
            return elgamalkey.getParameters().getP().bitLength();
        }
        if(key instanceof DHKey)
        {
            DHKey dhkey = (DHKey)key;
            return dhkey.getParams().getP().bitLength();
        } else
        {
            throw new IllegalArgumentException("not an ElGamal key!");
        }
    }

    protected int engineGetOutputSize(int i)
    {
        return cipher.getOutputBlockSize();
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
        else
            throw new NoSuchAlgorithmException("can't support mode " + s);
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("NOPADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new ElGamalEngine());
        else
        if(s1.equals("PKCS1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new PKCS1Encoding(new ElGamalEngine()));
        else
        if(s1.equals("OAEPPADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine()));
        else
        if(s1.equals("ISO9796-1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new ISO9796d1Encoding(new ElGamalEngine()));
        else
        if(s1.equals("OAEPWITHMD5ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new MD5Digest()));
        else
        if(s1.equals("OAEPWITHSHA1ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new SHA1Digest()));
        else
        if(s1.equals("OAEPWITHSHA224ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new SHA224Digest()));
        else
        if(s1.equals("OAEPWITHSHA256ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new SHA256Digest()));
        else
        if(s1.equals("OAEPWITHSHA384ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new SHA384Digest()));
        else
        if(s1.equals("OAEPWITHSHA512ANDMGF1PADDING"))
            cipher = new BufferedAsymmetricBlockCipher(new OAEPEncoding(new ElGamalEngine(), new SHA512Digest()));
        else
            throw new NoSuchPaddingException(s + " unavailable with ElGamal.");
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException
    {
        Object obj;
        if(algorithmparameterspec == null)
        {
            if(key instanceof ElGamalPublicKey)
                obj = ElGamalUtil.generatePublicKeyParameter((PublicKey)key);
            else
            if(key instanceof ElGamalPrivateKey)
                obj = ElGamalUtil.generatePrivateKeyParameter((PrivateKey)key);
            else
                throw new InvalidKeyException("unknown key type passed to ElGamal");
        } else
        {
            throw new IllegalArgumentException("unknown parameter type.");
        }
        if(securerandom != null)
            obj = new ParametersWithRandom(((org.bouncycastle.crypto.CipherParameters) (obj)), securerandom);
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
            throw new InvalidParameterException("unknown opmode " + i + " passed to ElGamal");
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        throw new InvalidAlgorithmParameterException("can't handle parameters in ElGamal");
    }

    protected void engineInit(int i, Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        cipher.processBytes(abyte0, i, j);
        return null;
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        cipher.processBytes(abyte0, i, j);
        return 0;
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
        throws IllegalBlockSizeException, BadPaddingException
    {
        cipher.processBytes(abyte0, i, j);
        return cipher.doFinal();
        InvalidCipherTextException invalidciphertextexception;
        invalidciphertextexception;
        throw new BadPaddingException(invalidciphertextexception.getMessage());
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws IllegalBlockSizeException, BadPaddingException
    {
        cipher.processBytes(abyte0, i, j);
        byte abyte2[];
        try
        {
            abyte2 = cipher.doFinal();
        }
        catch(InvalidCipherTextException invalidciphertextexception)
        {
            throw new BadPaddingException(invalidciphertextexception.getMessage());
        }
        for(int l = 0; l != abyte2.length; l++)
            abyte1[k + l] = abyte2[l];

        return abyte2.length;
    }

    private BufferedAsymmetricBlockCipher cipher;
    private AlgorithmParameterSpec paramSpec;
    private AlgorithmParameters engineParams;
}
