// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.qualified;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.x509.qualified:
//            TypeOfBiometricData

public class BiometricData extends ASN1Encodable
{

    public static BiometricData getInstance(Object obj)
    {
        if(obj == null || (obj instanceof BiometricData))
            return (BiometricData)obj;
        if(obj instanceof ASN1Sequence)
            return new BiometricData(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public BiometricData(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        typeOfBiometricData = TypeOfBiometricData.getInstance(enumeration.nextElement());
        hashAlgorithm = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        biometricDataHash = ASN1OctetString.getInstance(enumeration.nextElement());
        if(enumeration.hasMoreElements())
            sourceDataUri = DERIA5String.getInstance(enumeration.nextElement());
    }

    public BiometricData(TypeOfBiometricData typeofbiometricdata, AlgorithmIdentifier algorithmidentifier, ASN1OctetString asn1octetstring, DERIA5String deria5string)
    {
        typeOfBiometricData = typeofbiometricdata;
        hashAlgorithm = algorithmidentifier;
        biometricDataHash = asn1octetstring;
        sourceDataUri = deria5string;
    }

    public BiometricData(TypeOfBiometricData typeofbiometricdata, AlgorithmIdentifier algorithmidentifier, ASN1OctetString asn1octetstring)
    {
        typeOfBiometricData = typeofbiometricdata;
        hashAlgorithm = algorithmidentifier;
        biometricDataHash = asn1octetstring;
        sourceDataUri = null;
    }

    public TypeOfBiometricData getTypeOfBiometricData()
    {
        return typeOfBiometricData;
    }

    public AlgorithmIdentifier getHashAlgorithm()
    {
        return hashAlgorithm;
    }

    public ASN1OctetString getBiometricDataHash()
    {
        return biometricDataHash;
    }

    public DERIA5String getSourceDataUri()
    {
        return sourceDataUri;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(typeOfBiometricData);
        asn1encodablevector.add(hashAlgorithm);
        asn1encodablevector.add(biometricDataHash);
        if(sourceDataUri != null)
            asn1encodablevector.add(sourceDataUri);
        return new DERSequence(asn1encodablevector);
    }

    TypeOfBiometricData typeOfBiometricData;
    AlgorithmIdentifier hashAlgorithm;
    ASN1OctetString biometricDataHash;
    DERIA5String sourceDataUri;
}
