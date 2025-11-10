// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Set, DEROutputStream, DEREncodableVector, DEREncodable, 
//            ASN1Encodable

public class DERSet extends ASN1Set
{

    public DERSet()
    {
    }

    public DERSet(DEREncodable derencodable)
    {
        addObject(derencodable);
    }

    public DERSet(DEREncodableVector derencodablevector)
    {
        this(derencodablevector, true);
    }

    public DERSet(ASN1Encodable aasn1encodable[])
    {
        for(int i = 0; i != aasn1encodable.length; i++)
            addObject(aasn1encodable[i]);

        sort();
    }

    DERSet(DEREncodableVector derencodablevector, boolean flag)
    {
        for(int i = 0; i != derencodablevector.size(); i++)
            addObject(derencodablevector.get(i));

        if(flag)
            sort();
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
