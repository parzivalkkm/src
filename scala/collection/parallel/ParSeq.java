// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeq.scala

package scala.collection.parallel;

import scala.collection.GenSeq;
import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.parallel:
//            ParIterable, ParSeqLike

public interface ParSeq
    extends GenSeq, ParIterable, ParSeqLike
{

    public abstract GenericCompanion companion();

    public abstract Object apply(int i);

    public abstract String toString();

    public abstract String stringPrefix();
}
