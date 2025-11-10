// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.Tuple2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            LongMapIterator, LongMap

public class LongMapEntryIterator extends LongMapIterator
{

    public Tuple2 valueOf(LongMap.Tip tip)
    {
        return new Tuple2(BoxesRunTime.boxToLong(tip.key()), tip.value());
    }

    public volatile Object valueOf(LongMap.Tip tip)
    {
        return valueOf(tip);
    }

    public LongMapEntryIterator(LongMap it)
    {
        super(it);
    }
}
