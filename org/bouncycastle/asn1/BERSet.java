// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

// Referenced classes of package org.bouncycastle.asn1:
//            DERSet, ASN1OutputStream, BEROutputStream, DEROutputStream, 
//            DEREncodable, DEREncodableVector

public class BERSet extends DERSet
{

    public BERSet()
    {
    }

    public BERSet(DEREncodable derencodable)
    {
        super(derencodable);
    }

    public BERSet(DEREncodableVector derencodablevector)
    {
        super(derencodablevector, false);
    }

    BERSet(DEREncodableVector derencodablevector, boolean flag)
    {
        super(derencodablevector, flag);
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if((deroutputstream instanceof ASN1OutputStream) || (deroutputstream instanceof BEROutputStream))
        {
            deroutputstream.write(49);
            deroutputstream.write(128);
            for(Enumeration enumeration = getObjects(); enumeration.hasMoreElements(); deroutputstream.writeObject(enumeration.nextElement()));
            deroutputstream.write(0);
            deroutputstream.write(0);
        } else
        {
            super.encode(deroutputstream);
        }
    }
}
