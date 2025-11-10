// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListMap.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.collection.immutable:
//            ListMap

public final class ListMap$ extends ImmutableMapFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public ListMap empty()
    {
        return ListMap.EmptyListMap..MODULE$;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private ListMap$()
    {
    }

    public static final ListMap$ MODULE$ = this;

    static 
    {
        new ListMap$();
    }

    // Unreferenced inner class scala/collection/immutable/ListMap$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        public ListMap self()
        {
            return self;
        }

        public void self_$eq(ListMap x$1)
        {
            self = x$1;
        }

        public boolean hasNext()
        {
            return !self().isEmpty();
        }

        public Tuple2 next()
        {
            if(hasNext())
            {
                Tuple2 res = new Tuple2(self().key(), self().value());
                self_$eq(self().tail());
                return res;
            } else
            {
                throw new NoSuchElementException("next on empty iterator");
            }
        }

        public volatile Object next()
        {
            return next();
        }

        private ListMap self;

            public 
            {
                self = $outer;
            }
    }


    // Unreferenced inner class scala/collection/immutable/ListMap$$anonfun$$plus$plus$1

/* anonymous class */
    public class anonfun..plus.plus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final ListMap apply(ListMap x$2, Tuple2 x$3)
        {
            return x$2.$plus(x$3);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((ListMap)v1, (Tuple2)v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
