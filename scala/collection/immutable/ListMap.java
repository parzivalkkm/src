// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListMap.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            AbstractMap, ListMap$, MapLike, Map, 
//            Nil$, List

public class ListMap extends AbstractMap
    implements Serializable
{
    public class Node extends ListMap
    {

        public Object key()
        {
            return key;
        }

        public Object value()
        {
            return value;
        }

        public int size()
        {
            return size0(this, 0);
        }

        private int size0(ListMap cur, int acc)
        {
            do
            {
                if(cur.isEmpty())
                    return acc;
                acc++;
                cur = cur.tail();
            } while(true);
        }

        public boolean isEmpty()
        {
            return false;
        }

        public Object apply(Object k)
        {
            return apply0(this, k);
        }

        private Object apply0(ListMap cur, Object k)
        {
            do
            {
                Object obj = cur.key();
                if(k != obj ? k != null ? (k instanceof Number) ? BoxesRunTime.equalsNumObject((Number)k, obj) : (k instanceof Character) ? BoxesRunTime.equalsCharObject((Character)k, obj) : k.equals(obj) : false : true)
                    return cur.value();
                cur = cur.tail();
            } while(true);
        }

        public Option get(Object k)
        {
            return get0(this, k);
        }

        private Option get0(ListMap cur, Object k)
        {
_L5:
            Object obj = cur.key();
            if(k != obj ? k != null ? (k instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)k, obj) : (k instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)k, obj) : !k.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Some(cur.value());
              goto _L3
_L2:
            if(!cur.tail().nonEmpty())
                break; /* Loop/switch isn't completed */
            cur = cur.tail();
            if(true) goto _L5; else goto _L4
_L4:
            None$.MODULE$;
_L3:
            return;
        }

        public ListMap updated(Object k, Object v)
        {
            ListMap m = ((ListMap) (contains(k) ? $minus(k) : ((ListMap) (this))));
            return m. new Node(k, v);
        }

        public ListMap $minus(Object k)
        {
            ListMap acc;
            List lst;
            ListMap cur = this;
            lst = Nil$.MODULE$;
            for(; cur.nonEmpty(); cur = cur.tail())
            {
                Object obj = cur.key();
                if(k != obj ? k != null ? (k instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)k, obj) : (k instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)k, obj) : !k.equals(obj) : true : false)
                    lst = lst.$colon$colon(new Tuple2(cur.key(), cur.value()));
            }

            acc = (ListMap)ListMap$.MODULE$.apply(Nil$.MODULE$);
_L4:
            lst;
            Nil$ nil$;
            nil$ = Nil$.MODULE$;
            if(lst != null)
                break MISSING_BLOCK_LABEL_146;
            JVM INSTR pop ;
            if(nil$ != null)
                break MISSING_BLOCK_LABEL_157;
            break MISSING_BLOCK_LABEL_154;
            nil$;
            equals();
            JVM INSTR ifeq 157;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_154;
_L2:
            break MISSING_BLOCK_LABEL_157;
            return acc;
            Tuple2 elem = (Tuple2)lst.head();
            acc = acc. new Node(elem._1(), elem._2());
            lst = (List)lst.tail();
            if(true) goto _L4; else goto _L3
_L3:
        }

        public ListMap tail()
        {
            return scala$collection$immutable$ListMap$Node$$$outer();
        }

        public ListMap scala$collection$immutable$ListMap$Node$$$outer()
        {
            return $outer;
        }

        public volatile Object tail()
        {
            return tail();
        }

        public volatile Object $minus(Object key)
        {
            return $minus(key);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Map $minus(Object key)
        {
            return $minus(key);
        }

        public volatile GenMap updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public volatile scala.collection.immutable.Map updated(Object key, Object value)
        {
            return updated(key, value);
        }

        public static final long serialVersionUID = 0xa672233561abfef2L;
        private final Object key;
        private final Object value;
        public final ListMap $outer;

        public Node(Object key, Object value)
        {
            this.key = key;
            this.value = value;
            if(ListMap.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ListMap.this;
                super();
                return;
            }
        }
    }

    public static class EmptyListMap. extends ListMap
    {

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final EmptyListMap. MODULE$ = this;

        static 
        {
            new EmptyListMap.();
        }

        public EmptyListMap.()
        {
        }
    }


    public static CanBuildFrom canBuildFrom()
    {
        return ListMap$.MODULE$.canBuildFrom();
    }

    public ListMap empty()
    {
        return ListMap$.MODULE$.empty();
    }

    public int size()
    {
        return 0;
    }

    public Option get(Object key)
    {
        return None$.MODULE$;
    }

    public ListMap updated(Object key, Object value)
    {
        return new Node(key, value);
    }

    public ListMap $plus(Tuple2 kv)
    {
        return updated(kv._1(), kv._2());
    }

    public ListMap $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return $plus(elem1).$plus(elem2).$plus$plus(elems);
    }

    public ListMap $plus$plus(GenTraversableOnce xs)
    {
        ListMap listmap = (ListMap)repr();
        return (ListMap)xs.seq().$div$colon(listmap, new Serializable() {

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
);
    }

    public ListMap $minus(Object key)
    {
        return this;
    }

    public Iterator iterator()
    {
        return (new AbstractIterator() {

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
                self = ListMap.this;
            }
        }
).toList().reverseIterator();
    }

    public Object key()
    {
        throw new NoSuchElementException("empty map");
    }

    public Object value()
    {
        throw new NoSuchElementException("empty map");
    }

    public ListMap tail()
    {
        throw new NoSuchElementException("empty map");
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

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Object filterNot(Function1 p)
    {
        return filterNot(p);
    }

    public volatile GenIterable values()
    {
        return values();
    }

    public volatile GenIterable keys()
    {
        return keys();
    }

    public volatile GenSet keySet()
    {
        return keySet();
    }

    public volatile Set keySet()
    {
        return keySet();
    }

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile Map mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map filterKeys(Function1 p)
    {
        return filterKeys(p);
    }

    public volatile Map seq()
    {
        return seq();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Subtractable $minus(Object elem)
    {
        return $minus(elem);
    }

    public volatile Map $minus(Object key)
    {
        return $minus(key);
    }

    public volatile Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile scala.collection.immutable.Map $plus$plus(GenTraversableOnce xs)
    {
        return $plus$plus(xs);
    }

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile scala.collection.immutable.Map $plus(Tuple2 elem1, Tuple2 elem2, Seq elems)
    {
        return $plus(elem1, elem2, elems);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile scala.collection.immutable.Map $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile GenMap updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile scala.collection.immutable.Map updated(Object key, Object value)
    {
        return updated(key, value);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.immutable.Map empty()
    {
        return empty();
    }

    public ListMap()
    {
    }

    public static final long serialVersionUID = 0x42d607c891448abL;
}
