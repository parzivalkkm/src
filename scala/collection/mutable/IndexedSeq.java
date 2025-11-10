// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeq.scala

package scala.collection.mutable;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.mutable:
//            Seq, IndexedSeqLike

public interface IndexedSeq
    extends Seq, scala.collection.IndexedSeq, IndexedSeqLike
{

    public abstract GenericCompanion companion();

    public abstract IndexedSeq seq();
}
