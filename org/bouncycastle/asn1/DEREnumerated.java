// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            DERObject

public class DEREnumerated extends ASN1Object
{

    public static DEREnumerated getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DEREnumerated))
            return (DEREnumerated)obj;
        if(obj instanceof ASN1OctetString)
            return new DEREnumerated(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DEREnumerated getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DEREnumerated(int i)
    {
        bytes = BigInteger.valueOf(i).toByteArray();
    }

    public DEREnumerated(BigInteger biginteger)
    {
        bytes = biginteger.toByteArray();
    }

    public DEREnumerated(byte abyte0[])
    {
        bytes = abyte0;
    }

    public BigInteger getValue()
    {
        return new BigInteger(bytes);
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(10, bytes);
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DEREnumerated))
            return false;
        DEREnumerated derenumerated = (DEREnumerated)derobject;
        if(bytes.length != derenumerated.bytes.length)
            return false;
        for(int i = 0; i != bytes.length; i++)
            if(bytes[i] != derenumerated.bytes[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        return getValue().hashCode();
    }

    byte bytes[];
}
