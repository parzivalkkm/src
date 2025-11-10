// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleLinkedList.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.mutable:
//            Builder, DoubleLinkedList, LinkedListLike, DoubleLinkedListLike

public final class DoubleLinkedList$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new Builder() {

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

            public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
            {
                return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
            }

            public Growable $plus$plus$eq(TraversableOnce xs)
            {
                return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
            }

            private DoubleLinkedList emptyList()
            {
                return new DoubleLinkedList();
            }

            private DoubleLinkedList current()
            {
                return current;
            }

            private void current_$eq(DoubleLinkedList x$1)
            {
                current = x$1;
            }

            public anon._cls1 $plus$eq(Object elem)
            {
                if(!current().isEmpty()) goto _L2; else goto _L1
_L1:
                current_$eq(new DoubleLinkedList(elem, emptyList()));
                BoxedUnit.UNIT;
                  goto _L3
_L2:
                current().append(new DoubleLinkedList(elem, emptyList()));
_L3:
                JVM INSTR pop ;
                return this;
            }

            public void clear()
            {
                current_$eq(emptyList());
            }

            public DoubleLinkedList result()
            {
                return current();
            }

            public volatile Object result()
            {
                return result();
            }

            public volatile Growable $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            public volatile Builder $plus$eq(Object elem)
            {
                return $plus$eq(elem);
            }

            private DoubleLinkedList current;

            public 
            {
                scala.collection.generic.Growable.class.$init$(this);
                Builder.class.$init$(this);
                current = emptyList();
            }
        }
;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private DoubleLinkedList$()
    {
    }

    public static final DoubleLinkedList$ MODULE$ = this;

    static 
    {
        new DoubleLinkedList$();
    }
}
