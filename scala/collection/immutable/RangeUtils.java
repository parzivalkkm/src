// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.immutable;

import scala.Function1;

/**
 * @deprecated Interface RangeUtils is deprecated
 */

public interface RangeUtils
{

    public abstract int start();

    public abstract int end();

    public abstract int step();

    public abstract boolean inclusive();

    public abstract RangeUtils create(int i, int j, int k, boolean flag);

    public abstract int _last();

    public abstract void _foreach(Function1 function1);

    public abstract int _length();

    public abstract int _apply(int i);

    public abstract RangeUtils _take(int i);

    public abstract RangeUtils _drop(int i);

    public abstract RangeUtils _slice(int i, int j);
}
