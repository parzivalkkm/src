// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Future.scala

package scala.parallel;

import scala.Function0;

/**
 * @deprecated Interface Future is deprecated
 */

public interface Future
    extends Function0
{

    public abstract Object apply();

    public abstract boolean isDone();

    public abstract boolean apply$mcZ$sp();

    public abstract byte apply$mcB$sp();

    public abstract char apply$mcC$sp();

    public abstract double apply$mcD$sp();

    public abstract float apply$mcF$sp();

    public abstract int apply$mcI$sp();

    public abstract long apply$mcJ$sp();

    public abstract short apply$mcS$sp();

    public abstract void apply$mcV$sp();
}
