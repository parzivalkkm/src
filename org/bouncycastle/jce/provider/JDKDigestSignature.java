// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;

// Referenced classes of package org.bouncycastle.jce.provider:
//            RSAUtil

public class JDKDigestSignature extends Signature
    implements PKCSObjectIdentifiers, X509ObjectIdentifiers
{
    public static class RIPEMD256WithRSAEncryption extends JDKDigestSignature
    {

        public RIPEMD256WithRSAEncryption()
        {
            super("RIPEMD256withRSA", TeleTrusTObjectIdentifiers.ripemd256, new RIPEMD256Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class RIPEMD128WithRSAEncryption extends JDKDigestSignature
    {

        public RIPEMD128WithRSAEncryption()
        {
            super("RIPEMD128withRSA", TeleTrusTObjectIdentifiers.ripemd128, new RIPEMD128Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class RIPEMD160WithRSAEncryption extends JDKDigestSignature
    {

        public RIPEMD160WithRSAEncryption()
        {
            super("RIPEMD160withRSA", TeleTrusTObjectIdentifiers.ripemd160, new RIPEMD160Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class MD5WithRSAEncryption extends JDKDigestSignature
    {

        public MD5WithRSAEncryption()
        {
            super("MD5withRSA", PKCSObjectIdentifiers.md5, new MD5Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class MD4WithRSAEncryption extends JDKDigestSignature
    {

        public MD4WithRSAEncryption()
        {
            super("MD4withRSA", PKCSObjectIdentifiers.md4, new MD4Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class MD2WithRSAEncryption extends JDKDigestSignature
    {

        public MD2WithRSAEncryption()
        {
            super("MD2withRSA", PKCSObjectIdentifiers.md2, new MD2Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class SHA512WithRSAEncryption extends JDKDigestSignature
    {

        public SHA512WithRSAEncryption()
        {
            super("SHA512withRSA", NISTObjectIdentifiers.id_sha512, new SHA512Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class SHA384WithRSAEncryption extends JDKDigestSignature
    {

        public SHA384WithRSAEncryption()
        {
            super("SHA384withRSA", NISTObjectIdentifiers.id_sha384, new SHA384Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class SHA256WithRSAEncryption extends JDKDigestSignature
    {

        public SHA256WithRSAEncryption()
        {
            super("SHA256withRSA", NISTObjectIdentifiers.id_sha256, new SHA256Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class SHA224WithRSAEncryption extends JDKDigestSignature
    {

        public SHA224WithRSAEncryption()
        {
            super("SHA224withRSA", NISTObjectIdentifiers.id_sha224, new SHA224Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }

    public static class SHA1WithRSAEncryption extends JDKDigestSignature
    {

        public SHA1WithRSAEncryption()
        {
            super("SHA1withRSA", X509ObjectIdentifiers.id_SHA1, new SHA1Digest(), new PKCS1Encoding(new RSABlindedEngine()));
        }
    }


    protected JDKDigestSignature(String s, DERObjectIdentifier derobjectidentifier, Digest digest1, AsymmetricBlockCipher asymmetricblockcipher)
    {
        super(s);
        digest = digest1;
        cipher = asymmetricblockcipher;
        algId = new AlgorithmIdentifier(derobjectidentifier, null);
    }

    protected void engineInitVerify(PublicKey publickey)
        throws InvalidKeyException
    {
        if(!(publickey instanceof RSAPublicKey))
        {
            throw new InvalidKeyException("Supplied key (" + getType(publickey) + ") is not a RSAPublicKey instance");
        } else
        {
            org.bouncycastle.crypto.params.RSAKeyParameters rsakeyparameters = RSAUtil.generatePublicKeyParameter((RSAPublicKey)publickey);
            digest.reset();
            cipher.init(false, rsakeyparameters);
            return;
        }
    }

    protected void engineInitSign(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(!(privatekey instanceof RSAPrivateKey))
        {
            throw new InvalidKeyException("Supplied key (" + getType(privatekey) + ") is not a RSAPrivateKey instance");
        } else
        {
            org.bouncycastle.crypto.params.RSAKeyParameters rsakeyparameters = RSAUtil.generatePrivateKeyParameter((RSAPrivateKey)privatekey);
            digest.reset();
            cipher.init(true, rsakeyparameters);
            return;
        }
    }

    private String getType(Object obj)
    {
        if(obj == null)
            return null;
        else
            return obj.getClass().getName();
    }

    protected void engineUpdate(byte byte0)
        throws SignatureException
    {
        digest.update(byte0);
    }

    protected void engineUpdate(byte abyte0[], int i, int j)
        throws SignatureException
    {
        digest.update(abyte0, i, j);
    }

    protected byte[] engineSign()
        throws SignatureException
    {
        byte abyte0[];
        abyte0 = new byte[digest.getDigestSize()];
        digest.doFinal(abyte0, 0);
        byte abyte1[] = derEncode(abyte0);
        return cipher.processBlock(abyte1, 0, abyte1.length);
        Object obj;
        obj;
        throw new SignatureException("key too small for signature type");
        obj;
        throw new SignatureException(((Exception) (obj)).toString());
    }

    protected boolean engineVerify(byte abyte0[])
        throws SignatureException
    {
        byte abyte1[] = new byte[digest.getDigestSize()];
        digest.doFinal(abyte1, 0);
        byte abyte2[];
        byte abyte3[];
        try
        {
            abyte2 = cipher.processBlock(abyte0, 0, abyte0.length);
            abyte3 = derEncode(abyte1);
        }
        catch(Exception exception)
        {
            return false;
        }
        if(abyte2.length == abyte3.length)
        {
            for(int i = 0; i < abyte2.length; i++)
                if(abyte2[i] != abyte3[i])
                    return false;

        } else
        if(abyte2.length == abyte3.length - 2)
        {
            int j = abyte2.length - abyte1.length - 2;
            int k = abyte3.length - abyte1.length - 2;
            abyte3[1] -= 2;
            abyte3[3] -= 2;
            for(int l = 0; l < abyte1.length; l++)
                if(abyte2[j + l] != abyte3[k + l])
                    return false;

            for(int i1 = 0; i1 < j; i1++)
                if(abyte2[i1] != abyte3[i1])
                    return false;

        } else
        {
            return false;
        }
        return true;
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

    private byte[] derEncode(byte abyte0[])
        throws IOException
    {
        DigestInfo digestinfo = new DigestInfo(algId, abyte0);
        return digestinfo.getEncoded("DER");
    }

    private Digest digest;
    private AsymmetricBlockCipher cipher;
    private AlgorithmIdentifier algId;
}
