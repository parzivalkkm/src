// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManagedBlocker.scala

package scala.concurrent;


/**
 * @deprecated Interface ManagedBlocker is deprecated
 */

public interface ManagedBlocker
{

    public abstract boolean block();

    public abstract boolean isReleasable();
}
