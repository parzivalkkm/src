// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentMap.scala

package scala.collection.mutable;

import scala.Option;

// Referenced classes of package scala.collection.mutable:
//            Map

/**
 * @deprecated Interface ConcurrentMap is deprecated
 */

public interface ConcurrentMap
    extends Map
{

    public abstract Option putIfAbsent(Object obj, Object obj1);

    public abstract boolean remove(Object obj, Object obj1);

    public abstract boolean replace(Object obj, Object obj1, Object obj2);

    public abstract Option replace(Object obj, Object obj1);
}
