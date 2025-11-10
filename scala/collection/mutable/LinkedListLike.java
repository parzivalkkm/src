// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedListLike.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.AbstractIterator;
import scala.collection.Iterator;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.mutable:
//            SeqLike, Seq

public interface LinkedListLike
    extends SeqLike
{

    public abstract Object elem();

    public abstract void elem_$eq(Object obj);

    public abstract Seq next();

    public abstract void next_$eq(Seq seq);

    public abstract boolean isEmpty();

    public abstract int length();

    public abstract Object head();

    public abstract Seq tail();

    public abstract Seq append(Seq seq);

    public abstract void insert(Seq seq);

    public abstract Seq drop(int i);

    public abstract Object apply(int i);

    public abstract void update(int i, Object obj);

    public abstract Option get(int i);

    public abstract Iterator iterator();

    public abstract void foreach(Function1 function1);

    public abstract Seq clone();

    // Unreferenced inner class scala/collection/mutable/LinkedListLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private LinkedListLike elems()
        {
            return elems;
        }

        private void elems_$eq(LinkedListLike x$1)
        {
            elems = x$1;
        }

        public boolean hasNext()
        {
            return elems().nonEmpty();
        }

        public Object next()
        {
            Object res = elems().elem();
            elems_$eq((LinkedListLike)elems().next());
            return res;
        }

        private LinkedListLike elems;

            public 
            {
                elems = LinkedListLike.this;
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedListLike$$anonfun$apply$1

/* anonymous class */
    public class .anonfun.apply._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Seq x$1)
        {
            return ((LinkedListLike)x$1).elem();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Seq)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/collection/mutable/LinkedListLike$$anonfun$update$1

/* anonymous class */
    public class .anonfun.update._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Seq x$2)
        {
            ((LinkedListLike)x$2).elem_$eq(x$3);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Seq)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Object x$3;

            public 
            {
                this.x$3 = x$3;
                super();
            }
    }

}
