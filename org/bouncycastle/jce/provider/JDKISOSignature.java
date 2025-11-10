// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.engines.RSABlindedEngine;
import org.bouncycastle.crypto.signers.ISO9796d2Signer;

// Referenced classes of package org.bouncycastle.jce.provider:
//            RSAUtil

public class JDKISOSignature extends Signature
{
    public static class RIPEMD160WithRSAEncryption extends JDKISOSignature
    {

        public RIPEMD160WithRSAEncryption()
        {
            super("RIPEMD160withRSA/ISO9796-2", new RIPEMD160Digest(), new RSABlindedEngine());
        }
    }

    public static class MD5WithRSAEncryption extends JDKISOSignature
    {

        public MD5WithRSAEncryption()
        {
            super("MD5withRSA/ISO9796-2", new MD5Digest(), new RSABlindedEngine());
        }
    }

    public static class SHA1WithRSAEncryption extends JDKISOSignature
    {

        public SHA1WithRSAEncryption()
        {
            super("SHA1withRSA/ISO9796-2", new SHA1Digest(), new RSABlindedEngine());
        }
    }


    protected JDKISOSignature(String s, Digest digest, AsymmetricBlockCipher asymmetricblockcipher)
    {
        super(s);
        signer = new ISO9796d2Signer(asymmetricblockcipher, digest, true);
    }

    protected void engineInitVerify(PublicKey publickey)
        throws InvalidKeyException
    {
        org.bouncycastle.crypto.params.RSAKeyParameters rsakeyparameters = RSAUtil.generatePublicKeyParameter((RSAPublicKey)publickey);
        signer.init(false, rsakeyparameters);
    }

    protected void engineInitSign(PrivateKey privatekey)
        throws InvalidKeyException
    {
        org.bouncycastle.crypto.params.RSAKeyParameters rsakeyparameters = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey)privatekey);
        signer.init(true, rsakeyparameters);
    }

    protected void engineUpdate(byte byte0)
        throws SignatureException
    {
        signer.update(byte0);
    }

    protected void engineUpdate(byte abyte0[], int i, int j)
        throws SignatureException
    {
        signer.update(abyte0, i, j);
    }

    protected byte[] engineSign()
        throws SignatureException
    {
        byte abyte0[] = signer.generateSignature();
        return abyte0;
        Exception exception;
        exception;
        throw new SignatureException(exception.toString());
    }

    protected boolean engineVerify(byte abyte0[])
        throws SignatureException
    {
        boolean flag = signer.verifySignature(abyte0);
        return flag;
    }

    protected void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec)
    {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /**
     * @deprecated Method engineSetParameter is deprecated
     */

    protected void engineSetParameter(String s, Object obj)
    {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    /**
     * @deprecated Method engineGetParameter is deprecated
     */

    protected Object engineGetParameter(String s)
    {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    private ISO9796d2Signer signer;
}
