// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            DerObject, ConstructedOctetStream, Asn1OctetString

/**
 * @deprecated Class DerOctetString is deprecated
 */

public class DerOctetString extends DerObject
    implements Asn1OctetString
{

    protected DerOctetString(int i, byte abyte0[])
    {
        super(i, 4, abyte0);
    }

    public InputStream getOctetStream()
    {
        if(isConstructed())
            return new ConstructedOctetStream(getRawContentStream());
        else
            return getRawContentStream();
    }
}
