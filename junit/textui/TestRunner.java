// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestRunner.java

package junit.textui;

import java.io.InputStream;
import java.io.PrintStream;
import junit.framework.*;
import junit.runner.BaseTestRunner;
import junit.runner.Version;

// Referenced classes of package junit.textui:
//            ResultPrinter

public class TestRunner extends BaseTestRunner
{

    public TestRunner()
    {
        this(System.out);
    }

    public TestRunner(PrintStream writer)
    {
        this(new ResultPrinter(writer));
    }

    public TestRunner(ResultPrinter printer)
    {
        fPrinter = printer;
    }

    public static void run(Class testClass)
    {
        run(((Test) (new TestSuite(testClass))));
    }

    public static TestResult run(Test test)
    {
        TestRunner runner = new TestRunner();
        return runner.doRun(test);
    }

    public static void runAndWait(Test suite)
    {
        TestRunner aTestRunner = new TestRunner();
        aTestRunner.doRun(suite, true);
    }

    public void testFailed(int i, Test test1, Throwable throwable)
    {
    }

    public void testStarted(String s)
    {
    }

    public void testEnded(String s)
    {
    }

    protected TestResult createTestResult()
    {
        return new TestResult();
    }

    public TestResult doRun(Test test)
    {
        return doRun(test, false);
    }

    public TestResult doRun(Test suite, boolean wait)
    {
        TestResult result = createTestResult();
        result.addListener(fPrinter);
        long startTime = System.currentTimeMillis();
        suite.run(result);
        long endTime = System.currentTimeMillis();
        long runTime = endTime - startTime;
        fPrinter.print(result, runTime);
        pause(wait);
        return result;
    }

    protected void pause(boolean wait)
    {
        if(!wait)
            return;
        fPrinter.printWaitPrompt();
        try
        {
            System.in.read();
        }
        catch(Exception e) { }
    }

    public static void main(String args[])
    {
        TestRunner aTestRunner = new TestRunner();
        try
        {
            TestResult r = aTestRunner.start(args);
            if(!r.wasSuccessful())
                System.exit(1);
            System.exit(0);
        }
        catch(Exception e)
        {
            System.err.println(e.getMessage());
            System.exit(2);
        }
    }

    public TestResult start(String args[])
        throws Exception
    {
        String testCase = "";
        String method = "";
        boolean wait = false;
        for(int i = 0; i < args.length; i++)
        {
            if(args[i].equals("-wait"))
            {
                wait = true;
                continue;
            }
            if(args[i].equals("-c"))
            {
                testCase = extractClassName(args[++i]);
                continue;
            }
            if(args[i].equals("-m"))
            {
                String arg = args[++i];
                int lastIndex = arg.lastIndexOf('.');
                testCase = arg.substring(0, lastIndex);
                method = arg.substring(lastIndex + 1);
                continue;
            }
            if(args[i].equals("-v"))
                System.err.println((new StringBuilder()).append("JUnit ").append(Version.id()).append(" by Kent Beck and Erich Gamma").toString());
            else
                testCase = args[i];
        }

        if(testCase.equals(""))
            throw new Exception("Usage: TestRunner [-wait] testCaseName, where name is the name of the TestCase class");
        Test suite;
        try
        {
            if(!method.equals(""))
                return runSingleMethod(testCase, method, wait);
        }
        catch(Exception e)
        {
            throw new Exception((new StringBuilder()).append("Could not create and run test suite: ").append(e).toString());
        }
        suite = getTest(testCase);
        return doRun(suite, wait);
    }

    protected TestResult runSingleMethod(String testCase, String method, boolean wait)
        throws Exception
    {
        Class testClass = loadSuiteClass(testCase).asSubclass(junit/framework/TestCase);
        Test test = TestSuite.createTest(testClass, method);
        return doRun(test, wait);
    }

    protected void runFailed(String message)
    {
        System.err.println(message);
        System.exit(1);
    }

    public void setPrinter(ResultPrinter printer)
    {
        fPrinter = printer;
    }

    private ResultPrinter fPrinter;
    public static final int SUCCESS_EXIT = 0;
    public static final int FAILURE_EXIT = 1;
    public static final int EXCEPTION_EXIT = 2;
}
