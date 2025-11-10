// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;

import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            IntMapIterator, IntMap

public class IntMapKeyIterator extends IntMapIterator
{

    public int valueOf(IntMap.Tip tip)
    {
        return tip.key();
    }

    public volatile Object valueOf(IntMap.Tip tip)
    {
        return BoxesRunTime.boxToInteger(valueOf(tip));
    }

    public IntMapKeyIterator(IntMap it)
    {
        super(it);
    }
}
