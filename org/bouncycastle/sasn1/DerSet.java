// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.sasn1:
//            DerObject, Asn1InputStream, Asn1Set, Asn1Object

/**
 * @deprecated Class DerSet is deprecated
 */

public class DerSet extends DerObject
    implements Asn1Set
{

    DerSet(int i, byte abyte0[])
    {
        super(i, 17, abyte0);
        _aIn = new Asn1InputStream(abyte0);
    }

    public Asn1Object readObject()
        throws IOException
    {
        return _aIn.readObject();
    }

    private Asn1InputStream _aIn;
}
