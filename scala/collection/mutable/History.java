// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   History.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.mutable:
//            AbstractIterable, Subscriber, MutableList, Queue

public class History extends AbstractIterable
    implements Subscriber, Serializable
{

    public Queue log()
    {
        return log;
    }

    public int maxHistory()
    {
        return maxHistory;
    }

    public void notify(Object pub, Object event)
    {
        Object _tmp = log().length() < maxHistory() ? BoxedUnit.UNIT : log().dequeue();
        log().enqueue(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
            new Tuple2(pub, event)
        })));
    }

    public int size()
    {
        return log().length();
    }

    public Iterator iterator()
    {
        return log().iterator();
    }

    public Iterator events()
    {
        return log().iterator().map(new Serializable() {

            public final Object apply(Tuple2 x$1)
            {
                return x$1._2();
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Tuple2)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    public void clear()
    {
        log().clear();
    }

    public boolean equals(Object obj)
    {
        boolean flag;
        if(obj instanceof History)
        {
            History history = (History)obj;
            flag = log().equals(history.log());
        } else
        {
            flag = false;
        }
        return flag;
    }

    public int hashCode()
    {
        return log().hashCode();
    }

    public History()
    {
    }

    public static final long serialVersionUID = 0x486e5f10c8149aecL;
    private final Queue log = new Queue();
    private final int maxHistory = 1000;
}
