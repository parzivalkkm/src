// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FutureTaskRunner.scala

package scala.concurrent;

import scala.Function0;

// Referenced classes of package scala.concurrent:
//            TaskRunner, ManagedBlocker

/**
 * @deprecated Interface FutureTaskRunner is deprecated
 */

public interface FutureTaskRunner
    extends TaskRunner
{

    public abstract Function0 futureAsFunction(Object obj);

    public abstract Object submit(Object obj);

    /**
     * @deprecated Method managedBlock is deprecated
     */

    public abstract void managedBlock(ManagedBlocker managedblocker);
}
