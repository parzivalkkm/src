// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.misc;

import org.bouncycastle.asn1.DERIA5String;

public class NetscapeRevocationURL extends DERIA5String
{

    public NetscapeRevocationURL(DERIA5String deria5string)
    {
        super(deria5string.getString());
    }

    public String toString()
    {
        return "NetscapeRevocationURL: " + getString();
    }
}
