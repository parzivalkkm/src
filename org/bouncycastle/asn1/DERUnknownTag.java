// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            DERObject, DEROutputStream

public class DERUnknownTag extends DERObject
{

    public DERUnknownTag(int i, byte abyte0[])
    {
        tag = i;
        data = abyte0;
    }

    public int getTag()
    {
        return tag;
    }

    public byte[] getData()
    {
        return data;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(tag, data);
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DERUnknownTag))
            return false;
        DERUnknownTag derunknowntag = (DERUnknownTag)obj;
        if(tag != derunknowntag.tag)
            return false;
        if(data.length != derunknowntag.data.length)
            return false;
        for(int i = 0; i < data.length; i++)
            if(data[i] != derunknowntag.data[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        byte abyte0[] = getData();
        int i = 0;
        for(int j = 0; j != abyte0.length; j++)
            i ^= (abyte0[j] & 0xff) << j % 4;

        return i ^ getTag();
    }

    int tag;
    byte data[];
}
