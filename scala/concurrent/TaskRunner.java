// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaskRunner.scala

package scala.concurrent;

import scala.Function0;

/**
 * @deprecated Interface TaskRunner is deprecated
 */

public interface TaskRunner
{

    public abstract Object functionAsTask(Function0 function0);

    public abstract void execute(Object obj);

    public abstract void shutdown();
}
