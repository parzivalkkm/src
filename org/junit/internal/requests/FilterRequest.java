// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterRequest.java

package org.junit.internal.requests;

import org.junit.internal.runners.ErrorReportingRunner;
import org.junit.runner.Request;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;

public final class FilterRequest extends Request
{

    public FilterRequest(Request request, Filter filter)
    {
        this.request = request;
        fFilter = filter;
    }

    public Runner getRunner()
    {
        try
        {
            Runner runner = request.getRunner();
            fFilter.apply(runner);
            return runner;
        }
        catch(NoTestsRemainException e)
        {
            return new ErrorReportingRunner(org/junit/runner/manipulation/Filter, new Exception(String.format("No tests found matching %s from %s", new Object[] {
                fFilter.describe(), request.toString()
            })));
        }
    }

    private final Request request;
    private final Filter fFilter;
}
