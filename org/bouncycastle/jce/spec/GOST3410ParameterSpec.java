// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.*;
import org.bouncycastle.jce.interfaces.GOST3410Params;

// Referenced classes of package org.bouncycastle.jce.spec:
//            GOST3410PublicKeyParameterSetSpec

public class GOST3410ParameterSpec
    implements AlgorithmParameterSpec, GOST3410Params
{

    public GOST3410ParameterSpec(String s, String s1, String s2)
    {
        GOST3410ParamSetParameters gost3410paramsetparameters = null;
        try
        {
            gost3410paramsetparameters = GOST3410NamedParameters.getByOID(new DERObjectIdentifier(s));
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            DERObjectIdentifier derobjectidentifier = GOST3410NamedParameters.getOID(s);
            if(derobjectidentifier != null)
            {
                s = derobjectidentifier.getId();
                gost3410paramsetparameters = GOST3410NamedParameters.getByOID(derobjectidentifier);
            }
        }
        if(gost3410paramsetparameters == null)
        {
            throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
        } else
        {
            keyParameters = new GOST3410PublicKeyParameterSetSpec(gost3410paramsetparameters.getP(), gost3410paramsetparameters.getQ(), gost3410paramsetparameters.getA());
            keyParamSetOID = s;
            digestParamSetOID = s1;
            encryptionParamSetOID = s2;
            return;
        }
    }

    public GOST3410ParameterSpec(String s, String s1)
    {
        this(s, s1, null);
    }

    public GOST3410ParameterSpec(String s)
    {
        this(s, CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet.getId(), null);
    }

    public GOST3410ParameterSpec(GOST3410PublicKeyParameterSetSpec gost3410publickeyparametersetspec)
    {
        keyParameters = gost3410publickeyparametersetspec;
        digestParamSetOID = CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet.getId();
        encryptionParamSetOID = null;
    }

    public String getPublicKeyParamSetOID()
    {
        return keyParamSetOID;
    }

    public GOST3410PublicKeyParameterSetSpec getPublicKeyParameters()
    {
        return keyParameters;
    }

    public String getDigestParamSetOID()
    {
        return digestParamSetOID;
    }

    public String getEncryptionParamSetOID()
    {
        return encryptionParamSetOID;
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof GOST3410ParameterSpec)
        {
            GOST3410ParameterSpec gost3410parameterspec = (GOST3410ParameterSpec)obj;
            return keyParameters.equals(gost3410parameterspec.keyParameters) && digestParamSetOID.equals(gost3410parameterspec.digestParamSetOID) && (encryptionParamSetOID == gost3410parameterspec.encryptionParamSetOID || encryptionParamSetOID != null && encryptionParamSetOID.equals(gost3410parameterspec.encryptionParamSetOID));
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return keyParameters.hashCode() ^ digestParamSetOID.hashCode() ^ (encryptionParamSetOID == null ? 0 : encryptionParamSetOID.hashCode());
    }

    private GOST3410PublicKeyParameterSetSpec keyParameters;
    private String keyParamSetOID;
    private String digestParamSetOID;
    private String encryptionParamSetOID;
}
