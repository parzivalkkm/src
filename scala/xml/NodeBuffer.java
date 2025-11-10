// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeBuffer.scala

package scala.xml;

import scala.*;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.ArrayOps;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Text$, Node, Atom

public class NodeBuffer extends ArrayBuffer
{

    public NodeBuffer $amp$plus(Object o)
    {
        Option option;
        boolean flag;
        if(o == null)
        {
            flag = true;
            break MISSING_BLOCK_LABEL_73;
        }
        if(o instanceof BoxedUnit)
        {
            flag = true;
            break MISSING_BLOCK_LABEL_73;
        }
        option = Text$.MODULE$.unapply(o);
        if(option.isEmpty())
            break MISSING_BLOCK_LABEL_70;
        "";
        Object obj;
        obj = option.get();
        if("" != null)
            break MISSING_BLOCK_LABEL_57;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_70;
        break MISSING_BLOCK_LABEL_64;
        obj;
        equals();
        JVM INSTR ifeq 70;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_64;
_L2:
        break MISSING_BLOCK_LABEL_70;
        flag = true;
        break MISSING_BLOCK_LABEL_73;
        flag = false;
        if(!flag)
            if(o instanceof Iterator)
            {
                Iterator iterator = (Iterator)o;
                iterator.foreach(new Serializable() {

                    public final NodeBuffer apply(Object o)
                    {
                        return $outer.$amp$plus(o);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply(v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final NodeBuffer $outer;

            public 
            {
                if(NodeBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = NodeBuffer.this;
                    super();
                    return;
                }
            }
                }
);
            } else
            if(o instanceof Node)
            {
                Node node = (Node)o;
                super.$plus$eq(node);
            } else
            if(o instanceof Iterable)
            {
                Iterable iterable = (Iterable)o;
                $amp$plus(iterable.iterator());
            } else
            if(ScalaRunTime$.MODULE$.isArray(o, 1))
                $amp$plus(Predef$.MODULE$.genericArrayOps(o).iterator());
            else
                super.$plus$eq(new Atom(o));
        return this;
    }

    public NodeBuffer()
    {
    }
}
