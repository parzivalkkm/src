// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqFactory.scala

package scala.collection.generic;

import scala.Some;
import scala.collection.Seq;

// Referenced classes of package scala.collection.generic:
//            GenSeqFactory, TraversableFactory

public abstract class SeqFactory extends GenSeqFactory
    implements TraversableFactory
{

    public Some unapplySeq(Seq x)
    {
        return new Some(x);
    }

    public SeqFactory()
    {
    }
}
