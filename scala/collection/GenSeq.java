// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSeq.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            GenSeqLike, GenIterable, Seq

public interface GenSeq
    extends GenSeqLike, GenIterable
{

    public abstract Seq seq();

    public abstract GenericCompanion companion();
}
