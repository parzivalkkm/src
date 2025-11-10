// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessIO.scala

package scala.sys.process;

import scala.Function1;

public final class ProcessIO
{

    public Function1 writeInput()
    {
        return writeInput;
    }

    public Function1 processOutput()
    {
        return processOutput;
    }

    public Function1 processError()
    {
        return processError;
    }

    public boolean daemonizeThreads()
    {
        return daemonizeThreads;
    }

    public ProcessIO withInput(Function1 write)
    {
        return new ProcessIO(write, processOutput(), processError(), daemonizeThreads());
    }

    public ProcessIO withOutput(Function1 process)
    {
        return new ProcessIO(writeInput(), process, processError(), daemonizeThreads());
    }

    public ProcessIO withError(Function1 process)
    {
        return new ProcessIO(writeInput(), processOutput(), process, daemonizeThreads());
    }

    public ProcessIO daemonized()
    {
        return new ProcessIO(writeInput(), processOutput(), processError(), true);
    }

    public ProcessIO(Function1 writeInput, Function1 processOutput, Function1 processError, boolean daemonizeThreads)
    {
        this.writeInput = writeInput;
        this.processOutput = processOutput;
        this.processError = processError;
        this.daemonizeThreads = daemonizeThreads;
        super();
    }

    public ProcessIO(Function1 in, Function1 out, Function1 err)
    {
        this(in, out, err, false);
    }

    private final Function1 writeInput;
    private final Function1 processOutput;
    private final Function1 processError;
    private final boolean daemonizeThreads;
}
