// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Seq.scala

package scala.collection;

import scala.PartialFunction;
import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            Iterable, GenSeq, SeqLike

public interface Seq
    extends PartialFunction, Iterable, GenSeq, SeqLike
{

    public abstract GenericCompanion companion();

    public abstract Seq seq();
}
