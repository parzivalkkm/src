// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import javax.crypto.interfaces.DHPrivateKey;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.agreement.DHBasicAgreement;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.engines.IESEngine;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.IESParameters;
import org.bouncycastle.jce.interfaces.*;
import org.bouncycastle.jce.spec.IESParameterSpec;

// Referenced classes of package org.bouncycastle.jce.provider:
//            WrapCipherSpi, ECUtil, DHUtil, BrokenKDF2BytesGenerator

public class JCEIESCipher extends WrapCipherSpi
{
    public static class IES extends JCEIESCipher
    {

        public IES()
        {
            super(new IESEngine(new DHBasicAgreement(), new KDF2BytesGenerator(new SHA1Digest()), new HMac(new SHA1Digest())));
        }
    }

    public static class ECIES extends JCEIESCipher
    {

        public ECIES()
        {
            super(new IESEngine(new ECDHBasicAgreement(), new KDF2BytesGenerator(new SHA1Digest()), new HMac(new SHA1Digest())));
        }
    }

    public static class BrokenIES extends JCEIESCipher
    {

        public BrokenIES()
        {
            super(new IESEngine(new DHBasicAgreement(), new BrokenKDF2BytesGenerator(new SHA1Digest()), new HMac(new SHA1Digest())));
        }
    }

    public static class BrokenECIES extends JCEIESCipher
    {

        public BrokenECIES()
        {
            super(new IESEngine(new ECDHBasicAgreement(), new BrokenKDF2BytesGenerator(new SHA1Digest()), new HMac(new SHA1Digest())));
        }
    }


    public JCEIESCipher(IESEngine iesengine)
    {
        state = -1;
        buffer = new ByteArrayOutputStream();
        engineParam = null;
        engineParams = null;
        availableSpecs = (new Class[] {
            org.bouncycastle.jce.spec.IESParameterSpec.class
        });
        cipher = iesengine;
    }

    protected int engineGetBlockSize()
    {
        return 0;
    }

    protected byte[] engineGetIV()
    {
        return null;
    }

    protected int engineGetKeySize(Key key)
    {
        if(!(key instanceof IESKey))
            throw new IllegalArgumentException("must be passed IE key");
        IESKey ieskey = (IESKey)key;
        if(ieskey.getPrivate() instanceof DHPrivateKey)
        {
            DHPrivateKey dhprivatekey = (DHPrivateKey)ieskey.getPrivate();
            return dhprivatekey.getX().bitLength();
        }
        if(ieskey.getPrivate() instanceof ECPrivateKey)
        {
            ECPrivateKey ecprivatekey = (ECPrivateKey)ieskey.getPrivate();
            return ecprivatekey.getD().bitLength();
        } else
        {
            throw new IllegalArgumentException("not an IE key!");
        }
    }

    protected int engineGetOutputSize(int i)
    {
        if(state == 1 || state == 3)
            return buffer.size() + i + 20;
        if(state == 2 || state == 4)
            return (buffer.size() + i) - 20;
        else
            throw new IllegalStateException("cipher not initialised");
    }

    protected AlgorithmParameters engineGetParameters()
    {
        if(engineParam == null && engineParams != null)
        {
            String s = "IES";
            try
            {
                engineParam = AlgorithmParameters.getInstance(s, "BC");
                engineParam.init(engineParams);
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.toString());
            }
        }
        return engineParam;
    }

    protected void engineSetMode(String s)
    {
        throw new IllegalArgumentException("can't support mode " + s);
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        throw new NoSuchPaddingException(s + " unavailable with RSA.");
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        if(!(key instanceof IESKey))
            throw new InvalidKeyException("must be passed IE key");
        if(algorithmparameterspec == null && (i == 1 || i == 3))
        {
            byte abyte0[] = new byte[16];
            byte abyte1[] = new byte[16];
            if(securerandom == null)
                securerandom = new SecureRandom();
            securerandom.nextBytes(abyte0);
            securerandom.nextBytes(abyte1);
            algorithmparameterspec = new IESParameterSpec(abyte0, abyte1, 128);
        } else
        if(!(algorithmparameterspec instanceof IESParameterSpec))
            throw new InvalidAlgorithmParameterException("must be passed IES parameters");
        IESKey ieskey = (IESKey)key;
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter;
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter1;
        if(ieskey.getPublic() instanceof ECPublicKey)
        {
            asymmetrickeyparameter = ECUtil.generatePublicKeyParameter(ieskey.getPublic());
            asymmetrickeyparameter1 = ECUtil.generatePrivateKeyParameter(ieskey.getPrivate());
        } else
        {
            asymmetrickeyparameter = DHUtil.generatePublicKeyParameter(ieskey.getPublic());
            asymmetrickeyparameter1 = DHUtil.generatePrivateKeyParameter(ieskey.getPrivate());
        }
        engineParams = (IESParameterSpec)algorithmparameterspec;
        IESParameters iesparameters = new IESParameters(engineParams.getDerivationV(), engineParams.getEncodingV(), engineParams.getMacKeySize());
        state = i;
        buffer.reset();
        switch(i)
        {
        case 1: // '\001'
        case 3: // '\003'
            cipher.init(true, asymmetrickeyparameter1, asymmetrickeyparameter, iesparameters);
            break;

        case 2: // '\002'
        case 4: // '\004'
            cipher.init(false, asymmetrickeyparameter1, asymmetrickeyparameter, iesparameters);
            break;

        default:
            System.out.println("eeek!");
            break;
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        AlgorithmParameterSpec algorithmparameterspec = null;
        if(algorithmparameters != null)
        {
            int j = 0;
            do
            {
                if(j == availableSpecs.length)
                    break;
                try
                {
                    algorithmparameterspec = algorithmparameters.getParameterSpec(availableSpecs[j]);
                    break;
                }
                catch(Exception exception)
                {
                    j++;
                }
            } while(true);
            if(algorithmparameterspec == null)
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmparameters.toString());
        }
        engineParam = algorithmparameters;
        engineInit(i, key, algorithmparameterspec, securerandom);
    }

    protected void engineInit(int i, Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        if(i == 1 || i == 3)
            try
            {
                engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
                return;
            }
            catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception) { }
        throw new IllegalArgumentException("can't handle null parameter spec in IES");
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        buffer.write(abyte0, i, j);
        return null;
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        buffer.write(abyte0, i, j);
        return 0;
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
        throws IllegalBlockSizeException, BadPaddingException
    {
        if(j != 0)
            buffer.write(abyte0, i, j);
        byte abyte1[];
        abyte1 = buffer.toByteArray();
        buffer.reset();
        return cipher.processBlock(abyte1, 0, abyte1.length);
        InvalidCipherTextException invalidciphertextexception;
        invalidciphertextexception;
        throw new BadPaddingException(invalidciphertextexception.getMessage());
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws IllegalBlockSizeException, BadPaddingException
    {
        if(j != 0)
            buffer.write(abyte0, i, j);
        byte abyte2[];
        abyte2 = buffer.toByteArray();
        buffer.reset();
        abyte2 = cipher.processBlock(abyte2, 0, abyte2.length);
        System.arraycopy(abyte2, 0, abyte1, k, abyte2.length);
        return abyte2.length;
        InvalidCipherTextException invalidciphertextexception;
        invalidciphertextexception;
        throw new BadPaddingException(invalidciphertextexception.getMessage());
    }

    private IESEngine cipher;
    private int state;
    private ByteArrayOutputStream buffer;
    private AlgorithmParameters engineParam;
    private IESParameterSpec engineParams;
    private Class availableSpecs[];
}
