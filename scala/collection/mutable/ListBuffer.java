// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListBuffer.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.NoSuchElementException;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Function3;
import scala.Function4;
import scala.Function5;
import scala.LowPriorityImplicits;
import scala.Option;
import scala.Predef;
import scala.Predef$;
import scala.Some;
import scala.StringContext;
import scala.collection.AbstractIterator;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSeqLike;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.LinearSeqOptimized;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.SeqForwarder;
import scala.collection.generic.Shrinkable;
import scala.collection.generic.Subtractable;
import scala.collection.generic.TraversableForwarder;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.ListSerializeEnd$;
import scala.collection.immutable.Map;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Range;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.math.Integral;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.mutable:
//            AbstractBuffer, Builder, ListBuffer$, Seq, 
//            BufferLike, Buffer, StringBuilder

public final class ListBuffer extends AbstractBuffer
    implements Builder, SeqForwarder, Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return ListBuffer$.MODULE$.canBuildFrom();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return ListBuffer$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return ListBuffer$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return ListBuffer$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return ListBuffer$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return ListBuffer$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return ListBuffer$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return ListBuffer$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return ListBuffer$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return ListBuffer$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return ListBuffer$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return ListBuffer$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return ListBuffer$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return ListBuffer$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return ListBuffer$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return ListBuffer$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return ListBuffer$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return ListBuffer$.MODULE$.empty();
    }

    public int lengthCompare(int len)
    {
        return scala.collection.generic.SeqForwarder.class.lengthCompare(this, len);
    }

    public boolean isDefinedAt(int x)
    {
        return scala.collection.generic.SeqForwarder.class.isDefinedAt(this, x);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.generic.SeqForwarder.class.segmentLength(this, p, from);
    }

    public int prefixLength(Function1 p)
    {
        return scala.collection.generic.SeqForwarder.class.prefixLength(this, p);
    }

    public int indexWhere(Function1 p)
    {
        return scala.collection.generic.SeqForwarder.class.indexWhere(this, p);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.generic.SeqForwarder.class.indexWhere(this, p, from);
    }

    public int indexOf(Object elem)
    {
        return scala.collection.generic.SeqForwarder.class.indexOf(this, elem);
    }

    public int indexOf(Object elem, int from)
    {
        return scala.collection.generic.SeqForwarder.class.indexOf(this, elem, from);
    }

    public int lastIndexOf(Object elem)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexOf(this, elem);
    }

    public int lastIndexOf(Object elem, int end)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexOf(this, elem, end);
    }

    public int lastIndexWhere(Function1 p)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexWhere(this, p);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexWhere(this, p, end);
    }

    public Iterator reverseIterator()
    {
        return scala.collection.generic.SeqForwarder.class.reverseIterator(this);
    }

    public boolean startsWith(GenSeq that, int offset)
    {
        return scala.collection.generic.SeqForwarder.class.startsWith(this, that, offset);
    }

    public boolean startsWith(GenSeq that)
    {
        return scala.collection.generic.SeqForwarder.class.startsWith(this, that);
    }

    public boolean endsWith(GenSeq that)
    {
        return scala.collection.generic.SeqForwarder.class.endsWith(this, that);
    }

    public int indexOfSlice(GenSeq that)
    {
        return scala.collection.generic.SeqForwarder.class.indexOfSlice(this, that);
    }

    public int indexOfSlice(GenSeq that, int from)
    {
        return scala.collection.generic.SeqForwarder.class.indexOfSlice(this, that, from);
    }

    public int lastIndexOfSlice(GenSeq that)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexOfSlice(this, that);
    }

    public int lastIndexOfSlice(GenSeq that, int end)
    {
        return scala.collection.generic.SeqForwarder.class.lastIndexOfSlice(this, that, end);
    }

    public boolean containsSlice(GenSeq that)
    {
        return scala.collection.generic.SeqForwarder.class.containsSlice(this, that);
    }

    public boolean contains(Object elem)
    {
        return scala.collection.generic.SeqForwarder.class.contains(this, elem);
    }

    public boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.generic.SeqForwarder.class.corresponds(this, that, p);
    }

    public Range indices()
    {
        return scala.collection.generic.SeqForwarder.class.indices(this);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.generic.IterableForwarder.class.sameElements(this, that);
    }

    public void foreach(Function1 f)
    {
        scala.collection.generic.TraversableForwarder.class.foreach(this, f);
    }

    public boolean isEmpty()
    {
        return scala.collection.generic.TraversableForwarder.class.isEmpty(this);
    }

    public boolean nonEmpty()
    {
        return scala.collection.generic.TraversableForwarder.class.nonEmpty(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.generic.TraversableForwarder.class.hasDefiniteSize(this);
    }

    public boolean forall(Function1 p)
    {
        return scala.collection.generic.TraversableForwarder.class.forall(this, p);
    }

    public boolean exists(Function1 p)
    {
        return scala.collection.generic.TraversableForwarder.class.exists(this, p);
    }

    public int count(Function1 p)
    {
        return scala.collection.generic.TraversableForwarder.class.count(this, p);
    }

    public Option find(Function1 p)
    {
        return scala.collection.generic.TraversableForwarder.class.find(this, p);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.foldLeft(this, z, op);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.$div$colon(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.foldRight(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.$colon$bslash(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.reduceLeft(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.reduceLeftOption(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.reduceRight(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.generic.TraversableForwarder.class.reduceRightOption(this, op);
    }

    public Object sum(Numeric num)
    {
        return scala.collection.generic.TraversableForwarder.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.generic.TraversableForwarder.class.product(this, num);
    }

    public Object min(Ordering cmp)
    {
        return scala.collection.generic.TraversableForwarder.class.min(this, cmp);
    }

    public Object max(Ordering cmp)
    {
        return scala.collection.generic.TraversableForwarder.class.max(this, cmp);
    }

    public Object head()
    {
        return scala.collection.generic.TraversableForwarder.class.head(this);
    }

    public Option headOption()
    {
        return scala.collection.generic.TraversableForwarder.class.headOption(this);
    }

    public Object last()
    {
        return scala.collection.generic.TraversableForwarder.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.generic.TraversableForwarder.class.lastOption(this);
    }

    public void copyToBuffer(Buffer dest)
    {
        scala.collection.generic.TraversableForwarder.class.copyToBuffer(this, dest);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.generic.TraversableForwarder.class.copyToArray(this, xs, start, len);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.generic.TraversableForwarder.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.generic.TraversableForwarder.class.copyToArray(this, xs);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.generic.TraversableForwarder.class.toArray(this, evidence$1);
    }

    public Iterable toIterable()
    {
        return scala.collection.generic.TraversableForwarder.class.toIterable(this);
    }

    public Seq toSeq()
    {
        return scala.collection.generic.TraversableForwarder.class.toSeq(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.generic.TraversableForwarder.class.toIndexedSeq(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.generic.TraversableForwarder.class.toBuffer(this);
    }

    public Stream toStream()
    {
        return scala.collection.generic.TraversableForwarder.class.toStream(this);
    }

    public Set toSet()
    {
        return scala.collection.generic.TraversableForwarder.class.toSet(this);
    }

    public Map toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.generic.TraversableForwarder.class.toMap(this, ev);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.generic.TraversableForwarder.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.generic.TraversableForwarder.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.generic.TraversableForwarder.class.mkString(this);
    }

    public StringBuilder addString(StringBuilder b, String start, String sep, String end)
    {
        return scala.collection.generic.TraversableForwarder.class.addString(this, b, start, sep, end);
    }

    public StringBuilder addString(StringBuilder b, String sep)
    {
        return scala.collection.generic.TraversableForwarder.class.addString(this, b, sep);
    }

    public StringBuilder addString(StringBuilder b)
    {
        return scala.collection.generic.TraversableForwarder.class.addString(this, b);
    }

    public void sizeHint(int size)
    {
        Builder.class.sizeHint(this, size);
    }

    public void sizeHint(TraversableLike coll)
    {
        Builder.class.sizeHint(this, coll);
    }

    public void sizeHint(TraversableLike coll, int delta)
    {
        Builder.class.sizeHint(this, coll, delta);
    }

    public void sizeHintBounded(int size, TraversableLike boundingColl)
    {
        Builder.class.sizeHintBounded(this, size, boundingColl);
    }

    public Builder mapResult(Function1 f)
    {
        return Builder.class.mapResult(this, f);
    }

    public GenericCompanion companion()
    {
        return ListBuffer$.MODULE$;
    }

    public List scala$collection$mutable$ListBuffer$$start()
    {
        return scala$collection$mutable$ListBuffer$$start;
    }

    private void scala$collection$mutable$ListBuffer$$start_$eq(List x$1)
    {
        scala$collection$mutable$ListBuffer$$start = x$1;
    }

    private scala.collection.immutable..colon.colon last0()
    {
        return last0;
    }

    private void last0_$eq(scala.collection.immutable..colon.colon x$1)
    {
        last0 = x$1;
    }

    private boolean exported()
    {
        return exported;
    }

    private void exported_$eq(boolean x$1)
    {
        exported = x$1;
    }

    private int len()
    {
        return len;
    }

    private void len_$eq(int x$1)
    {
        len = x$1;
    }

    public scala.collection.immutable.Seq underlying()
    {
        return scala$collection$mutable$ListBuffer$$start();
    }

    private void writeObject(ObjectOutputStream out)
    {
        List xs = scala$collection$mutable$ListBuffer$$start();
        do
        {
            if(xs.isEmpty())
            {
                out.writeObject(ListSerializeEnd$.MODULE$);
                out.writeBoolean(exported());
                out.writeInt(len());
                return;
            }
            out.writeObject(xs.head());
            xs = (List)xs.tail();
        } while(true);
    }

    private void readObject(ObjectInputStream in)
    {
        Object elem = in.readObject();
        elem;
        ListSerializeEnd$ listserializeend$ = ListSerializeEnd$.MODULE$;
        if(elem != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(listserializeend$ == null) goto _L4; else goto _L3
_L2:
        listserializeend$;
        equals();
        JVM INSTR ifeq 44;
           goto _L4 _L3
_L4:
        scala$collection$mutable$ListBuffer$$start_$eq(Nil$.MODULE$);
        last0_$eq(null);
          goto _L5
_L3:
        scala.collection.immutable..colon.colon current;
        current = new scala.collection.immutable..colon.colon(elem, Nil$.MODULE$);
        scala$collection$mutable$ListBuffer$$start_$eq(current);
        elem = in.readObject();
_L11:
        elem;
        ListSerializeEnd$ listserializeend$1 = ListSerializeEnd$.MODULE$;
        if(elem != null) goto _L7; else goto _L6
_L6:
        JVM INSTR pop ;
        if(listserializeend$1 == null) goto _L9; else goto _L8
_L7:
        listserializeend$1;
        equals();
        JVM INSTR ifeq 118;
           goto _L9 _L8
_L9:
        last0_$eq(current);
_L5:
        exported_$eq(in.readBoolean());
        len_$eq(in.readInt());
        return;
_L8:
        scala.collection.immutable..colon.colon list = new scala.collection.immutable..colon.colon(elem, Nil$.MODULE$);
        current.tl_$eq(list);
        current = list;
        elem = in.readObject();
        if(true) goto _L11; else goto _L10
_L10:
    }

    public int length()
    {
        return len();
    }

    public int size()
    {
        return length();
    }

    public Object apply(int n)
    {
        if(n < 0 || n >= len())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        else
            return scala.collection.generic.SeqForwarder.class.apply(this, n);
    }

    public void update(int n, Object x)
    {
        if(n < 0 || n >= len())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        if(exported())
            copy();
        if(n == 0)
        {
            scala.collection.immutable..colon.colon newElem = new scala.collection.immutable..colon.colon(x, (List)scala$collection$mutable$ListBuffer$$start().tail());
            if(last0() == scala$collection$mutable$ListBuffer$$start())
                last0_$eq(newElem);
            scala$collection$mutable$ListBuffer$$start_$eq(newElem);
        } else
        {
            List cursor = scala$collection$mutable$ListBuffer$$start();
            for(int i = 1; i < n; i++)
                cursor = (List)cursor.tail();

            scala.collection.immutable..colon.colon newElem = new scala.collection.immutable..colon.colon(x, (List)((TraversableLike)cursor.tail()).tail());
            if(last0() == cursor.tail())
                last0_$eq(newElem);
            ((scala.collection.immutable..colon.colon)cursor).tl_$eq(newElem);
        }
    }

    public ListBuffer $plus$eq(Object x)
    {
        if(exported())
            copy();
        if(scala$collection$mutable$ListBuffer$$start().isEmpty())
        {
            last0_$eq(new scala.collection.immutable..colon.colon(x, Nil$.MODULE$));
            scala$collection$mutable$ListBuffer$$start_$eq(last0());
        } else
        {
            scala.collection.immutable..colon.colon last1 = last0();
            last0_$eq(new scala.collection.immutable..colon.colon(x, Nil$.MODULE$));
            last1.tl_$eq(last0());
        }
        len_$eq(len() + 1);
        return this;
    }

    public ListBuffer $plus$plus$eq(TraversableOnce xs)
    {
        for(; xs == this; xs = (TraversableOnce)take(size()));
        return (ListBuffer)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public ListBuffer $plus$plus$eq$colon(TraversableOnce xs)
    {
        for(; xs == this; xs = (TraversableOnce)take(size()));
        return (ListBuffer)BufferLike.class.$plus$plus$eq$colon(this, xs);
    }

    public void clear()
    {
        scala$collection$mutable$ListBuffer$$start_$eq(Nil$.MODULE$);
        exported_$eq(false);
        len_$eq(0);
    }

    public ListBuffer $plus$eq$colon(Object x)
    {
        if(exported())
            copy();
        scala.collection.immutable..colon.colon newElem = new scala.collection.immutable..colon.colon(x, scala$collection$mutable$ListBuffer$$start());
        if(scala$collection$mutable$ListBuffer$$start().isEmpty())
            last0_$eq(newElem);
        scala$collection$mutable$ListBuffer$$start_$eq(newElem);
        len_$eq(len() + 1);
        return this;
    }

    public void insertAll(int n, Traversable seq)
    {
        List elems;
        if(n < 0 || n > len())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        if(exported())
            copy();
        elems = seq.toList().reverse();
        len_$eq(len() + elems.length());
        if(n != 0) goto _L2; else goto _L1
_L1:
        for(; !elems.isEmpty(); elems = (List)elems.tail())
        {
            scala.collection.immutable..colon.colon newElem = new scala.collection.immutable..colon.colon(elems.head(), scala$collection$mutable$ListBuffer$$start());
            if(scala$collection$mutable$ListBuffer$$start().isEmpty())
                last0_$eq(newElem);
            scala$collection$mutable$ListBuffer$$start_$eq(newElem);
        }

          goto _L3
_L2:
        List cursor;
        cursor = scala$collection$mutable$ListBuffer$$start();
        for(int i = 1; i < n; i++)
            cursor = (List)cursor.tail();

_L6:
        if(!elems.isEmpty()) goto _L4; else goto _L3
_L3:
        return;
_L4:
        scala.collection.immutable..colon.colon newElem = new scala.collection.immutable..colon.colon(elems.head(), (List)cursor.tail());
        if(((SeqLike)cursor.tail()).isEmpty())
            last0_$eq(newElem);
        ((scala.collection.immutable..colon.colon)cursor).tl_$eq(newElem);
        elems = (List)elems.tail();
        if(true) goto _L6; else goto _L5
_L5:
    }

    public void remove(int n, int count)
    {
        if(n >= len())
            return;
        if(count < 0)
            throw new IllegalArgumentException((new StringContext(Predef$.MODULE$.wrapRefArray((Object[])(new String[] {
                "removing negative number (", ") of elements"
            })))).s(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                BoxesRunTime.boxToInteger(count)
            })))));
        if(exported())
            copy();
        Predef$ predef$ = Predef$.MODULE$;
        int n1 = RichInt$.MODULE$.max$extension(n, 0);
        Predef$ predef$1 = Predef$.MODULE$;
        int count1 = RichInt$.MODULE$.min$extension(count, len() - n1);
        scala$collection$mutable$ListBuffer$$start().head();
        if(n1 == 0)
        {
            for(int c = count1; c > 0; c--)
                scala$collection$mutable$ListBuffer$$start_$eq((List)scala$collection$mutable$ListBuffer$$start().tail());

        } else
        {
            List cursor = scala$collection$mutable$ListBuffer$$start();
            for(int i = 1; i < n1; i++)
                cursor = (List)cursor.tail();

            for(int c = count1; c > 0; c--)
            {
                if(last0() == cursor.tail())
                    last0_$eq((scala.collection.immutable..colon.colon)cursor);
                ((scala.collection.immutable..colon.colon)cursor).tl_$eq((List)((TraversableLike)cursor.tail()).tail());
            }

        }
        len_$eq(len() - count1);
    }

    public List result()
    {
        return toList();
    }

    public List toList()
    {
        exported_$eq(!scala$collection$mutable$ListBuffer$$start().isEmpty());
        return scala$collection$mutable$ListBuffer$$start();
    }

    public List prependToList(List xs)
    {
        if(!scala$collection$mutable$ListBuffer$$start().isEmpty()) goto _L2; else goto _L1
_L1:
        xs;
          goto _L3
_L2:
        if(exported())
            copy();
        last0().tl_$eq(xs);
        toList();
_L3:
        return;
    }

    public Object remove(int n)
    {
        if(n < 0 || n >= len())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(n).toString());
        if(exported())
            copy();
        Object old = scala$collection$mutable$ListBuffer$$start().head();
        if(n == 0)
        {
            scala$collection$mutable$ListBuffer$$start_$eq((List)scala$collection$mutable$ListBuffer$$start().tail());
        } else
        {
            List cursor = scala$collection$mutable$ListBuffer$$start();
            for(int i = 1; i < n; i++)
                cursor = (List)cursor.tail();

            old = ((IterableLike)cursor.tail()).head();
            if(last0() == cursor.tail())
                last0_$eq((scala.collection.immutable..colon.colon)cursor);
            ((scala.collection.immutable..colon.colon)cursor).tl_$eq((List)((TraversableLike)cursor.tail()).tail());
        }
        len_$eq(len() - 1);
        return old;
    }

    public ListBuffer $minus$eq(Object elem)
    {
        if(exported())
            copy();
        if(scala$collection$mutable$ListBuffer$$start().isEmpty()) goto _L2; else goto _L1
_L1:
        Object obj;
        if((obj = scala$collection$mutable$ListBuffer$$start().head()) != elem ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, elem) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, elem) : !obj.equals(elem) : true : false) goto _L4; else goto _L3
_L3:
        scala$collection$mutable$ListBuffer$$start_$eq((List)scala$collection$mutable$ListBuffer$$start().tail());
        len_$eq(len() - 1);
          goto _L2
_L4:
        List cursor = scala$collection$mutable$ListBuffer$$start();
_L13:
        Object obj1;
        if(!((SeqLike)cursor.tail()).isEmpty() && ((obj1 = ((IterableLike)cursor.tail()).head()) != elem ? obj1 != null ? (obj1 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj1, elem) : (obj1 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj1, elem) : !obj1.equals(elem) : true : false)) goto _L6; else goto _L5
_L5:
        if(((SeqLike)cursor.tail()).isEmpty()) goto _L2; else goto _L7
_L7:
        scala.collection.immutable..colon.colon colon;
        scala.collection.immutable..colon.colon z;
        List list;
        z = (scala.collection.immutable..colon.colon)cursor;
        list = z.tl();
        list;
        list;
        colon = last0();
        JVM INSTR ifnonnull 273;
           goto _L8 _L9
_L8:
        break MISSING_BLOCK_LABEL_264;
_L9:
        break MISSING_BLOCK_LABEL_273;
        JVM INSTR pop ;
        if(colon != null)
            break MISSING_BLOCK_LABEL_287;
        break MISSING_BLOCK_LABEL_281;
        colon;
        equals();
        JVM INSTR ifeq 287;
           goto _L10 _L11
_L10:
        break MISSING_BLOCK_LABEL_281;
_L11:
        break MISSING_BLOCK_LABEL_287;
        last0_$eq(z);
        z.tl_$eq((List)((TraversableLike)cursor.tail()).tail());
        len_$eq(len() - 1);
_L2:
        return this;
_L6:
        cursor = (List)cursor.tail();
        if(true) goto _L13; else goto _L12
_L12:
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private List cursor()
            {
                return cursor;
            }

            private void cursor_$eq(List x$1)
            {
                cursor = x$1;
            }

            private int delivered()
            {
                return delivered;
            }

            private void delivered_$eq(int x$1)
            {
                delivered = x$1;
            }

            public boolean hasNext()
            {
                return delivered() < $outer.length();
            }

            public Object next()
            {
                if(hasNext())
                {
                    if(cursor() == null)
                        cursor_$eq($outer.scala$collection$mutable$ListBuffer$$start());
                    else
                        cursor_$eq((List)cursor().tail());
                    delivered_$eq(delivered() + 1);
                    return cursor().head();
                } else
                {
                    throw new NoSuchElementException("next on empty Iterator");
                }
            }

            private List cursor;
            private int delivered;
            private final ListBuffer $outer;

            public 
            {
                if(ListBuffer.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ListBuffer.this;
                    super();
                    cursor = null;
                    delivered = 0;
                    return;
                }
            }
        }
;
    }

    public List readOnly()
    {
        return scala$collection$mutable$ListBuffer$$start();
    }

    private void copy()
    {
        List cursor = scala$collection$mutable$ListBuffer$$start();
        List limit = last0().tail();
        clear();
        for(; cursor != limit; cursor = (List)cursor.tail())
            $plus$eq(cursor.head());

    }

    public boolean equals(Object that)
    {
        boolean flag;
        if(that instanceof ListBuffer)
        {
            ListBuffer listbuffer = (ListBuffer)that;
            flag = readOnly().equals(listbuffer.readOnly());
        } else
        {
            flag = scala.collection.GenSeqLike.class.equals(this, that);
        }
        return flag;
    }

    public ListBuffer clone()
    {
        return (new ListBuffer()).$plus$plus$eq(this);
    }

    public String stringPrefix()
    {
        return "ListBuffer";
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Subtractable repr()
    {
        return (Subtractable)repr();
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

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Buffer clone()
    {
        return clone();
    }

    public volatile Seq readOnly()
    {
        return readOnly();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Buffer $minus$eq(Object x)
    {
        return $minus$eq(x);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Buffer $plus$eq$colon(Object elem)
    {
        return $plus$eq$colon(elem);
    }

    public volatile Buffer $plus$plus$eq$colon(TraversableOnce xs)
    {
        return $plus$plus$eq$colon(xs);
    }

    public volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Buffer $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Traversable underlying()
    {
        return underlying();
    }

    public volatile Iterable underlying()
    {
        return underlying();
    }

    public volatile Seq underlying()
    {
        return underlying();
    }

    public ListBuffer()
    {
        Builder.class.$init$(this);
        scala.collection.generic.TraversableForwarder.class.$init$(this);
        scala.collection.generic.IterableForwarder.class.$init$(this);
        scala.collection.generic.SeqForwarder.class.$init$(this);
        scala$collection$mutable$ListBuffer$$start = Nil$.MODULE$;
        exported = false;
        len = 0;
    }

    public static final long serialVersionUID = 0x2f72f48ed0c96cc6L;
    private List scala$collection$mutable$ListBuffer$$start;
    private scala.collection.immutable..colon.colon last0;
    private boolean exported;
    private int len;
}
