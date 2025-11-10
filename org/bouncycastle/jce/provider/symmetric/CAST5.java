// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider.symmetric;

import java.io.IOException;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.misc.CAST5CBCParameters;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.engines.CAST5Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jce.provider.*;

public final class CAST5
{
    public static class AlgParams extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            byte abyte0[] = new byte[iv.length];
            System.arraycopy(iv, 0, abyte0, 0, iv.length);
            return abyte0;
        }

        protected byte[] engineGetEncoded(String s)
            throws IOException
        {
            if(isASN1FormatString(s))
                return (new CAST5CBCParameters(engineGetEncoded(), keyLength)).getEncoded();
            if(s.equals("RAW"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (CAST5.class$javax$crypto$spec$IvParameterSpec != null ? CAST5.class$javax$crypto$spec$IvParameterSpec : (CAST5.class$javax$crypto$spec$IvParameterSpec = CAST5._mthclass$("javax.crypto.spec.IvParameterSpec"))))
                return new IvParameterSpec(iv);
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to CAST5 parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(algorithmparameterspec instanceof IvParameterSpec)
                iv = ((IvParameterSpec)algorithmparameterspec).getIV();
            else
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a CAST5 parameters algorithm parameters object");
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            iv = new byte[abyte0.length];
            System.arraycopy(abyte0, 0, iv, 0, iv.length);
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s))
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                CAST5CBCParameters cast5cbcparameters = CAST5CBCParameters.getInstance(asn1inputstream.readObject());
                keyLength = cast5cbcparameters.getKeyLength();
                iv = cast5cbcparameters.getIV();
                return;
            }
            if(s.equals("RAW"))
            {
                engineInit(abyte0);
                return;
            } else
            {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
        }

        protected String engineToString()
        {
            return "CAST5 Parameters";
        }

        private byte iv[];
        private int keyLength;

        public AlgParams()
        {
            keyLength = 128;
        }
    }

    public static class AlgParamGen extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for CAST5 parameter generation.");
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            byte abyte0[] = new byte[8];
            if(random == null)
                random = new SecureRandom();
            random.nextBytes(abyte0);
            AlgorithmParameters algorithmparameters;
            try
            {
                algorithmparameters = AlgorithmParameters.getInstance("CAST5", "BC");
                algorithmparameters.init(new IvParameterSpec(abyte0));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        public AlgParamGen()
        {
        }
    }

    public static class KeyGen extends JCEKeyGenerator
    {

        public KeyGen()
        {
            super("CAST5", 128, new CipherKeyGenerator());
        }
    }

    public static class CBC extends JCEBlockCipher
    {

        public CBC()
        {
            super(new CBCBlockCipher(new CAST5Engine()));
        }
    }

    public static class ECB extends JCEBlockCipher
    {

        public ECB()
        {
            super(new CAST5Engine());
        }
    }


    private CAST5()
    {
    }

    static Class _mthclass$(String s)
    {
        return Class.forName(s);
        ClassNotFoundException classnotfoundexception;
        classnotfoundexception;
        throw new NoClassDefFoundError(classnotfoundexception.getMessage());
    }

    static Class class$javax$crypto$spec$IvParameterSpec; /* synthetic field */
}
