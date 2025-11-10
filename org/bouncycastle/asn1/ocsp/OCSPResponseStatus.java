// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import java.math.BigInteger;
import org.bouncycastle.asn1.DEREnumerated;

public class OCSPResponseStatus extends DEREnumerated
{

    public OCSPResponseStatus(int i)
    {
        super(i);
    }

    public OCSPResponseStatus(DEREnumerated derenumerated)
    {
        super(derenumerated.getValue().intValue());
    }

    public static final int SUCCESSFUL = 0;
    public static final int MALFORMED_REQUEST = 1;
    public static final int INTERNAL_ERROR = 2;
    public static final int TRY_LATER = 3;
    public static final int SIG_REQUIRED = 5;
    public static final int UNAUTHORIZED = 6;
}
