// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.qualified;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

public class TypeOfBiometricData extends ASN1Encodable
    implements ASN1Choice
{

    public static TypeOfBiometricData getInstance(Object obj1)
    {
        if(obj1 == null || (obj1 instanceof TypeOfBiometricData))
            return (TypeOfBiometricData)obj1;
        if(obj1 instanceof DERInteger)
        {
            DERInteger derinteger = DERInteger.getInstance(obj1);
            int i = derinteger.getValue().intValue();
            return new TypeOfBiometricData(i);
        }
        if(obj1 instanceof DERObjectIdentifier)
        {
            DERObjectIdentifier derobjectidentifier = DERObjectIdentifier.getInstance(obj1);
            return new TypeOfBiometricData(derobjectidentifier);
        } else
        {
            throw new IllegalArgumentException("unknown object in getInstance");
        }
    }

    public TypeOfBiometricData(int i)
    {
        if(i == 0 || i == 1)
            obj = new DERInteger(i);
        else
            throw new IllegalArgumentException("unknow PredefinedBiometricType : " + i);
    }

    public TypeOfBiometricData(DERObjectIdentifier derobjectidentifier)
    {
        obj = derobjectidentifier;
    }

    public boolean isPredefined()
    {
        return obj instanceof DERInteger;
    }

    public int getPredefinedBiometricType()
    {
        return ((DERInteger)obj).getValue().intValue();
    }

    public DERObjectIdentifier getBiometricDataOid()
    {
        return (DERObjectIdentifier)obj;
    }

    public DERObject toASN1Object()
    {
        return obj.getDERObject();
    }

    public static final int PICTURE = 0;
    public static final int HANDWRITTEN_SIGNATURE = 1;
    DEREncodable obj;
}
