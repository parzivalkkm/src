// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Set, DEROutputStream, DEREncodableVector, DEREncodable

/**
 * @deprecated Class DERConstructedSet is deprecated
 */

public class DERConstructedSet extends ASN1Set
{

    public DERConstructedSet()
    {
    }

    public DERConstructedSet(DEREncodable derencodable)
    {
        addObject(derencodable);
    }

    public DERConstructedSet(DEREncodableVector derencodablevector)
    {
        for(int i = 0; i != derencodablevector.size(); i++)
            addObject(derencodablevector.get(i));

    }

    public void addObject(DEREncodable derencodable)
    {
        super.addObject(derencodable);
    }

    public int getSize()
    {
        return size();
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream1 = new DEROutputStream(bytearrayoutputstream);
        Object obj;
        for(Enumeration enumeration = getObjects(); enumeration.hasMoreElements(); deroutputstream1.writeObject(obj))
            obj = enumeration.nextElement();

        deroutputstream1.close();
        byte abyte0[] = bytearrayoutputstream.toByteArray();
        deroutputstream.writeEncoded(49, abyte0);
    }
}
