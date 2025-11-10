// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.*;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.generators.*;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.spec.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEECPublicKey, JCEECPrivateKey, ProviderUtil, JCEElGamalPublicKey, 
//            JCEElGamalPrivateKey, JDKGOST3410PublicKey, JDKGOST3410PrivateKey, JDKDSAPublicKey, 
//            JDKDSAPrivateKey, JCEDHPublicKey, JCEDHPrivateKey, JCERSAPublicKey, 
//            JCERSAPrivateCrtKey

public abstract class JDKKeyPairGenerator extends KeyPairGenerator
{
    public static class ECDHC extends EC
    {

        public ECDHC()
        {
            super("ECDHC");
        }
    }

    public static class ECDH extends EC
    {

        public ECDH()
        {
            super("ECDH");
        }
    }

    public static class ECGOST3410 extends EC
    {

        public ECGOST3410()
        {
            super("ECGOST3410");
        }
    }

    public static class ECDSA extends EC
    {

        public ECDSA()
        {
            super("ECDSA");
        }
    }

    public static class EC extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            strength = i;
            random = securerandom;
            ecParams = (ECParameterSpec)ecParameters.get(new Integer(i));
            if(ecParams != null)
            {
                param = new ECKeyGenerationParameters(new ECDomainParameters(ecParams.getCurve(), ecParams.getG(), ecParams.getN()), securerandom);
                engine.init(param);
                initialised = true;
            }
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(algorithmparameterspec == null && ProviderUtil.getEcImplicitlyCa() != null)
            {
                ECParameterSpec ecparameterspec = ProviderUtil.getEcImplicitlyCa();
                ecParams = null;
                param = new ECKeyGenerationParameters(new ECDomainParameters(ecparameterspec.getCurve(), ecparameterspec.getG(), ecparameterspec.getN()), securerandom);
                engine.init(param);
                initialised = true;
            } else
            {
                if(algorithmparameterspec == null && ProviderUtil.getEcImplicitlyCa() == null)
                    throw new InvalidAlgorithmParameterException("null parameter passed by no implicitCA set");
                if(!(algorithmparameterspec instanceof ECParameterSpec))
                    throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec");
                ecParams = (ECParameterSpec)algorithmparameterspec;
                param = new ECKeyGenerationParameters(new ECDomainParameters(ecParams.getCurve(), ecParams.getG(), ecParams.getN()), securerandom);
                engine.init(param);
            }
            initialised = true;
        }

        public KeyPair generateKeyPair()
        {
            if(!initialised)
                throw new IllegalStateException("EC Key Pair Generator not initialised");
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            ECPublicKeyParameters ecpublickeyparameters = (ECPublicKeyParameters)asymmetriccipherkeypair.getPublic();
            ECPrivateKeyParameters ecprivatekeyparameters = (ECPrivateKeyParameters)asymmetriccipherkeypair.getPrivate();
            if(ecParams == null)
            {
                return new KeyPair(new JCEECPublicKey(algorithm, ecpublickeyparameters), new JCEECPrivateKey(algorithm, ecprivatekeyparameters));
            } else
            {
                ECParameterSpec ecparameterspec = ecParams;
                return new KeyPair(new JCEECPublicKey(algorithm, ecpublickeyparameters, ecparameterspec), new JCEECPrivateKey(algorithm, ecprivatekeyparameters, ecparameterspec));
            }
        }

        ECKeyGenerationParameters param;
        ECKeyPairGenerator engine;
        ECParameterSpec ecParams;
        int strength;
        int certainty;
        SecureRandom random;
        boolean initialised;
        String algorithm;
        private static Hashtable ecParameters;

        static 
        {
            ecParameters = new Hashtable();
            ecParameters.put(new Integer(192), ECNamedCurveTable.getParameterSpec("prime192v1"));
            ecParameters.put(new Integer(239), ECNamedCurveTable.getParameterSpec("prime239v1"));
            ecParameters.put(new Integer(256), ECNamedCurveTable.getParameterSpec("prime256v1"));
        }

        public EC()
        {
            super("EC");
            engine = new ECKeyPairGenerator();
            ecParams = null;
            strength = 239;
            certainty = 50;
            random = new SecureRandom();
            initialised = false;
            algorithm = "EC";
        }

        public EC(String s)
        {
            super(s);
            engine = new ECKeyPairGenerator();
            ecParams = null;
            strength = 239;
            certainty = 50;
            random = new SecureRandom();
            initialised = false;
            algorithm = s;
        }
    }

    public static class ElGamal extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            strength = i;
            random = securerandom;
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof ElGamalParameterSpec) && !(algorithmparameterspec instanceof DHParameterSpec))
                throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec or an ElGamalParameterSpec");
            if(algorithmparameterspec instanceof ElGamalParameterSpec)
            {
                ElGamalParameterSpec elgamalparameterspec = (ElGamalParameterSpec)algorithmparameterspec;
                param = new ElGamalKeyGenerationParameters(securerandom, new ElGamalParameters(elgamalparameterspec.getP(), elgamalparameterspec.getG()));
            } else
            {
                DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
                param = new ElGamalKeyGenerationParameters(securerandom, new ElGamalParameters(dhparameterspec.getP(), dhparameterspec.getG(), dhparameterspec.getL()));
            }
            engine.init(param);
            initialised = true;
        }

        public KeyPair generateKeyPair()
        {
            if(!initialised)
            {
                ElGamalParametersGenerator elgamalparametersgenerator = new ElGamalParametersGenerator();
                elgamalparametersgenerator.init(strength, certainty, random);
                param = new ElGamalKeyGenerationParameters(random, elgamalparametersgenerator.generateParameters());
                engine.init(param);
                initialised = true;
            }
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            ElGamalPublicKeyParameters elgamalpublickeyparameters = (ElGamalPublicKeyParameters)asymmetriccipherkeypair.getPublic();
            ElGamalPrivateKeyParameters elgamalprivatekeyparameters = (ElGamalPrivateKeyParameters)asymmetriccipherkeypair.getPrivate();
            return new KeyPair(new JCEElGamalPublicKey(elgamalpublickeyparameters), new JCEElGamalPrivateKey(elgamalprivatekeyparameters));
        }

        ElGamalKeyGenerationParameters param;
        ElGamalKeyPairGenerator engine;
        int strength;
        int certainty;
        SecureRandom random;
        boolean initialised;

        public ElGamal()
        {
            super("ElGamal");
            engine = new ElGamalKeyPairGenerator();
            strength = 1024;
            certainty = 20;
            random = new SecureRandom();
            initialised = false;
        }
    }

    public static class GOST3410 extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            strength = i;
            random = securerandom;
        }

        private void init(GOST3410ParameterSpec gost3410parameterspec, SecureRandom securerandom)
        {
            GOST3410PublicKeyParameterSetSpec gost3410publickeyparametersetspec = gost3410parameterspec.getPublicKeyParameters();
            param = new GOST3410KeyGenerationParameters(securerandom, new GOST3410Parameters(gost3410publickeyparametersetspec.getP(), gost3410publickeyparametersetspec.getQ(), gost3410publickeyparametersetspec.getA()));
            engine.init(param);
            gost3410Params = gost3410parameterspec;
            initialised = true;
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof GOST3410ParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("parameter object not a GOST3410ParameterSpec");
            } else
            {
                init((GOST3410ParameterSpec)algorithmparameterspec, securerandom);
                return;
            }
        }

        public KeyPair generateKeyPair()
        {
            if(!initialised)
                init(new GOST3410ParameterSpec(CryptoProObjectIdentifiers.gostR3410_94_CryptoPro_A.getId()), new SecureRandom());
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            GOST3410PublicKeyParameters gost3410publickeyparameters = (GOST3410PublicKeyParameters)asymmetriccipherkeypair.getPublic();
            GOST3410PrivateKeyParameters gost3410privatekeyparameters = (GOST3410PrivateKeyParameters)asymmetriccipherkeypair.getPrivate();
            return new KeyPair(new JDKGOST3410PublicKey(gost3410publickeyparameters, gost3410Params), new JDKGOST3410PrivateKey(gost3410privatekeyparameters, gost3410Params));
        }

        GOST3410KeyGenerationParameters param;
        GOST3410KeyPairGenerator engine;
        GOST3410ParameterSpec gost3410Params;
        int strength;
        SecureRandom random;
        boolean initialised;

        public GOST3410()
        {
            super("GOST3410");
            engine = new GOST3410KeyPairGenerator();
            strength = 1024;
            random = null;
            initialised = false;
        }
    }

    public static class DSA extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            if(i < 512 || i > 1024 || i % 64 != 0)
            {
                throw new IllegalArgumentException("strength must be from 512 - 1024 and a multiple of 64");
            } else
            {
                strength = i;
                random = securerandom;
                return;
            }
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof DSAParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("parameter object not a DSAParameterSpec");
            } else
            {
                DSAParameterSpec dsaparameterspec = (DSAParameterSpec)algorithmparameterspec;
                param = new DSAKeyGenerationParameters(securerandom, new DSAParameters(dsaparameterspec.getP(), dsaparameterspec.getQ(), dsaparameterspec.getG()));
                engine.init(param);
                initialised = true;
                return;
            }
        }

        public KeyPair generateKeyPair()
        {
            if(!initialised)
            {
                DSAParametersGenerator dsaparametersgenerator = new DSAParametersGenerator();
                dsaparametersgenerator.init(strength, certainty, random);
                param = new DSAKeyGenerationParameters(random, dsaparametersgenerator.generateParameters());
                engine.init(param);
                initialised = true;
            }
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            DSAPublicKeyParameters dsapublickeyparameters = (DSAPublicKeyParameters)asymmetriccipherkeypair.getPublic();
            DSAPrivateKeyParameters dsaprivatekeyparameters = (DSAPrivateKeyParameters)asymmetriccipherkeypair.getPrivate();
            return new KeyPair(new JDKDSAPublicKey(dsapublickeyparameters), new JDKDSAPrivateKey(dsaprivatekeyparameters));
        }

        DSAKeyGenerationParameters param;
        DSAKeyPairGenerator engine;
        int strength;
        int certainty;
        SecureRandom random;
        boolean initialised;

        public DSA()
        {
            super("DSA");
            engine = new DSAKeyPairGenerator();
            strength = 1024;
            certainty = 20;
            random = new SecureRandom();
            initialised = false;
        }
    }

    public static class DH extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            strength = i;
            random = securerandom;
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof DHParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec");
            } else
            {
                DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
                param = new DHKeyGenerationParameters(securerandom, new DHParameters(dhparameterspec.getP(), dhparameterspec.getG(), null, dhparameterspec.getL()));
                engine.init(param);
                initialised = true;
                return;
            }
        }

        public KeyPair generateKeyPair()
        {
            if(!initialised)
            {
                DHParametersGenerator dhparametersgenerator = new DHParametersGenerator();
                dhparametersgenerator.init(strength, certainty, random);
                param = new DHKeyGenerationParameters(random, dhparametersgenerator.generateParameters());
                engine.init(param);
                initialised = true;
            }
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            DHPublicKeyParameters dhpublickeyparameters = (DHPublicKeyParameters)asymmetriccipherkeypair.getPublic();
            DHPrivateKeyParameters dhprivatekeyparameters = (DHPrivateKeyParameters)asymmetriccipherkeypair.getPrivate();
            return new KeyPair(new JCEDHPublicKey(dhpublickeyparameters), new JCEDHPrivateKey(dhprivatekeyparameters));
        }

        DHKeyGenerationParameters param;
        DHBasicKeyPairGenerator engine;
        int strength;
        int certainty;
        SecureRandom random;
        boolean initialised;

        public DH()
        {
            super("DH");
            engine = new DHBasicKeyPairGenerator();
            strength = 1024;
            certainty = 20;
            random = new SecureRandom();
            initialised = false;
        }
    }

    public static class RSA extends JDKKeyPairGenerator
    {

        public void initialize(int i, SecureRandom securerandom)
        {
            param = new RSAKeyGenerationParameters(defaultPublicExponent, securerandom, i, 12);
            engine.init(param);
        }

        public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof RSAKeyGenParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("parameter object not a RSAKeyGenParameterSpec");
            } else
            {
                RSAKeyGenParameterSpec rsakeygenparameterspec = (RSAKeyGenParameterSpec)algorithmparameterspec;
                param = new RSAKeyGenerationParameters(rsakeygenparameterspec.getPublicExponent(), securerandom, rsakeygenparameterspec.getKeysize(), 12);
                engine.init(param);
                return;
            }
        }

        public KeyPair generateKeyPair()
        {
            AsymmetricCipherKeyPair asymmetriccipherkeypair = engine.generateKeyPair();
            RSAKeyParameters rsakeyparameters = (RSAKeyParameters)asymmetriccipherkeypair.getPublic();
            RSAPrivateCrtKeyParameters rsaprivatecrtkeyparameters = (RSAPrivateCrtKeyParameters)asymmetriccipherkeypair.getPrivate();
            return new KeyPair(new JCERSAPublicKey(rsakeyparameters), new JCERSAPrivateCrtKey(rsaprivatecrtkeyparameters));
        }

        static final BigInteger defaultPublicExponent = BigInteger.valueOf(0x10001L);
        static final int defaultTests = 12;
        RSAKeyGenerationParameters param;
        RSAKeyPairGenerator engine;


        public RSA()
        {
            super("RSA");
            engine = new RSAKeyPairGenerator();
            param = new RSAKeyGenerationParameters(defaultPublicExponent, new SecureRandom(), 2048, 12);
            engine.init(param);
        }
    }


    public JDKKeyPairGenerator(String s)
    {
        super(s);
    }

    public abstract void initialize(int i, SecureRandom securerandom);

    public abstract KeyPair generateKeyPair();
}
