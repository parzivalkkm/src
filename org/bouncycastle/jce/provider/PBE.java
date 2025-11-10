// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.generators.*;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEPBEKey

public interface PBE
{
    public static class Util
    {

        private static PBEParametersGenerator makePBEGenerator(int i, int j)
        {
            Object obj;
            if(i == 0)
                switch(j)
                {
                case 0: // '\0'
                    obj = new PKCS5S1ParametersGenerator(new MD5Digest());
                    break;

                case 1: // '\001'
                    obj = new PKCS5S1ParametersGenerator(new SHA1Digest());
                    break;

                default:
                    throw new IllegalStateException("PKCS5 scheme 1 only supports only MD5 and SHA1.");
                }
            else
            if(i == 1)
                obj = new PKCS5S2ParametersGenerator();
            else
            if(i == 2)
                switch(j)
                {
                case 0: // '\0'
                    obj = new PKCS12ParametersGenerator(new MD5Digest());
                    break;

                case 1: // '\001'
                    obj = new PKCS12ParametersGenerator(new SHA1Digest());
                    break;

                case 2: // '\002'
                    obj = new PKCS12ParametersGenerator(new RIPEMD160Digest());
                    break;

                case 3: // '\003'
                    obj = new PKCS12ParametersGenerator(new TigerDigest());
                    break;

                case 4: // '\004'
                    obj = new PKCS12ParametersGenerator(new SHA256Digest());
                    break;

                default:
                    throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            else
                obj = new OpenSSLPBEParametersGenerator();
            return ((PBEParametersGenerator) (obj));
        }

        static CipherParameters makePBEParameters(JCEPBEKey jcepbekey, AlgorithmParameterSpec algorithmparameterspec, String s)
        {
            if(algorithmparameterspec == null || !(algorithmparameterspec instanceof PBEParameterSpec))
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(jcepbekey.getType(), jcepbekey.getDigest());
            byte abyte0[] = jcepbekey.getEncoded();
            if(jcepbekey.shouldTryWrongPKCS12())
                abyte0 = new byte[2];
            pbeparametersgenerator.init(abyte0, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
            CipherParameters cipherparameters;
            if(jcepbekey.getIvSize() != 0)
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(jcepbekey.getKeySize(), jcepbekey.getIvSize());
            else
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(jcepbekey.getKeySize());
            if(s.startsWith("DES"))
                if(cipherparameters instanceof ParametersWithIV)
                {
                    KeyParameter keyparameter = (KeyParameter)((ParametersWithIV)cipherparameters).getParameters();
                    DESParameters.setOddParity(keyparameter.getKey());
                } else
                {
                    KeyParameter keyparameter1 = (KeyParameter)cipherparameters;
                    DESParameters.setOddParity(keyparameter1.getKey());
                }
            for(int i = 0; i != abyte0.length; i++)
                abyte0[i] = 0;

            return cipherparameters;
        }

        static CipherParameters makePBEMacParameters(JCEPBEKey jcepbekey, AlgorithmParameterSpec algorithmparameterspec)
        {
            if(algorithmparameterspec == null || !(algorithmparameterspec instanceof PBEParameterSpec))
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(jcepbekey.getType(), jcepbekey.getDigest());
            byte abyte0[] = jcepbekey.getEncoded();
            if(jcepbekey.shouldTryWrongPKCS12())
                abyte0 = new byte[2];
            pbeparametersgenerator.init(abyte0, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
            CipherParameters cipherparameters = pbeparametersgenerator.generateDerivedMacParameters(jcepbekey.getKeySize());
            for(int i = 0; i != abyte0.length; i++)
                abyte0[i] = 0;

            return cipherparameters;
        }

        static CipherParameters makePBEParameters(PBEKeySpec pbekeyspec, int i, int j, int k, int l)
        {
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(i, j);
            byte abyte0[];
            if(i == 2)
                abyte0 = PBEParametersGenerator.PKCS12PasswordToBytes(pbekeyspec.getPassword());
            else
                abyte0 = PBEParametersGenerator.PKCS5PasswordToBytes(pbekeyspec.getPassword());
            pbeparametersgenerator.init(abyte0, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
            CipherParameters cipherparameters;
            if(l != 0)
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(k, l);
            else
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(k);
            for(int i1 = 0; i1 != abyte0.length; i1++)
                abyte0[i1] = 0;

            return cipherparameters;
        }

        static CipherParameters makePBEMacParameters(PBEKeySpec pbekeyspec, int i, int j, int k)
        {
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(i, j);
            byte abyte0[];
            if(i == 2)
                abyte0 = PBEParametersGenerator.PKCS12PasswordToBytes(pbekeyspec.getPassword());
            else
                abyte0 = PBEParametersGenerator.PKCS5PasswordToBytes(pbekeyspec.getPassword());
            pbeparametersgenerator.init(abyte0, pbekeyspec.getSalt(), pbekeyspec.getIterationCount());
            CipherParameters cipherparameters = pbeparametersgenerator.generateDerivedMacParameters(k);
            for(int l = 0; l != abyte0.length; l++)
                abyte0[l] = 0;

            return cipherparameters;
        }

        public Util()
        {
        }
    }


    public static final int MD5 = 0;
    public static final int SHA1 = 1;
    public static final int RIPEMD160 = 2;
    public static final int TIGER = 3;
    public static final int SHA256 = 4;
    public static final int PKCS5S1 = 0;
    public static final int PKCS5S2 = 1;
    public static final int PKCS12 = 2;
    public static final int OPENSSL = 3;
}
