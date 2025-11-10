// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Object, Asn1InputStream, Asn1Sequence

/**
 * @deprecated Class BerSequence is deprecated
 */

public class BerSequence extends Asn1Object
    implements Asn1Sequence
{

    protected BerSequence(int i, InputStream inputstream)
    {
        super(i, 16, inputstream);
        _aIn = new Asn1InputStream(inputstream);
    }

    public Asn1Object readObject()
        throws IOException
    {
        return _aIn.readObject();
    }

    private Asn1InputStream _aIn;
}
