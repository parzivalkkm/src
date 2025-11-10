// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.sasn1:
//            DerObject

/**
 * @deprecated Class Asn1Integer is deprecated
 */

public class Asn1Integer extends DerObject
{

    protected Asn1Integer(int i, byte abyte0[])
        throws IOException
    {
        super(i, 2, abyte0);
        _value = new BigInteger(abyte0);
    }

    public Asn1Integer(long l)
    {
        this(BigInteger.valueOf(l));
    }

    public Asn1Integer(BigInteger biginteger)
    {
        super(0, 2, biginteger.toByteArray());
        _value = biginteger;
    }

    public BigInteger getValue()
    {
        return _value;
    }

    private BigInteger _value;
}
