// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.generators.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.jce.provider:
//            OldPKCS12ParametersGenerator, JCEPBEKey

public interface BrokenPBE
{
    public static class Util
    {

        private static void setOddParity(byte abyte0[])
        {
            for(int i = 0; i < abyte0.length; i++)
            {
                byte byte0 = abyte0[i];
                abyte0[i] = (byte)(byte0 & 0xfe | byte0 >> 1 ^ byte0 >> 2 ^ byte0 >> 3 ^ byte0 >> 4 ^ byte0 >> 5 ^ byte0 >> 6 ^ byte0 >> 7 ^ 1);
            }

        }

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
            if(i == 3)
                switch(j)
                {
                case 0: // '\0'
                    obj = new OldPKCS12ParametersGenerator(new MD5Digest());
                    break;

                case 1: // '\001'
                    obj = new OldPKCS12ParametersGenerator(new SHA1Digest());
                    break;

                case 2: // '\002'
                    obj = new OldPKCS12ParametersGenerator(new RIPEMD160Digest());
                    break;

                default:
                    throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            else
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

                default:
                    throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                }
            return ((PBEParametersGenerator) (obj));
        }

        static CipherParameters makePBEParameters(JCEPBEKey jcepbekey, AlgorithmParameterSpec algorithmparameterspec, int i, int j, String s, int k, int l)
        {
            if(algorithmparameterspec == null || !(algorithmparameterspec instanceof PBEParameterSpec))
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(i, j);
            byte abyte0[] = jcepbekey.getEncoded();
            pbeparametersgenerator.init(abyte0, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
            CipherParameters cipherparameters;
            if(l != 0)
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(k, l);
            else
                cipherparameters = pbeparametersgenerator.generateDerivedParameters(k);
            if(s.startsWith("DES"))
                if(cipherparameters instanceof ParametersWithIV)
                {
                    KeyParameter keyparameter = (KeyParameter)((ParametersWithIV)cipherparameters).getParameters();
                    setOddParity(keyparameter.getKey());
                } else
                {
                    KeyParameter keyparameter1 = (KeyParameter)cipherparameters;
                    setOddParity(keyparameter1.getKey());
                }
            for(int i1 = 0; i1 != abyte0.length; i1++)
                abyte0[i1] = 0;

            return cipherparameters;
        }

        static CipherParameters makePBEMacParameters(JCEPBEKey jcepbekey, AlgorithmParameterSpec algorithmparameterspec, int i, int j, int k)
        {
            if(algorithmparameterspec == null || !(algorithmparameterspec instanceof PBEParameterSpec))
                throw new IllegalArgumentException("Need a PBEParameter spec with a PBE key.");
            PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
            PBEParametersGenerator pbeparametersgenerator = makePBEGenerator(i, j);
            byte abyte0[] = jcepbekey.getEncoded();
            pbeparametersgenerator.init(abyte0, pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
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
    public static final int PKCS5S1 = 0;
    public static final int PKCS5S2 = 1;
    public static final int PKCS12 = 2;
    public static final int OLD_PKCS12 = 3;
}
