// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            DERObject

public class DERInteger extends ASN1Object
{

    public static DERInteger getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERInteger))
            return (DERInteger)obj;
        if(obj instanceof ASN1OctetString)
            return new DERInteger(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERInteger getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERInteger(int i)
    {
        bytes = BigInteger.valueOf(i).toByteArray();
    }

    public DERInteger(BigInteger biginteger)
    {
        bytes = biginteger.toByteArray();
    }

    public DERInteger(byte abyte0[])
    {
        bytes = abyte0;
    }

    public BigInteger getValue()
    {
        return new BigInteger(bytes);
    }

    public BigInteger getPositiveValue()
    {
        return new BigInteger(1, bytes);
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(2, bytes);
    }

    public int hashCode()
    {
        int i = 0;
        for(int j = 0; j != bytes.length; j++)
            i ^= (bytes[j] & 0xff) << j % 4;

        return i;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERInteger))
            return false;
        DERInteger derinteger = (DERInteger)derobject;
        if(bytes.length != derinteger.bytes.length)
            return false;
        for(int i = 0; i != bytes.length; i++)
            if(bytes[i] != derinteger.bytes[i])
                return false;

        return true;
    }

    public String toString()
    {
        return getValue().toString();
    }

    byte bytes[];
}
