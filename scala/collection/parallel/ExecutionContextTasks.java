// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Function0;
import scala.concurrent.ExecutionContext;

// Referenced classes of package scala.collection.parallel:
//            Tasks, Task

public interface ExecutionContextTasks
    extends Tasks
{

    public abstract void scala$collection$parallel$ExecutionContextTasks$_setter_$driver_$eq(Tasks tasks);

    public abstract ExecutionContext executionContext();

    public abstract ExecutionContext environment();

    public abstract Tasks driver();

    public abstract Function0 execute(Task task);

    public abstract Object executeAndWaitResult(Task task);

    public abstract int parallelismLevel();
}
