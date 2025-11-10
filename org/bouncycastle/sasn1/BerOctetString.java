// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object, ConstructedOctetStream, Asn1OctetString

/**
 * @deprecated Class BerOctetString is deprecated
 */

public class BerOctetString extends Asn1Object
    implements Asn1OctetString
{

    protected BerOctetString(int i, InputStream inputstream)
    {
        super(i, 4, inputstream);
    }

    public InputStream getOctetStream()
    {
        if(isConstructed())
            return new ConstructedOctetStream(getRawContentStream());
        else
            return getRawContentStream();
    }
}
