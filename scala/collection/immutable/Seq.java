// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Seq.scala

package scala.collection.immutable;

import scala.collection.generic.GenericCompanion;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.immutable:
//            Iterable

public interface Seq
    extends Iterable, scala.collection.Seq
{

    public abstract GenericCompanion companion();

    public abstract Seq toSeq();

    public abstract Seq seq();

    public abstract Combiner parCombiner();
}
