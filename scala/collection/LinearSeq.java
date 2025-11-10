// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeq.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            Seq, LinearSeqLike

public interface LinearSeq
    extends Seq, LinearSeqLike
{

    public abstract GenericCompanion companion();

    public abstract LinearSeq seq();
}
