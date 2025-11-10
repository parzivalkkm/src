// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenIterable.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            GenIterableLike, GenTraversable, Iterable

public interface GenIterable
    extends GenIterableLike, GenTraversable
{

    public abstract Iterable seq();

    public abstract GenericCompanion companion();
}
