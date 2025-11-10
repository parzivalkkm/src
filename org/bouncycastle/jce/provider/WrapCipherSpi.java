// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.PrintStream;
import java.security.*;
import java.security.spec.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.engines.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEPBEKey, JCEECPrivateKey, JDKGOST3410PrivateKey, JDKDSAPrivateKey, 
//            JCEDHPrivateKey, JCERSAPrivateCrtKey, PBE

public abstract class WrapCipherSpi extends CipherSpi
    implements PBE
{
    public static class RFC3211DESedeWrap extends WrapCipherSpi
    {

        public RFC3211DESedeWrap()
        {
            super(new RFC3211WrapEngine(new DESedeEngine()), 8);
        }
    }

    public static class RC2Wrap extends WrapCipherSpi
    {

        public RC2Wrap()
        {
            super(new RC2WrapEngine());
        }
    }

    public static class DESEDEWrap extends WrapCipherSpi
    {

        public DESEDEWrap()
        {
            super(new DESedeWrapEngine());
        }
    }


    protected WrapCipherSpi()
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class, javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class
        });
        pbeType = 2;
        pbeHash = 1;
        engineParams = null;
        wrapEngine = null;
    }

    protected WrapCipherSpi(Wrapper wrapper)
    {
        this(wrapper, 0);
    }

    protected WrapCipherSpi(Wrapper wrapper, int i)
    {
        availableSpecs = (new Class[] {
            javax.crypto.spec.IvParameterSpec.class, javax.crypto.spec.PBEParameterSpec.class, javax.crypto.spec.RC2ParameterSpec.class, javax.crypto.spec.RC5ParameterSpec.class
        });
        pbeType = 2;
        pbeHash = 1;
        engineParams = null;
        wrapEngine = null;
        wrapEngine = wrapper;
        ivSize = i;
    }

    protected int engineGetBlockSize()
    {
        return 0;
    }

    protected byte[] engineGetIV()
    {
        return (byte[])iv.clone();
    }

    protected int engineGetKeySize(Key key)
    {
        return key.getEncoded().length;
    }

    protected int engineGetOutputSize(int i)
    {
        return -1;
    }

    protected AlgorithmParameters engineGetParameters()
    {
        return null;
    }

    protected void engineSetMode(String s)
        throws NoSuchAlgorithmException
    {
        throw new NoSuchAlgorithmException("can't support mode " + s);
    }

    protected void engineSetPadding(String s)
        throws NoSuchPaddingException
    {
        throw new NoSuchPaddingException("Padding " + s + " unknown.");
    }

    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        Object obj;
        if(key instanceof JCEPBEKey)
        {
            JCEPBEKey jcepbekey = (JCEPBEKey)key;
            if(algorithmparameterspec instanceof PBEParameterSpec)
                obj = PBE.Util.makePBEParameters(jcepbekey, algorithmparameterspec, wrapEngine.getAlgorithmName());
            else
            if(jcepbekey.getParam() != null)
                obj = jcepbekey.getParam();
            else
                throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
        } else
        {
            obj = new KeyParameter(key.getEncoded());
        }
        if(algorithmparameterspec instanceof IvParameterSpec)
        {
            IvParameterSpec ivparameterspec = (IvParameterSpec)algorithmparameterspec;
            obj = new ParametersWithIV(((org.bouncycastle.crypto.CipherParameters) (obj)), ivparameterspec.getIV());
        }
        if((obj instanceof KeyParameter) && ivSize != 0)
        {
            iv = new byte[ivSize];
            securerandom.nextBytes(iv);
            obj = new ParametersWithIV(((org.bouncycastle.crypto.CipherParameters) (obj)), iv);
        }
        switch(i)
        {
        case 3: // '\003'
            wrapEngine.init(true, ((org.bouncycastle.crypto.CipherParameters) (obj)));
            break;

        case 4: // '\004'
            wrapEngine.init(false, ((org.bouncycastle.crypto.CipherParameters) (obj)));
            break;

        case 1: // '\001'
        case 2: // '\002'
            throw new IllegalArgumentException("engine only valid for wrapping");

        default:
            System.out.println("eeek!");
            break;
        }
    }

    protected void engineInit(int i, Key key, AlgorithmParameters algorithmparameters, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        AlgorithmParameterSpec algorithmparameterspec = null;
        if(algorithmparameters != null)
        {
            int j = 0;
            do
            {
                if(j == availableSpecs.length)
                    break;
                try
                {
                    algorithmparameterspec = algorithmparameters.getParameterSpec(availableSpecs[j]);
                    break;
                }
                catch(Exception exception)
                {
                    j++;
                }
            } while(true);
            if(algorithmparameterspec == null)
                throw new InvalidAlgorithmParameterException("can't handle parameter " + algorithmparameters.toString());
        }
        engineParams = algorithmparameters;
        engineInit(i, key, algorithmparameterspec, securerandom);
    }

    protected void engineInit(int i, Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        try
        {
            engineInit(i, key, (AlgorithmParameterSpec)null, securerandom);
        }
        catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception)
        {
            throw new IllegalArgumentException(invalidalgorithmparameterexception.getMessage());
        }
    }

    protected byte[] engineUpdate(byte abyte0[], int i, int j)
    {
        throw new RuntimeException("not supported for wrapping");
    }

    protected int engineUpdate(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws ShortBufferException
    {
        throw new RuntimeException("not supported for wrapping");
    }

    protected byte[] engineDoFinal(byte abyte0[], int i, int j)
        throws IllegalBlockSizeException, BadPaddingException
    {
        return null;
    }

    protected int engineDoFinal(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws IllegalBlockSizeException, BadPaddingException
    {
        return 0;
    }

    protected byte[] engineWrap(Key key)
        throws IllegalBlockSizeException, InvalidKeyException
    {
        byte abyte0[];
        abyte0 = key.getEncoded();
        if(abyte0 == null)
            throw new InvalidKeyException("Cannot wrap key, null encoding.");
        if(wrapEngine == null)
            return engineDoFinal(abyte0, 0, abyte0.length);
        return wrapEngine.wrap(abyte0, 0, abyte0.length);
        BadPaddingException badpaddingexception;
        badpaddingexception;
        throw new IllegalBlockSizeException(badpaddingexception.getMessage());
    }

    protected Key engineUnwrap(byte abyte0[], String s, int i)
        throws InvalidKeyException
    {
        byte abyte1[];
        try
        {
            if(wrapEngine == null)
                abyte1 = engineDoFinal(abyte0, 0, abyte0.length);
            else
                abyte1 = wrapEngine.unwrap(abyte0, 0, abyte0.length);
        }
        catch(InvalidCipherTextException invalidciphertextexception)
        {
            throw new InvalidKeyException(invalidciphertextexception.getMessage());
        }
        catch(BadPaddingException badpaddingexception)
        {
            throw new InvalidKeyException(badpaddingexception.getMessage());
        }
        catch(IllegalBlockSizeException illegalblocksizeexception)
        {
            throw new InvalidKeyException(illegalblocksizeexception.getMessage());
        }
        if(i == 3)
            return new SecretKeySpec(abyte1, s);
        if(s.equals("") && i == 2)
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte1);
            Object obj1;
            try
            {
                ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
                PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo(asn1sequence);
                DERObjectIdentifier derobjectidentifier = privatekeyinfo.getAlgorithmId().getObjectId();
                if(derobjectidentifier.equals(X9ObjectIdentifiers.id_ecPublicKey))
                    obj1 = new JCEECPrivateKey(privatekeyinfo);
                else
                if(derobjectidentifier.equals(CryptoProObjectIdentifiers.gostR3410_94))
                    obj1 = new JDKGOST3410PrivateKey(privatekeyinfo);
                else
                if(derobjectidentifier.equals(X9ObjectIdentifiers.id_dsa))
                    obj1 = new JDKDSAPrivateKey(privatekeyinfo);
                else
                if(derobjectidentifier.equals(PKCSObjectIdentifiers.dhKeyAgreement))
                    obj1 = new JCEDHPrivateKey(privatekeyinfo);
                else
                if(derobjectidentifier.equals(X9ObjectIdentifiers.dhpublicnumber))
                    obj1 = new JCEDHPrivateKey(privatekeyinfo);
                else
                    obj1 = new JCERSAPrivateCrtKey(privatekeyinfo);
            }
            catch(Exception exception)
            {
                throw new InvalidKeyException("Invalid key encoding.");
            }
            return ((Key) (obj1));
        }
        KeyFactory keyfactory = KeyFactory.getInstance(s, "BC");
        if(i == 1)
            return keyfactory.generatePublic(new X509EncodedKeySpec(abyte1));
        Object obj;
        if(i == 2)
            return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(abyte1));
        else
            throw new InvalidKeyException("Unknown key type " + i);
        obj;
        throw new InvalidKeyException("Unknown key type " + ((NoSuchProviderException) (obj)).getMessage());
        obj;
        throw new InvalidKeyException("Unknown key type " + ((NoSuchAlgorithmException) (obj)).getMessage());
        obj;
        throw new InvalidKeyException("Unknown key type " + ((InvalidKeySpecException) (obj)).getMessage());
    }

    private Class availableSpecs[];
    protected int pbeType;
    protected int pbeHash;
    protected int pbeKeySize;
    protected int pbeIvSize;
    protected AlgorithmParameters engineParams;
    protected Wrapper wrapEngine;
    private int ivSize;
    private byte iv[];
}
