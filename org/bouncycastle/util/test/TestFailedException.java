// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.test;


// Referenced classes of package org.bouncycastle.util.test:
//            TestResult

public class TestFailedException extends RuntimeException
{

    public TestFailedException(TestResult testresult)
    {
        _result = testresult;
    }

    public TestResult getResult()
    {
        return _result;
    }

    private TestResult _result;
}
