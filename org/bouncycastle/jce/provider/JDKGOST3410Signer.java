// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.ECGOST3410Signer;
import org.bouncycastle.crypto.signers.GOST3410Signer;
import org.bouncycastle.jce.interfaces.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ECUtil, GOST3410Util, JDKKeyFactory

public class JDKGOST3410Signer extends Signature
    implements PKCSObjectIdentifiers, X509ObjectIdentifiers
{
    public static class ecgost3410 extends JDKGOST3410Signer
    {

        public ecgost3410()
        {
            super("GOST3411withECGOST3410", new GOST3411Digest(), new ECGOST3410Signer());
        }
    }

    public static class gost3410 extends JDKGOST3410Signer
    {

        public gost3410()
        {
            super("GOST3411withGOST3410", new GOST3411Digest(), new GOST3410Signer());
        }
    }


    protected JDKGOST3410Signer(String s, Digest digest1, DSA dsa)
    {
        super(s);
        digest = digest1;
        signer = dsa;
    }

    protected void engineInitVerify(PublicKey publickey)
        throws InvalidKeyException
    {
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter;
        if(publickey instanceof ECPublicKey)
            asymmetrickeyparameter = ECUtil.generatePublicKeyParameter(publickey);
        else
        if(publickey instanceof GOST3410Key)
            asymmetrickeyparameter = GOST3410Util.generatePublicKeyParameter(publickey);
        else
            try
            {
                byte abyte0[] = publickey.getEncoded();
                publickey = JDKKeyFactory.createPublicKeyFromDERStream(abyte0);
                if(publickey instanceof ECPublicKey)
                    asymmetrickeyparameter = ECUtil.generatePublicKeyParameter(publickey);
                else
                    throw new InvalidKeyException("can't recognise key type in DSA based signer");
            }
            catch(Exception exception)
            {
                throw new InvalidKeyException("can't recognise key type in DSA based signer");
            }
        digest.reset();
        signer.init(false, asymmetrickeyparameter);
    }

    protected void engineInitSign(PrivateKey privatekey, SecureRandom securerandom)
        throws InvalidKeyException
    {
        random = securerandom;
        engineInitSign(privatekey);
    }

    protected void engineInitSign(PrivateKey privatekey)
        throws InvalidKeyException
    {
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter;
        if(privatekey instanceof ECKey)
            asymmetrickeyparameter = ECUtil.generatePrivateKeyParameter(privatekey);
        else
            asymmetrickeyparameter = GOST3410Util.generatePrivateKeyParameter(privatekey);
        digest.reset();
        if(random != null)
            signer.init(true, new ParametersWithRandom(asymmetrickeyparameter, random));
        else
            signer.init(true, asymmetrickeyparameter);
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
        byte abyte1[];
        abyte1 = new byte[64];
        BigInteger abiginteger[] = signer.generateSignature(abyte0);
        byte abyte2[] = abiginteger[0].toByteArray();
        byte abyte3[] = abiginteger[1].toByteArray();
        if(abyte3[0] != 0)
            System.arraycopy(abyte3, 0, abyte1, 32 - abyte3.length, abyte3.length);
        else
            System.arraycopy(abyte3, 1, abyte1, 32 - (abyte3.length - 1), abyte3.length - 1);
        if(abyte2[0] != 0)
            System.arraycopy(abyte2, 0, abyte1, 64 - abyte2.length, abyte2.length);
        else
            System.arraycopy(abyte2, 1, abyte1, 64 - (abyte2.length - 1), abyte2.length - 1);
        return abyte1;
        Exception exception;
        exception;
        throw new SignatureException(exception.toString());
    }

    protected boolean engineVerify(byte abyte0[])
        throws SignatureException
    {
        byte abyte1[] = new byte[digest.getDigestSize()];
        digest.doFinal(abyte1, 0);
        BigInteger abiginteger[];
        try
        {
            byte abyte2[] = new byte[32];
            byte abyte3[] = new byte[32];
            System.arraycopy(abyte0, 0, abyte3, 0, 32);
            System.arraycopy(abyte0, 32, abyte2, 0, 32);
            abiginteger = new BigInteger[2];
            abiginteger[0] = new BigInteger(1, abyte2);
            abiginteger[1] = new BigInteger(1, abyte3);
        }
        catch(Exception exception)
        {
            throw new SignatureException("error decoding signature bytes.");
        }
        return signer.verifySignature(abyte1, abiginteger[0], abiginteger[1]);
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

    private Digest digest;
    private DSA signer;
    private SecureRandom random;
}
