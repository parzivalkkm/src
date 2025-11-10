// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.AlgorithmParametersSpi;
import java.security.spec.*;
import javax.crypto.spec.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.misc.CAST5CBCParameters;
import org.bouncycastle.asn1.misc.IDEACBCPar;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.jce.spec.*;

public abstract class JDKAlgorithmParameters extends AlgorithmParametersSpi
{
    public static class PSS extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            PSSParameterSpec pssparameterspec = currentSpec;
            RSASSAPSSparams rsassapssparams = new RSASSAPSSparams(RSASSAPSSparams.DEFAULT_HASH_ALGORITHM, RSASSAPSSparams.DEFAULT_MASK_GEN_FUNCTION, new DERInteger(pssparameterspec.getSaltLength()), RSASSAPSSparams.DEFAULT_TRAILER_FIELD);
            try
            {
                deroutputstream.writeObject(rsassapssparams);
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding PSSParameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(s.equalsIgnoreCase("X.509") || s.equalsIgnoreCase("ASN.1"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$java$security$spec$PSSParameterSpec != null ? JDKAlgorithmParameters.class$java$security$spec$PSSParameterSpec : (JDKAlgorithmParameters.class$java$security$spec$PSSParameterSpec = JDKAlgorithmParameters._mthclass$("java.security.spec.PSSParameterSpec"))) && (currentSpec instanceof PSSParameterSpec))
                return currentSpec;
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to PSS parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof PSSParameterSpec))
            {
                throw new InvalidParameterSpecException("PSSParameterSpec required to initialise an PSS algorithm parameters object");
            } else
            {
                currentSpec = (PSSParameterSpec)algorithmparameterspec;
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                RSASSAPSSparams rsassapssparams = new RSASSAPSSparams((ASN1Sequence)asn1inputstream.readObject());
                currentSpec = new PSSParameterSpec(rsassapssparams.getSaltLength().getValue().intValue());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid PSS Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid PSS Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(s.equalsIgnoreCase("X.509") || s.equalsIgnoreCase("ASN.1"))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "PSS Parameters";
        }

        PSSParameterSpec currentSpec;

        public PSS()
        {
        }
    }

    public static class IES extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            try
            {
                ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                asn1encodablevector.add(new DEROctetString(currentSpec.getDerivationV()));
                asn1encodablevector.add(new DEROctetString(currentSpec.getEncodingV()));
                asn1encodablevector.add(new DERInteger(currentSpec.getMacKeySize()));
                deroutputstream.writeObject(new DERSequence(asn1encodablevector));
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding IESParameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$IESParameterSpec != null ? JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$IESParameterSpec : (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$IESParameterSpec = JDKAlgorithmParameters._mthclass$("org.bouncycastle.jce.spec.IESParameterSpec"))))
                return currentSpec;
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof IESParameterSpec))
            {
                throw new InvalidParameterSpecException("IESParameterSpec required to initialise a IES algorithm parameters object");
            } else
            {
                currentSpec = (IESParameterSpec)algorithmparameterspec;
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
                currentSpec = new IESParameterSpec(((ASN1OctetString)asn1sequence.getObjectAt(0)).getOctets(), ((ASN1OctetString)asn1sequence.getObjectAt(0)).getOctets(), ((DERInteger)asn1sequence.getObjectAt(0)).getValue().intValue());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid IES Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid IES Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "IES Parameters";
        }

        IESParameterSpec currentSpec;

        public IES()
        {
        }
    }

    public static class ElGamal extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            ElGamalParameter elgamalparameter = new ElGamalParameter(currentSpec.getP(), currentSpec.getG());
            try
            {
                deroutputstream.writeObject(elgamalparameter);
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding ElGamalParameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$ElGamalParameterSpec != null ? JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$ElGamalParameterSpec : (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$ElGamalParameterSpec = JDKAlgorithmParameters._mthclass$("org.bouncycastle.jce.spec.ElGamalParameterSpec"))))
                return currentSpec;
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.DHParameterSpec"))))
                return new DHParameterSpec(currentSpec.getP(), currentSpec.getG());
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to ElGamal parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof ElGamalParameterSpec) && !(algorithmparameterspec instanceof DHParameterSpec))
                throw new InvalidParameterSpecException("DHParameterSpec required to initialise a ElGamal algorithm parameters object");
            if(algorithmparameterspec instanceof ElGamalParameterSpec)
            {
                currentSpec = (ElGamalParameterSpec)algorithmparameterspec;
            } else
            {
                DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
                currentSpec = new ElGamalParameterSpec(dhparameterspec.getP(), dhparameterspec.getG());
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                ElGamalParameter elgamalparameter = new ElGamalParameter((ASN1Sequence)asn1inputstream.readObject());
                currentSpec = new ElGamalParameterSpec(elgamalparameter.getP(), elgamalparameter.getG());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid ElGamal Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid ElGamal Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "ElGamal Parameters";
        }

        ElGamalParameterSpec currentSpec;

        public ElGamal()
        {
        }
    }

    public static class GOST3410 extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            GOST3410PublicKeyAlgParameters gost3410publickeyalgparameters = new GOST3410PublicKeyAlgParameters(new DERObjectIdentifier(currentSpec.getPublicKeyParamSetOID()), new DERObjectIdentifier(currentSpec.getDigestParamSetOID()), new DERObjectIdentifier(currentSpec.getEncryptionParamSetOID()));
            try
            {
                deroutputstream.writeObject(gost3410publickeyalgparameters);
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding GOST3410Parameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$GOST3410PublicKeyParameterSetSpec != null ? JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$GOST3410PublicKeyParameterSetSpec : (JDKAlgorithmParameters.class$org$bouncycastle$jce$spec$GOST3410PublicKeyParameterSetSpec = JDKAlgorithmParameters._mthclass$("org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec"))))
                return currentSpec;
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to GOST3410 parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof GOST3410ParameterSpec))
            {
                throw new InvalidParameterSpecException("GOST3410ParameterSpec required to initialise a GOST3410 algorithm parameters object");
            } else
            {
                currentSpec = (GOST3410ParameterSpec)algorithmparameterspec;
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                GOST3410PublicKeyAlgParameters gost3410publickeyalgparameters = new GOST3410PublicKeyAlgParameters((ASN1Sequence)asn1inputstream.readObject());
                currentSpec = new GOST3410ParameterSpec(gost3410publickeyalgparameters.getPublicKeyParamSet().getId(), gost3410publickeyalgparameters.getDigestParamSet().getId(), gost3410publickeyalgparameters.getEncryptionParamSet().getId());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid GOST3410 Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid GOST3410 Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "GOST3410 Parameters";
        }

        GOST3410ParameterSpec currentSpec;

        public GOST3410()
        {
        }
    }

    public static class DSA extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            DSAParameter dsaparameter = new DSAParameter(currentSpec.getP(), currentSpec.getQ(), currentSpec.getG());
            try
            {
                deroutputstream.writeObject(dsaparameter);
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding DSAParameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$java$security$spec$DSAParameterSpec != null ? JDKAlgorithmParameters.class$java$security$spec$DSAParameterSpec : (JDKAlgorithmParameters.class$java$security$spec$DSAParameterSpec = JDKAlgorithmParameters._mthclass$("java.security.spec.DSAParameterSpec"))))
                return currentSpec;
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to DSA parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof DSAParameterSpec))
            {
                throw new InvalidParameterSpecException("DSAParameterSpec required to initialise a DSA algorithm parameters object");
            } else
            {
                currentSpec = (DSAParameterSpec)algorithmparameterspec;
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                DSAParameter dsaparameter = new DSAParameter((ASN1Sequence)asn1inputstream.readObject());
                currentSpec = new DSAParameterSpec(dsaparameter.getP(), dsaparameter.getQ(), dsaparameter.getG());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid DSA Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid DSA Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s) || s.equalsIgnoreCase("X.509"))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "DSA Parameters";
        }

        DSAParameterSpec currentSpec;

        public DSA()
        {
        }
    }

    public static class DH extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            DHParameter dhparameter = new DHParameter(currentSpec.getP(), currentSpec.getG(), currentSpec.getL());
            try
            {
                deroutputstream.writeObject(dhparameter);
                deroutputstream.close();
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Error encoding DHParameters");
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$DHParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.DHParameterSpec"))))
                return currentSpec;
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to DH parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof DHParameterSpec))
            {
                throw new InvalidParameterSpecException("DHParameterSpec required to initialise a Diffie-Hellman algorithm parameters object");
            } else
            {
                currentSpec = (DHParameterSpec)algorithmparameterspec;
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            try
            {
                DHParameter dhparameter = new DHParameter((ASN1Sequence)asn1inputstream.readObject());
                if(dhparameter.getL() != null)
                    currentSpec = new DHParameterSpec(dhparameter.getP(), dhparameter.getG(), dhparameter.getL().intValue());
                else
                    currentSpec = new DHParameterSpec(dhparameter.getP(), dhparameter.getG());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IOException("Not a valid DH Parameter encoding.");
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
            {
                throw new IOException("Not a valid DH Parameter encoding.");
            }
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s))
                engineInit(abyte0);
            else
                throw new IOException("Unknown parameter format " + s);
        }

        protected String engineToString()
        {
            return "Diffie-Hellman Parameters";
        }

        DHParameterSpec currentSpec;

        public DH()
        {
        }
    }

    public static class PKCS12PBE extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            try
            {
                deroutputstream.writeObject(params);
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("Oooops! " + ioexception.toString());
            }
            return bytearrayoutputstream.toByteArray();
        }

        protected byte[] engineGetEncoded(String s)
        {
            if(isASN1FormatString(s))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$PBEParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$PBEParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$PBEParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.PBEParameterSpec"))))
                return new PBEParameterSpec(params.getIV(), params.getIterations().intValue());
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to PKCS12 PBE parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof PBEParameterSpec))
            {
                throw new InvalidParameterSpecException("PBEParameterSpec required to initialise a PKCS12 PBE parameters algorithm parameters object");
            } else
            {
                PBEParameterSpec pbeparameterspec = (PBEParameterSpec)algorithmparameterspec;
                params = new PKCS12PBEParams(pbeparameterspec.getSalt(), pbeparameterspec.getIterationCount());
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
            params = PKCS12PBEParams.getInstance(asn1inputstream.readObject());
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s))
            {
                engineInit(abyte0);
                return;
            } else
            {
                throw new IOException("Unknown parameters format in PKCS12 PBE parameters object");
            }
        }

        protected String engineToString()
        {
            return "PKCS12 PBE Parameters";
        }

        PKCS12PBEParams params;

        public PKCS12PBE()
        {
        }
    }

    public static class CAST5AlgorithmParameters extends JDKAlgorithmParameters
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
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.IvParameterSpec"))))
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

        public CAST5AlgorithmParameters()
        {
            keyLength = 128;
        }
    }

    public static class RC2AlgorithmParameters extends JDKAlgorithmParameters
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
                if(parameterVersion == -1)
                    return (new RC2CBCParameter(engineGetEncoded())).getEncoded();
                else
                    return (new RC2CBCParameter(parameterVersion, engineGetEncoded())).getEncoded();
            if(s.equals("RAW"))
                return engineGetEncoded();
            else
                return null;
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$RC2ParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$RC2ParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$RC2ParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.RC2ParameterSpec"))) && parameterVersion != -1)
                if(parameterVersion < 256)
                    return new RC2ParameterSpec(ekb[parameterVersion], iv);
                else
                    return new RC2ParameterSpec(parameterVersion, iv);
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.IvParameterSpec"))))
                return new IvParameterSpec(iv);
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to RC2 parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(algorithmparameterspec instanceof IvParameterSpec)
                iv = ((IvParameterSpec)algorithmparameterspec).getIV();
            else
            if(algorithmparameterspec instanceof RC2ParameterSpec)
            {
                int i = ((RC2ParameterSpec)algorithmparameterspec).getEffectiveKeyBits();
                if(i != -1)
                    if(i < 256)
                        parameterVersion = table[i];
                    else
                        parameterVersion = i;
                iv = ((RC2ParameterSpec)algorithmparameterspec).getIV();
            } else
            {
                throw new InvalidParameterSpecException("IvParameterSpec or RC2ParameterSpec required to initialise a RC2 parameters algorithm parameters object");
            }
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
                RC2CBCParameter rc2cbcparameter = RC2CBCParameter.getInstance(asn1inputstream.readObject());
                if(rc2cbcparameter.getRC2ParameterVersion() != null)
                    parameterVersion = rc2cbcparameter.getRC2ParameterVersion().intValue();
                iv = rc2cbcparameter.getIV();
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
            return "RC2 Parameters";
        }

        private short table[] = {
            189, 86, 234, 242, 162, 241, 172, 42, 176, 147, 
            209, 156, 27, 51, 253, 208, 48, 4, 182, 220, 
            125, 223, 50, 75, 247, 203, 69, 155, 49, 187, 
            33, 90, 65, 159, 225, 217, 74, 77, 158, 218, 
            160, 104, 44, 195, 39, 95, 128, 54, 62, 238, 
            251, 149, 26, 254, 206, 168, 52, 169, 19, 240, 
            166, 63, 216, 12, 120, 36, 175, 35, 82, 193, 
            103, 23, 245, 102, 144, 231, 232, 7, 184, 96, 
            72, 230, 30, 83, 243, 146, 164, 114, 140, 8, 
            21, 110, 134, 0, 132, 250, 244, 127, 138, 66, 
            25, 246, 219, 205, 20, 141, 80, 18, 186, 60, 
            6, 78, 236, 179, 53, 17, 161, 136, 142, 43, 
            148, 153, 183, 113, 116, 211, 228, 191, 58, 222, 
            150, 14, 188, 10, 237, 119, 252, 55, 107, 3, 
            121, 137, 98, 198, 215, 192, 210, 124, 106, 139, 
            34, 163, 91, 5, 93, 2, 117, 213, 97, 227, 
            24, 143, 85, 81, 173, 31, 11, 94, 133, 229, 
            194, 87, 99, 202, 61, 108, 180, 197, 204, 112, 
            178, 145, 89, 13, 71, 32, 200, 79, 88, 224, 
            1, 226, 22, 56, 196, 111, 59, 15, 101, 70, 
            190, 126, 45, 123, 130, 249, 64, 181, 29, 115, 
            248, 235, 38, 199, 135, 151, 37, 84, 177, 40, 
            170, 152, 157, 165, 100, 109, 122, 212, 16, 129, 
            68, 239, 73, 214, 174, 46, 221, 118, 92, 47, 
            167, 28, 201, 9, 105, 154, 131, 207, 41, 57, 
            185, 233, 76, 255, 67, 171
        };
        private short ekb[] = {
            93, 190, 155, 139, 17, 153, 110, 77, 89, 243, 
            133, 166, 63, 183, 131, 197, 228, 115, 107, 58, 
            104, 90, 192, 71, 160, 100, 52, 12, 241, 208, 
            82, 165, 185, 30, 150, 67, 65, 216, 212, 44, 
            219, 248, 7, 119, 42, 202, 235, 239, 16, 28, 
            22, 13, 56, 114, 47, 137, 193, 249, 128, 196, 
            109, 174, 48, 61, 206, 32, 99, 254, 230, 26, 
            199, 184, 80, 232, 36, 23, 252, 37, 111, 187, 
            106, 163, 68, 83, 217, 162, 1, 171, 188, 182, 
            31, 152, 238, 154, 167, 45, 79, 158, 142, 172, 
            224, 198, 73, 70, 41, 244, 148, 138, 175, 225, 
            91, 195, 179, 123, 87, 209, 124, 156, 237, 135, 
            64, 140, 226, 203, 147, 20, 201, 97, 46, 229, 
            204, 246, 94, 168, 92, 214, 117, 141, 98, 149, 
            88, 105, 118, 161, 74, 181, 85, 9, 120, 51, 
            130, 215, 221, 121, 245, 27, 11, 222, 38, 33, 
            40, 116, 4, 151, 86, 223, 60, 240, 55, 57, 
            220, 255, 6, 164, 234, 66, 8, 218, 180, 113, 
            176, 207, 18, 122, 78, 250, 108, 29, 132, 0, 
            200, 127, 145, 69, 170, 43, 194, 177, 143, 213, 
            186, 242, 173, 25, 178, 103, 54, 247, 15, 10, 
            146, 125, 227, 157, 233, 144, 62, 35, 39, 102, 
            19, 236, 129, 21, 189, 34, 191, 159, 126, 169, 
            81, 75, 76, 251, 2, 211, 112, 134, 49, 231, 
            59, 5, 3, 84, 96, 72, 101, 24, 210, 205, 
            95, 50, 136, 14, 53, 253
        };
        private byte iv[];
        private int parameterVersion;

        public RC2AlgorithmParameters()
        {
            parameterVersion = 58;
        }
    }

    public static class IDEAAlgorithmParameters extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
            throws IOException
        {
            return engineGetEncoded("ASN.1");
        }

        protected byte[] engineGetEncoded(String s)
            throws IOException
        {
            if(isASN1FormatString(s))
                return (new IDEACBCPar(engineGetEncoded("RAW"))).getEncoded();
            if(s.equals("RAW"))
            {
                byte abyte0[] = new byte[iv.length];
                System.arraycopy(iv, 0, abyte0, 0, iv.length);
                return abyte0;
            } else
            {
                return null;
            }
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.IvParameterSpec"))))
                return new IvParameterSpec(iv);
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to IV parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof IvParameterSpec))
            {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
            } else
            {
                iv = ((IvParameterSpec)algorithmparameterspec).getIV();
                return;
            }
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
            if(s.equals("RAW"))
            {
                engineInit(abyte0);
                return;
            }
            if(s.equals("ASN.1"))
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                IDEACBCPar ideacbcpar = new IDEACBCPar((ASN1Sequence)asn1inputstream.readObject());
                engineInit(ideacbcpar.getIV());
                return;
            } else
            {
                throw new IOException("Unknown parameters format in IV parameters object");
            }
        }

        protected String engineToString()
        {
            return "IDEA Parameters";
        }

        private byte iv[];

        public IDEAAlgorithmParameters()
        {
        }
    }

    public static class IVAlgorithmParameters extends JDKAlgorithmParameters
    {

        protected byte[] engineGetEncoded()
            throws IOException
        {
            return engineGetEncoded("ASN.1");
        }

        protected byte[] engineGetEncoded(String s)
            throws IOException
        {
            if(isASN1FormatString(s))
                return (new DEROctetString(engineGetEncoded("RAW"))).getEncoded();
            if(s.equals("RAW"))
            {
                byte abyte0[] = new byte[iv.length];
                System.arraycopy(iv, 0, abyte0, 0, iv.length);
                return abyte0;
            } else
            {
                return null;
            }
        }

        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
            throws InvalidParameterSpecException
        {
            if(class1 == (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec != null ? JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec : (JDKAlgorithmParameters.class$javax$crypto$spec$IvParameterSpec = JDKAlgorithmParameters._mthclass$("javax.crypto.spec.IvParameterSpec"))))
                return new IvParameterSpec(iv);
            else
                throw new InvalidParameterSpecException("unknown parameter spec passed to IV parameters object.");
        }

        protected void engineInit(AlgorithmParameterSpec algorithmparameterspec)
            throws InvalidParameterSpecException
        {
            if(!(algorithmparameterspec instanceof IvParameterSpec))
            {
                throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
            } else
            {
                iv = ((IvParameterSpec)algorithmparameterspec).getIV();
                return;
            }
        }

        protected void engineInit(byte abyte0[])
            throws IOException
        {
            if(abyte0.length % 8 != 0 && abyte0[0] == 4 && abyte0[1] == abyte0.length - 2)
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                ASN1OctetString asn1octetstring = (ASN1OctetString)asn1inputstream.readObject();
                abyte0 = asn1octetstring.getOctets();
            }
            iv = new byte[abyte0.length];
            System.arraycopy(abyte0, 0, iv, 0, iv.length);
        }

        protected void engineInit(byte abyte0[], String s)
            throws IOException
        {
            if(isASN1FormatString(s))
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
                try
                {
                    ASN1OctetString asn1octetstring = (ASN1OctetString)asn1inputstream.readObject();
                    engineInit(asn1octetstring.getOctets());
                }
                catch(Exception exception)
                {
                    throw new IOException("Exception decoding: " + exception);
                }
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
            return "IV Parameters";
        }

        private byte iv[];

        public IVAlgorithmParameters()
        {
        }
    }


    public JDKAlgorithmParameters()
    {
    }

    protected boolean isASN1FormatString(String s)
    {
        return s == null || s.equals("ASN.1");
    }

    protected AlgorithmParameterSpec engineGetParameterSpec(Class class1)
        throws InvalidParameterSpecException
    {
        if(class1 == null)
            throw new NullPointerException("argument to getParameterSpec must not be null");
        else
            return localEngineGetParameterSpec(class1);
    }

    protected abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class class1)
        throws InvalidParameterSpecException;

    static Class _mthclass$(String s)
    {
        return Class.forName(s);
        ClassNotFoundException classnotfoundexception;
        classnotfoundexception;
        throw new NoClassDefFoundError(classnotfoundexception.getMessage());
    }

    static Class class$javax$crypto$spec$IvParameterSpec; /* synthetic field */
    static Class class$javax$crypto$spec$RC2ParameterSpec; /* synthetic field */
    static Class class$javax$crypto$spec$PBEParameterSpec; /* synthetic field */
    static Class class$javax$crypto$spec$DHParameterSpec; /* synthetic field */
    static Class class$java$security$spec$DSAParameterSpec; /* synthetic field */
    static Class class$org$bouncycastle$jce$spec$GOST3410PublicKeyParameterSetSpec; /* synthetic field */
    static Class class$org$bouncycastle$jce$spec$ElGamalParameterSpec; /* synthetic field */
    static Class class$org$bouncycastle$jce$spec$IESParameterSpec; /* synthetic field */
    static Class class$java$security$spec$PSSParameterSpec; /* synthetic field */
}
