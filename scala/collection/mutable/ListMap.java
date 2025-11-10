// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListMap.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractMap, ListMap$, MapLike, Map, 
//            Builder

public class ListMap extends AbstractMap
    implements Serializable
{

    public static CanBuildFrom canBuildFrom()
    {
        return ListMap$.MODULE$.canBuildFrom();
    }

    public ListMap empty()
    {
        return ListMap$.MODULE$.empty();
    }

    private List elems()
    {
        return elems;
    }

    private void elems_$eq(List x$1)
    {
        elems = x$1;
    }

    private int siz()
    {
        return siz;
    }

    private void siz_$eq(int x$1)
    {
        siz = x$1;
    }

    public Option get(Object key)
    {
        Option option;
        return ((Option) ((option = elems().find(new Serializable(key) {

            public final boolean apply(Tuple2 x$1)
            {
                Object obj;
                Object obj1;
                Object obj2 = x$1._1();
                obj1 = key$1;
                obj = obj2;
                return obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false;
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Object key$1;

            public 
            {
                this.key$1 = key$1;
                super();
            }
        }
)).isEmpty() ? None$.MODULE$ : new Some(((Tuple2)option.get())._2())));
    }

    public Iterator iterator()
    {
        return elems().iterator();
    }

    public ListMap $plus$eq(Tuple2 kv)
    {
        elems_$eq(remove(kv._1(), elems(), Nil$.MODULE$));
        elems_$eq(elems().$colon$colon(kv));
        siz_$eq(siz() + 1);
        return this;
    }

    public ListMap $minus$eq(Object key)
    {
        elems_$eq(remove(key, elems(), Nil$.MODULE$));
        return this;
    }

    private List remove(Object key, List elems, List acc)
    {
_L7:
        if(!elems.isEmpty()) goto _L2; else goto _L1
_L1:
        acc;
          goto _L3
_L2:
        Object obj;
        if((obj = ((Tuple2)elems.head())._1()) != key ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, key) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, key) : !obj.equals(key) : true : false) goto _L5; else goto _L4
_L4:
        siz_$eq(siz() - 1);
        ((List)elems.tail()).$colon$colon$colon(acc);
_L3:
        return;
_L5:
        Tuple2 tuple2 = (Tuple2)elems.head();
        acc = acc.$colon$colon(tuple2);
        elems = (List)elems.tail();
        if(true) goto _L7; else goto _L6
_L6:
    }

    public void clear()
    {
        elems_$eq(Nil$.MODULE$);
        siz_$eq(0);
    }

    public int size()
    {
        return siz();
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

    public volatile Object clone()
    {
        return clone();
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

    public ListMap()
    {
        elems = Nil$.MODULE$;
        siz = 0;
    }

    private List elems;
    private int siz;
}
