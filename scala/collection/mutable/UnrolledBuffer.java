// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnrolledBuffer.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            AbstractBuffer, Builder, UnrolledBuffer$, Seq, 
//            BufferLike, Buffer, StringBuilder, ArrayOps

public class UnrolledBuffer extends AbstractBuffer
    implements GenericClassTagTraversableTemplate, Builder, Serializable
{
    public static class Unrolled
    {

        public int size()
        {
            return size;
        }

        public void size_$eq(int x$1)
        {
            size = x$1;
        }

        public Object array()
        {
            return array;
        }

        public void array_$eq(Object x$1)
        {
            array = x$1;
        }

        public Unrolled next()
        {
            return next;
        }

        public void next_$eq(Unrolled x$1)
        {
            next = x$1;
        }

        public UnrolledBuffer buff()
        {
            return buff;
        }

        private int nextlength()
        {
            return buff() != null ? buff().calcNextLength(ScalaRunTime$.MODULE$.array_length(array())) : UnrolledBuffer$.MODULE$.unrolledlength();
        }

        public final Unrolled append(Object elem)
        {
            do
            {
                if(size() < ScalaRunTime$.MODULE$.array_length(array()))
                {
                    ScalaRunTime$.MODULE$.array_update(array(), size(), elem);
                    size_$eq(size() + 1);
                    return this;
                }
                next_$eq(new Unrolled(0, evidence$1.newArray(nextlength()), null, buff(), evidence$1));
                this = next();
            } while(true);
        }

        public void foreach(Function1 f)
        {
            Unrolled unrolled = this;
            int i = 0;
            for(; unrolled != null; unrolled = unrolled.next())
            {
                Object chunkarr = unrolled.array();
                for(int chunksz = unrolled.size(); i < chunksz; i++)
                {
                    Object elem = ScalaRunTime$.MODULE$.array_apply(chunkarr, i);
                    f.apply(elem);
                }

                i = 0;
            }

        }

        public final Object apply(int idx)
        {
            do
            {
                if(idx < size())
                    return ScalaRunTime$.MODULE$.array_apply(array(), idx);
                idx -= size();
                this = next();
            } while(true);
        }

        public final void update(int idx, Object newelem)
        {
            do
            {
                if(idx < size())
                {
                    ScalaRunTime$.MODULE$.array_update(array(), idx, newelem);
                    return;
                }
                idx -= size();
                this = next();
            } while(true);
        }

        public final Unrolled locate(int idx)
        {
            do
            {
                if(idx < size())
                    return this;
                idx -= size();
                this = next();
            } while(true);
        }

        public Unrolled prepend(Object elem)
        {
            if(size() >= ScalaRunTime$.MODULE$.array_length(array())) goto _L2; else goto _L1
_L1:
            shiftright();
            ScalaRunTime$.MODULE$.array_update(array(), 0, elem);
            size_$eq(size() + 1);
            this;
              goto _L3
_L2:
            Unrolled newhead;
            newhead = new Unrolled(buff(), evidence$1);
            newhead.append(elem);
            newhead.next_$eq(this);
            newhead;
_L3:
            return;
        }

        private void shiftright()
        {
            for(int i = size() - 1; i >= 0; i--)
                ScalaRunTime$.MODULE$.array_update(array(), i + 1, ScalaRunTime$.MODULE$.array_apply(array(), i));

        }

        public final Object remove(int idx, UnrolledBuffer buffer)
        {
            do
            {
                if(idx < size())
                {
                    Object r = ScalaRunTime$.MODULE$.array_apply(array(), idx);
                    shiftleft(idx);
                    size_$eq(size() - 1);
                    if(tryMergeWithNext())
                        buffer.lastPtr_$eq(this);
                    return r;
                }
                idx -= size();
                this = next();
            } while(true);
        }

        private void shiftleft(int leftb)
        {
            int i;
            for(i = leftb; i < size() - 1; i++)
                ScalaRunTime$.MODULE$.array_update(array(), i, ScalaRunTime$.MODULE$.array_apply(array(), i + 1));

            nullout(i, i + 1);
        }

        public boolean tryMergeWithNext()
        {
            if(next() == null || size() + next().size() >= (ScalaRunTime$.MODULE$.array_length(array()) * UnrolledBuffer$.MODULE$.waterline()) / UnrolledBuffer$.MODULE$.waterlineDelim()) goto _L2; else goto _L1
_L1:
            Array$.MODULE$.copy(next().array(), 0, array(), size(), next().size());
            size_$eq(size() + next().size());
            next_$eq(next().next());
            next() == null;
              goto _L3
_L2:
            false;
_L3:
            return;
        }

        public final void insertAll(int idx, Traversable t, UnrolledBuffer buffer)
        {
            do
            {
                if(idx < size())
                {
                    Unrolled newnextnode = new Unrolled(0, evidence$1.newArray(ScalaRunTime$.MODULE$.array_length(array())), null, buff(), evidence$1);
                    Array$.MODULE$.copy(array(), idx, newnextnode.array(), 0, size() - idx);
                    newnextnode.size_$eq(size() - idx);
                    newnextnode.next_$eq(next());
                    nullout(idx, size());
                    size_$eq(idx);
                    next_$eq(null);
                    ObjectRef curr = new ObjectRef(this);
                    t.foreach(new Serializable(curr) {

                        public final void apply(Object elem)
                        {
                            curr$1.elem = ((Unrolled)curr$1.elem).append(elem);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef curr$1;

                public 
                {
                    this.curr$1 = curr$1;
                    super();
                }
                    }
);
                    ((Unrolled)curr.elem).next_$eq(newnextnode);
                    if(((Unrolled)curr.elem).tryMergeWithNext())
                        buffer.lastPtr_$eq((Unrolled)curr.elem);
                    return;
                }
                idx -= size();
            } while(true);
        }

        private void nullout(int from, int until)
        {
            for(int idx = from; idx < until; idx++)
                ScalaRunTime$.MODULE$.array_update(array(), idx, null);

        }

        public boolean bind(Unrolled thathead)
        {
            Predef$.MODULE$.assert(next() == null);
            next_$eq(thathead);
            return tryMergeWithNext();
        }

        public String toString()
        {
            return (new StringBuilder()).append(Predef$.MODULE$.genericArrayOps(Predef$.MODULE$.genericArrayOps(array()).take(size())).mkString((new StringBuilder()).append("Unrolled[").append(BoxesRunTime.boxToInteger(ScalaRunTime$.MODULE$.array_length(array()))).append("](").toString(), ", ", ")")).append(" -> ").append(next() == null ? "" : ((Object) (next().toString()))).toString();
        }

        private int size;
        private Object array;
        private Unrolled next;
        private final UnrolledBuffer buff;
        private final ClassTag evidence$1;

        public Unrolled(int size, Object array, Unrolled next, UnrolledBuffer buff, ClassTag evidence$1)
        {
            this.size = size;
            this.array = array;
            this.next = next;
            this.buff = buff;
            this.evidence$1 = evidence$1;
            super();
        }

        public Unrolled(ClassTag evidence$2)
        {
            this(0, evidence$2.newArray(UnrolledBuffer$.MODULE$.unrolledlength()), null, null, evidence$2);
        }

        public Unrolled(UnrolledBuffer b, ClassTag evidence$3)
        {
            this(0, evidence$3.newArray(UnrolledBuffer$.MODULE$.unrolledlength()), null, b, evidence$3);
        }
    }

    public static class Unrolled.
    {

        public Null$ $lessinit$greater$default$4()
        {
            return null;
        }

        public static final Unrolled. MODULE$ = this;

        static 
        {
            new Unrolled.();
        }

        public Unrolled.()
        {
        }
    }


    public static int waterlineDelim()
    {
        return UnrolledBuffer$.MODULE$.waterlineDelim();
    }

    public static int waterline()
    {
        return UnrolledBuffer$.MODULE$.waterline();
    }

    public static CanBuildFrom canBuildFrom(ClassTag classtag)
    {
        return UnrolledBuffer$.MODULE$.canBuildFrom(classtag);
    }

    public static Traversable empty(ClassTag classtag)
    {
        return UnrolledBuffer$.MODULE$.empty(classtag);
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

    public Builder genericClassTagBuilder(ClassTag tag)
    {
        return scala.collection.generic.GenericClassTagTraversableTemplate.class.genericClassTagBuilder(this, tag);
    }

    /**
     * @deprecated Method classManifestCompanion is deprecated
     */

    public GenericClassTagCompanion classManifestCompanion()
    {
        return scala.collection.generic.GenericClassTagTraversableTemplate.class.classManifestCompanion(this);
    }

    /**
     * @deprecated Method genericClassManifestBuilder is deprecated
     */

    public Builder genericClassManifestBuilder(ClassTag manifest)
    {
        return scala.collection.generic.GenericClassTagTraversableTemplate.class.genericClassManifestBuilder(this, manifest);
    }

    public ClassTag tag()
    {
        return tag;
    }

    public Unrolled scala$collection$mutable$UnrolledBuffer$$headptr()
    {
        return scala$collection$mutable$UnrolledBuffer$$headptr;
    }

    private void scala$collection$mutable$UnrolledBuffer$$headptr_$eq(Unrolled x$1)
    {
        scala$collection$mutable$UnrolledBuffer$$headptr = x$1;
    }

    private Unrolled lastptr()
    {
        return lastptr;
    }

    private void lastptr_$eq(Unrolled x$1)
    {
        lastptr = x$1;
    }

    private int sz()
    {
        return sz;
    }

    private void sz_$eq(int x$1)
    {
        sz = x$1;
    }

    public Unrolled headPtr()
    {
        return scala$collection$mutable$UnrolledBuffer$$headptr();
    }

    public void headPtr_$eq(Unrolled head)
    {
        scala$collection$mutable$UnrolledBuffer$$headptr_$eq(head);
    }

    public Unrolled lastPtr()
    {
        return lastptr();
    }

    public void lastPtr_$eq(Unrolled last)
    {
        lastptr_$eq(last);
    }

    public void size_$eq(int s)
    {
        sz_$eq(s);
    }

    public UnrolledBuffer newBuilder()
    {
        return new UnrolledBuffer(tag());
    }

    public Unrolled newUnrolled()
    {
        return new Unrolled(this, tag());
    }

    public int calcNextLength(int sz)
    {
        return sz;
    }

    public UnrolledBuffer$ classTagCompanion()
    {
        return UnrolledBuffer$.MODULE$;
    }

    public UnrolledBuffer concat(UnrolledBuffer that)
    {
        if(!lastptr().bind(that.scala$collection$mutable$UnrolledBuffer$$headptr()))
            lastptr_$eq(that.lastPtr());
        sz_$eq(sz() + that.sz());
        that.clear();
        return this;
    }

    public UnrolledBuffer $plus$eq(Object elem)
    {
        lastptr_$eq(lastptr().append(elem));
        sz_$eq(sz() + 1);
        return this;
    }

    public void clear()
    {
        scala$collection$mutable$UnrolledBuffer$$headptr_$eq(newUnrolled());
        lastptr_$eq(scala$collection$mutable$UnrolledBuffer$$headptr());
        sz_$eq(0);
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private int pos()
            {
                return pos;
            }

            private void pos_$eq(int x$1)
            {
                pos = x$1;
            }

            private Unrolled node()
            {
                return node;
            }

            private void node_$eq(Unrolled x$1)
            {
                node = x$1;
            }

            private void scan()
            {
                pos_$eq(pos() + 1);
                while(pos() >= node().size()) 
                {
                    pos_$eq(0);
                    node_$eq(node().next());
                    if(node() == null)
                        return;
                }
            }

            public boolean hasNext()
            {
                return node() != null;
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Object r;
                r = ScalaRunTime$.MODULE$.array_apply(node().array(), pos());
                scan();
                r;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private int pos;
            private Unrolled node;

            public 
            {
                pos = -1;
                node = scala$collection$mutable$UnrolledBuffer$$headptr();
                scan();
            }
        }
;
    }

    public void foreach(Function1 f)
    {
        scala$collection$mutable$UnrolledBuffer$$headptr().foreach(f);
    }

    public UnrolledBuffer result()
    {
        return this;
    }

    public int length()
    {
        return sz();
    }

    public Object apply(int idx)
    {
        if(idx >= 0 && idx < sz())
            return scala$collection$mutable$UnrolledBuffer$$headptr().apply(idx);
        else
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
    }

    public void update(int idx, Object newelem)
    {
        if(idx >= 0 && idx < sz())
        {
            scala$collection$mutable$UnrolledBuffer$$headptr().update(idx, newelem);
            return;
        } else
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }
    }

    public Object remove(int idx)
    {
        if(idx >= 0 && idx < sz())
        {
            sz_$eq(sz() - 1);
            return scala$collection$mutable$UnrolledBuffer$$headptr().remove(idx, this);
        } else
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }
    }

    public UnrolledBuffer $plus$eq$colon(Object elem)
    {
        scala$collection$mutable$UnrolledBuffer$$headptr_$eq(scala$collection$mutable$UnrolledBuffer$$headptr().prepend(elem));
        sz_$eq(sz() + 1);
        return this;
    }

    public void insertAll(int idx, Traversable elems)
    {
        if(idx >= 0 && idx <= sz())
        {
            scala$collection$mutable$UnrolledBuffer$$headptr().insertAll(idx, elems, this);
            sz_$eq(sz() + elems.size());
            return;
        } else
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(idx).toString());
        }
    }

    private void writeObject(ObjectOutputStream out)
    {
        out.defaultWriteObject();
        out.writeInt(sz());
        foreach(new Serializable(out) {

            public final void apply(Object elem)
            {
                out$1.writeObject(elem);
            }

            public final volatile Object apply(Object v1)
            {
                apply(v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
        }
);
    }

    private void readObject(ObjectInputStream in)
    {
        in.defaultReadObject();
        int num = in.readInt();
        headPtr_$eq(newUnrolled());
        lastPtr_$eq(headPtr());
        sz_$eq(0);
        for(int i = 0; i < num; i++)
            $plus$eq(in.readObject());

    }

    public UnrolledBuffer clone()
    {
        return (UnrolledBuffer)(new UnrolledBuffer(tag())).$plus$plus$eq(this);
    }

    public String stringPrefix()
    {
        return "UnrolledBuffer";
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

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile Buffer clone()
    {
        return clone();
    }

    public volatile Buffer $plus$eq$colon(Object elem)
    {
        return $plus$eq$colon(elem);
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Object result()
    {
        return result();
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

    public volatile GenericClassTagCompanion classTagCompanion()
    {
        return classTagCompanion();
    }

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    public UnrolledBuffer(ClassTag tag)
    {
        this.tag = tag;
        super();
        scala.collection.generic.GenericClassTagTraversableTemplate.class.$init$(this);
        Builder.class.$init$(this);
        scala$collection$mutable$UnrolledBuffer$$headptr = newUnrolled();
        lastptr = scala$collection$mutable$UnrolledBuffer$$headptr();
        sz = 0;
    }

    public static final long serialVersionUID = 1L;
    private final ClassTag tag;
    private transient Unrolled scala$collection$mutable$UnrolledBuffer$$headptr;
    private transient Unrolled lastptr;
    private transient int sz;
}
