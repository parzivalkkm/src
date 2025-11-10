// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RepeatedTest.java

package junit.extensions;

import junit.framework.Test;
import junit.framework.TestResult;

// Referenced classes of package junit.extensions:
//            TestDecorator

public class RepeatedTest extends TestDecorator
{

    public RepeatedTest(Test test, int repeat)
    {
        super(test);
        if(repeat < 0)
        {
            throw new IllegalArgumentException("Repetition count must be >= 0");
        } else
        {
            fTimesRepeat = repeat;
            return;
        }
    }

    public int countTestCases()
    {
        return super.countTestCases() * fTimesRepeat;
    }

    public void run(TestResult result)
    {
        for(int i = 0; i < fTimesRepeat && !result.shouldStop(); i++)
            super.run(result);

    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("(repeated)").toString();
    }

    private int fTimesRepeat;
}
