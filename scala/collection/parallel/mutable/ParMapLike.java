// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMapLike.scala

package scala.collection.parallel.mutable;

import scala.Option;
import scala.Tuple2;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.mutable.Cloneable;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParMap

public interface ParMapLike
    extends scala.collection.parallel.ParMapLike, Growable, Shrinkable, Cloneable
{

    public abstract Option put(Object obj, Object obj1);

    public abstract ParMapLike $plus$eq(Tuple2 tuple2);

    public abstract ParMapLike $minus$eq(Object obj);

    public abstract ParMap $plus(Tuple2 tuple2);

    public abstract ParMap $minus(Object obj);

    public abstract void clear();
}
