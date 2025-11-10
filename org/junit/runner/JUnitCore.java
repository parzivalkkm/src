// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JUnitCore.java

package org.junit.runner;

import java.io.PrintStream;
import junit.framework.Test;
import junit.runner.Version;
import org.junit.internal.*;
import org.junit.internal.runners.JUnit38ClassRunner;
import org.junit.runner.notification.RunListener;
import org.junit.runner.notification.RunNotifier;

// Referenced classes of package org.junit.runner:
//            Result, Computer, JUnitCommandLineParseResult, Request, 
//            Runner

public class JUnitCore
{

    public JUnitCore()
    {
    }

    public static transient void main(String args[])
    {
        Result result = (new JUnitCore()).runMain(new RealSystem(), args);
        System.exit(result.wasSuccessful() ? 0 : 1);
    }

    public static transient Result runClasses(Class classes[])
    {
        return runClasses(defaultComputer(), classes);
    }

    public static transient Result runClasses(Computer computer, Class classes[])
    {
        return (new JUnitCore()).run(computer, classes);
    }

    transient Result runMain(JUnitSystem system, String args[])
    {
        system.out().println((new StringBuilder()).append("JUnit version ").append(Version.id()).toString());
        JUnitCommandLineParseResult jUnitCommandLineParseResult = JUnitCommandLineParseResult.parse(args);
        RunListener listener = new TextListener(system);
        addListener(listener);
        return run(jUnitCommandLineParseResult.createRequest(defaultComputer()));
    }

    public String getVersion()
    {
        return Version.id();
    }

    public transient Result run(Class classes[])
    {
        return run(defaultComputer(), classes);
    }

    public transient Result run(Computer computer, Class classes[])
    {
        return run(Request.classes(computer, classes));
    }

    public Result run(Request request)
    {
        return run(request.getRunner());
    }

    public Result run(Test test)
    {
        return run(((Runner) (new JUnit38ClassRunner(test))));
    }

    public Result run(Runner runner)
    {
        Result result;
        RunListener listener;
        result = new Result();
        listener = result.createListener();
        notifier.addFirstListener(listener);
        notifier.fireTestRunStarted(runner.getDescription());
        runner.run(notifier);
        notifier.fireTestRunFinished(result);
        removeListener(listener);
        break MISSING_BLOCK_LABEL_66;
        Exception exception;
        exception;
        removeListener(listener);
        throw exception;
        return result;
    }

    public void addListener(RunListener listener)
    {
        notifier.addListener(listener);
    }

    public void removeListener(RunListener listener)
    {
        notifier.removeListener(listener);
    }

    static Computer defaultComputer()
    {
        return new Computer();
    }

    private final RunNotifier notifier = new RunNotifier();
}
