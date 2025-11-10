// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.params.GOST3410PrivateKeyParameters;
import org.bouncycastle.jce.interfaces.*;
import org.bouncycastle.jce.spec.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PKCS12BagAttributeCarrierImpl

public class JDKGOST3410PrivateKey
    implements GOST3410PrivateKey, PKCS12BagAttributeCarrier
{

    protected JDKGOST3410PrivateKey()
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    JDKGOST3410PrivateKey(GOST3410PrivateKey gost3410privatekey)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        x = gost3410privatekey.getX();
        gost3410Spec = gost3410privatekey.getParameters();
    }

    JDKGOST3410PrivateKey(GOST3410PrivateKeySpec gost3410privatekeyspec)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        x = gost3410privatekeyspec.getX();
        gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gost3410privatekeyspec.getP(), gost3410privatekeyspec.getQ(), gost3410privatekeyspec.getA()));
    }

    JDKGOST3410PrivateKey(PrivateKeyInfo privatekeyinfo)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        GOST3410PublicKeyAlgParameters gost3410publickeyalgparameters = new GOST3410PublicKeyAlgParameters((ASN1Sequence)privatekeyinfo.getAlgorithmId().getParameters());
        DEROctetString deroctetstring = (DEROctetString)privatekeyinfo.getPrivateKey();
        byte abyte0[] = deroctetstring.getOctets();
        byte abyte1[] = new byte[abyte0.length];
        for(int i = 0; i != abyte0.length; i++)
            abyte1[i] = abyte0[abyte0.length - 1 - i];

        x = new BigInteger(1, abyte1);
        if(gost3410publickeyalgparameters.getEncryptionParamSet() != null)
            gost3410Spec = new GOST3410ParameterSpec(gost3410publickeyalgparameters.getPublicKeyParamSet().getId(), gost3410publickeyalgparameters.getDigestParamSet().getId(), gost3410publickeyalgparameters.getEncryptionParamSet().getId());
        else
            gost3410Spec = new GOST3410ParameterSpec(gost3410publickeyalgparameters.getPublicKeyParamSet().getId(), gost3410publickeyalgparameters.getDigestParamSet().getId());
    }

    JDKGOST3410PrivateKey(GOST3410PrivateKeyParameters gost3410privatekeyparameters, GOST3410ParameterSpec gost3410parameterspec)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        x = gost3410privatekeyparameters.getX();
        gost3410Spec = gost3410parameterspec;
        if(gost3410parameterspec == null)
            throw new IllegalArgumentException("spec is null");
        else
            return;
    }

    public String getAlgorithm()
    {
        return "GOST3410";
    }

    public String getFormat()
    {
        return "PKCS#8";
    }

    public byte[] getEncoded()
    {
        byte abyte0[] = getX().toByteArray();
        byte abyte1[];
        if(abyte0[0] == 0)
            abyte1 = new byte[abyte0.length - 1];
        else
            abyte1 = new byte[abyte0.length];
        for(int i = 0; i != abyte1.length; i++)
            abyte1[i] = abyte0[abyte0.length - 1 - i];

        PrivateKeyInfo privatekeyinfo;
        if(gost3410Spec instanceof GOST3410ParameterSpec)
            privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_94, (new GOST3410PublicKeyAlgParameters(new DERObjectIdentifier(gost3410Spec.getPublicKeyParamSetOID()), new DERObjectIdentifier(gost3410Spec.getDigestParamSetOID()))).getDERObject()), new DEROctetString(abyte1));
        else
            privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_94), new DEROctetString(abyte1));
        return privatekeyinfo.getDEREncoded();
    }

    public GOST3410Params getParameters()
    {
        return gost3410Spec;
    }

    public BigInteger getX()
    {
        return x;
    }

    public void setBagAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        attrCarrier.setBagAttribute(derobjectidentifier, derencodable);
    }

    public DEREncodable getBagAttribute(DERObjectIdentifier derobjectidentifier)
    {
        return attrCarrier.getBagAttribute(derobjectidentifier);
    }

    public Enumeration getBagAttributeKeys()
    {
        return attrCarrier.getBagAttributeKeys();
    }

    BigInteger x;
    GOST3410Params gost3410Spec;
    private PKCS12BagAttributeCarrier attrCarrier;
}
