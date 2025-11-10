// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrintableResult.java

package org.junit.experimental.results;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import org.junit.internal.TextListener;
import org.junit.runner.*;

// Referenced classes of package org.junit.experimental.results:
//            FailureList

public class PrintableResult
{

    public static PrintableResult testResult(Class type)
    {
        return testResult(Request.aClass(type));
    }

    public static PrintableResult testResult(Request request)
    {
        return new PrintableResult((new JUnitCore()).run(request));
    }

    public PrintableResult(List failures)
    {
        this((new FailureList(failures)).result());
    }

    private PrintableResult(Result result)
    {
        this.result = result;
    }

    public int failureCount()
    {
        return result.getFailures().size();
    }

    public String toString()
    {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        (new TextListener(new PrintStream(stream))).testRunFinished(result);
        return stream.toString();
    }

    private Result result;
}
