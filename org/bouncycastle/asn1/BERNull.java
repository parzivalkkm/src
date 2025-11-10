// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            DERNull, ASN1OutputStream, BEROutputStream, DEROutputStream

public class BERNull extends DERNull
{

    public BERNull()
    {
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if((deroutputstream instanceof ASN1OutputStream) || (deroutputstream instanceof BEROutputStream))
            deroutputstream.write(5);
        else
            super.encode(deroutputstream);
    }

    public static final BERNull INSTANCE = new BERNull();

}
