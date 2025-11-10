// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import java.util.concurrent.ThreadPoolExecutor;

// Referenced classes of package scala.collection.parallel:
//            ThreadPoolTasks$

public final class ThreadPoolTaskSupport$
{

    public ThreadPoolExecutor $lessinit$greater$default$1()
    {
        return ThreadPoolTasks$.MODULE$.defaultThreadPool();
    }

    private ThreadPoolTaskSupport$()
    {
    }

    public static final ThreadPoolTaskSupport$ MODULE$ = this;

    static 
    {
        new ThreadPoolTaskSupport$();
    }
}
