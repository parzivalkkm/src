// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9IntegerConverter;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.agreement.ECDHCBasicAgreement;
import org.bouncycastle.crypto.agreement.kdf.DHKDFParameters;
import org.bouncycastle.crypto.agreement.kdf.ECDHKEKGenerator;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.math.ec.ECPoint;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ECUtil

public class JCEECDHKeyAgreement extends KeyAgreementSpi
{
    public static class DHwithSHA1KDF extends JCEECDHKeyAgreement
    {

        public DHwithSHA1KDF()
        {
            super(new ECDHBasicAgreement(), new ECDHKEKGenerator(new SHA1Digest()));
        }
    }

    public static class DHC extends JCEECDHKeyAgreement
    {

        public DHC()
        {
            super(new ECDHCBasicAgreement());
        }
    }

    public static class DH extends JCEECDHKeyAgreement
    {

        public DH()
        {
            super(new ECDHBasicAgreement());
        }
    }


    private byte[] bigIntToBytes(BigInteger biginteger)
    {
        return converter.integerToBytes(biginteger, converter.getByteLength(privKey.getParameters().getG().getX()));
    }

    protected JCEECDHKeyAgreement(BasicAgreement basicagreement)
    {
        agreement = basicagreement;
    }

    protected JCEECDHKeyAgreement(BasicAgreement basicagreement, DerivationFunction derivationfunction)
    {
        agreement = basicagreement;
        kdf = derivationfunction;
    }

    protected Key engineDoPhase(Key key, boolean flag)
        throws InvalidKeyException, IllegalStateException
    {
        if(privKey == null)
            throw new IllegalStateException("EC Diffie-Hellman not initialised.");
        if(!flag)
            throw new IllegalStateException("EC Diffie-Hellman can only be between two parties.");
        if(!(key instanceof ECPublicKey))
        {
            throw new InvalidKeyException("EC Key Agreement doPhase requires ECPublicKey");
        } else
        {
            org.bouncycastle.crypto.params.AsymmetricKeyParameter asymmetrickeyparameter = ECUtil.generatePublicKeyParameter((PublicKey)key);
            result = agreement.calculateAgreement(asymmetrickeyparameter);
            return null;
        }
    }

    protected byte[] engineGenerateSecret()
        throws IllegalStateException
    {
        return bigIntToBytes(result);
    }

    protected int engineGenerateSecret(byte abyte0[], int i)
        throws IllegalStateException, ShortBufferException
    {
        byte abyte1[] = bigIntToBytes(result);
        if(abyte0.length - i < abyte1.length)
        {
            throw new ShortBufferException("ECKeyAgreement - buffer too short");
        } else
        {
            System.arraycopy(abyte1, 0, abyte0, i, abyte1.length);
            return abyte1.length;
        }
    }

    protected SecretKey engineGenerateSecret(String s)
        throws NoSuchAlgorithmException
    {
        if(kdf != null)
        {
            if(!algorithms.containsKey(s))
            {
                throw new NoSuchAlgorithmException("unknown algorithm encountered: " + s);
            } else
            {
                int i = ((Integer)algorithms.get(s)).intValue();
                DHKDFParameters dhkdfparameters = new DHKDFParameters(new DERObjectIdentifier(s), i, bigIntToBytes(result));
                byte abyte0[] = new byte[i / 8];
                kdf.init(dhkdfparameters);
                kdf.generateBytes(abyte0, 0, abyte0.length);
                return new SecretKeySpec(abyte0, s);
            }
        } else
        {
            return new SecretKeySpec(bigIntToBytes(result), s);
        }
    }

    protected void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        if(!(key instanceof ECPrivateKey))
        {
            throw new InvalidKeyException("ECKeyAgreement requires ECPrivateKey for initialisation");
        } else
        {
            privKey = (ECPrivateKeyParameters)ECUtil.generatePrivateKeyParameter((PrivateKey)key);
            agreement.init(privKey);
            return;
        }
    }

    protected void engineInit(Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        if(!(key instanceof ECPrivateKey))
        {
            throw new InvalidKeyException("ECKeyAgreement requires ECPrivateKey");
        } else
        {
            privKey = (ECPrivateKeyParameters)ECUtil.generatePrivateKeyParameter((PrivateKey)key);
            agreement.init(privKey);
            return;
        }
    }

    private static final X9IntegerConverter converter = new X9IntegerConverter();
    private static final Hashtable algorithms;
    private BigInteger result;
    private ECPrivateKeyParameters privKey;
    private BasicAgreement agreement;
    private DerivationFunction kdf;

    static 
    {
        algorithms = new Hashtable();
        Integer integer = new Integer(128);
        Integer integer1 = new Integer(192);
        Integer integer2 = new Integer(256);
        algorithms.put(NISTObjectIdentifiers.id_aes128_CBC.getId(), integer);
        algorithms.put(NISTObjectIdentifiers.id_aes192_CBC.getId(), integer1);
        algorithms.put(NISTObjectIdentifiers.id_aes256_CBC.getId(), integer2);
        algorithms.put(NISTObjectIdentifiers.id_aes128_wrap.getId(), integer);
        algorithms.put(NISTObjectIdentifiers.id_aes192_wrap.getId(), integer1);
        algorithms.put(NISTObjectIdentifiers.id_aes256_wrap.getId(), integer2);
        algorithms.put(PKCSObjectIdentifiers.id_alg_CMS3DESwrap.getId(), integer1);
    }
}
