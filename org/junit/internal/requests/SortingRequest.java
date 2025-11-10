// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortingRequest.java

package org.junit.internal.requests;

import java.util.Comparator;
import org.junit.runner.Request;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Sorter;

public class SortingRequest extends Request
{

    public SortingRequest(Request request, Comparator comparator)
    {
        this.request = request;
        this.comparator = comparator;
    }

    public Runner getRunner()
    {
        Runner runner = request.getRunner();
        (new Sorter(comparator)).apply(runner);
        return runner;
    }

    private final Request request;
    private final Comparator comparator;
}
