// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaNumberProxy.scala

package scala.runtime;

import scala.Proxy;
import scala.math.Ordered;
import scala.math.Ordering;

public interface OrderedProxy
    extends Ordered, scala.Proxy.Typed
{

    public abstract Ordering ord();

    public abstract int compare(Object obj);
}
