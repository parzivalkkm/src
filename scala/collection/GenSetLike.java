// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSetLike.scala

package scala.collection;

import scala.Equals;
import scala.Function1;

// Referenced classes of package scala.collection:
//            GenIterableLike, Iterator, Set, GenSet

public interface GenSetLike
    extends GenIterableLike, Function1, Equals
{

    public abstract Iterator iterator();

    public abstract boolean contains(Object obj);

    public abstract Object $plus(Object obj);

    public abstract Object $minus(Object obj);

    public abstract Set seq();

    public abstract boolean apply(Object obj);

    public abstract Object intersect(GenSet genset);

    public abstract Object $amp(GenSet genset);

    public abstract Object union(GenSet genset);

    public abstract Object $bar(GenSet genset);

    public abstract Object diff(GenSet genset);

    public abstract Object $amp$tilde(GenSet genset);

    public abstract boolean subsetOf(GenSet genset);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
