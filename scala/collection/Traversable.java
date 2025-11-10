// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traversable.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            TraversableLike, GenTraversable

public interface Traversable
    extends TraversableLike, GenTraversable
{

    public abstract GenericCompanion companion();

    public abstract Traversable seq();
}
