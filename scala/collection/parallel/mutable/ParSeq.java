// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeq.scala

package scala.collection.parallel.mutable;

import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Seq;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParIterable

public interface ParSeq
    extends ParIterable, scala.collection.parallel.ParSeq
{

    public abstract GenericCompanion companion();

    public abstract void update(int i, Object obj);

    public abstract Seq seq();

    public abstract ParSeq toSeq();
}
