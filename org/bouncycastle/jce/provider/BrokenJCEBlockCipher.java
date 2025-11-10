// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.PrintStream;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.modes.*;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEPBEKey, BrokenPBE

public class BrokenJCEBlockCipher
    implements BrokenPBE
{
    public static class OldPBEWithSHAAndTwofish extends BrokenJCEBlockCipher
    {

        public OldPBEWithSHAAndTwofish()
        {
            super(new CBCBlockCipher(new TwofishEngine()), 3, 1, 256, 128);
        }
    }

    public static class BrokePBEWithSHAAndDES2Key extends BrokenJCEBlockCipher
    {

        public BrokePBEWithSHAAndDES2Key()
        {
            super(new CBCBlockCipher(new DESedeEngine()), 2, 1, 128, 64);
        }
    }

    public static class OldPBEWithSHAAndDES3Key extends BrokenJCEBlockCipher
    {

        public OldPBEWithSHAAndDES3Key()
        {
            super(new CBCBlockCipher(new DESedeEngine()), 3, 1, 192, 64);
        }
    }

    public static class BrokePBEWithSHAAndDES3Key extends BrokenJCEBlockCipher
    {

        public BrokePBEWithSHAAndDES3Key()
        {
            super(new CBCBlockCipher(new DESedeEngine()), 2, 1, 192, 64);
        }
    }

    public static class BrokePBEWithSHA1AndDES extends BrokenJCEBlockCipher
    {

        public BrokePBEWithSHA1AndDES()
        {
            super(new CBCBlockCipher(new DESEngine()), 0, 1, 64, 64);
        }
    }

    public static class BrokePBEWithMD5AndDES extends BrokenJCEBlockCipher
    {

        public BrokePBEWithMD5AndDES()
        {
            super(new CBCBlockCipher(new DESEngine()), 0, 0, 64, 64);
        }
    }


    protected BrokenJCEBlockCipher(BlockCipher blockcipher)
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class, javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class
        });
        pbeType = 2;
        pbeHash = 1;
        ivLength = 0;
        engineParams = null;
        cipher = new PaddedBufferedBlockCipher(blockcipher);
    }

    protected BrokenJCEBlockCipher(BlockCipher blockcipher, int i, int j, int k, int l)
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class, javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class
        });
        pbeType = 2;
        pbeHash = 1;
        ivLength = 0;
        engineParams = null;
        cipher = new PaddedBufferedBlockCipher(blockcipher);
        pbeType = i;
        pbeHash = j;
        pbeKeySize = k;
        pbeIvSize = l;
    }

    protected int engineGetBlockSize()
    {
        return cipher.getBlockSize();
    }

    protected byte[] engineGetIV()
    {
        return ivParam == null ? null : ivParam.getIV();
    }

    protected int engineGetKeySize(Key key)
    {
        return key.getEncoded().length;
    }

    protected int engineGetOutputSize(int i)
    {
        return cipher.getOutputSize(i);
    }

    protected AlgorithmParameters engineGetParameters()
    {
        if(engineParams == null && ivParam != null)
        {
            String s = cipher.getUnderlyingCipher().getAlgorithmName();
            if(s.indexOf('/') >= 0)
                s = s.substring(0, s.indexOf('/'));
            try
            {
                engineParams = AlgorithmParameters.getInstance(s, "BC");
                engineParams.init(ivParam.getIV());
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.toString());
            }
        }
        return engineParams;
    }

    protected void engineSetMode(String s)
    {
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("ECB"))
        {
            ivLength = 0;
            cipher = new PaddedBufferedBlockCipher(cipher.getUnderlyingCipher());
        } else
        if(s1.equals("CBC"))
        {
            ivLength = cipher.getUnderlyingCipher().getBlockSize();
            cipher = new PaddedBufferedBlockCipher(new CBCBlockCipher(cipher.getUnderlyingCipher()));
        } else
        if(s1.startsWith("OFB"))
        {
            ivLength = cipher.getUnderlyingCipher().getBlockSize();
            if(s1.length() != 3)
            {
                int i = Integer.parseInt(s1.substring(3));
                cipher = new PaddedBufferedBlockCipher(new OFBBlockCipher(cipher.getUnderlyingCipher(), i));
            } else
            {
                cipher = new PaddedBufferedBlockCipher(new OFBBlockCipher(cipher.getUnderlyingCipher(), 8 * cipher.getBlockSize()));
            }
        } else
        if(s1.startsWith("CFB"))
        {
            ivLength = cipher.getUnderlyingCipher().getBlockSize();
            if(s1.length() != 3)
            {
                int j = Integer.parseInt(s1.substring(3));
                cipher = new PaddedBufferedBlockCipher(new CFBBlockCipher(cipher.getUnderlyingCipher(), j));
            } else
            {
                cipher = new PaddedBufferedBlockCipher(new CFBBlockCipher(cipher.getUnderlyingCipher(), 8 * cipher.getBlockSize()));
            }
        } else
        {
            throw new IllegalArgumentException("can't support mode " + s);
        }
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("NOPADDING"))
            cipher = new BufferedBlockCipher(cipher.getUnderlyingCipher());
        else
        if(s1.equals("PKCS5PADDING") || s1.equals("PKCS7PADDING") || s1.equals("ISO10126PADDING"))
            cipher = new PaddedBufferedBlockCipher(cipher.getUnderlyingCipher());
        else
        if(s1.equals("WITHCTS"))
            cipher = new CTSBlockCipher(cipher.getUnderlyingCipher());
        else
            throw new NoSuchPaddingException("Padding " + s + " unknown.");
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        Object obj;
        if(key instanceof JCEPBEKey)
        {
            obj = BrokenPBE.Util.makePBEParameters((JCEPBEKey)key, algorithmparameterspec, pbeType, pbeHash, cipher.getUnderlyingCipher().getAlgorithmName(), pbeKeySize, pbeIvSize);
            if(pbeIvSize != 0)
                ivParam = (ParametersWithIV)obj;
        } else
        if(algorithmparameterspec == null)
            obj = new KeyParameter(key.getEncoded());
        else
        if(algorithmparameterspec instanceof IvParameterSpec)
        {
            if(ivLength != 0)
            {
                obj = new ParametersWithIV(new KeyParameter(key.getEncoded()), ((IvParameterSpec)algorithmparameterspec).getIV());
                ivParam = (ParametersWithIV)obj;
            } else
            {
                obj = new KeyParameter(key.getEncoded());
            }
        } else
        if(algorithmparameterspec instanceof RC2ParameterSpec)
        {
            RC2ParameterSpec rc2parameterspec = (RC2ParameterSpec)algorithmparameterspec;
            obj = new RC2Parameters(key.getEncoded(), ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits());
            if(rc2parameterspec.getIV() != null && ivLength != 0)
            {
                obj = new ParametersWithIV(((org.bouncycastle.crypto.CipherParameters) (obj)), rc2parameterspec.getIV());
                ivParam = (ParametersWithIV)obj;
            }
        } else
        if(algorithmparameterspec instanceof RC5ParameterSpec)
        {
            RC5ParameterSpec rc5parameterspec = (RC5ParameterSpec)algorithmparameterspec;
            obj = new RC5Parameters(key.getEncoded(), ((RC5ParameterSpec)algorithmparameterspec).getRounds());
            if(rc5parameterspec.getWordSize() != 32)
                throw new IllegalArgumentException("can only accept RC5 word size 32 (at the moment...)");
            if(rc5parameterspec.getIV() != null && ivLength != 0)
            {
                obj = new ParametersWithIV(((org.bouncycastle.crypto.CipherParameters) (obj)), rc5parameterspec.getIV());
                ivParam = (ParametersWithIV)obj;
            }
        } else
        {
            throw new InvalidAlgorithmParameterException("unknown parameter type.");
        }
        if(ivLength != 0 && !(obj instanceof ParametersWithIV))
        {
            if(securerandom == null)
                securerandom = new SecureRandom();
            if(i == 1 || i == 3)
            {
                byte abyte0[] = new byte[ivLength];
                securerandom.nextBytes(abyte0);
                obj = new ParametersWithIV(((org.bouncycastle.crypto.CipherParameters) (obj)), abyte0);
                ivParam = (ParametersWithIV)obj;
            } else
            {
                throw new InvalidAlgorithmParameterException("no IV set when one expected");
            }
        }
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
        engineParams = algorithmparameters;
        engineInit(i, key, algorithmparameterspec, securerandom);
    }

    protected void engineInit(int i, Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        try
        {
            engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
        }
        catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception)
        {
            throw new IllegalArgumentException(invalidalgorithmparameterexception.getMessage());
        }
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        int k = cipher.getUpdateOutputSize(j);
        if(k > 0)
        {
            byte abyte1[] = new byte[k];
            cipher.processBytes(abyte0, i, j, abyte1, 0);
            return abyte1;
        } else
        {
            cipher.processBytes(abyte0, i, j, null, 0);
            return null;
        }
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        return cipher.processBytes(abyte0, i, j, abyte1, k);
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
        throws IllegalBlockSizeException, BadPaddingException
    {
        int k = 0;
        byte abyte1[] = new byte[engineGetOutputSize(j)];
        if(j != 0)
            k = cipher.processBytes(abyte0, i, j, abyte1, 0);
        try
        {
            k += cipher.doFinal(abyte1, k);
        }
        catch(DataLengthException datalengthexception)
        {
            throw new IllegalBlockSizeException(datalengthexception.getMessage());
        }
        catch(InvalidCipherTextException invalidciphertextexception)
        {
            throw new BadPaddingException(invalidciphertextexception.getMessage());
        }
        byte abyte2[] = new byte[k];
        System.arraycopy(abyte1, 0, abyte2, 0, k);
        return abyte2;
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws IllegalBlockSizeException, BadPaddingException
    {
        int l;
        l = 0;
        if(j != 0)
            l = cipher.processBytes(abyte0, i, j, abyte1, k);
        return l + cipher.doFinal(abyte1, k + l);
        Object obj;
        obj;
        throw new IllegalBlockSizeException(((DataLengthException) (obj)).getMessage());
        obj;
        throw new BadPaddingException(((InvalidCipherTextException) (obj)).getMessage());
    }

    protected byte[] engineWrap(Key key)
        throws IllegalBlockSizeException, InvalidKeyException
    {
        byte abyte0[];
        abyte0 = key.getEncoded();
        if(abyte0 == null)
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        return engineDoFinal(abyte0, 0, abyte0.length);
        BadPaddingException badpaddingexception;
        badpaddingexception;
        throw new IllegalBlockSizeException(badpaddingexception.getMessage());
    }

    protected Key engineUnwrap(byte abyte0[], String s, int i)
        throws InvalidKeyException
    {
        byte abyte1[];
        abyte1 = null;
        try
        {
            abyte1 = engineDoFinal(abyte0, 0, abyte0.length);
        }
        catch(BadPaddingException badpaddingexception)
        {
            throw new InvalidKeyException(badpaddingexception.getMessage());
        }
        catch(IllegalBlockSizeException illegalblocksizeexception)
        {
            throw new InvalidKeyException(illegalblocksizeexception.getMessage());
        }
        if(i == 3)
            return new SecretKeySpec(abyte1, s);
        KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
        if(i == 1)
            return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
        Object obj;
        if(i == 2)
            return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
        else
            throw new InvalidKeyException("Unknown key type " + i);
        obj;
        throw new InvalidKeyException("Unknown key type " + ((NoSuchProviderException) (obj)).getMessage());
        obj;
        throw new InvalidKeyException("Unknown key type " + ((NoSuchAlgorithmException) (obj)).getMessage());
        obj;
        throw new InvalidKeyException("Unknown key type " + ((InvalidKeySpecException) (obj)).getMessage());
    }

    private Class availableSpecs[];
    private BufferedBlockCipher cipher;
    private ParametersWithIV ivParam;
    private int pbeType;
    private int pbeHash;
    private int pbeKeySize;
    private int pbeIvSize;
    private int ivLength;
    private AlgorithmParameters engineParams;
}
