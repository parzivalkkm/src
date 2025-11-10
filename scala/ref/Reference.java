// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reference.scala

package scala.ref;

import scala.Function0;
import scala.Option;

public interface Reference
    extends Function0
{

    public abstract Object apply();

    public abstract Option get();

    public abstract String toString();

    public abstract void clear();

    public abstract boolean enqueue();

    public abstract boolean isEnqueued();
}
