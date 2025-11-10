// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScalaNumberProxy.scala

package scala.runtime;

import scala.Proxy;
import scala.collection.immutable.IndexedSeq;

public interface RangedProxy
    extends scala.Proxy.Typed
{

    public abstract Object until(Object obj);

    public abstract IndexedSeq until(Object obj, Object obj1);

    public abstract Object to(Object obj);

    public abstract IndexedSeq to(Object obj, Object obj1);
}
