// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

// Referenced classes of package org.bouncycastle.asn1:
//            DERConstructedSequence, ASN1OutputStream, BEROutputStream, DEROutputStream

/**
 * @deprecated Class BERConstructedSequence is deprecated
 */

public class BERConstructedSequence extends DERConstructedSequence
{

    public BERConstructedSequence()
    {
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if((deroutputstream instanceof ASN1OutputStream) || (deroutputstream instanceof BEROutputStream))
        {
            deroutputstream.write(48);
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
