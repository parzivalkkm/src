// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;

import junit.framework.Test;
import junit.framework.TestSuite;
import junit.textui.TestRunner;

public class AllTests
{

    public AllTests()
    {
    }

    public static void main(String args[])
    {
        TestRunner.run(suite());
    }

    public static Test suite()
    {
        TestSuite testsuite = new TestSuite("util tests");
        testsuite.addTestSuite(org.bouncycastle.util.IPTest.class);
        return testsuite;
    }
}
