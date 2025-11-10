// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import scala.Function0;
import scala.collection.mutable.ArrayBuffer;
import scala.concurrent.ExecutionContext;

// Referenced classes of package scala.collection.parallel:
//            TaskSupport, ExecutionContextTasks, ExecutionContextTaskSupport$, Tasks, 
//            Task

public class ExecutionContextTaskSupport
    implements TaskSupport, ExecutionContextTasks
{

    public static ExecutionContext $lessinit$greater$default$1()
    {
        return ExecutionContextTaskSupport$.MODULE$.$lessinit$greater$default$1();
    }

    public Tasks driver()
    {
        return driver;
    }

    public void scala$collection$parallel$ExecutionContextTasks$_setter_$driver_$eq(Tasks x$1)
    {
        driver = x$1;
    }

    public ExecutionContext executionContext()
    {
        return ExecutionContextTasks.class.executionContext(this);
    }

    public Function0 execute(Task task)
    {
        return ExecutionContextTasks.class.execute(this, task);
    }

    public Object executeAndWaitResult(Task task)
    {
        return ExecutionContextTasks.class.executeAndWaitResult(this, task);
    }

    public int parallelismLevel()
    {
        return ExecutionContextTasks.class.parallelismLevel(this);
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

    public ExecutionContext environment()
    {
        return environment;
    }

    public volatile Object environment()
    {
        return environment();
    }

    public ExecutionContextTaskSupport(ExecutionContext environment)
    {
        this.environment = environment;
        super();
        Tasks.class.$init$(this);
        ExecutionContextTasks.class.$init$(this);
    }

    private final ExecutionContext environment;
    private final Tasks driver;
    private final ArrayBuffer debugMessages;
}
