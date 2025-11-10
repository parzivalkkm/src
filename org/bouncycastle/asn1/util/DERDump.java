// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.util;

import org.bouncycastle.asn1.DEREncodable;
import org.bouncycastle.asn1.DERObject;

// Referenced classes of package org.bouncycastle.asn1.util:
//            ASN1Dump

/**
 * @deprecated Class DERDump is deprecated
 */

public class DERDump extends ASN1Dump
{

    public DERDump()
    {
    }

    public static String dumpAsString(DERObject derobject)
    {
        return _dumpAsString("", derobject);
    }

    public static String dumpAsString(DEREncodable derencodable)
    {
        return _dumpAsString("", derencodable.getDERObject());
    }
}
