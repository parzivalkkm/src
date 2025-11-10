// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultPrinter.java

package junit.textui;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Enumeration;
import junit.framework.*;
import junit.runner.BaseTestRunner;

public class ResultPrinter
    implements TestListener
{

    public ResultPrinter(PrintStream writer)
    {
        fColumn = 0;
        fWriter = writer;
    }

    synchronized void print(TestResult result, long runTime)
    {
        printHeader(runTime);
        printErrors(result);
        printFailures(result);
        printFooter(result);
    }

    void printWaitPrompt()
    {
        getWriter().println();
        getWriter().println("<RETURN> to continue");
    }

    protected void printHeader(long runTime)
    {
        getWriter().println();
        getWriter().println((new StringBuilder()).append("Time: ").append(elapsedTimeAsString(runTime)).toString());
    }

    protected void printErrors(TestResult result)
    {
        printDefects(result.errors(), result.errorCount(), "error");
    }

    protected void printFailures(TestResult result)
    {
        printDefects(result.failures(), result.failureCount(), "failure");
    }

    protected void printDefects(Enumeration booBoos, int count, String type)
    {
        if(count == 0)
            return;
        if(count == 1)
            getWriter().println((new StringBuilder()).append("There was ").append(count).append(" ").append(type).append(":").toString());
        else
            getWriter().println((new StringBuilder()).append("There were ").append(count).append(" ").append(type).append("s:").toString());
        for(int i = 1; booBoos.hasMoreElements(); i++)
            printDefect((TestFailure)booBoos.nextElement(), i);

    }

    public void printDefect(TestFailure booBoo, int count)
    {
        printDefectHeader(booBoo, count);
        printDefectTrace(booBoo);
    }

    protected void printDefectHeader(TestFailure booBoo, int count)
    {
        getWriter().print((new StringBuilder()).append(count).append(") ").append(booBoo.failedTest()).toString());
    }

    protected void printDefectTrace(TestFailure booBoo)
    {
        getWriter().print(BaseTestRunner.getFilteredTrace(booBoo.trace()));
    }

    protected void printFooter(TestResult result)
    {
        if(result.wasSuccessful())
        {
            getWriter().println();
            getWriter().print("OK");
            getWriter().println((new StringBuilder()).append(" (").append(result.runCount()).append(" test").append(result.runCount() != 1 ? "s" : "").append(")").toString());
        } else
        {
            getWriter().println();
            getWriter().println("FAILURES!!!");
            getWriter().println((new StringBuilder()).append("Tests run: ").append(result.runCount()).append(",  Failures: ").append(result.failureCount()).append(",  Errors: ").append(result.errorCount()).toString());
        }
        getWriter().println();
    }

    protected String elapsedTimeAsString(long runTime)
    {
        return NumberFormat.getInstance().format((double)runTime / 1000D);
    }

    public PrintStream getWriter()
    {
        return fWriter;
    }

    public void addError(Test test, Throwable e)
    {
        getWriter().print("E");
    }

    public void addFailure(Test test, AssertionFailedError t)
    {
        getWriter().print("F");
    }

    public void endTest(Test test1)
    {
    }

    public void startTest(Test test)
    {
        getWriter().print(".");
        if(fColumn++ >= 40)
        {
            getWriter().println();
            fColumn = 0;
        }
    }

    PrintStream fWriter;
    int fColumn;
}
