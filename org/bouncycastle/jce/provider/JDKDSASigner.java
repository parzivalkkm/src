// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.interfaces.DSAKey;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.signers.*;
import org.bouncycastle.jce.interfaces.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ECUtil, GOST3410Util, DSAUtil, JDKKeyFactory

public class JDKDSASigner extends Signature
    implements PKCSObjectIdentifiers, X509ObjectIdentifiers
{
    private static class NullDigest
        implements Digest
    {

        public String getAlgorithmName()
        {
            return "NULL";
        }

        public int getDigestSize()
        {
            return bOut.size();
        }

        public void update(byte byte0)
        {
            bOut.write(byte0);
        }

        public void update(byte abyte0[], int i, int j)
        {
            bOut.write(abyte0, i, j);
        }

        public int doFinal(byte abyte0[], int i)
        {
            byte abyte1[] = bOut.toByteArray();
            System.arraycopy(abyte1, 0, abyte0, i, abyte1.length);
            return abyte1.length;
        }

        public void reset()
        {
            bOut.reset();
        }

        private ByteArrayOutputStream bOut;

        private NullDigest()
        {
            bOut = new ByteArrayOutputStream();
        }

    }

    public static class ecNR512 extends JDKDSASigner
    {

        public ecNR512()
        {
            super("SHA512withECNR", new SHA512Digest(), new ECNRSigner());
        }
    }

    public static class ecNR384 extends JDKDSASigner
    {

        public ecNR384()
        {
            super("SHA384withECNR", new SHA384Digest(), new ECNRSigner());
        }
    }

    public static class ecNR256 extends JDKDSASigner
    {

        public ecNR256()
        {
            super("SHA256withECNR", new SHA256Digest(), new ECNRSigner());
        }
    }

    public static class ecNR224 extends JDKDSASigner
    {

        public ecNR224()
        {
            super("SHA224withECNR", new SHA224Digest(), new ECNRSigner());
        }
    }

    public static class ecNR extends JDKDSASigner
    {

        public ecNR()
        {
            super("SHA1withECNR", new SHA1Digest(), new ECNRSigner());
        }
    }

    public static class ecDSARipeMD160 extends JDKDSASigner
    {

        public ecDSARipeMD160()
        {
            super("RIPEMD160withECDSA", new RIPEMD160Digest(), new ECDSASigner());
        }
    }

    public static class ecDSA512 extends JDKDSASigner
    {

        public ecDSA512()
        {
            super("SHA512withECDSA", new SHA512Digest(), new ECDSASigner());
        }
    }

    public static class ecDSA384 extends JDKDSASigner
    {

        public ecDSA384()
        {
            super("SHA384withECDSA", new SHA384Digest(), new ECDSASigner());
        }
    }

    public static class ecDSA256 extends JDKDSASigner
    {

        public ecDSA256()
        {
            super("SHA256withECDSA", new SHA256Digest(), new ECDSASigner());
        }
    }

    public static class ecDSA224 extends JDKDSASigner
    {

        public ecDSA224()
        {
            super("SHA224withECDSA", new SHA224Digest(), new ECDSASigner());
        }
    }

    public static class ecDSA extends JDKDSASigner
    {

        public ecDSA()
        {
            super("SHA1withECDSA", new SHA1Digest(), new ECDSASigner());
        }
    }

    public static class noneDSA extends JDKDSASigner
    {

        public noneDSA()
        {
            super("NONEwithDSA", new NullDigest(), new DSASigner());
        }
    }

    public static class dsa512 extends JDKDSASigner
    {

        public dsa512()
        {
            super("SHA512withDSA", new SHA512Digest(), new DSASigner());
        }
    }

    public static class dsa384 extends JDKDSASigner
    {

        public dsa384()
        {
            super("SHA384withDSA", new SHA384Digest(), new DSASigner());
        }
    }

    public static class dsa256 extends JDKDSASigner
    {

        public dsa256()
        {
            super("SHA256withDSA", new SHA256Digest(), new DSASigner());
        }
    }

    public static class dsa224 extends JDKDSASigner
    {

        public dsa224()
        {
            super("SHA224withDSA", new SHA224Digest(), new DSASigner());
        }
    }

    public static class stdDSA extends JDKDSASigner
    {

        public stdDSA()
        {
            super("SHA1withDSA", new SHA1Digest(), new DSASigner());
        }
    }


    protected JDKDSASigner(String s, Digest digest1, DSA dsa)
    {
        super(s);
        digest = digest1;
        signer = dsa;
    }

    protected void engineInitVerify(PublicKey publickey)
        throws InvalidKeyException
    {
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter = null;
        if(publickey instanceof ECPublicKey)
            asymmetrickeyparameter = ECUtil.generatePublicKeyParameter(publickey);
        else
        if(publickey instanceof GOST3410Key)
            asymmetrickeyparameter = GOST3410Util.generatePublicKeyParameter(publickey);
        else
        if(publickey instanceof DSAKey)
            asymmetrickeyparameter = DSAUtil.generatePublicKeyParameter(publickey);
        else
            try
            {
                byte abyte0[] = publickey.getEncoded();
                publickey = JDKKeyFactory.createPublicKeyFromDERStream(abyte0);
                if(publickey instanceof ECPublicKey)
                    asymmetrickeyparameter = ECUtil.generatePublicKeyParameter(publickey);
                else
                if(publickey instanceof DSAKey)
                    asymmetrickeyparameter = DSAUtil.generatePublicKeyParameter(publickey);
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
        org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter = null;
        if(privatekey instanceof ECKey)
            asymmetrickeyparameter = ECUtil.generatePrivateKeyParameter(privatekey);
        else
        if(privatekey instanceof GOST3410Key)
            asymmetrickeyparameter = GOST3410Util.generatePrivateKeyParameter(privatekey);
        else
            asymmetrickeyparameter = DSAUtil.generatePrivateKeyParameter(privatekey);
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
        BigInteger abiginteger[] = signer.generateSignature(abyte0);
        return derEncode(abiginteger[0], abiginteger[1]);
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
            abiginteger = derDecode(abyte0);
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

    private byte[] derEncode(BigInteger biginteger, BigInteger biginteger1)
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(biginteger));
        asn1encodablevector.add(new DERInteger(biginteger1));
        deroutputstream.writeObject(new DERSequence(asn1encodablevector));
        return bytearrayoutputstream.toByteArray();
    }

    private BigInteger[] derDecode(byte abyte0[])
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        BigInteger abiginteger[] = new BigInteger[2];
        abiginteger[0] = ((DERInteger)asn1sequence.getObjectAt(0)).getValue();
        abiginteger[1] = ((DERInteger)asn1sequence.getObjectAt(1)).getValue();
        return abiginteger;
    }

    private Digest digest;
    private DSA signer;
    private SecureRandom random;
}
