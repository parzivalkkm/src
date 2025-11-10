// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.*;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.*;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.params.DESParameters;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEDHPublicKey

public class JCEDHKeyAgreement extends KeyAgreementSpi
{

    public JCEDHKeyAgreement()
    {
    }

    private byte[] bigIntToBytes(BigInteger biginteger)
    {
        byte abyte0[] = biginteger.toByteArray();
        if(abyte0[0] == 0)
        {
            byte abyte1[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
            return abyte1;
        } else
        {
            return abyte0;
        }
    }

    protected Key engineDoPhase(Key key, boolean flag)
        throws InvalidKeyException, IllegalStateException
    {
        if(x == null)
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        if(!(key instanceof DHPublicKey))
            throw new InvalidKeyException("DHKeyAgreement doPhase requires DHPublicKey");
        DHPublicKey dhpublickey = (DHPublicKey)key;
        if(!dhpublickey.getParams().getG().equals(g) || !dhpublickey.getParams().getP().equals(p))
            throw new InvalidKeyException("DHPublicKey not for this KeyAgreement!");
        if(flag)
        {
            result = ((DHPublicKey)key).getY().modPow(x, p);
            return null;
        } else
        {
            result = ((DHPublicKey)key).getY().modPow(x, p);
            return new JCEDHPublicKey(result, dhpublickey.getParams());
        }
    }

    protected byte[] engineGenerateSecret()
        throws IllegalStateException
    {
        if(x == null)
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        else
            return bigIntToBytes(result);
    }

    protected int engineGenerateSecret(byte abyte0[], int i)
        throws IllegalStateException, ShortBufferException
    {
        if(x == null)
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        byte abyte1[] = bigIntToBytes(result);
        if(abyte0.length - i < abyte1.length)
        {
            throw new ShortBufferException("DHKeyAgreement - buffer too short");
        } else
        {
            System.arraycopy(abyte1, 0, abyte0, i, abyte1.length);
            return abyte1.length;
        }
    }

    protected SecretKey engineGenerateSecret(String s)
    {
        if(x == null)
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        String s1 = Strings.toUpperCase(s);
        byte abyte0[] = bigIntToBytes(result);
        if(algorithms.containsKey(s1))
        {
            Integer integer = (Integer)algorithms.get(s1);
            byte abyte1[] = new byte[integer.intValue() / 8];
            System.arraycopy(abyte0, 0, abyte1, 0, abyte1.length);
            if(s1.startsWith("DES"))
                DESParameters.setOddParity(abyte1);
            return new SecretKeySpec(abyte1, s);
        } else
        {
            return new SecretKeySpec(abyte0, s);
        }
    }

    protected void engineInit(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom)
        throws InvalidKeyException, InvalidAlgorithmParameterException
    {
        if(!(key instanceof DHPrivateKey))
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey for initialisation");
        DHPrivateKey dhprivatekey = (DHPrivateKey)key;
        random = securerandom;
        if(algorithmparameterspec != null)
        {
            if(!(algorithmparameterspec instanceof DHParameterSpec))
                throw new InvalidAlgorithmParameterException("DHKeyAgreement only accepts DHParameterSpec");
            DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
            p = dhparameterspec.getP();
            g = dhparameterspec.getG();
        } else
        {
            p = dhprivatekey.getParams().getP();
            g = dhprivatekey.getParams().getG();
        }
        x = result = dhprivatekey.getX();
    }

    protected void engineInit(Key key, SecureRandom securerandom)
        throws InvalidKeyException
    {
        if(!(key instanceof DHPrivateKey))
        {
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey");
        } else
        {
            DHPrivateKey dhprivatekey = (DHPrivateKey)key;
            random = securerandom;
            p = dhprivatekey.getParams().getP();
            g = dhprivatekey.getParams().getG();
            x = result = dhprivatekey.getX();
            return;
        }
    }

    private BigInteger x;
    private BigInteger p;
    private BigInteger g;
    private BigInteger result;
    private SecureRandom random;
    private static final Hashtable algorithms;

    static 
    {
        algorithms = new Hashtable();
        Integer integer = new Integer(64);
        Integer integer1 = new Integer(192);
        Integer integer2 = new Integer(448);
        algorithms.put("DES", integer);
        algorithms.put("DESEDE", integer1);
        algorithms.put("BLOWFISH", integer2);
    }
}
