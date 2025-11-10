// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.sec.ECPrivateKeyStructure;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.*;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jce.interfaces.*;
import org.bouncycastle.jce.spec.*;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ECUtil, ProviderUtil

public class JCEECPrivateKey
    implements ECPrivateKey, PKCS12BagAttributeCarrier, ECPointEncoder
{

    protected JCEECPrivateKey()
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
    }

    JCEECPrivateKey(ECPrivateKey ecprivatekey)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        d = ecprivatekey.getD();
        algorithm = ecprivatekey.getAlgorithm();
        ecSpec = ecprivatekey.getParameters();
    }

    JCEECPrivateKey(String s, ECPrivateKeySpec ecprivatekeyspec)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        algorithm = s;
        d = ecprivatekeyspec.getD();
        ecSpec = ecprivatekeyspec.getParams();
    }

    JCEECPrivateKey(String s, ECPrivateKeyParameters ecprivatekeyparameters, ECParameterSpec ecparameterspec)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        ECDomainParameters ecdomainparameters = ecprivatekeyparameters.getParameters();
        algorithm = s;
        d = ecprivatekeyparameters.getD();
        if(ecparameterspec == null)
            ecSpec = new ECParameterSpec(ecdomainparameters.getCurve(), ecdomainparameters.getG(), ecdomainparameters.getN(), ecdomainparameters.getH(), ecdomainparameters.getSeed());
        else
            ecSpec = ecparameterspec;
    }

    JCEECPrivateKey(String s, ECPrivateKeyParameters ecprivatekeyparameters)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        algorithm = s;
        d = ecprivatekeyparameters.getD();
        ecSpec = null;
    }

    JCEECPrivateKey(String s, JCEECPrivateKey jceecprivatekey)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        algorithm = s;
        d = jceecprivatekey.d;
        ecSpec = jceecprivatekey.ecSpec;
        withCompression = jceecprivatekey.withCompression;
        pkcs12Attributes = jceecprivatekey.pkcs12Attributes;
        pkcs12Ordering = jceecprivatekey.pkcs12Ordering;
    }

    JCEECPrivateKey(PrivateKeyInfo privatekeyinfo)
    {
        algorithm = "EC";
        pkcs12Attributes = new Hashtable();
        pkcs12Ordering = new Vector();
        X962Parameters x962parameters = new X962Parameters((DERObject)privatekeyinfo.getAlgorithmId().getParameters());
        if(x962parameters.isNamedCurve())
        {
            DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)x962parameters.getParameters();
            X9ECParameters x9ecparameters1 = ECUtil.getNamedCurveByOid(derobjectidentifier);
            ecSpec = new ECNamedCurveParameterSpec(ECUtil.getCurveName(derobjectidentifier), x9ecparameters1.getCurve(), x9ecparameters1.getG(), x9ecparameters1.getN(), x9ecparameters1.getH(), x9ecparameters1.getSeed());
        } else
        if(x962parameters.isImplicitlyCA())
        {
            ecSpec = null;
        } else
        {
            X9ECParameters x9ecparameters = new X9ECParameters((ASN1Sequence)x962parameters.getParameters());
            ecSpec = new ECParameterSpec(x9ecparameters.getCurve(), x9ecparameters.getG(), x9ecparameters.getN(), x9ecparameters.getH(), x9ecparameters.getSeed());
        }
        if(privatekeyinfo.getPrivateKey() instanceof DERInteger)
        {
            DERInteger derinteger = (DERInteger)privatekeyinfo.getPrivateKey();
            d = derinteger.getValue();
        } else
        {
            ECPrivateKeyStructure ecprivatekeystructure = new ECPrivateKeyStructure((ASN1Sequence)privatekeyinfo.getPrivateKey());
            d = ecprivatekeystructure.getKey();
        }
    }

    public String getAlgorithm()
    {
        return algorithm;
    }

    public String getFormat()
    {
        return "PKCS#8";
    }

    public byte[] getEncoded()
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        X962Parameters x962parameters = null;
        if(ecSpec instanceof ECNamedCurveParameterSpec)
        {
            DERObjectIdentifier derobjectidentifier = ECUtil.getNamedCurveOid(((ECNamedCurveParameterSpec)ecSpec).getName());
            x962parameters = new X962Parameters(derobjectidentifier);
        } else
        if(ecSpec == null)
        {
            x962parameters = new X962Parameters(DERNull.INSTANCE);
        } else
        {
            ECParameterSpec ecparameterspec = ecSpec;
            ECCurve eccurve = ecparameterspec.getG().getCurve();
            Object obj;
            if(eccurve instanceof org.bouncycastle.math.ec.ECCurve.Fp)
                obj = new org.bouncycastle.math.ec.ECPoint.Fp(eccurve, ecparameterspec.getG().getX(), ecparameterspec.getG().getY(), withCompression);
            else
            if(eccurve instanceof org.bouncycastle.math.ec.ECCurve.F2m)
                obj = new org.bouncycastle.math.ec.ECPoint.F2m(eccurve, ecparameterspec.getG().getX(), ecparameterspec.getG().getY(), withCompression);
            else
                throw new UnsupportedOperationException("Subclass of ECPoint " + eccurve.getClass().toString() + "not supported");
            X9ECParameters x9ecparameters = new X9ECParameters(ecparameterspec.getCurve(), ((ECPoint) (obj)), ecparameterspec.getN(), ecparameterspec.getH(), ecparameterspec.getSeed());
            x962parameters = new X962Parameters(x9ecparameters);
        }
        PrivateKeyInfo privatekeyinfo;
        if(algorithm.equals("ECGOST3410"))
            privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_2001, x962parameters.getDERObject()), (new ECPrivateKeyStructure(getD())).getDERObject());
        else
            privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962parameters.getDERObject()), (new ECPrivateKeyStructure(getD())).getDERObject());
        try
        {
            deroutputstream.writeObject(privatekeyinfo);
            deroutputstream.close();
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("Error encoding EC private key");
        }
        return bytearrayoutputstream.toByteArray();
    }

    public ECParameterSpec getParams()
    {
        return ecSpec;
    }

    public ECParameterSpec getParameters()
    {
        return ecSpec;
    }

    public BigInteger getD()
    {
        return d;
    }

    public void setBagAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        pkcs12Attributes.put(derobjectidentifier, derencodable);
        pkcs12Ordering.addElement(derobjectidentifier);
    }

    public DEREncodable getBagAttribute(DERObjectIdentifier derobjectidentifier)
    {
        return (DEREncodable)pkcs12Attributes.get(derobjectidentifier);
    }

    public Enumeration getBagAttributeKeys()
    {
        return pkcs12Ordering.elements();
    }

    public void setPointFormat(String s)
    {
        withCompression = !"UNCOMPRESSED".equalsIgnoreCase(s);
    }

    ECParameterSpec engineGetSpec()
    {
        if(ecSpec != null)
            return ecSpec;
        else
            return ProviderUtil.getEcImplicitlyCa();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof JCEECPrivateKey))
        {
            return false;
        } else
        {
            JCEECPrivateKey jceecprivatekey = (JCEECPrivateKey)obj;
            return getD().equals(jceecprivatekey.getD()) && engineGetSpec().equals(jceecprivatekey.engineGetSpec());
        }
    }

    public int hashCode()
    {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    private String algorithm;
    private BigInteger d;
    private ECParameterSpec ecSpec;
    private boolean withCompression;
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;
}
