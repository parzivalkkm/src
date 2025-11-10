// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericParCompanion.scala

package scala.collection.generic;

import scala.collection.parallel.Combiner;

public interface GenericParCompanion
{

    public abstract Combiner newBuilder();

    public abstract Combiner newCombiner();
}
