// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskSupport.scala

package scala.collection.parallel;

import scala.concurrent.ExecutionContext;
import scala.concurrent.ExecutionContext$;

public final class ExecutionContextTaskSupport$
{

    public ExecutionContext $lessinit$greater$default$1()
    {
        return ExecutionContext$.MODULE$.global();
    }

    private ExecutionContextTaskSupport$()
    {
    }

    public static final ExecutionContextTaskSupport$ MODULE$ = this;

    static 
    {
        new ExecutionContextTaskSupport$();
    }
}
