// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParTrieMap.scala

package scala.collection.parallel.mutable;

import scala.collection.parallel.Combiner;

public interface ParTrieMapCombiner
    extends Combiner
{

    public abstract Combiner combine(Combiner combiner);

    public abstract boolean canBeShared();
}
