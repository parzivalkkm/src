// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1OctetString, DEROutputStream, DEREncodable

public class DEROctetString extends ASN1OctetString
{

    public DEROctetString(byte abyte0[])
    {
        super(abyte0);
    }

    public DEROctetString(DEREncodable derencodable)
    {
        super(derencodable);
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(4, string);
    }
}
