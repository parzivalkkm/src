// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanCombineFrom.scala

package scala.collection.generic;

import scala.collection.Parallel;
import scala.collection.parallel.Combiner;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public interface CanCombineFrom
    extends CanBuildFrom, Parallel
{

    public abstract Combiner apply(Object obj);

    public abstract Combiner apply();
}
