// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMap.scala

package scala.collection.immutable;

import scala.MatchError;
import scala.collection.AbstractIterator;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            IntMap

public abstract class IntMapIterator extends AbstractIterator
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

    public IntMap pop()
    {
        index_$eq(index() - 1);
        return (IntMap)buffer()[index()];
    }

    public void push(IntMap x)
    {
        buffer()[index()] = x;
        index_$eq(index() + 1);
    }

    public abstract Object valueOf(IntMap.Tip tip);

    public boolean hasNext()
    {
        return index() != 0;
    }

    public final Object next()
    {
        IntMap intmap;
label0:
        {
            Object obj;
label1:
            {
                do
                {
                    boolean flag = false;
                    IntMap.Bin bin = null;
                    intmap = pop();
                    if(intmap instanceof IntMap.Bin)
                    {
                        flag = true;
                        if((bin = (IntMap.Bin)intmap).left() instanceof IntMap.Tip)
                        {
                            IntMap.Tip tip = (IntMap.Tip)bin.left();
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
                if(!(intmap instanceof IntMap.Tip))
                    break label0;
                IntMap.Tip tip1 = (IntMap.Tip)intmap;
                obj = valueOf(tip1);
            }
            return obj;
        }
        IntMap.Nil..MODULE$;
        if(IntMap.Nil..MODULE$ != null)
            break MISSING_BLOCK_LABEL_127;
        JVM INSTR pop ;
        if(intmap != null)
            break MISSING_BLOCK_LABEL_144;
        break MISSING_BLOCK_LABEL_135;
        intmap;
        equals();
        JVM INSTR ifeq 144;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_135;
_L2:
        break MISSING_BLOCK_LABEL_144;
        throw package$.MODULE$.error("Empty maps not allowed as subtrees");
        throw new MatchError(intmap);
    }

    public IntMapIterator(IntMap it)
    {
        index = 0;
        buffer = new Object[33];
        push(it);
    }

    private int index;
    private Object buffer[];
}
