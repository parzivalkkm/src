// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMapAdaptor.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.immutable.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            AbstractMap, MapLike, Builder

public class ImmutableMapAdaptor extends AbstractMap
    implements Serializable
{

    public Map imap()
    {
        return imap;
    }

    public void imap_$eq(Map x$1)
    {
        imap = x$1;
    }

    public int size()
    {
        return imap().size();
    }

    public Option get(Object key)
    {
        return imap().get(key);
    }

    public boolean isEmpty()
    {
        return imap().isEmpty();
    }

    public Object apply(Object key)
    {
        return imap().apply(key);
    }

    public boolean contains(Object key)
    {
        return imap().contains(key);
    }

    public boolean isDefinedAt(Object key)
    {
        return imap().isDefinedAt(key);
    }

    public Set keySet()
    {
        return imap().keySet();
    }

    public Iterator keysIterator()
    {
        return imap().keysIterator();
    }

    public Iterable keys()
    {
        return imap().keys();
    }

    public Iterator valuesIterator()
    {
        return imap().valuesIterator();
    }

    public Iterable values()
    {
        return imap().values();
    }

    public Iterator iterator()
    {
        return imap().iterator();
    }

    public List toList()
    {
        return imap().toList();
    }

    public void update(Object key, Object value)
    {
        imap_$eq(imap().updated(key, value));
    }

    public ImmutableMapAdaptor $minus$eq(Object key)
    {
        imap_$eq((Map)imap().$minus(key));
        return this;
    }

    public ImmutableMapAdaptor $plus$eq(Tuple2 kv)
    {
        imap_$eq(imap().$plus(kv));
        return this;
    }

    public void clear()
    {
        imap_$eq(imap().empty());
    }

    public ImmutableMapAdaptor transform(Function2 f)
    {
        imap_$eq((Map)imap().transform(f, Map$.MODULE$.canBuildFrom()));
        return this;
    }

    public ImmutableMapAdaptor retain(Function2 p)
    {
        imap_$eq((Map)imap().filter(new Serializable(p) {

            public final boolean apply(Tuple2 xy)
            {
                return BoxesRunTime.unboxToBoolean(p$1.apply(xy._1(), xy._2()));
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
            }

            public static final long serialVersionUID = 0L;
            private final Function2 p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
        }
));
        return this;
    }

    public String toString()
    {
        return imap().toString();
    }

    public volatile MapLike retain(Function2 p)
    {
        return retain(p);
    }

    public volatile MapLike transform(Function2 f)
    {
        return transform(f);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq(elem);
    }

    public volatile MapLike $minus$eq(Object key)
    {
        return $minus$eq(key);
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

    public ImmutableMapAdaptor(Map imap)
    {
        this.imap = imap;
        super();
    }

    private Map imap;
}
