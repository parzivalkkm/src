// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeq.scala

package scala.collection.immutable;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.immutable:
//            Seq

public interface LinearSeq
    extends Seq, scala.collection.LinearSeq
{

    public abstract GenericCompanion companion();

    public abstract LinearSeq seq();
}
