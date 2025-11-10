// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeq.scala

package scala.collection.parallel.immutable;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParIterable

public interface ParSeq
    extends scala.collection.parallel.ParSeq, ParIterable
{

    public abstract GenericCompanion companion();

    public abstract ParSeq toSeq();
}
