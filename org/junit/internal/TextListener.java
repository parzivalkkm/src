// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TextListener.java

package org.junit.internal;

import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

// Referenced classes of package org.junit.internal:
//            JUnitSystem

public class TextListener extends RunListener
{

    public TextListener(JUnitSystem system)
    {
        this(system.out());
    }

    public TextListener(PrintStream writer)
    {
        this.writer = writer;
    }

    public void testRunFinished(Result result)
    {
        printHeader(result.getRunTime());
        printFailures(result);
        printFooter(result);
    }

    public void testStarted(Description description)
    {
        writer.append('.');
    }

    public void testFailure(Failure failure)
    {
        writer.append('E');
    }

    public void testIgnored(Description description)
    {
        writer.append('I');
    }

    private PrintStream getWriter()
    {
        return writer;
    }

    protected void printHeader(long runTime)
    {
        getWriter().println();
        getWriter().println((new StringBuilder()).append("Time: ").append(elapsedTimeAsString(runTime)).toString());
    }

    protected void printFailures(Result result)
    {
        List failures = result.getFailures();
        if(failures.size() == 0)
            return;
        if(failures.size() == 1)
            getWriter().println((new StringBuilder()).append("There was ").append(failures.size()).append(" failure:").toString());
        else
            getWriter().println((new StringBuilder()).append("There were ").append(failures.size()).append(" failures:").toString());
        int i = 1;
        Failure each;
        for(Iterator i$ = failures.iterator(); i$.hasNext(); printFailure(each, (new StringBuilder()).append("").append(i++).toString()))
            each = (Failure)i$.next();

    }

    protected void printFailure(Failure each, String prefix)
    {
        getWriter().println((new StringBuilder()).append(prefix).append(") ").append(each.getTestHeader()).toString());
        getWriter().print(each.getTrace());
    }

    protected void printFooter(Result result)
    {
        if(result.wasSuccessful())
        {
            getWriter().println();
            getWriter().print("OK");
            getWriter().println((new StringBuilder()).append(" (").append(result.getRunCount()).append(" test").append(result.getRunCount() != 1 ? "s" : "").append(")").toString());
        } else
        {
            getWriter().println();
            getWriter().println("FAILURES!!!");
            getWriter().println((new StringBuilder()).append("Tests run: ").append(result.getRunCount()).append(",  Failures: ").append(result.getFailureCount()).toString());
        }
        getWriter().println();
    }

    protected String elapsedTimeAsString(long runTime)
    {
        return NumberFormat.getInstance().format((double)runTime / 1000D);
    }

    private final PrintStream writer;
}
