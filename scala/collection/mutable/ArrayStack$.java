// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayStack.scala

package scala.collection.mutable;

import scala.Array$;
import scala.Serializable;
import scala.collection.AbstractIterator;
import scala.collection.Seq;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.SeqFactory;
import scala.collection.package$;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            ArrayStack, Builder

public final class ArrayStack$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new ArrayStack();
    }

    public ArrayStack empty()
    {
        return new ArrayStack();
    }

    public ArrayStack apply(Seq elems, ClassTag evidence$1)
    {
        Object els[] = (Object[])elems.reverseMap(new Serializable() {

            public final Object apply(Object x$1)
            {
                return x$1;
            }

            public static final long serialVersionUID = 0L;

        }
, package$.MODULE$.breakOut(Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.AnyRef())));
        return els.length != 0 ? new ArrayStack(els, els.length) : new ArrayStack();
    }

    public Object[] growArray(Object x[])
    {
        Object y[] = new Object[scala.math.package$.MODULE$.max(x.length * 2, 1)];
        Array$.MODULE$.copy(((Object) (x)), 0, ((Object) (y)), 0, x.length);
        return y;
    }

    public Object[] clone(Object x[])
    {
        Object y[] = new Object[x.length];
        Array$.MODULE$.copy(((Object) (x)), 0, ((Object) (y)), 0, x.length);
        return y;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ArrayStack$()
    {
    }

    public static final ArrayStack$ MODULE$ = this;

    static 
    {
        new ArrayStack$();
    }

    // Unreferenced inner class scala/collection/mutable/ArrayStack$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private int currentIndex()
        {
            return currentIndex;
        }

        private void currentIndex_$eq(int x$1)
        {
            currentIndex = x$1;
        }

        public boolean hasNext()
        {
            return currentIndex() > 0;
        }

        public Object next()
        {
            currentIndex_$eq(currentIndex() - 1);
            return $outer.scala$collection$mutable$ArrayStack$$table()[currentIndex()];
        }

        private int currentIndex;
        private final ArrayStack $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    currentIndex = $outer.scala$collection$mutable$ArrayStack$$index();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ArrayStack$$anonfun$$plus$plus$eq$1

/* anonymous class */
    public class anonfun..plus.plus.eq._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ArrayStack apply(Object x)
        {
            return $outer.$plus$eq(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final ArrayStack $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
