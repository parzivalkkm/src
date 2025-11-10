// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import junit.framework.TestCase;

// Referenced classes of package org.bouncycastle.util:
//            IPAddress

public class IPTest extends TestCase
{

    public IPTest()
    {
    }

    private void testIP(String as[], String as1[])
    {
        for(int i = 0; i < as.length; i++)
            if(!IPAddress.isValid(as[i]))
                fail("Valid input string not accepted: " + as[i] + ".");

        for(int j = 0; j < as1.length; j++)
            if(IPAddress.isValid(as1[j]))
                fail("Invalid input string accepted: " + as1[j] + ".");

    }

    public String getName()
    {
        return "IPTest";
    }

    public void testIPv4()
    {
        testIP(validIP4v, invalidIP4v);
    }

    public void testIPv6()
    {
        testIP(validIP6v, invalidIP6v);
    }

    private static final String validIP4v[] = {
        "0.0.0.0", "255.255.255.255", "192.168.0.0"
    };
    private static final String invalidIP4v[] = {
        "0.0.0.0.1", "256.255.255.255", "1", "A.B.C", "1:.4.6.5"
    };
    private static final String validIP6v[] = {
        "0:0:0:0:0:0:0:0", "FFFF:FFFF:FFFF:FFFF:FFFF:FFFF:FFFF:FFFF", "0:1:2:3:FFFF:5:FFFF:1"
    };
    private static final String invalidIP6v[] = {
        "0.0.0.0:1", "FFFF:FFFF:FFFF:FFFF:FFFF:FFFF:FFFF:FFFFF"
    };

}
