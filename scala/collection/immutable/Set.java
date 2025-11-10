// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection.immutable;

import scala.Function1;
import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.Serializable;
import scala.collection.AbstractSet;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenSetLike;
import scala.collection.GenTraversable;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.Iterator$;
import scala.collection.SetLike;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.TraversableView;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericSetTemplate;
import scala.collection.generic.Subtractable;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParSet$;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Iterable, Set$, Traversable, HashSet

public interface Set
    extends scala.collection.immutable.Iterable, scala.collection.Set
{
    public static class Set1 extends AbstractSet
        implements Set, Serializable
    {

        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public Set toSet()
        {
            return class.toSet(this);
        }

        public Set seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int size()
        {
            return 1;
        }

        public boolean contains(Object elem)
        {
            Object obj = elem1;
            return elem != obj ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj) : !elem.equals(obj) : true : false;
        }

        public Set $plus(Object elem)
        {
            return ((Set) (contains(elem) ? this : new Set2(elem1, elem)));
        }

        public Set $minus(Object elem)
        {
            Object obj = elem1;
            return ((Set) ((elem != obj ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj) : !elem.equals(obj) : true : false) ? this : Set$.MODULE$.empty()));
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem1
            }))));
        }

        public void foreach(Function1 f)
        {
            f.apply(elem1);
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile scala.collection.Set empty()
        {
            return (scala.collection.Set)empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public static final long serialVersionUID = 0x111dddce32aad593L;
        private final Object elem1;

        public Set1(Object elem1)
        {
            this.elem1 = elem1;
            super();
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class Set2 extends AbstractSet
        implements Set, Serializable
    {

        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public Set toSet()
        {
            return class.toSet(this);
        }

        public Set seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int size()
        {
            return 2;
        }

        public boolean contains(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj) : elem.equals(obj) : false : true) goto _L2; else goto _L1
_L1:
            Object obj1 = elem2;
            if(elem != obj1 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj1) : !elem.equals(obj1) : true : false) goto _L3; else goto _L2
_L2:
            true;
              goto _L4
_L3:
            false;
_L4:
            return;
        }

        public Set $plus(Object elem)
        {
            return ((Set) (contains(elem) ? this : new Set3(elem1, elem2, elem)));
        }

        public Set $minus(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj) : !elem.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Set1(elem2);
              goto _L3
_L2:
            Object obj1 = elem2;
            (elem != obj1 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj1) : !elem.equals(obj1) : true : false) ? this : new Set1(elem1);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem1, elem2
            }))));
        }

        public void foreach(Function1 f)
        {
            f.apply(elem1);
            f.apply(elem2);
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile scala.collection.Set empty()
        {
            return (scala.collection.Set)empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public static final long serialVersionUID = 0xa695d36b19433574L;
        private final Object elem1;
        private final Object elem2;

        public Set2(Object elem1, Object elem2)
        {
            this.elem1 = elem1;
            this.elem2 = elem2;
            super();
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class Set3 extends AbstractSet
        implements Set, Serializable
    {

        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public Set toSet()
        {
            return class.toSet(this);
        }

        public Set seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int size()
        {
            return 3;
        }

        public boolean contains(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj) : elem.equals(obj) : false : true) goto _L2; else goto _L1
_L1:
            Object obj1 = elem2;
            if(elem != obj1 ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj1) : elem.equals(obj1) : false : true) goto _L2; else goto _L3
_L3:
            Object obj2 = elem3;
            if(elem != obj2 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj2) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj2) : !elem.equals(obj2) : true : false) goto _L4; else goto _L2
_L2:
            true;
              goto _L5
_L4:
            false;
_L5:
            return;
        }

        public Set $plus(Object elem)
        {
            return ((Set) (contains(elem) ? this : new Set4(elem1, elem2, elem3, elem)));
        }

        public Set $minus(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj) : !elem.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Set2(elem2, elem3);
              goto _L3
_L2:
            Object obj1 = elem2;
            if(elem != obj1 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj1) : !elem.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Set2(elem1, elem3);
              goto _L3
_L5:
            Object obj2 = elem3;
            (elem != obj2 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj2) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj2) : !elem.equals(obj2) : true : false) ? this : new Set2(elem1, elem2);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem1, elem2, elem3
            }))));
        }

        public void foreach(Function1 f)
        {
            f.apply(elem1);
            f.apply(elem2);
            f.apply(elem3);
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile scala.collection.Set empty()
        {
            return (scala.collection.Set)empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public static final long serialVersionUID = 0xce2cc93d39eb44a0L;
        private final Object elem1;
        private final Object elem2;
        private final Object elem3;

        public Set3(Object elem1, Object elem2, Object elem3)
        {
            this.elem1 = elem1;
            this.elem2 = elem2;
            this.elem3 = elem3;
            super();
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class Set4 extends AbstractSet
        implements Set, Serializable
    {
        private class class
        {

            public static GenericCompanion companion(Set $this)
            {
                return Set$.MODULE$;
            }

            public static Set toSet(Set $this)
            {
                return $this;
            }

            public static Set seq(Set $this)
            {
                return $this;
            }

            public static Combiner parCombiner(Set $this)
            {
                return ParSet$.MODULE$.newCombiner();
            }

            public static void $init$(Set set)
            {
            }
        }


        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public Set toSet()
        {
            return class.toSet(this);
        }

        public Set seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int size()
        {
            return 4;
        }

        public boolean contains(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj) : elem.equals(obj) : false : true) goto _L2; else goto _L1
_L1:
            Object obj1 = elem2;
            if(elem != obj1 ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj1) : elem.equals(obj1) : false : true) goto _L2; else goto _L3
_L3:
            Object obj2 = elem3;
            if(elem != obj2 ? elem != null ? (elem instanceof Number) ? BoxesRunTime.equalsNumObject((Number)elem, obj2) : (elem instanceof Character) ? BoxesRunTime.equalsCharObject((Character)elem, obj2) : elem.equals(obj2) : false : true) goto _L2; else goto _L4
_L4:
            Object obj3 = elem4;
            if(elem != obj3 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj3) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj3) : !elem.equals(obj3) : true : false) goto _L5; else goto _L2
_L2:
            true;
              goto _L6
_L5:
            false;
_L6:
            return;
        }

        public Set $plus(Object elem)
        {
            return ((Set) (contains(elem) ? this : (new HashSet()).$plus(elem1, elem2, Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem3, elem4, elem
            }))))));
        }

        public Set $minus(Object elem)
        {
            Object obj = elem1;
            if(elem != obj ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj) : !elem.equals(obj) : true : false) goto _L2; else goto _L1
_L1:
            new Set3(elem2, elem3, elem4);
              goto _L3
_L2:
            Object obj1 = elem2;
            if(elem != obj1 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj1) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj1) : !elem.equals(obj1) : true : false) goto _L5; else goto _L4
_L4:
            new Set3(elem1, elem3, elem4);
              goto _L3
_L5:
            Object obj2 = elem3;
            if(elem != obj2 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj2) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj2) : !elem.equals(obj2) : true : false) goto _L7; else goto _L6
_L6:
            new Set3(elem1, elem2, elem4);
              goto _L3
_L7:
            Object obj3 = elem4;
            (elem != obj3 ? elem != null ? (elem instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)elem, obj3) : (elem instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)elem, obj3) : !elem.equals(obj3) : true : false) ? this : new Set3(elem1, elem2, elem3);
_L3:
            return;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                elem1, elem2, elem3, elem4
            }))));
        }

        public void foreach(Function1 f)
        {
            f.apply(elem1);
            f.apply(elem2);
            f.apply(elem3);
            f.apply(elem4);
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile scala.collection.Set empty()
        {
            return (scala.collection.Set)empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public static final long serialVersionUID = 0xcdbaa6c4516de8b5L;
        private final Object elem1;
        private final Object elem2;
        private final Object elem3;
        private final Object elem4;

        public Set4(Object elem1, Object elem2, Object elem3, Object elem4)
        {
            this.elem1 = elem1;
            this.elem2 = elem2;
            this.elem3 = elem3;
            this.elem4 = elem4;
            super();
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            class..init.(this);
        }
    }

    public static class EmptySet. extends AbstractSet
        implements Set, Serializable
    {

        public GenericCompanion companion()
        {
            return class.companion(this);
        }

        public Set toSet()
        {
            return class.toSet(this);
        }

        public Set seq()
        {
            return class.seq(this);
        }

        public Combiner parCombiner()
        {
            return class.parCombiner(this);
        }

        public int size()
        {
            return 0;
        }

        public boolean contains(Object elem)
        {
            return false;
        }

        public Set $plus(Object elem)
        {
            return new Set1(elem);
        }

        public Set $minus(Object elem)
        {
            return this;
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.empty();
        }

        public void foreach(Function1 function1)
        {
        }

        private Object readResolve()
        {
            return MODULE$;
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

        public volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public volatile scala.collection.Set empty()
        {
            return (scala.collection.Set)empty();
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

        public volatile Object $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Subtractable $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile scala.collection.Set $minus(Object elem)
        {
            return $minus(elem);
        }

        public volatile Object $plus(Object elem)
        {
            return $plus(elem);
        }

        public volatile scala.collection.Set $plus(Object elem)
        {
            return $plus(elem);
        }

        public static final EmptySet. MODULE$ = this;

        static 
        {
            new EmptySet.();
        }

        public EmptySet.()
        {
            Traversable.class.$init$(this);
            Iterable.class.$init$(this);
            class..init.(this);
        }
    }


    public abstract GenericCompanion companion();

    public abstract Set toSet();

    public abstract Set seq();

    public abstract Combiner parCombiner();
}
