// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object, Asn1InputStream, Asn1Set

/**
 * @deprecated Class BerSet is deprecated
 */

public class BerSet extends Asn1Object
    implements Asn1Set
{

    protected BerSet(int i, InputStream inputstream)
    {
        super(i, 17, inputstream);
        _aIn = new Asn1InputStream(inputstream);
    }

    public Asn1Object readObject()
        throws IOException
    {
        return _aIn.readObject();
    }

    private Asn1InputStream _aIn;
}
