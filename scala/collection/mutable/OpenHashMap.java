// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenHashMap.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.mutable:
//            AbstractMap, OpenHashMap$, ArrayOps, MapLike, 
//            Map, Builder, HashEntry

public class OpenHashMap extends AbstractMap
{
    public static class OpenEntry
        implements HashEntry
    {

        public Object next()
        {
            return next;
        }

        public void next_$eq(Object x$1)
        {
            next = x$1;
        }

        public Object key()
        {
            return key;
        }

        public int hash()
        {
            return hash;
        }

        public Option value()
        {
            return value;
        }

        public void value_$eq(Option x$1)
        {
            value = x$1;
        }

        private final Object key;
        private final int hash;
        private Option value;
        private Object next;

        public OpenEntry(Object key, int hash, Option value)
        {
            this.key = key;
            this.hash = hash;
            this.value = value;
            super();
            HashEntry.class.$init$(this);
        }
    }


    public OpenHashMap empty()
    {
        return OpenHashMap$.MODULE$.empty();
    }

    public int scala$collection$mutable$OpenHashMap$$mask()
    {
        return scala$collection$mutable$OpenHashMap$$mask;
    }

    private void scala$collection$mutable$OpenHashMap$$mask_$eq(int x$1)
    {
        scala$collection$mutable$OpenHashMap$$mask = x$1;
    }

    public OpenEntry[] scala$collection$mutable$OpenHashMap$$table()
    {
        return scala$collection$mutable$OpenHashMap$$table;
    }

    private void scala$collection$mutable$OpenHashMap$$table_$eq(OpenEntry x$1[])
    {
        scala$collection$mutable$OpenHashMap$$table = x$1;
    }

    private int _size()
    {
        return _size;
    }

    private void _size_$eq(int x$1)
    {
        _size = x$1;
    }

    public int scala$collection$mutable$OpenHashMap$$deleted()
    {
        return scala$collection$mutable$OpenHashMap$$deleted;
    }

    public void scala$collection$mutable$OpenHashMap$$deleted_$eq(int x$1)
    {
        scala$collection$mutable$OpenHashMap$$deleted = x$1;
    }

    public int size()
    {
        return _size();
    }

    public void scala$collection$mutable$OpenHashMap$$size_$eq(int s)
    {
        _size_$eq(s);
    }

    public int hashOf(Object key)
    {
        int h = ScalaRunTime$.MODULE$.hash(key);
        h ^= h >>> 20 ^ h >>> 12;
        return h ^ h >>> 7 ^ h >>> 4;
    }

    private void growTable()
    {
        int oldSize = scala$collection$mutable$OpenHashMap$$mask() + 1;
        int newSize = 4 * oldSize;
        OpenEntry oldTable[] = scala$collection$mutable$OpenHashMap$$table();
        scala$collection$mutable$OpenHashMap$$table_$eq(new OpenEntry[newSize]);
        scala$collection$mutable$OpenHashMap$$mask_$eq(newSize - 1);
        Predef$.MODULE$.refArrayOps((Object[])oldTable).foreach(new Serializable() {

            public final void apply(OpenEntry entry)
            {
                None$ none$;
                Option option;
                if(entry == null)
                    break MISSING_BLOCK_LABEL_39;
                option = entry.value();
                option;
                option;
                none$ = None$.MODULE$;
                JVM INSTR ifnonnull 24;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_16;
_L2:
                break MISSING_BLOCK_LABEL_24;
                JVM INSTR pop ;
                if(none$ == null)
                    break MISSING_BLOCK_LABEL_39;
                break MISSING_BLOCK_LABEL_31;
                none$;
                equals();
                JVM INSTR ifne 39;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_31;
_L4:
                break MISSING_BLOCK_LABEL_39;
                $outer.scala$collection$mutable$OpenHashMap$$addEntry(entry);
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final OpenHashMap $outer;

            public 
            {
                if(OpenHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = OpenHashMap.this;
                    super();
                    return;
                }
            }
        }
);
        scala$collection$mutable$OpenHashMap$$deleted_$eq(0);
    }

    private int findIndex(Object key)
    {
        return findIndex(key, hashOf(key));
    }

    private int findIndex(Object key, int hash)
    {
        int j = hash;
        int index = hash & scala$collection$mutable$OpenHashMap$$mask();
        int perturb = index;
        do
        {
            Object obj;
            if(scala$collection$mutable$OpenHashMap$$table()[index] == null || scala$collection$mutable$OpenHashMap$$table()[index].hash() == hash && ((obj = scala$collection$mutable$OpenHashMap$$table()[index].key()) != key ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, key) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, key) : obj.equals(key) : false : true))
                return index;
            j = 5 * j + 1 + perturb;
            perturb >>= 5;
            index = j & scala$collection$mutable$OpenHashMap$$mask();
        } while(true);
    }

    public void scala$collection$mutable$OpenHashMap$$addEntry(OpenEntry entry)
    {
        if(entry != null)
            scala$collection$mutable$OpenHashMap$$table()[findIndex(entry.key(), entry.hash())] = entry;
    }

    public void update(Object key, Object value)
    {
        scala$collection$mutable$OpenHashMap$$put(key, hashOf(key), value);
    }

    public OpenHashMap $plus$eq(Tuple2 kv)
    {
        put(kv._1(), kv._2());
        return this;
    }

    public OpenHashMap $minus$eq(Object key)
    {
        remove(key);
        return this;
    }

    public Option put(Object key, Object value)
    {
        return scala$collection$mutable$OpenHashMap$$put(key, hashOf(key), value);
    }

    public Option scala$collection$mutable$OpenHashMap$$put(Object key, int hash, Object value)
    {
        int index;
        OpenEntry entry;
        if(2 * (size() + scala$collection$mutable$OpenHashMap$$deleted()) > scala$collection$mutable$OpenHashMap$$mask())
            growTable();
        index = findIndex(key, hash);
        entry = scala$collection$mutable$OpenHashMap$$table()[index];
        if(entry != null) goto _L2; else goto _L1
_L1:
        scala$collection$mutable$OpenHashMap$$table()[index] = new OpenEntry(key, hash, new Some(value));
        scala$collection$mutable$OpenHashMap$$modCount = scala$collection$mutable$OpenHashMap$$modCount + 1;
        scala$collection$mutable$OpenHashMap$$size_$eq(size() + 1);
        None$.MODULE$;
          goto _L3
_L2:
        Option res;
        None$ none$;
        Option option;
        res = entry.value();
        option = entry.value();
        option;
        option;
        none$ = None$.MODULE$;
        JVM INSTR ifnonnull 124;
           goto _L4 _L5
_L4:
        break MISSING_BLOCK_LABEL_115;
_L5:
        break MISSING_BLOCK_LABEL_124;
        JVM INSTR pop ;
        if(none$ != null)
            break MISSING_BLOCK_LABEL_152;
        break MISSING_BLOCK_LABEL_132;
        none$;
        equals();
        JVM INSTR ifeq 152;
           goto _L6 _L7
_L6:
        break MISSING_BLOCK_LABEL_132;
_L7:
        break MISSING_BLOCK_LABEL_152;
        scala$collection$mutable$OpenHashMap$$size_$eq(size() + 1);
        scala$collection$mutable$OpenHashMap$$modCount = scala$collection$mutable$OpenHashMap$$modCount + 1;
        entry.eq(new Some(value));
        res;
_L3:
        return;
    }

    public Option remove(Object key)
    {
        int index = findIndex(key);
        if(scala$collection$mutable$OpenHashMap$$table()[index] == null) goto _L2; else goto _L1
_L1:
        None$ none$;
        Option option = scala$collection$mutable$OpenHashMap$$table()[index].value();
        option;
        option;
        none$ = None$.MODULE$;
        JVM INSTR ifnonnull 40;
           goto _L3 _L4
_L3:
        JVM INSTR pop ;
        if(none$ == null) goto _L2; else goto _L5
_L4:
        none$;
        equals();
        JVM INSTR ifeq 53;
           goto _L2 _L5
_L2:
        None$.MODULE$;
          goto _L6
_L5:
        Option res;
        res = scala$collection$mutable$OpenHashMap$$table()[index].value();
        scala$collection$mutable$OpenHashMap$$table()[index].eq(None$.MODULE$);
        scala$collection$mutable$OpenHashMap$$size_$eq(size() - 1);
        scala$collection$mutable$OpenHashMap$$deleted_$eq(scala$collection$mutable$OpenHashMap$$deleted() + 1);
        res;
_L6:
        return;
    }

    public Option get(Object key)
    {
        int hash = hashOf(key);
        int j = hash;
        int index = hash & scala$collection$mutable$OpenHashMap$$mask();
        int perturb = index;
        OpenEntry entry = scala$collection$mutable$OpenHashMap$$table()[index];
        do
        {
            if(entry == null)
                return None$.MODULE$;
            Object obj;
            if(entry.hash() == hash && ((obj = entry.key()) != key ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, key) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, key) : obj.equals(key) : false : true))
                return entry.value();
            j = 5 * j + 1 + perturb;
            perturb >>= 5;
            int i = j & scala$collection$mutable$OpenHashMap$$mask();
            entry = scala$collection$mutable$OpenHashMap$$table()[i];
        } while(true);
    }

    public Iterator iterator()
    {
        return new AbstractIterator() {

            private int index()
            {
                return index;
            }

            private void index_$eq(int x$1)
            {
                index = x$1;
            }

            private int initialModCount()
            {
                return initialModCount;
            }

            private void advance()
            {
                if(initialModCount() != $outer.scala$collection$mutable$OpenHashMap$$modCount)
                    throw package$.MODULE$.error("Concurrent modification");
_L7:
                if(index() > $outer.scala$collection$mutable$OpenHashMap$$mask()) goto _L2; else goto _L1
_L1:
                None$ none$;
                Option option;
                if($outer.scala$collection$mutable$OpenHashMap$$table()[index()] == null)
                    continue; /* Loop/switch isn't completed */
                option = $outer.scala$collection$mutable$OpenHashMap$$table()[index()].value();
                option;
                option;
                none$ = None$.MODULE$;
                JVM INSTR ifnonnull 83;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_75;
_L4:
                break MISSING_BLOCK_LABEL_83;
                JVM INSTR pop ;
                if(none$ != null)
                    break; /* Loop/switch isn't completed */
                continue; /* Loop/switch isn't completed */
                none$;
                equals();
                JVM INSTR ifeq 103;
                   goto _L5 _L6
_L5:
                continue; /* Loop/switch isn't completed */
_L6:
                break; /* Loop/switch isn't completed */
                  goto _L7
_L2:
            }

            public boolean hasNext()
            {
                advance();
                return index() <= $outer.scala$collection$mutable$OpenHashMap$$mask();
            }

            public Tuple2 next()
            {
                advance();
                OpenEntry result = $outer.scala$collection$mutable$OpenHashMap$$table()[index()];
                index_$eq(index() + 1);
                return new Tuple2(result.key(), result.value().get());
            }

            public volatile Object next()
            {
                return next();
            }

            private int index;
            private final int initialModCount;
            private final OpenHashMap $outer;

            public 
            {
                if(OpenHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = OpenHashMap.this;
                    super();
                    index = 0;
                    initialModCount = scala$collection$mutable$OpenHashMap$$modCount;
                    return;
                }
            }
        }
;
    }

    public OpenHashMap clone()
    {
        OpenHashMap it = new OpenHashMap();
        foreachUndeletedEntry(new Serializable(it) {

            public final void apply(OpenEntry entry)
            {
                it$1.scala$collection$mutable$OpenHashMap$$put(entry.key(), entry.hash(), entry.value().get());
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final OpenHashMap it$1;

            public 
            {
                this.it$1 = it$1;
                super();
            }
        }
);
        return it;
    }

    public void foreach(Function1 f)
    {
        int startModCount = scala$collection$mutable$OpenHashMap$$modCount;
        foreachUndeletedEntry(new Serializable(f, startModCount) {

            public final void apply(OpenEntry entry)
            {
                if($outer.scala$collection$mutable$OpenHashMap$$modCount != startModCount$1)
                {
                    throw package$.MODULE$.error("Concurrent Modification");
                } else
                {
                    f$2.apply(new Tuple2(entry.key(), entry.value().get()));
                    return;
                }
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final OpenHashMap $outer;
            private final Function1 f$2;
            private final int startModCount$1;

            public 
            {
                if(OpenHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = OpenHashMap.this;
                    this.f$2 = f$2;
                    this.startModCount$1 = startModCount$1;
                    super();
                    return;
                }
            }
        }
);
    }

    private void foreachUndeletedEntry(Function1 f)
    {
        Predef$.MODULE$.refArrayOps((Object[])scala$collection$mutable$OpenHashMap$$table()).foreach(new Serializable(f) {

            public final void apply(OpenEntry entry)
            {
                None$ none$;
                Option option;
                if(entry == null)
                    break MISSING_BLOCK_LABEL_42;
                option = entry.value();
                option;
                option;
                none$ = None$.MODULE$;
                JVM INSTR ifnonnull 24;
                   goto _L1 _L2
_L1:
                break MISSING_BLOCK_LABEL_16;
_L2:
                break MISSING_BLOCK_LABEL_24;
                JVM INSTR pop ;
                if(none$ == null)
                    break MISSING_BLOCK_LABEL_42;
                break MISSING_BLOCK_LABEL_31;
                none$;
                equals();
                JVM INSTR ifne 42;
                   goto _L3 _L4
_L3:
                break MISSING_BLOCK_LABEL_31;
_L4:
                break MISSING_BLOCK_LABEL_42;
                f$1.apply(entry);
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
        }
);
    }

    public OpenHashMap transform(Function2 f)
    {
        foreachUndeletedEntry(new Serializable(f) {

            public final void apply(OpenEntry entry)
            {
                entry.eq(new Some(f$3.apply(entry.key(), entry.value().get())));
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final Function2 f$3;

            public 
            {
                this.f$3 = f$3;
                super();
            }
        }
);
        return this;
    }

    public OpenHashMap retain(Function2 f)
    {
        foreachUndeletedEntry(new Serializable(f) {

            public final void apply(OpenEntry entry)
            {
                if(!BoxesRunTime.unboxToBoolean(f$4.apply(entry.key(), entry.value().get())))
                {
                    entry.eq(None$.MODULE$);
                    $outer.scala$collection$mutable$OpenHashMap$$size_$eq($outer.size() - 1);
                    $outer.scala$collection$mutable$OpenHashMap$$deleted_$eq($outer.scala$collection$mutable$OpenHashMap$$deleted() + 1);
                }
            }

            public final volatile Object apply(Object v1)
            {
                apply((OpenEntry)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final OpenHashMap $outer;
            private final Function2 f$4;

            public 
            {
                if(OpenHashMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = OpenHashMap.this;
                    this.f$4 = f$4;
                    super();
                    return;
                }
            }
        }
);
        return this;
    }

    public String stringPrefix()
    {
        return "OpenHashMap";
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

    public volatile GenMap mapValues(Function1 f)
    {
        return mapValues(f);
    }

    public volatile GenMap filterKeys(Function1 p)
    {
        return filterKeys(p);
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

    public volatile Subtractable $minus$minus(GenTraversableOnce xs)
    {
        return $minus$minus(xs);
    }

    public volatile Subtractable $minus(Object elem1, Object elem2, Seq elems)
    {
        return $minus(elem1, elem2, elems);
    }

    public volatile Object result()
    {
        return result();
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

    public volatile Map $plus(Tuple2 kv1, Tuple2 kv2, Seq kvs)
    {
        return $plus(kv1, kv2, kvs);
    }

    public volatile GenMap $plus(Tuple2 kv)
    {
        return $plus(kv);
    }

    public volatile Map $plus(Tuple2 kv)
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

    public volatile Map seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.MapLike retain(Function2 p)
    {
        return retain(p);
    }

    public volatile scala.collection.mutable.MapLike transform(Function2 f)
    {
        return transform(f);
    }

    public volatile Object clone()
    {
        return clone();
    }

    public volatile scala.collection.mutable.Map clone()
    {
        return clone();
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile scala.collection.mutable.MapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile scala.collection.mutable.MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public OpenHashMap(int initialSize)
    {
        actualInitialSize = OpenHashMap$.MODULE$.nextPowerOfTwo(initialSize);
        scala$collection$mutable$OpenHashMap$$mask = actualInitialSize - 1;
        scala$collection$mutable$OpenHashMap$$table = new OpenEntry[actualInitialSize];
        _size = 0;
        scala$collection$mutable$OpenHashMap$$deleted = 0;
        scala$collection$mutable$OpenHashMap$$modCount = 0;
    }

    public OpenHashMap()
    {
        this(8);
    }

    private final int actualInitialSize;
    private int scala$collection$mutable$OpenHashMap$$mask;
    private OpenEntry scala$collection$mutable$OpenHashMap$$table[];
    private int _size;
    private int scala$collection$mutable$OpenHashMap$$deleted;
    public int scala$collection$mutable$OpenHashMap$$modCount;
}
