// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import scala.Function0;
import scala.collection.mutable.ArrayBuffer;
import scala.concurrent.forkjoin.ForkJoinPool;

// Referenced classes of package scala.collection.parallel:
//            TaskSupport, AdaptiveWorkStealingForkJoinTasks, ForkJoinTaskSupport$, ForkJoinTasks, 
//            AdaptiveWorkStealingTasks, Task

public class ForkJoinTaskSupport
    implements TaskSupport, AdaptiveWorkStealingForkJoinTasks
{

    public static ForkJoinPool $lessinit$greater$default$1()
    {
        return ForkJoinTaskSupport$.MODULE$.$lessinit$greater$default$1();
    }

    public AdaptiveWorkStealingForkJoinTasks.WrappedTask newWrappedTask(Task b)
    {
        return AdaptiveWorkStealingForkJoinTasks.class.newWrappedTask(this, b);
    }

    public ForkJoinPool forkJoinPool()
    {
        return ForkJoinTasks.class.forkJoinPool(this);
    }

    public Function0 execute(Task task)
    {
        return ForkJoinTasks.class.execute(this, task);
    }

    public Object executeAndWaitResult(Task task)
    {
        return ForkJoinTasks.class.executeAndWaitResult(this, task);
    }

    public int parallelismLevel()
    {
        return ForkJoinTasks.class.parallelismLevel(this);
    }

    public ArrayBuffer debugMessages()
    {
        return debugMessages;
    }

    public void scala$collection$parallel$Tasks$_setter_$debugMessages_$eq(ArrayBuffer x$1)
    {
        debugMessages = x$1;
    }

    public ArrayBuffer debuglog(String s)
    {
        return Tasks.class.debuglog(this, s);
    }

    public ForkJoinPool environment()
    {
        return environment;
    }

    public volatile ForkJoinTasks.WrappedTask newWrappedTask(Task b)
    {
        return newWrappedTask(b);
    }

    public volatile AdaptiveWorkStealingTasks.WrappedTask newWrappedTask(Task b)
    {
        return newWrappedTask(b);
    }

    public volatile Object environment()
    {
        return environment();
    }

    public ForkJoinTaskSupport(ForkJoinPool environment)
    {
        this.environment = environment;
        super();
        Tasks.class.$init$(this);
        ForkJoinTasks.class.$init$(this);
        AdaptiveWorkStealingTasks.class.$init$(this);
        AdaptiveWorkStealingForkJoinTasks.class.$init$(this);
    }

    private final ForkJoinPool environment;
    private final ArrayBuffer debugMessages;
}
