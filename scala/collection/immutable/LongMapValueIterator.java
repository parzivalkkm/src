// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;


// Referenced classes of package scala.collection.immutable:
//            LongMapIterator, LongMap

public class LongMapValueIterator extends LongMapIterator
{

    public Object valueOf(LongMap.Tip tip)
    {
        return tip.value();
    }

    public LongMapValueIterator(LongMap it)
    {
        super(it);
    }
}
