// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedMap.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;

// Referenced classes of package scala.collection.mutable:
//            Map

public interface SynchronizedMap
    extends Map
{

    public abstract Option scala$collection$mutable$SynchronizedMap$$super$get(Object obj);

    public abstract Iterator scala$collection$mutable$SynchronizedMap$$super$iterator();

    public abstract SynchronizedMap scala$collection$mutable$SynchronizedMap$$super$$plus$eq(Tuple2 tuple2);

    public abstract SynchronizedMap scala$collection$mutable$SynchronizedMap$$super$$minus$eq(Object obj);

    public abstract int scala$collection$mutable$SynchronizedMap$$super$size();

    public abstract Option scala$collection$mutable$SynchronizedMap$$super$put(Object obj, Object obj1);

    public abstract void scala$collection$mutable$SynchronizedMap$$super$update(Object obj, Object obj1);

    public abstract Option scala$collection$mutable$SynchronizedMap$$super$remove(Object obj);

    public abstract void scala$collection$mutable$SynchronizedMap$$super$clear();

    public abstract Object scala$collection$mutable$SynchronizedMap$$super$getOrElseUpdate(Object obj, Function0 function0);

    public abstract SynchronizedMap scala$collection$mutable$SynchronizedMap$$super$transform(Function2 function2);

    public abstract SynchronizedMap scala$collection$mutable$SynchronizedMap$$super$retain(Function2 function2);

    public abstract Iterable scala$collection$mutable$SynchronizedMap$$super$values();

    public abstract Iterator scala$collection$mutable$SynchronizedMap$$super$valuesIterator();

    public abstract Map scala$collection$mutable$SynchronizedMap$$super$clone();

    public abstract void scala$collection$mutable$SynchronizedMap$$super$foreach(Function1 function1);

    public abstract Object scala$collection$mutable$SynchronizedMap$$super$apply(Object obj);

    public abstract Set scala$collection$mutable$SynchronizedMap$$super$keySet();

    public abstract Iterable scala$collection$mutable$SynchronizedMap$$super$keys();

    public abstract Iterator scala$collection$mutable$SynchronizedMap$$super$keysIterator();

    public abstract boolean scala$collection$mutable$SynchronizedMap$$super$isEmpty();

    public abstract boolean scala$collection$mutable$SynchronizedMap$$super$contains(Object obj);

    public abstract boolean scala$collection$mutable$SynchronizedMap$$super$isDefinedAt(Object obj);

    public abstract Option get(Object obj);

    public abstract Iterator iterator();

    public abstract SynchronizedMap $plus$eq(Tuple2 tuple2);

    public abstract SynchronizedMap $minus$eq(Object obj);

    public abstract int size();

    public abstract Option put(Object obj, Object obj1);

    public abstract void update(Object obj, Object obj1);

    public abstract Option remove(Object obj);

    public abstract void clear();

    public abstract Object getOrElseUpdate(Object obj, Function0 function0);

    public abstract SynchronizedMap transform(Function2 function2);

    public abstract SynchronizedMap retain(Function2 function2);

    public abstract Iterable values();

    public abstract Iterator valuesIterator();

    public abstract Map clone();

    public abstract void foreach(Function1 function1);

    public abstract Object apply(Object obj);

    public abstract Set keySet();

    public abstract Iterable keys();

    public abstract Iterator keysIterator();

    public abstract boolean isEmpty();

    public abstract boolean contains(Object obj);

    public abstract boolean isDefinedAt(Object obj);
}
