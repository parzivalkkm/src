// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            LongMapIterator, LongMap

public class LongMapKeyIterator extends LongMapIterator
{

    public long valueOf(LongMap.Tip tip)
    {
        return tip.key();
    }

    public volatile Object valueOf(LongMap.Tip tip)
    {
        return BoxesRunTime.boxToLong(valueOf(tip));
    }

    public LongMapKeyIterator(LongMap it)
    {
        super(it);
    }
}
