// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenIterableLike.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;

// Referenced classes of package scala.collection:
//            GenTraversableLike, Iterator, GenIterable

public interface GenIterableLike
    extends GenTraversableLike
{

    public abstract Iterator iterator();

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);
}
