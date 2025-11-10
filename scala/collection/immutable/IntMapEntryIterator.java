// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;

import scala.Tuple2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            IntMapIterator, IntMap

public class IntMapEntryIterator extends IntMapIterator
{

    public Tuple2 valueOf(IntMap.Tip tip)
    {
        return new Tuple2(BoxesRunTime.boxToInteger(tip.key()), tip.value());
    }

    public volatile Object valueOf(IntMap.Tip tip)
    {
        return valueOf(tip);
    }

    public IntMapEntryIterator(IntMap it)
    {
        super(it);
    }
}
