// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Queue.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.parallel.Combiner;
import scala.math.Integral;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            LinearSeq, Queue$, List, Nil$, 
//            Iterable, Seq, Traversable

public class Queue extends AbstractSeq
    implements scala.collection.immutable.LinearSeq, Serializable
{
    public static class EmptyQueue. extends Queue
    {

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final EmptyQueue. MODULE$ = this;

        static 
        {
            new EmptyQueue.();
        }

        public EmptyQueue.()
        {
            super(Nil$.MODULE$, Nil$.MODULE$);
        }
    }


    public static Queue empty()
    {
        return Queue$.MODULE$.empty();
    }

    public static CanBuildFrom canBuildFrom()
    {
        return Queue$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return Queue$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return Queue$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return Queue$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return Queue$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return Queue$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return Queue$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return Queue$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return Queue$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return Queue$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return Queue$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return Queue$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return Queue$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return Queue$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return Queue$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return Queue$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return Queue$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return Queue$.MODULE$.empty();
    }

    public scala.collection.immutable.LinearSeq seq()
    {
        return LinearSeq.class.seq(this);
    }

    public LinearSeq thisCollection()
    {
        return scala.collection.LinearSeqLike.class.thisCollection(this);
    }

    public LinearSeq toCollection(LinearSeqLike repr)
    {
        return scala.collection.LinearSeqLike.class.toCollection(this, repr);
    }

    public int hashCode()
    {
        return scala.collection.LinearSeqLike.class.hashCode(this);
    }

    public final boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.LinearSeqLike.class.corresponds(this, that, p);
    }

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public Combiner parCombiner()
    {
        return Seq.class.parCombiner(this);
    }

    public List in()
    {
        return in;
    }

    public List out()
    {
        return out;
    }

    public GenericCompanion companion()
    {
        return Queue$.MODULE$;
    }

    public Object apply(int n)
    {
        int len = out().length();
        if(n >= len) goto _L2; else goto _L1
_L1:
        out().apply(n);
          goto _L3
_L2:
        int m = n - len;
        if(m >= in().length()) goto _L5; else goto _L4
_L4:
        in().reverse().apply(m);
_L3:
        return;
_L5:
        throw new NoSuchElementException("index out of range");
    }

    public Iterator iterator()
    {
        List list = out();
        return in().reverse().$colon$colon$colon(list).iterator();
    }

    public boolean isEmpty()
    {
        return in().isEmpty() && out().isEmpty();
    }

    public Object head()
    {
        if(!out().nonEmpty()) goto _L2; else goto _L1
_L1:
        out().head();
          goto _L3
_L2:
        if(!in().nonEmpty()) goto _L5; else goto _L4
_L4:
        in().last();
_L3:
        return;
_L5:
        throw new NoSuchElementException("head on empty queue");
    }

    public Queue tail()
    {
        if(!out().nonEmpty()) goto _L2; else goto _L1
_L1:
        new Queue(in(), (List)out().tail());
          goto _L3
_L2:
        if(!in().nonEmpty()) goto _L5; else goto _L4
_L4:
        new Queue(Nil$.MODULE$, (List)in().reverse().tail());
_L3:
        return;
_L5:
        throw new NoSuchElementException("tail on empty queue");
    }

    public int length()
    {
        return in().length() + out().length();
    }

    public Queue enqueue(Object elem)
    {
        return new Queue(in().$colon$colon(elem), out());
    }

    public Queue enqueue(scala.collection.immutable.Iterable iter)
    {
        List list = iter.toList();
        return new Queue(in().reverse_$colon$colon$colon(list), out());
    }

    public Tuple2 dequeue()
    {
        List list = out();
        Nil$.MODULE$;
        if(Nil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_20;
        JVM INSTR pop ;
        if(list != null)
            break MISSING_BLOCK_LABEL_84;
        break MISSING_BLOCK_LABEL_27;
        list;
        equals();
        JVM INSTR ifeq 84;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_27;
_L2:
        break MISSING_BLOCK_LABEL_84;
        Tuple2 tuple2;
        if(!in().isEmpty())
        {
            List rev = in().reverse();
            tuple2 = new Tuple2(rev.head(), new Queue(Nil$.MODULE$, (List)rev.tail()));
            break MISSING_BLOCK_LABEL_124;
        }
        if(!(list instanceof .colon.colon))
            break MISSING_BLOCK_LABEL_127;
        .colon.colon colon = (.colon.colon)list;
        tuple2 = new Tuple2(colon.hd$1(), new Queue(in(), colon.tl$1()));
        return tuple2;
        throw new NoSuchElementException("dequeue on empty queue");
    }

    public Object front()
    {
        return head();
    }

    public String toString()
    {
        return mkString("Queue(", ", ", ")");
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Seq toSeq()
    {
        return toSeq();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection((LinearSeqLike)repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq thisCollection()
    {
        return thisCollection();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Seq seq()
    {
        return seq();
    }

    public volatile LinearSeq seq()
    {
        return seq();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public Queue(List in, List out)
    {
        this.in = in;
        this.out = out;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.LinearSeqLike.class.$init$(this);
        scala.collection.LinearSeq.class.$init$(this);
        LinearSeq.class.$init$(this);
    }

    public static final long serialVersionUID = 0x9635e3a5b7a92ba1L;
    private final List in;
    private final List out;

    // Unreferenced inner class scala/collection/immutable/Queue$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Queue apply(List x)
        {
            return new Queue(Nil$.MODULE$, x.toList());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
