// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class JCEPBEKey
    implements PBEKey
{

    public JCEPBEKey(String s, DERObjectIdentifier derobjectidentifier, int i, int j, int k, int l, PBEKeySpec pbekeyspec, 
            CipherParameters cipherparameters)
    {
        tryWrong = false;
        algorithm = s;
        oid = derobjectidentifier;
        type = i;
        digest = j;
        keySize = k;
        ivSize = l;
        pbeKeySpec = pbekeyspec;
        param = cipherparameters;
    }

    public String getAlgorithm()
    {
        return algorithm;
    }

    public String getFormat()
    {
        return "RAW";
    }

    public byte[] getEncoded()
    {
        if(param != null)
        {
            KeyParameter keyparameter;
            if(param instanceof ParametersWithIV)
                keyparameter = (KeyParameter)((ParametersWithIV)param).getParameters();
            else
                keyparameter = (KeyParameter)param;
            return keyparameter.getKey();
        }
        if(type == 2)
            return PBEParametersGenerator.PKCS12PasswordToBytes(pbeKeySpec.getPassword());
        else
            return PBEParametersGenerator.PKCS5PasswordToBytes(pbeKeySpec.getPassword());
    }

    int getType()
    {
        return type;
    }

    int getDigest()
    {
        return digest;
    }

    int getKeySize()
    {
        return keySize;
    }

    int getIvSize()
    {
        return ivSize;
    }

    CipherParameters getParam()
    {
        return param;
    }

    public char[] getPassword()
    {
        return pbeKeySpec.getPassword();
    }

    public byte[] getSalt()
    {
        return pbeKeySpec.getSalt();
    }

    public int getIterationCount()
    {
        return pbeKeySpec.getIterationCount();
    }

    public DERObjectIdentifier getOID()
    {
        return oid;
    }

    void setTryWrongPKCS12Zero(boolean flag)
    {
        tryWrong = flag;
    }

    boolean shouldTryWrongPKCS12()
    {
        return tryWrong;
    }

    String algorithm;
    DERObjectIdentifier oid;
    int type;
    int digest;
    int keySize;
    int ivSize;
    CipherParameters param;
    PBEKeySpec pbeKeySpec;
    boolean tryWrong;
}
