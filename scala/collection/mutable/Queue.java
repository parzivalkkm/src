// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Queue.scala

package scala.collection.mutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.math.Integral;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            MutableList, Queue$, LinkedListLike, LinkedList, 
//            Seq, Seq$, ArrayBuffer, StringBuilder, 
//            LinearSeq, Builder

public class Queue extends MutableList
{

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

    public GenericCompanion companion()
    {
        return Queue$.MODULE$;
    }

    public Builder newBuilder()
    {
        return companion().newBuilder();
    }

    public void enqueue(Seq elems)
    {
        $plus$plus$eq(elems);
    }

    public Object dequeue()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("queue empty");
        } else
        {
            Object res = first0().elem();
            first0_$eq((LinkedList)first0().next());
            decrementLength();
            return res;
        }
    }

    public Option dequeueFirst(Function1 p)
    {
        if(!isEmpty()) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        if(!BoxesRunTime.unboxToBoolean(p.apply(first0().elem()))) goto _L5; else goto _L4
_L4:
        Option res;
        res = new Some(first0().elem());
        first0_$eq((LinkedList)first0().next());
        decrementLength();
        res;
          goto _L3
_L5:
        Option optElem = removeFromList(p);
        optElem;
        None$ none$;
        none$ = None$.MODULE$;
        if(optElem != null)
            break MISSING_BLOCK_LABEL_100;
        JVM INSTR pop ;
        if(none$ == null)
            break MISSING_BLOCK_LABEL_112;
        break MISSING_BLOCK_LABEL_108;
        none$;
        equals();
        JVM INSTR ifne 112;
           goto _L6 _L7
_L6:
        break MISSING_BLOCK_LABEL_108;
_L7:
        break MISSING_BLOCK_LABEL_112;
        decrementLength();
        optElem;
_L3:
        return;
    }

    private Option removeFromList(Function1 p)
    {
        LinkedList leftlst = first0();
        Option res = None$.MODULE$;
        for(; leftlst.next().nonEmpty() && !BoxesRunTime.unboxToBoolean(p.apply(((LinkedListLike)leftlst.next()).elem())); leftlst = (LinkedList)leftlst.next());
        if(leftlst.next().nonEmpty())
        {
            res = new Some(((LinkedListLike)leftlst.next()).elem());
            if(leftlst.next() == last0())
                last0_$eq(leftlst);
            leftlst.next_$eq(((LinkedListLike)leftlst.next()).next());
        }
        return res;
    }

    public scala.collection.mutable.Seq dequeueAll(Function1 p)
    {
        if(!first0().isEmpty()) goto _L2; else goto _L1
_L1:
        (scala.collection.mutable.Seq)Seq$.MODULE$.empty();
          goto _L3
_L2:
        ArrayBuffer res;
        res = new ArrayBuffer();
        for(; first0().nonEmpty() && BoxesRunTime.unboxToBoolean(p.apply(first0().elem())); decrementLength())
        {
            res.$plus$eq(first0().elem());
            first0_$eq((LinkedList)first0().next());
        }

        first0().isEmpty() ? res : removeAllFromList(p, res);
_L3:
        return;
    }

    private ArrayBuffer removeAllFromList(Function1 p, ArrayBuffer res)
    {
        for(LinkedList leftlst = first0(); leftlst.next().nonEmpty();)
            if(BoxesRunTime.unboxToBoolean(p.apply(((LinkedListLike)leftlst.next()).elem())))
            {
                res.$plus$eq(((LinkedListLike)leftlst.next()).elem());
                if(leftlst.next() == last0())
                    last0_$eq(leftlst);
                leftlst.next_$eq(((LinkedListLike)leftlst.next()).next());
                decrementLength();
            } else
            {
                leftlst = (LinkedList)leftlst.next();
            }

        return res;
    }

    public Option extractFirst(LinkedList start, Function1 p)
    {
        if(!isEmpty()) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        LinkedList cell;
        for(cell = start; cell.next().nonEmpty() && !BoxesRunTime.unboxToBoolean(p.apply(((LinkedListLike)cell.next()).elem())); cell = (LinkedList)cell.next());
        if(!((LinkedListLike)cell.next()).isEmpty()) goto _L5; else goto _L4
_L4:
        None$.MODULE$;
          goto _L3
_L5:
        Option res;
        res = new Some(cell.next());
        cell.next_$eq(((LinkedListLike)cell.next()).next());
        decrementLength();
        res;
_L3:
        return;
    }

    public Object front()
    {
        return head();
    }

    private final void tailImpl(Queue tl)
    {
        boolean flag = nonEmpty();
        Predef$ predef$ = Predef$.MODULE$;
        if(flag)
        {
            tl.first0_$eq((LinkedList)first0().tail());
            tl.len_$eq(len() - 1);
            tl.last0_$eq(tl.len() != 0 ? last0() : tl.first0());
            return;
        } else
        {
            throw new IllegalArgumentException((new StringBuilder()).append("requirement failed: ").append("tail of empty list").toString());
        }
    }

    public Queue tail()
    {
        Queue tl = new Queue();
        tailImpl(tl);
        return tl;
    }

    public Queue clone()
    {
        Builder bf = newBuilder();
        bf.$plus$plus$eq(seq());
        return (Queue)bf.result();
    }

    private void decrementLength()
    {
        len_$eq(len() - 1);
        if(len() == 0)
            last0_$eq(first0());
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

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile LinearSeq seq()
    {
        return seq();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile Object takeWhile(Function1 p)
    {
        return takeWhile(p);
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile MutableList clone()
    {
        return clone();
    }

    public volatile LinearSeqOptimized tail()
    {
        return tail();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile MutableList tail()
    {
        return tail();
    }

    public Queue()
    {
    }

    public Queue(LinkedList fst, LinkedList lst, int lng)
    {
        this();
        first0_$eq(fst);
        last0_$eq(lst);
        len_$eq(lng);
    }

    // Unreferenced inner class scala/collection/mutable/Queue$$anonfun$newBuilder$1

/* anonymous class */
    public static class .anonfun.newBuilder._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Queue apply(MutableList x$1)
        {
            return x$1.toQueue();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((MutableList)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
