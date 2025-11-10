// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreciseSplitter.scala

package scala.collection.parallel;

import scala.collection.Seq;

// Referenced classes of package scala.collection.parallel:
//            Splitter

public interface PreciseSplitter
    extends Splitter
{

    public abstract Seq psplit(Seq seq);

    public abstract Seq split();
}
