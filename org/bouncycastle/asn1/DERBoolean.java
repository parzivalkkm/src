// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            DERObject

public class DERBoolean extends ASN1Object
{

    public static DERBoolean getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERBoolean))
            return (DERBoolean)obj;
        if(obj instanceof ASN1OctetString)
            return new DERBoolean(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERBoolean getInstance(boolean flag)
    {
        return flag ? TRUE : FALSE;
    }

    public static DERBoolean getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERBoolean(byte abyte0[])
    {
        value = abyte0[0];
    }

    public DERBoolean(boolean flag)
    {
        value = ((byte)(flag ? -1 : 0));
    }

    public boolean isTrue()
    {
        return value != 0;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        byte abyte0[] = new byte[1];
        abyte0[0] = value;
        deroutputstream.writeEncoded(1, abyte0);
    }

    protected boolean asn1Equals(DERObject derobject)
    {
        if(derobject == null || !(derobject instanceof DERBoolean))
            return false;
        else
            return value == ((DERBoolean)derobject).value;
    }

    public int hashCode()
    {
        return value;
    }

    public String toString()
    {
        return value == 0 ? "FALSE" : "TRUE";
    }

    byte value;
    public static final DERBoolean FALSE = new DERBoolean(false);
    public static final DERBoolean TRUE = new DERBoolean(true);

}
