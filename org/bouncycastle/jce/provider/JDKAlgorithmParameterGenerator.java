// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import javax.crypto.spec.*;
import org.bouncycastle.crypto.generators.*;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public abstract class JDKAlgorithmParameterGenerator extends AlgorithmParameterGeneratorSpi
{
    public static class IDEA extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for IDEA parameter generation.");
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
                algorithmparameters = AlgorithmParameters.getInstance("IDEA", "BC");
                algorithmparameters.init(new IvParameterSpec(abyte0));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        public IDEA()
        {
        }
    }

    public static class RC2 extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(algorithmparameterspec instanceof RC2ParameterSpec)
            {
                spec = (RC2ParameterSpec)algorithmparameterspec;
                return;
            } else
            {
                throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for RC2 parameter generation.");
            }
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            AlgorithmParameters algorithmparameters;
            if(spec == null)
            {
                byte abyte0[] = new byte[8];
                if(random == null)
                    random = new SecureRandom();
                random.nextBytes(abyte0);
                try
                {
                    algorithmparameters = AlgorithmParameters.getInstance("RC2", "BC");
                    algorithmparameters.init(new IvParameterSpec(abyte0));
                }
                catch(Exception exception1)
                {
                    throw new RuntimeException(exception1.getMessage());
                }
            } else
            {
                try
                {
                    algorithmparameters = AlgorithmParameters.getInstance("RC2", "BC");
                    algorithmparameters.init(spec);
                }
                catch(Exception exception)
                {
                    throw new RuntimeException(exception.getMessage());
                }
            }
            return algorithmparameters;
        }

        RC2ParameterSpec spec;

        public RC2()
        {
            spec = null;
        }
    }

    public static class DES extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DES parameter generation.");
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
                algorithmparameters = AlgorithmParameters.getInstance("DES", "BC");
                algorithmparameters.init(new IvParameterSpec(abyte0));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        public DES()
        {
        }
    }

    public static class ElGamal extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof DHGenParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
            } else
            {
                DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
                strength = dhgenparameterspec.getPrimeSize();
                l = dhgenparameterspec.getExponentSize();
                random = securerandom;
                return;
            }
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            ElGamalParametersGenerator elgamalparametersgenerator = new ElGamalParametersGenerator();
            if(random != null)
                elgamalparametersgenerator.init(strength, 20, random);
            else
                elgamalparametersgenerator.init(strength, 20, new SecureRandom());
            ElGamalParameters elgamalparameters = elgamalparametersgenerator.generateParameters();
            AlgorithmParameters algorithmparameters;
            try
            {
                algorithmparameters = AlgorithmParameters.getInstance("ElGamal", "BC");
                algorithmparameters.init(new DHParameterSpec(elgamalparameters.getP(), elgamalparameters.getG(), l));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        private int l;

        public ElGamal()
        {
            l = 0;
        }
    }

    public static class GOST3410 extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for GOST3410 parameter generation.");
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            GOST3410ParametersGenerator gost3410parametersgenerator = new GOST3410ParametersGenerator();
            if(random != null)
                gost3410parametersgenerator.init(strength, 2, random);
            else
                gost3410parametersgenerator.init(strength, 2, new SecureRandom());
            GOST3410Parameters gost3410parameters = gost3410parametersgenerator.generateParameters();
            AlgorithmParameters algorithmparameters;
            try
            {
                algorithmparameters = AlgorithmParameters.getInstance("GOST3410", "BC");
                algorithmparameters.init(new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gost3410parameters.getP(), gost3410parameters.getQ(), gost3410parameters.getA())));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        public GOST3410()
        {
        }
    }

    public static class DSA extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(int i, SecureRandom securerandom)
        {
            if(i < 512 || i > 1024 || i % 64 != 0)
            {
                throw new InvalidParameterException("strength must be from 512 - 1024 and a multiple of 64");
            } else
            {
                strength = i;
                random = securerandom;
                return;
            }
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSA parameter generation.");
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            DSAParametersGenerator dsaparametersgenerator = new DSAParametersGenerator();
            if(random != null)
                dsaparametersgenerator.init(strength, 20, random);
            else
                dsaparametersgenerator.init(strength, 20, new SecureRandom());
            DSAParameters dsaparameters = dsaparametersgenerator.generateParameters();
            AlgorithmParameters algorithmparameters;
            try
            {
                algorithmparameters = AlgorithmParameters.getInstance("DSA", "BC");
                algorithmparameters.init(new DSAParameterSpec(dsaparameters.getP(), dsaparameters.getQ(), dsaparameters.getG()));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        public DSA()
        {
        }
    }

    public static class DH extends JDKAlgorithmParameterGenerator
    {

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
            throws InvalidAlgorithmParameterException
        {
            if(!(algorithmparameterspec instanceof DHGenParameterSpec))
            {
                throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
            } else
            {
                DHGenParameterSpec dhgenparameterspec = (DHGenParameterSpec)algorithmparameterspec;
                strength = dhgenparameterspec.getPrimeSize();
                l = dhgenparameterspec.getExponentSize();
                random = securerandom;
                return;
            }
        }

        protected AlgorithmParameters engineGenerateParameters()
        {
            DHParametersGenerator dhparametersgenerator = new DHParametersGenerator();
            if(random != null)
                dhparametersgenerator.init(strength, 20, random);
            else
                dhparametersgenerator.init(strength, 20, new SecureRandom());
            DHParameters dhparameters = dhparametersgenerator.generateParameters();
            AlgorithmParameters algorithmparameters;
            try
            {
                algorithmparameters = AlgorithmParameters.getInstance("DH", "BC");
                algorithmparameters.init(new DHParameterSpec(dhparameters.getP(), dhparameters.getG(), l));
            }
            catch(Exception exception)
            {
                throw new RuntimeException(exception.getMessage());
            }
            return algorithmparameters;
        }

        private int l;

        public DH()
        {
            l = 0;
        }
    }


    public JDKAlgorithmParameterGenerator()
    {
        strength = 1024;
    }

    protected void engineInit(int i, SecureRandom securerandom)
    {
        strength = i;
        random = securerandom;
    }

    protected SecureRandom random;
    protected int strength;
}
