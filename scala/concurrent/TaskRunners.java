// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskRunners.scala

package scala.concurrent;


// Referenced classes of package scala.concurrent:
//            TaskRunners$, FutureTaskRunner

public final class TaskRunners
{

    public static FutureTaskRunner threadPoolRunner()
    {
        return TaskRunners$.MODULE$.threadPoolRunner();
    }

    public static FutureTaskRunner threadRunner()
    {
        return TaskRunners$.MODULE$.threadRunner();
    }
}
