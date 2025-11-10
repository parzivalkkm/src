// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            DERObject, ASN1InputStream, DEREncodable, DEROutputStream

public abstract class ASN1Object extends DERObject
{

    public ASN1Object()
    {
    }

    public static ASN1Object fromByteArray(byte abyte0[])
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        return (ASN1Object)asn1inputstream.readObject();
    }

    public final boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        else
            return (obj instanceof DEREncodable) && asn1Equals(((DEREncodable)obj).getDERObject());
    }

    public abstract int hashCode();

    abstract void encode(DEROutputStream deroutputstream)
        throws IOException;

    abstract boolean asn1Equals(DERObject derobject);
}
