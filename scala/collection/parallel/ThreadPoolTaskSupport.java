// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import scala.Function0;
import scala.collection.mutable.ArrayBuffer;

// Referenced classes of package scala.collection.parallel:
//            TaskSupport, AdaptiveWorkStealingThreadPoolTasks, ThreadPoolTaskSupport$, ThreadPoolTasks, 
//            AdaptiveWorkStealingTasks, Task

public class ThreadPoolTaskSupport
    implements TaskSupport, AdaptiveWorkStealingThreadPoolTasks
{

    public static ThreadPoolExecutor $lessinit$greater$default$1()
    {
        return ThreadPoolTaskSupport$.MODULE$.$lessinit$greater$default$1();
    }

    public AdaptiveWorkStealingThreadPoolTasks.WrappedTask newWrappedTask(Task b)
    {
        return AdaptiveWorkStealingThreadPoolTasks.class.newWrappedTask(this, b);
    }

    public int totaltasks()
    {
        return totaltasks;
    }

    public void totaltasks_$eq(int x$1)
    {
        totaltasks = x$1;
    }

    public ThreadPoolExecutor executor()
    {
        return ThreadPoolTasks.class.executor(this);
    }

    public LinkedBlockingQueue queue()
    {
        return ThreadPoolTasks.class.queue(this);
    }

    public Function0 execute(Task task)
    {
        return ThreadPoolTasks.class.execute(this, task);
    }

    public Object executeAndWaitResult(Task task)
    {
        return ThreadPoolTasks.class.executeAndWaitResult(this, task);
    }

    public int parallelismLevel()
    {
        return ThreadPoolTasks.class.parallelismLevel(this);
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

    public ThreadPoolExecutor environment()
    {
        return environment;
    }

    public volatile ThreadPoolTasks.WrappedTask newWrappedTask(Task b)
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

    public ThreadPoolTaskSupport(ThreadPoolExecutor environment)
    {
        this.environment = environment;
        super();
        Tasks.class.$init$(this);
        ThreadPoolTasks.class.$init$(this);
        AdaptiveWorkStealingTasks.class.$init$(this);
        AdaptiveWorkStealingThreadPoolTasks.class.$init$(this);
    }

    private final ThreadPoolExecutor environment;
    private volatile int totaltasks;
    private final ArrayBuffer debugMessages;
}
