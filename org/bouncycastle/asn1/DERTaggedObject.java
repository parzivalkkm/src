// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1TaggedObject, DERSequence, DEROutputStream, DEREncodable

public class DERTaggedObject extends ASN1TaggedObject
{

    public DERTaggedObject(int i, DEREncodable derencodable)
    {
        super(i, derencodable);
    }

    public DERTaggedObject(boolean flag, int i, DEREncodable derencodable)
    {
        super(flag, i, derencodable);
    }

    public DERTaggedObject(int i)
    {
        super(false, i, new DERSequence());
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if(!empty)
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream1 = new DEROutputStream(bytearrayoutputstream);
            deroutputstream1.writeObject(obj);
            deroutputstream1.close();
            byte abyte0[] = bytearrayoutputstream.toByteArray();
            if(explicit)
            {
                deroutputstream.writeEncoded(0xa0 | tagNo, abyte0);
            } else
            {
                if((abyte0[0] & 0x20) != 0)
                    abyte0[0] = (byte)(0xa0 | tagNo);
                else
                    abyte0[0] = (byte)(0x80 | tagNo);
                deroutputstream.write(abyte0);
            }
        } else
        {
            deroutputstream.writeEncoded(0xa0 | tagNo, new byte[0]);
        }
    }
}
