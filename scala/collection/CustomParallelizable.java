// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomParallelizable.scala

package scala.collection;

import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection:
//            Parallelizable, Parallel

public interface CustomParallelizable
    extends Parallelizable
{

    public abstract Parallel par();

    public abstract Combiner parCombiner();
}
