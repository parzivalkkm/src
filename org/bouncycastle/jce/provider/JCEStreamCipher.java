// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.PrintStream;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.jce.provider:
//            WrapCipherSpi, JCEPBEKey, PBE

public class JCEStreamCipher extends WrapCipherSpi
    implements PBE
{
    public static class VMPCKSA3 extends JCEStreamCipher
    {

        public VMPCKSA3()
        {
            super(new VMPCKSA3Engine(), 16);
        }
    }

    public static class VMPC extends JCEStreamCipher
    {

        public VMPC()
        {
            super(new VMPCEngine(), 16);
        }
    }

    public static class HC256 extends JCEStreamCipher
    {

        public HC256()
        {
            super(new HC256Engine(), 32);
        }
    }

    public static class HC128 extends JCEStreamCipher
    {

        public HC128()
        {
            super(new HC128Engine(), 16);
        }
    }

    public static class Salsa20 extends JCEStreamCipher
    {

        public Salsa20()
        {
            super(new Salsa20Engine(), 8);
        }
    }

    public static class PBEWithSHAAnd40BitRC4 extends JCEStreamCipher
    {

        public PBEWithSHAAnd40BitRC4()
        {
            super(new RC4Engine(), 0);
        }
    }

    public static class PBEWithSHAAnd128BitRC4 extends JCEStreamCipher
    {

        public PBEWithSHAAnd128BitRC4()
        {
            super(new RC4Engine(), 0);
        }
    }

    public static class RC4 extends JCEStreamCipher
    {

        public RC4()
        {
            super(new RC4Engine(), 0);
        }
    }

    public static class IDEA_OFB8 extends JCEStreamCipher
    {

        public IDEA_OFB8()
        {
            super(new OFBBlockCipher(new IDEAEngine(), 8), 64);
        }
    }

    public static class Twofish_OFB8 extends JCEStreamCipher
    {

        public Twofish_OFB8()
        {
            super(new OFBBlockCipher(new TwofishEngine(), 8), 128);
        }
    }

    public static class Blowfish_OFB8 extends JCEStreamCipher
    {

        public Blowfish_OFB8()
        {
            super(new OFBBlockCipher(new BlowfishEngine(), 8), 64);
        }
    }

    public static class Skipjack_OFB8 extends JCEStreamCipher
    {

        public Skipjack_OFB8()
        {
            super(new OFBBlockCipher(new SkipjackEngine(), 8), 64);
        }
    }

    public static class DESede_OFB8 extends JCEStreamCipher
    {

        public DESede_OFB8()
        {
            super(new OFBBlockCipher(new DESedeEngine(), 8), 64);
        }
    }

    public static class DES_OFB8 extends JCEStreamCipher
    {

        public DES_OFB8()
        {
            super(new OFBBlockCipher(new DESEngine(), 8), 64);
        }
    }

    public static class IDEA_CFB8 extends JCEStreamCipher
    {

        public IDEA_CFB8()
        {
            super(new CFBBlockCipher(new IDEAEngine(), 8), 64);
        }
    }

    public static class Twofish_CFB8 extends JCEStreamCipher
    {

        public Twofish_CFB8()
        {
            super(new CFBBlockCipher(new TwofishEngine(), 8), 128);
        }
    }

    public static class Blowfish_CFB8 extends JCEStreamCipher
    {

        public Blowfish_CFB8()
        {
            super(new CFBBlockCipher(new BlowfishEngine(), 8), 64);
        }
    }

    public static class Skipjack_CFB8 extends JCEStreamCipher
    {

        public Skipjack_CFB8()
        {
            super(new CFBBlockCipher(new SkipjackEngine(), 8), 64);
        }
    }

    public static class DESede_CFB8 extends JCEStreamCipher
    {

        public DESede_CFB8()
        {
            super(new CFBBlockCipher(new DESedeEngine(), 8), 64);
        }
    }

    public static class DES_CFB8 extends JCEStreamCipher
    {

        public DES_CFB8()
        {
            super(new CFBBlockCipher(new DESEngine(), 8), 64);
        }
    }


    protected JCEStreamCipher(StreamCipher streamcipher, int i)
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class, javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class
        });
        ivLength = 0;
        pbeSpec = null;
        pbeAlgorithm = null;
        cipher = streamcipher;
        ivLength = i;
    }

    protected JCEStreamCipher(BlockCipher blockcipher, int i)
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class, javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class
        });
        ivLength = 0;
        pbeSpec = null;
        pbeAlgorithm = null;
        ivLength = i;
        cipher = new StreamBlockCipher(blockcipher);
    }

    protected int engineGetBlockSize()
    {
        return 0;
    }

    protected byte[] engineGetIV()
    {
        return ivParam == null ? null : ivParam.getIV();
    }

    protected int engineGetKeySize(Key key)
    {
        return key.getEncoded().length * 8;
    }

    protected int engineGetOutputSize(int i)
    {
        return i;
    }

    protected AlgorithmParameters engineGetParameters()
    {
        if(engineParams != null || pbeSpec == null)
            break MISSING_BLOCK_LABEL_37;
        AlgorithmParameters algorithmparameters;
        algorithmparameters = AlgorithmParameters.getInstance(pbeAlgorithm, "BC");
        algorithmparameters.init(pbeSpec);
        return algorithmparameters;
        Exception exception;
        exception;
        return null;
        return engineParams;
    }

    protected void engineSetMode(String s)
    {
        if(!s.equalsIgnoreCase("ECB"))
            throw new IllegalArgumentException("can't support mode " + s);
        else
            return;
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        if(!s.equalsIgnoreCase("NoPadding"))
            throw new NoSuchPaddingException("Padding " + s + " unknown.");
        else
            return;
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        pbeSpec = null;
        pbeAlgorithm = null;
        engineParams = null;
        if(!(key instanceof SecretKey))
            throw new InvalidKeyException("Key for algorithm " + key.getAlgorithm() + " not suitable for symmetric enryption.");
        Object obj;
        if(key instanceof JCEPBEKey)
        {
            JCEPBEKey jcepbekey = (JCEPBEKey)key;
            if(jcepbekey.getOID() != null)
                pbeAlgorithm = jcepbekey.getOID().getId();
            else
                pbeAlgorithm = jcepbekey.getAlgorithm();
            if(jcepbekey.getParam() != null)
            {
                obj = jcepbekey.getParam();
                pbeSpec = new PBEParameterSpec(jcepbekey.getSalt(), jcepbekey.getIterationCount());
            } else
            if(algorithmparameterspec instanceof PBEParameterSpec)
            {
                obj = PBE.Util.makePBEParameters(jcepbekey, algorithmparameterspec, cipher.getAlgorithmName());
                pbeSpec = (PBEParameterSpec)algorithmparameterspec;
            } else
            {
                throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
            }
            if(jcepbekey.getIvSize() != 0)
                ivParam = (ParametersWithIV)obj;
        } else
        if(algorithmparameterspec == null)
            obj = new KeyParameter(key.getEncoded());
        else
        if(algorithmparameterspec instanceof IvParameterSpec)
        {
            obj = new ParametersWithIV(new KeyParameter(key.getEncoded()), ((IvParameterSpec)algorithmparameterspec).getIV());
            ivParam = (ParametersWithIV)obj;
        } else
        {
            throw new IllegalArgumentException("unknown parameter type.");
        }
        if(ivLength != 0 && !(obj instanceof ParametersWithIV))
        {
            SecureRandom securerandom1 = securerandom;
            if(securerandom1 == null)
                securerandom1 = new SecureRandom();
            if(i == 1 || i == 3)
            {
                byte abyte0[] = new byte[ivLength];
                securerandom1.nextBytes(abyte0);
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
        engineInit(i, key, algorithmparameterspec, securerandom);
        engineParams = algorithmparameters;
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
            throw new InvalidKeyException(invalidalgorithmparameterexception.getMessage());
        }
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        byte abyte1[] = new byte[j];
        cipher.processBytes(abyte0, i, j, abyte1, 0);
        return abyte1;
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws ShortBufferException
    {
        cipher.processBytes(abyte0, i, j, abyte1, k);
        return j;
        DataLengthException datalengthexception;
        datalengthexception;
        throw new ShortBufferException(datalengthexception.getMessage());
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
    {
        if(j != 0)
        {
            byte abyte1[] = engineUpdate(abyte0, i, j);
            cipher.reset();
            return abyte1;
        } else
        {
            cipher.reset();
            return new byte[0];
        }
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        if(j != 0)
            cipher.processBytes(abyte0, i, j, abyte1, k);
        cipher.reset();
        return j;
    }

    private Class availableSpecs[];
    private StreamCipher cipher;
    private ParametersWithIV ivParam;
    private int ivLength;
    private PBEParameterSpec pbeSpec;
    private String pbeAlgorithm;
}
