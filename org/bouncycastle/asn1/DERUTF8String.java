// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERUTF8String extends ASN1Object
    implements DERString
{

    public static DERUTF8String getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERUTF8String))
            return (DERUTF8String)obj;
        if(obj instanceof ASN1OctetString)
            return new DERUTF8String(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERUTF8String getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    DERUTF8String(byte abyte0[])
    {
        string = Strings.fromUTF8ByteArray(abyte0);
    }

    public DERUTF8String(String s)
    {
        string = s;
    }

    public String getString()
    {
        return string;
    }

    public String toString()
    {
        return string;
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERUTF8String))
        {
            return false;
        } else
        {
            DERUTF8String derutf8string = (DERUTF8String)derobject;
            return getString().equals(derutf8string.getString());
        }
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(12, Strings.toUTF8ByteArray(string));
    }

    String string;
}
