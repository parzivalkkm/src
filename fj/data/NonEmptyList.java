// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonEmptyList.java

package fj.data;

import fj.F;
import fj.F1Functions;
import fj.function.Effect1;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            List, Stream, Conversions, Option

public final class NonEmptyList
    implements Iterable
{

    public Iterator iterator()
    {
        return toCollection().iterator();
    }

    private NonEmptyList(Object head, List tail)
    {
        this.head = head;
        this.tail = tail;
    }

    public NonEmptyList cons(Object a)
    {
        return nel(a, tail.cons(head));
    }

    public NonEmptyList append(NonEmptyList as)
    {
        List.Buffer b = new List.Buffer();
        b.append(tail);
        b.snoc(as.head);
        b.append(as.tail);
        List bb = b.toList();
        return nel(head, bb);
    }

    public NonEmptyList map(F f)
    {
        return nel(f.f(head), tail.map(f));
    }

    public NonEmptyList bind(final F f)
    {
        final List.Buffer b = new List.Buffer();
        NonEmptyList p = (NonEmptyList)f.f(head);
        b.snoc(p.head);
        b.append(p.tail);
        tail.foreachDoEffect(new Effect1() {

            public void f(Object a)
            {
                NonEmptyList p = (NonEmptyList)f.f(a);
                b.snoc(p.head);
                b.append(p.tail);
            }

            final F val$f;
            final List.Buffer val$b;
            final NonEmptyList this$0;

            
            {
                this.this$0 = NonEmptyList.this;
                f = f1;
                b = buffer;
                super();
            }
        }
);
        List bb = b.toList();
        return nel(bb.head(), bb.tail());
    }

    public NonEmptyList sublists()
    {
        return (NonEmptyList)fromList(Option.somes(toList().toStream().substreams().map(F1Functions.o(new F() {

            public Option f(List list)
            {
                return NonEmptyList.fromList(list);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final NonEmptyList this$0;

            
            {
                this.this$0 = NonEmptyList.this;
                super();
            }
        }
, Conversions.Stream_List())).toList())).some();
    }

    public NonEmptyList tails()
    {
        return (NonEmptyList)fromList(Option.somes(toList().tails().map(new F() {

            public Option f(List list)
            {
                return NonEmptyList.fromList(list);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final NonEmptyList this$0;

            
            {
                this.this$0 = NonEmptyList.this;
                super();
            }
        }
))).some();
    }

    public NonEmptyList mapTails(F f)
    {
        return tails().map(f);
    }

    public List toList()
    {
        return tail.cons(head);
    }

    public Collection toCollection()
    {
        return toList().toCollection();
    }

    public static F toList_()
    {
        return new F() {

            public List f(NonEmptyList as)
            {
                return as.toList();
            }

            public volatile Object f(Object obj)
            {
                return f((NonEmptyList)obj);
            }

        }
;
    }

    public static NonEmptyList nel(Object head, List tail)
    {
        return new NonEmptyList(head, tail);
    }

    public static NonEmptyList nel(Object head)
    {
        return nel(head, List.nil());
    }

    public static F nel()
    {
        return new F() {

            public NonEmptyList f(Object a)
            {
                return NonEmptyList.nel(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Option fromList(List as)
    {
        return as.isEmpty() ? Option.none() : Option.some(nel(as.head(), as.tail()));
    }

    public final Object head;
    public final List tail;
}
