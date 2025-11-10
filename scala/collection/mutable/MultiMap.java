// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiMap.scala

package scala.collection.mutable;

import scala.Function1;

// Referenced classes of package scala.collection.mutable:
//            Map, Set

public interface MultiMap
    extends Map
{

    public abstract Set makeSet();

    public abstract MultiMap addBinding(Object obj, Object obj1);

    public abstract MultiMap removeBinding(Object obj, Object obj1);

    public abstract boolean entryExists(Object obj, Function1 function1);
}
