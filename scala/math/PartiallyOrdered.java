// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PartiallyOrdered.scala

package scala.math;

import scala.Function1;
import scala.Option;

public interface PartiallyOrdered
{

    public abstract Option tryCompareTo(Object obj, Function1 function1);

    public abstract boolean $less(Object obj, Function1 function1);

    public abstract boolean $greater(Object obj, Function1 function1);

    public abstract boolean $less$eq(Object obj, Function1 function1);

    public abstract boolean $greater$eq(Object obj, Function1 function1);
}
