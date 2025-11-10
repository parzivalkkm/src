// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMap.scala

package scala.collection.immutable;

import scala.MatchError;
import scala.collection.AbstractIterator;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            LongMap

public abstract class LongMapIterator extends AbstractIterator
{

    public int index()
    {
        return index;
    }

    public void index_$eq(int x$1)
    {
        index = x$1;
    }

    public Object[] buffer()
    {
        return buffer;
    }

    public void buffer_$eq(Object x$1[])
    {
        buffer = x$1;
    }

    public LongMap pop()
    {
        index_$eq(index() - 1);
        return (LongMap)buffer()[index()];
    }

    public void push(LongMap x)
    {
        buffer()[index()] = x;
        index_$eq(index() + 1);
    }

    public abstract Object valueOf(LongMap.Tip tip);

    public boolean hasNext()
    {
        return index() != 0;
    }

    public final Object next()
    {
        LongMap longmap;
label0:
        {
            Object obj;
label1:
            {
                do
                {
                    boolean flag = false;
                    LongMap.Bin bin = null;
                    longmap = pop();
                    if(longmap instanceof LongMap.Bin)
                    {
                        flag = true;
                        if((bin = (LongMap.Bin)longmap).left() instanceof LongMap.Tip)
                        {
                            LongMap.Tip tip = (LongMap.Tip)bin.left();
                            push(bin.right());
                            obj = valueOf(tip);
                            break label1;
                        }
                    }
                    if(!flag)
                        break;
                    push(bin.right());
                    push(bin.left());
                } while(true);
                if(!(longmap instanceof LongMap.Tip))
                    break label0;
                LongMap.Tip tip1 = (LongMap.Tip)longmap;
                obj = valueOf(tip1);
            }
            return obj;
        }
        LongMap.Nil..MODULE$;
        if(LongMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_127;
        JVM INSTR pop ;
        if(longmap != null)
            break MISSING_BLOCK_LABEL_144;
        break MISSING_BLOCK_LABEL_135;
        longmap;
        equals();
        JVM INSTR ifeq 144;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_135;
_L2:
        break MISSING_BLOCK_LABEL_144;
        throw package$.MODULE$.error("Empty maps not allowed as subtrees");
        throw new MatchError(longmap);
    }

    public LongMapIterator(LongMap it)
    {
        index = 0;
        buffer = new Object[65];
        push(it);
    }

    private int index;
    private Object buffer[];
}
