// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Process.scala

package scala.sys.process;

import java.io.File;
import java.net.URL;
import scala.*;
import scala.collection.Seq;
import scala.xml.Elem;

// Referenced classes of package scala.sys.process:
//            ProcessImpl, ProcessCreation, ProcessBuilder

public final class Process$
    implements ProcessImpl, ProcessCreation
{

    public ProcessBuilder apply(String command)
    {
        return ProcessCreation.class.apply(this, command);
    }

    public ProcessBuilder apply(Seq command)
    {
        return ProcessCreation.class.apply(this, command);
    }

    public ProcessBuilder apply(String command, Seq arguments)
    {
        return ProcessCreation.class.apply(this, command, arguments);
    }

    public ProcessBuilder apply(String command, File cwd, Seq extraEnv)
    {
        return ProcessCreation.class.apply(this, command, cwd, extraEnv);
    }

    public ProcessBuilder apply(Seq command, File cwd, Seq extraEnv)
    {
        return ProcessCreation.class.apply(this, command, cwd, extraEnv);
    }

    public ProcessBuilder apply(String command, Option cwd, Seq extraEnv)
    {
        return ProcessCreation.class.apply(this, command, cwd, extraEnv);
    }

    public ProcessBuilder apply(Seq command, Option cwd, Seq extraEnv)
    {
        return ProcessCreation.class.apply(this, command, cwd, extraEnv);
    }

    public ProcessBuilder apply(ProcessBuilder builder)
    {
        return ProcessCreation.class.apply(this, builder);
    }

    public ProcessBuilder.FileBuilder apply(File file)
    {
        return ProcessCreation.class.apply(this, file);
    }

    public ProcessBuilder.URLBuilder apply(URL url)
    {
        return ProcessCreation.class.apply(this, url);
    }

    public ProcessBuilder apply(Elem command)
    {
        return ProcessCreation.class.apply(this, command);
    }

    public ProcessBuilder apply(boolean value)
    {
        return ProcessCreation.class.apply(this, value);
    }

    public ProcessBuilder apply(String name, Function0 exitValue)
    {
        return ProcessCreation.class.apply(this, name, exitValue);
    }

    public Seq applySeq(Seq builders, Function1 convert)
    {
        return ProcessCreation.class.applySeq(this, builders, convert);
    }

    public ProcessBuilder cat(ProcessBuilder.Source file, Seq files)
    {
        return ProcessCreation.class.cat(this, file, files);
    }

    public ProcessBuilder cat(Seq files)
    {
        return ProcessCreation.class.cat(this, files);
    }

    private ProcessImpl.Spawn. Spawn$lzycompute()
    {
        Process$ process$ = this;
        JVM INSTR monitorenter ;
        if(Spawn$module == null)
            Spawn$module = new ProcessImpl.Spawn.(this);
        this;
        JVM INSTR monitorexit ;
        return Spawn$module;
        process$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public ProcessImpl.Spawn. Spawn()
    {
        return Spawn$module != null ? Spawn$module : Spawn$lzycompute();
    }

    private ProcessImpl.Future. Future$lzycompute()
    {
        Process$ process$ = this;
        JVM INSTR monitorenter ;
        if(Future$module == null)
            Future$module = new ProcessImpl.Future.(this);
        this;
        JVM INSTR monitorexit ;
        return Future$module;
        process$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public ProcessImpl.Future. Future()
    {
        return Future$module != null ? Future$module : Future$lzycompute();
    }

    private Process$()
    {
        ProcessImpl.class.$init$(this);
        ProcessCreation.class.$init$(this);
    }

    public static final Process$ MODULE$ = this;
    private volatile ProcessImpl.Spawn. Spawn$module;
    private volatile ProcessImpl.Future. Future$module;

    static 
    {
        new Process$();
    }
}
