// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnit4TestCaseFacade.java

package junit.framework;

import org.junit.runner.Describable;
import org.junit.runner.Description;

// Referenced classes of package junit.framework:
//            Test, TestResult

public class JUnit4TestCaseFacade
    implements Test, Describable
{

    JUnit4TestCaseFacade(Description description)
    {
        fDescription = description;
    }

    public String toString()
    {
        return getDescription().toString();
    }

    public int countTestCases()
    {
        return 1;
    }

    public void run(TestResult result)
    {
        throw new RuntimeException("This test stub created only for informational purposes.");
    }

    public Description getDescription()
    {
        return fDescription;
    }

    private final Description fDescription;
}
