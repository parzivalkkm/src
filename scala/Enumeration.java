// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Enumeration.scala

package scala;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.regex.Pattern;
import scala.collection.AbstractSet;
import scala.collection.BitSetLike;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.SetLike;
import scala.collection.SortedSetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.Growable;
import scala.collection.generic.Sorted;
import scala.collection.generic.Subtractable;
import scala.collection.immutable.BitSet;
import scala.collection.immutable.BitSet$;
import scala.collection.immutable.Set;
import scala.collection.immutable.SortedSet;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.ArrayOps;
import scala.collection.mutable.Builder;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.Combiner;
import scala.math.Ordered;
import scala.math.Ordering;
import scala.math.PartialOrdering;
import scala.reflect.NameTransformer$;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.StringAdd$;

// Referenced classes of package scala:
//            Serializable, Predef$, Option, LowPriorityImplicits, 
//            None$, Some, Function1, Tuple2

public abstract class Enumeration
    implements Serializable
{
    public class Val extends Value
    {

        public int id()
        {
            return scala$Enumeration$Val$$i;
        }

        public String toString()
        {
            if(name != null) goto _L2; else goto _L1
_L1:
            scala$Enumeration$Val$$$outer().scala$Enumeration$$nameOf(scala$Enumeration$Val$$i);
              goto _L3
_L2:
            name;
              goto _L3
            JVM INSTR pop ;
            (new StringBuilder()).append("<Invalid enum: no field for #").append(BoxesRunTime.boxToInteger(scala$Enumeration$Val$$i)).append(">").toString();
_L3:
            return;
        }

        public Object readResolve()
        {
            Enumeration enum = (Enumeration)scala$Enumeration$Val$$$outer().readResolve();
            return enum.scala$Enumeration$$vmap() != null ? enum.scala$Enumeration$$vmap().apply(BoxesRunTime.boxToInteger(scala$Enumeration$Val$$i)) : this;
        }

        public Enumeration scala$Enumeration$Val$$$outer()
        {
            return $outer;
        }

        public static final long serialVersionUID = 0xcf6967afc9fced4fL;
        public final int scala$Enumeration$Val$$i;
        private final String name;

        public Val(int i, String name)
        {
            scala$Enumeration$Val$$i = i;
            this.name = name;
            super();
            boolean flag = !scala$Enumeration$$vmap().isDefinedAt(BoxesRunTime.boxToInteger(i));
            Predef$ predef$ = Predef$.MODULE$;
            if(flag)
            {
                scala$Enumeration$$vmap().update(BoxesRunTime.boxToInteger(i), this);
                scala$Enumeration$$vsetDefined_$eq(false);
                nextId_$eq(i + 1);
                if(nextId() > scala$Enumeration$$topId())
                    scala$Enumeration$$topId_$eq(nextId());
                if(i < scala$Enumeration$$bottomId())
                    scala$Enumeration$$bottomId_$eq(i);
                return;
            } else
            {
                throw new AssertionError((new StringBuilder()).append("assertion failed: ").append((new StringBuilder()).append("Duplicate id: ").append(BoxesRunTime.boxToInteger(scala$Enumeration$Val$$i)).toString()).toString());
            }
        }

        public Val(int i)
        {
            this(i, scala$Enumeration$$nextNameOrNull());
        }

        public Val(String name)
        {
            this(nextId(), name);
        }

        public Val()
        {
            this(nextId());
        }
    }

    public abstract class Value
        implements Ordered, Serializable
    {

        public boolean $less(Object that)
        {
            return scala.math.Ordered.class.$less(this, that);
        }

        public boolean $greater(Object that)
        {
            return scala.math.Ordered.class.$greater(this, that);
        }

        public boolean $less$eq(Object that)
        {
            return scala.math.Ordered.class.$less$eq(this, that);
        }

        public boolean $greater$eq(Object that)
        {
            return scala.math.Ordered.class.$greater$eq(this, that);
        }

        public int compareTo(Object that)
        {
            return scala.math.Ordered.class.compareTo(this, that);
        }

        public abstract int id();

        public Enumeration scala$Enumeration$$outerEnum()
        {
            return scala$Enumeration$$outerEnum;
        }

        public int compare(Value that)
        {
            return id() >= that.id() ? ((int) (id() != that.id() ? 1 : 0)) : -1;
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof Value)
            {
                Value value = (Value)other;
                flag = scala$Enumeration$$outerEnum() == value.scala$Enumeration$$outerEnum() && id() == value.id();
            } else
            {
                flag = false;
            }
            return flag;
        }

        public int hashCode()
        {
            return id();
        }

        public ValueSet $plus(Value v)
        {
            return scala$Enumeration$Value$$$outer().ValueSet().apply(Predef$.MODULE$.wrapRefArray((Object[])(new Value[] {
                this, v
            })));
        }

        public Enumeration scala$Enumeration$Value$$$outer()
        {
            return $outer;
        }

        public volatile int compare(Object that)
        {
            return compare((Value)that);
        }

        public static final long serialVersionUID = 0x62697c2fed211d51L;
        private final Enumeration scala$Enumeration$$outerEnum;
        public final Enumeration $outer;

        public Value()
        {
            if(Enumeration.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Enumeration.this;
                super();
                scala.math.Ordered.class.$init$(this);
                scala$Enumeration$$outerEnum = Enumeration.this;
                return;
            }
        }
    }

    public class ValueSet extends AbstractSet
        implements SortedSet, Serializable
    {

        public boolean scala$collection$SortedSetLike$$super$subsetOf(GenSet that)
        {
            return scala.collection.GenSetLike.class.subsetOf(this, that);
        }

        public scala.collection.SortedSet keySet()
        {
            return scala.collection.SortedSetLike.class.keySet(this);
        }

        public Object firstKey()
        {
            return scala.collection.SortedSetLike.class.firstKey(this);
        }

        public Object lastKey()
        {
            return scala.collection.SortedSetLike.class.lastKey(this);
        }

        public scala.collection.SortedSet from(Object from)
        {
            return scala.collection.SortedSetLike.class.from(this, from);
        }

        public scala.collection.SortedSet until(Object until)
        {
            return scala.collection.SortedSetLike.class.until(this, until);
        }

        public scala.collection.SortedSet range(Object from, Object until)
        {
            return scala.collection.SortedSetLike.class.range(this, from, until);
        }

        public boolean subsetOf(GenSet that)
        {
            return scala.collection.SortedSetLike.class.subsetOf(this, that);
        }

        public int compare(Object k0, Object k1)
        {
            return scala.collection.generic.Sorted.class.compare(this, k0, k1);
        }

        public Sorted to(Object to)
        {
            return scala.collection.generic.Sorted.class.to(this, to);
        }

        public boolean hasAll(Iterator j)
        {
            return scala.collection.generic.Sorted.class.hasAll(this, j);
        }

        public GenericCompanion companion()
        {
            return scala.collection.immutable.Set.class.companion(this);
        }

        public Set toSet()
        {
            return scala.collection.immutable.Set.class.toSet(this);
        }

        public Set seq()
        {
            return scala.collection.immutable.Set.class.seq(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.immutable.Set.class.parCombiner(this);
        }

        public Ordering ordering()
        {
            return scala$Enumeration$ValueSet$$$outer().ValueOrdering();
        }

        public ValueSet rangeImpl(Option from, Option until)
        {
            return scala$Enumeration$ValueSet$$$outer(). new ValueSet((BitSet)nnIds.rangeImpl(((Option) (from.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some(BoxesRunTime.boxToInteger(((Value)from.get()).id() - scala$Enumeration$ValueSet$$$outer().scala$Enumeration$$bottomId())))))), ((Option) (until.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some(BoxesRunTime.boxToInteger(((Value)until.get()).id() - scala$Enumeration$ValueSet$$$outer().scala$Enumeration$$bottomId()))))))));
        }

        public ValueSet empty()
        {
            return scala$Enumeration$ValueSet$$$outer().ValueSet().empty();
        }

        public boolean contains(Value v)
        {
            return nnIds.contains(v.id() - scala$Enumeration$ValueSet$$$outer().scala$Enumeration$$bottomId());
        }

        public ValueSet $plus(Value value)
        {
            return scala$Enumeration$ValueSet$$$outer(). new ValueSet(nnIds.$plus(value.id() - scala$Enumeration$ValueSet$$$outer().scala$Enumeration$$bottomId()));
        }

        public ValueSet $minus(Value value)
        {
            return scala$Enumeration$ValueSet$$$outer(). new ValueSet(nnIds.$minus(value.id() - scala$Enumeration$ValueSet$$$outer().scala$Enumeration$$bottomId()));
        }

        public Iterator iterator()
        {
            return nnIds.iterator().map(new Serializable(this) {

                public final Value apply(int id)
                {
                    return $outer.outer().apply(id + $outer.outer().scala$Enumeration$$bottomId());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply(BoxesRunTime.unboxToInt(v1));
                }

                public static final long serialVersionUID = 0L;
                private final ValueSet $outer;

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
);
        }

        public String stringPrefix()
        {
            return StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(scala$Enumeration$ValueSet$$$outer()), ".ValueSet");
        }

        public long[] toBitMask()
        {
            return nnIds.toBitMask();
        }

        public Enumeration scala$Enumeration$ValueSet$$$outer()
        {
            return $outer;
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

        public volatile Sorted repr()
        {
            return (Sorted)repr();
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile Object diff(GenSet that)
        {
            return diff(that);
        }

        public volatile Object union(GenSet that)
        {
            return union(that);
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile scala.collection.Set seq()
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

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile Sorted range(Object from, Object until)
        {
            return range(from, until);
        }

        public volatile Sorted until(Object until)
        {
            return until(until);
        }

        public volatile Sorted from(Object from)
        {
            return from(from);
        }

        public volatile Object $minus(Object elem)
        {
            return $minus((Value)elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus((Value)elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus((Value)elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus((Value)elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus((Value)elem);
        }

        public volatile boolean contains(Object elem)
        {
            return contains((Value)elem);
        }

        public volatile scala.collection.Set empty()
        {
            return empty();
        }

        public volatile GenSet empty()
        {
            return empty();
        }

        public volatile scala.collection.SortedSet empty()
        {
            return empty();
        }

        public volatile SortedSet empty()
        {
            return empty();
        }

        public volatile Sorted rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        public volatile scala.collection.SortedSet rangeImpl(Option from, Option until)
        {
            return rangeImpl(from, until);
        }

        private BitSet nnIds;
        public final Enumeration $outer;

        public ValueSet(BitSet nnIds)
        {
            this.nnIds = nnIds;
            if(Enumeration.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Enumeration.this;
                super();
                scala.collection.immutable.Traversable.class.$init$(this);
                scala.collection.immutable.Iterable.class.$init$(this);
                scala.collection.immutable.Set.class.$init$(this);
                scala.collection.generic.Sorted.class.$init$(this);
                scala.collection.SortedSetLike.class.$init$(this);
                scala.collection.SortedSet.class.$init$(this);
                scala.collection.immutable.SortedSet.class.$init$(this);
                return;
            }
        }
    }

    public class ValueSet.
        implements Serializable
    {

        public ValueSet empty()
        {
            return empty;
        }

        public ValueSet apply(Seq elems)
        {
            return (ValueSet)((Builder)newBuilder().$plus$plus$eq(elems)).result();
        }

        public ValueSet fromBitMask(long elems[])
        {
            return $outer. new ValueSet(BitSet$.MODULE$.fromBitMask(elems));
        }

        public Builder newBuilder()
        {
            return new Builder(this) {

                public void sizeHint(int size)
                {
                    scala.collection.mutable.Builder.class.sizeHint(this, size);
                }

                public void sizeHint(TraversableLike coll)
                {
                    scala.collection.mutable.Builder.class.sizeHint(this, coll);
                }

                public void sizeHint(TraversableLike coll, int delta)
                {
                    scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
                }

                public void sizeHintBounded(int size, TraversableLike boundingColl)
                {
                    scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
                }

                public Builder mapResult(Function1 f)
                {
                    return scala.collection.mutable.Builder.class.mapResult(this, f);
                }

                public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
                {
                    return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
                }

                public Growable $plus$plus$eq(TraversableOnce xs)
                {
                    return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
                }

                public anon._cls1 $plus$eq(Value x)
                {
                    b.$plus$eq(x.id() - $outer.outer().scala$Enumeration$$bottomId());
                    return this;
                }

                public void clear()
                {
                    b.clear();
                }

                public ValueSet result()
                {
                    return $outer.outer(). new ValueSet(b.toImmutable());
                }

                public volatile Object result()
                {
                    return result();
                }

                public volatile Growable $plus$eq(Object elem)
                {
                    return $plus$eq((Value)elem);
                }

                public volatile Builder $plus$eq(Object elem)
                {
                    return $plus$eq((Value)elem);
                }

                private final scala.collection.mutable.BitSet b;
                private final ValueSet. $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        scala.collection.generic.Growable.class.$init$(this);
                        scala.collection.mutable.Builder.class.$init$(this);
                        b = new scala.collection.mutable.BitSet();
                        return;
                    }
                }
            }
;
        }

        public CanBuildFrom canBuildFrom()
        {
            return new CanBuildFrom(this) {

                public Builder apply(ValueSet from)
                {
                    return $outer.newBuilder();
                }

                public Builder apply()
                {
                    return $outer.newBuilder();
                }

                public volatile Builder apply(Object from)
                {
                    return apply((ValueSet)from);
                }

                private final ValueSet. $outer;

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
;
        }

        private Object readResolve()
        {
            return $outer.ValueSet();
        }

        public Enumeration scala$Enumeration$ValueSet$$$outer()
        {
            return $outer;
        }

        private final ValueSet empty;
        private final Enumeration $outer;

        public ValueSet.()
        {
            if(Enumeration.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Enumeration.this;
                super();
                empty = new ValueSet(Enumeration.this, BitSet$.MODULE$.empty());
                return;
            }
        }
    }

    public class ValueOrdering.
        implements Ordering
    {

        public Some tryCompare(Object x, Object y)
        {
            return scala.math.Ordering.class.tryCompare(this, x, y);
        }

        public boolean lteq(Object x, Object y)
        {
            return scala.math.Ordering.class.lteq(this, x, y);
        }

        public boolean gteq(Object x, Object y)
        {
            return scala.math.Ordering.class.gteq(this, x, y);
        }

        public boolean lt(Object x, Object y)
        {
            return scala.math.Ordering.class.lt(this, x, y);
        }

        public boolean gt(Object x, Object y)
        {
            return scala.math.Ordering.class.gt(this, x, y);
        }

        public boolean equiv(Object x, Object y)
        {
            return scala.math.Ordering.class.equiv(this, x, y);
        }

        public Object max(Object x, Object y)
        {
            return scala.math.Ordering.class.max(this, x, y);
        }

        public Object min(Object x, Object y)
        {
            return scala.math.Ordering.class.min(this, x, y);
        }

        public Ordering reverse()
        {
            return scala.math.Ordering.class.reverse(this);
        }

        public Ordering on(Function1 f)
        {
            return scala.math.Ordering.class.on(this, f);
        }

        public scala.math.Ordering.Ops mkOrderingOps(Object lhs)
        {
            return scala.math.Ordering.class.mkOrderingOps(this, lhs);
        }

        public int compare(Value x, Value y)
        {
            return x.compare(y);
        }

        private Object readResolve()
        {
            return $outer.ValueOrdering();
        }

        public volatile PartialOrdering reverse()
        {
            return reverse();
        }

        public volatile Option tryCompare(Object x, Object y)
        {
            return tryCompare(x, y);
        }

        public volatile int compare(Object x, Object y)
        {
            return compare((Value)x, (Value)y);
        }

        private final Enumeration $outer;

        public ValueOrdering.()
        {
            if(Enumeration.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Enumeration.this;
                super();
                scala.math.PartialOrdering.class.$init$(this);
                scala.math.Ordering.class.$init$(this);
                return;
            }
        }
    }


    private ValueOrdering. ValueOrdering$lzycompute()
    {
        Enumeration enumeration = this;
        JVM INSTR monitorenter ;
        if(ValueOrdering$module == null)
            ValueOrdering$module = new ValueOrdering.();
        this;
        JVM INSTR monitorexit ;
        return ValueOrdering$module;
        enumeration;
        JVM INSTR monitorexit ;
        throw ;
    }

    private ValueSet. ValueSet$lzycompute()
    {
        Enumeration enumeration = this;
        JVM INSTR monitorenter ;
        if(ValueSet$module == null)
            ValueSet$module = new ValueSet.();
        this;
        JVM INSTR monitorexit ;
        return ValueSet$module;
        enumeration;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Object readResolve()
    {
        return getClass().getField(NameTransformer$.MODULE$.MODULE_INSTANCE_NAME()).get(null);
    }

    public String toString()
    {
        String s = getClass().getName();
        Predef$ predef$ = Predef$.MODULE$;
        String s1 = (new StringOps(s)).stripSuffix(NameTransformer$.MODULE$.MODULE_SUFFIX_STRING());
        Predef$ predef$1 = Predef$.MODULE$;
        return (String)Predef$.MODULE$.refArrayOps((Object[])((String)Predef$.MODULE$.refArrayOps((Object[])(new StringOps(s1)).split('.')).last()).split(Pattern.quote(NameTransformer$.MODULE$.NAME_JOIN_STRING()))).last();
    }

    public Map scala$Enumeration$$vmap()
    {
        return scala$Enumeration$$vmap;
    }

    private ValueSet vset()
    {
        return vset;
    }

    private void vset_$eq(ValueSet x$1)
    {
        vset = x$1;
    }

    private boolean scala$Enumeration$$vsetDefined()
    {
        return scala$Enumeration$$vsetDefined;
    }

    public void scala$Enumeration$$vsetDefined_$eq(boolean x$1)
    {
        scala$Enumeration$$vsetDefined = x$1;
    }

    public Map scala$Enumeration$$nmap()
    {
        return scala$Enumeration$$nmap;
    }

    public ValueSet values()
    {
        if(!scala$Enumeration$$vsetDefined())
        {
            vset_$eq((ValueSet)((Builder)ValueSet().newBuilder().$plus$plus$eq(scala$Enumeration$$vmap().values())).result());
            scala$Enumeration$$vsetDefined_$eq(true);
        }
        return vset();
    }

    public int nextId()
    {
        return nextId;
    }

    public void nextId_$eq(int x$1)
    {
        nextId = x$1;
    }

    public Iterator nextName()
    {
        return nextName;
    }

    public void nextName_$eq(Iterator x$1)
    {
        nextName = x$1;
    }

    public String scala$Enumeration$$nextNameOrNull()
    {
        return nextName() == null || !nextName().hasNext() ? null : (String)nextName().next();
    }

    public int scala$Enumeration$$topId()
    {
        return scala$Enumeration$$topId;
    }

    public void scala$Enumeration$$topId_$eq(int x$1)
    {
        scala$Enumeration$$topId = x$1;
    }

    public int scala$Enumeration$$bottomId()
    {
        return scala$Enumeration$$bottomId;
    }

    public void scala$Enumeration$$bottomId_$eq(int x$1)
    {
        scala$Enumeration$$bottomId = x$1;
    }

    public final int maxId()
    {
        return scala$Enumeration$$topId();
    }

    public final Value apply(int x)
    {
        return (Value)scala$Enumeration$$vmap().apply(BoxesRunTime.boxToInteger(x));
    }

    public final Value withName(String s)
    {
        return (Value)values().find(new Serializable(s) {

            public final boolean apply(Value x$1)
            {
                String s1;
                String s2 = x$1.toString();
                s2;
                s2;
                s1 = s$1;
                JVM INSTR ifnonnull 21;
                   goto _L1 _L2
_L1:
                JVM INSTR pop ;
                if(s1 == null) goto _L4; else goto _L3
_L2:
                s1;
                equals();
                JVM INSTR ifeq 32;
                   goto _L4 _L3
_L4:
                true;
                  goto _L5
_L3:
                false;
_L5:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Value)v1));
            }

            public static final long serialVersionUID = 0L;
            private final String s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
        }
).get();
    }

    public final Value Value()
    {
        return Value(nextId());
    }

    public final Value Value(int i)
    {
        return Value(i, scala$Enumeration$$nextNameOrNull());
    }

    public final Value Value(String name)
    {
        return Value(nextId(), name);
    }

    public final Value Value(int i, String name)
    {
        return new Val(i, name);
    }

    public void scala$Enumeration$$populateNameMap()
    {
        Field fields[] = getClass().getDeclaredFields();
        Method methods[] = (Method[])Predef$.MODULE$.refArrayOps((Object[])getClass().getMethods()).filter(new Serializable(fields) {

            public final boolean apply(Method m)
            {
                if(!Predef$.MODULE$.refArrayOps((Object[])m.getParameterTypes()).isEmpty() || !scala/Enumeration$Value.isAssignableFrom(m.getReturnType())) goto _L2; else goto _L1
_L1:
                Class class1 = m.getDeclaringClass();
                class1;
                if(class1 != null) goto _L4; else goto _L3
_L3:
                JVM INSTR pop ;
                if(scala/Enumeration == null) goto _L2; else goto _L5
_L4:
                scala/Enumeration;
                equals();
                JVM INSTR ifne 77;
                   goto _L5 _L2
_L5:
                if(!$outer.scala$Enumeration$$isValDef$1(m, fields$1)) goto _L2; else goto _L6
_L6:
                true;
                  goto _L7
_L2:
                false;
_L7:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Method)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Enumeration $outer;
            private final Field fields$1[];

            public 
            {
                if(Enumeration.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Enumeration.this;
                    this.fields$1 = fields$1;
                    super();
                    return;
                }
            }
        }
);
        Predef$.MODULE$.refArrayOps((Object[])methods).foreach(new Serializable() {

            public final Object apply(Method m)
            {
                String name = m.getName();
                Value value = (Value)m.invoke($outer, new Object[0]);
                int id;
                return value.outerEnum() != $outer ? BoxedUnit.UNIT : $outer.scala$Enumeration$$nmap().$plus$eq(new Tuple2(BoxesRunTime.boxToInteger(id = BoxesRunTime.unboxToInt(scala/Enumeration$Val.getMethod("id", new Class[0]).invoke(value, new Object[0]))), name));
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Method)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Enumeration $outer;

            public 
            {
                if(Enumeration.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Enumeration.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public synchronized String scala$Enumeration$$nameOf(int i)
    {
        return (String)scala$Enumeration$$nmap().getOrElse(BoxesRunTime.boxToInteger(i), new Serializable(i) {

            public final String apply()
            {
                $outer.scala$Enumeration$$populateNameMap();
                return (String)$outer.scala$Enumeration$$nmap().apply(BoxesRunTime.boxToInteger(i$1));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Enumeration $outer;
            private final int i$1;

            public 
            {
                if(Enumeration.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Enumeration.this;
                    this.i$1 = i$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public ValueOrdering. ValueOrdering()
    {
        return ValueOrdering$module != null ? ValueOrdering$module : ValueOrdering$lzycompute();
    }

    public ValueSet. ValueSet()
    {
        return ValueSet$module != null ? ValueSet$module : ValueSet$lzycompute();
    }

    public final boolean scala$Enumeration$$isValDef$1(Method m, Field fields$1[])
    {
        return Predef$.MODULE$.refArrayOps((Object[])fields$1).exists(new Serializable(m) {

            public final boolean apply(Field fd)
            {
                String s;
                String s1 = fd.getName();
                s1;
                s1;
                s = m$1.getName();
                JVM INSTR ifnonnull 24;
                   goto _L1 _L2
_L1:
                JVM INSTR pop ;
                if(s == null) goto _L4; else goto _L3
_L2:
                s;
                equals();
                JVM INSTR ifeq 66;
                   goto _L4 _L3
_L4:
                Class class1;
                Class class2 = fd.getType();
                class2;
                class2;
                class1 = m$1.getReturnType();
                JVM INSTR ifnonnull 55;
                   goto _L5 _L6
_L5:
                JVM INSTR pop ;
                if(class1 == null) goto _L7; else goto _L3
_L6:
                class1;
                equals();
                JVM INSTR ifeq 66;
                   goto _L7 _L3
_L7:
                true;
                  goto _L8
_L3:
                false;
_L8:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Field)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Method m$1;

            public 
            {
                this.m$1 = m$1;
                super();
            }
        }
);
    }

    public Enumeration(int initial)
    {
        scala$Enumeration$$vmap = new HashMap();
        vset = null;
        scala$Enumeration$$vsetDefined = false;
        scala$Enumeration$$nmap = new HashMap();
        nextId = initial;
        scala$Enumeration$$topId = initial;
        scala$Enumeration$$bottomId = initial >= 0 ? 0 : initial;
    }

    public Enumeration()
    {
        this(0);
    }

    /**
     * @deprecated Method Enumeration is deprecated
     */

    public Enumeration(int initial, Seq names)
    {
        this(initial);
        nextName_$eq(names.iterator());
    }

    /**
     * @deprecated Method Enumeration is deprecated
     */

    public Enumeration(Seq names)
    {
        this(0, names);
    }

    public static final long serialVersionUID = 0x75a0cddd980e598eL;
    private final Map scala$Enumeration$$vmap;
    private transient ValueSet vset;
    private volatile transient boolean scala$Enumeration$$vsetDefined;
    private final Map scala$Enumeration$$nmap;
    private int nextId;
    private Iterator nextName;
    private int scala$Enumeration$$topId;
    private int scala$Enumeration$$bottomId;
    private volatile ValueOrdering. ValueOrdering$module;
    private volatile ValueSet. ValueSet$module;
}
