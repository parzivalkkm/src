// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterable.scala

package scala.collection.immutable;

import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.immutable:
//            Traversable

public interface Iterable
    extends Traversable, scala.collection.Iterable
{

    public abstract GenericCompanion companion();

    public abstract Combiner parCombiner();

    public abstract Iterable seq();
}
