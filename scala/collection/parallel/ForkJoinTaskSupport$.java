// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import scala.concurrent.forkjoin.ForkJoinPool;

// Referenced classes of package scala.collection.parallel:
//            ForkJoinTasks$

public final class ForkJoinTaskSupport$
{

    public ForkJoinPool $lessinit$greater$default$1()
    {
        return ForkJoinTasks$.MODULE$.defaultForkJoinPool();
    }

    private ForkJoinTaskSupport$()
    {
    }

    public static final ForkJoinTaskSupport$ MODULE$ = this;

    static 
    {
        new ForkJoinTaskSupport$();
    }
}
