// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.PSSParameterSpec;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.PSSSigner;

// Referenced classes of package org.bouncycastle.jce.provider:
//            RSAUtil

public class JDKPSSSigner extends Signature
{
    public static class SHA512withRSA extends JDKPSSSigner
    {

        public SHA512withRSA()
        {
            super("SHA512withRSAandMGF1", new RSABlindedEngine(), new SHA512Digest());
        }
    }

    public static class SHA384withRSA extends JDKPSSSigner
    {

        public SHA384withRSA()
        {
            super("SHA384withRSAandMGF1", new RSABlindedEngine(), new SHA384Digest());
        }
    }

    public static class SHA256withRSA extends JDKPSSSigner
    {

        public SHA256withRSA()
        {
            super("SHA256withRSAandMGF1", new RSABlindedEngine(), new SHA256Digest());
        }
    }

    public static class SHA224withRSA extends JDKPSSSigner
    {

        public SHA224withRSA()
        {
            super("SHA224withRSAandMGF1", new RSABlindedEngine(), new SHA224Digest());
        }
    }

    public static class SHA1withRSA extends JDKPSSSigner
    {

        public SHA1withRSA()
        {
            super("SHA1withRSAandMGF1", new RSABlindedEngine(), new SHA1Digest());
        }
    }

    public static class PSSwithRSA extends JDKPSSSigner
    {

        public PSSwithRSA()
        {
            super("SHA1withRSAandMGF1", new RSABlindedEngine(), null);
        }
    }


    protected JDKPSSSigner(String s, AsymmetricBlockCipher asymmetricblockcipher, Digest digest1)
    {
        super(s);
        signer = asymmetricblockcipher;
        digest = digest1;
        if(digest1 != null)
            saltLength = digest1.getDigestSize();
        else
            saltLength = 20;
    }

    protected void engineInitVerify(PublicKey publickey)
        throws InvalidKeyException
    {
        if(!(publickey instanceof RSAPublicKey))
        {
            throw new InvalidKeyException("Supplied key is not a RSAPublicKey instance");
        } else
        {
            pss = new PSSSigner(signer, digest, saltLength);
            pss.init(false, RSAUtil.generatePublicKeyParameter((RSAPublicKey)publickey));
            return;
        }
    }

    protected void engineInitSign(PrivateKey privatekey, SecureRandom securerandom)
        throws InvalidKeyException
    {
        if(!(privatekey instanceof RSAPrivateKey))
        {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        } else
        {
            pss = new PSSSigner(signer, digest, saltLength);
            pss.init(true, new ParametersWithRandom(RSAUtil.generatePrivateKeyParameter((RSAPrivateKey)privatekey), securerandom));
            return;
        }
    }

    protected void engineInitSign(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(!(privatekey instanceof RSAPrivateKey))
        {
            throw new InvalidKeyException("Supplied key is not a RSAPrivateKey instance");
        } else
        {
            pss = new PSSSigner(signer, digest, saltLength);
            pss.init(true, RSAUtil.generatePrivateKeyParameter((RSAPrivateKey)privatekey));
            return;
        }
    }

    protected void engineUpdate(byte byte0)
        throws SignatureException
    {
        pss.update(byte0);
    }

    protected void engineUpdate(byte abyte0[], int i, int j)
        throws SignatureException
    {
        pss.update(abyte0, i, j);
    }

    protected byte[] engineSign()
        throws SignatureException
    {
        return pss.generateSignature();
        CryptoException cryptoexception;
        cryptoexception;
        throw new SignatureException(cryptoexception.getMessage());
    }

    protected boolean engineVerify(byte abyte0[])
        throws SignatureException
    {
        return pss.verifySignature(abyte0);
    }

    protected void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec)
        throws InvalidParameterException
    {
        if(algorithmparameterspec instanceof PSSParameterSpec)
            saltLength = ((PSSParameterSpec)algorithmparameterspec).getSaltLength();
        else
            throw new InvalidParameterException("Only PSSParameterSpec supported");
    }

    protected AlgorithmParameters engineGetParameters()
    {
        if(engineParams == null)
            try
            {
                engineParams = AlgorithmParameters.getInstance("PSS", "BC");
                engineParams.init(new PSSParameterSpec(saltLength));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.toString());
            }
        return engineParams;
    }

    /**
     * @deprecated Method engineSetParameter is deprecated
     */

    protected void engineSetParameter(String s, Object obj)
    {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    protected Object engineGetParameter(String s)
    {
        throw new UnsupportedOperationException("engineGetParameter unsupported");
    }

    private AsymmetricBlockCipher signer;
    private Digest digest;
    private int saltLength;
    private AlgorithmParameters engineParams;
    private PSSSigner pss;
}
