// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestDecorator.java

package junit.extensions;

import junit.framework.*;

public class TestDecorator extends Assert
    implements Test
{

    public TestDecorator(Test test)
    {
        fTest = test;
    }

    public void basicRun(TestResult result)
    {
        fTest.run(result);
    }

    public int countTestCases()
    {
        return fTest.countTestCases();
    }

    public void run(TestResult result)
    {
        basicRun(result);
    }

    public String toString()
    {
        return fTest.toString();
    }

    public Test getTest()
    {
        return fTest;
    }

    protected Test fTest;
}
