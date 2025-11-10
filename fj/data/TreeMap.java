// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeMap.java

package fj.data;

import fj.F;
import fj.F1Functions;
import fj.Function;
import fj.Ord;
import fj.P;
import fj.P2;
import fj.P3;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

// Referenced classes of package fj.data:
//            Set, Option, IterableW, List, 
//            Stream

public final class TreeMap
    implements Iterable
{

    private TreeMap(fj.data.Set tree)
    {
        this.tree = tree;
    }

    private static Ord ord(Ord keyOrd)
    {
        return keyOrd.comap(P2.__1());
    }

    public static TreeMap empty(Ord keyOrd)
    {
        return new TreeMap(Set.empty(ord(keyOrd)));
    }

    public Option get(Object k)
    {
        Option x = (Option)tree.split(P.p(k, Option.none()))._2();
        return x.bind(P2.__2());
    }

    public TreeMap set(Object k, Object v)
    {
        return new TreeMap(tree.insert(P.p(k, Option.some(v))));
    }

    public TreeMap delete(Object k)
    {
        return new TreeMap(tree.delete(P.p(k, Option.none())));
    }

    public int size()
    {
        return tree.size();
    }

    public boolean isEmpty()
    {
        return tree.isEmpty();
    }

    public List values()
    {
        return List.iterableList(IterableW.join(tree.toList().map(Function.compose(IterableW.wrap(), P2.__2()))));
    }

    public List keys()
    {
        return tree.toList().map(P2.__1());
    }

    public boolean contains(Object k)
    {
        return tree.member(P.p(k, Option.none()));
    }

    public Iterator iterator()
    {
        return IterableW.join(tree.toStream().map(P2.map2_(IterableW.wrap())).map(P2.tuple(Function.compose(IterableW.map(), P.p2())))).iterator();
    }

    public Map toMutableMap()
    {
        Map m = new java.util.TreeMap();
        P2 e;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); m.put(e._1(), e._2()))
            e = (P2)iterator1.next();

        return m;
    }

    public static TreeMap fromMutableMap(Ord ord, Map m)
    {
        TreeMap t = empty(ord);
        for(Iterator iterator1 = m.entrySet().iterator(); iterator1.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator1.next();
            t = t.set(e.getKey(), e.getValue());
        }

        return t;
    }

    public F get()
    {
        return new F() {

            public Option f(Object k)
            {
                return get(k);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final TreeMap this$0;

            
            {
                this.this$0 = TreeMap.this;
                super();
            }
        }
;
    }

    public P2 update(Object k, F f)
    {
        P2 up = tree.update(P.p(k, Option.none()), P2.map2_((F)Option.map().f(f)));
        return P.p(up._1(), new TreeMap((fj.data.Set)up._2()));
    }

    public TreeMap update(Object k, F f, Object v)
    {
        P2 up = update(k, f);
        return ((Boolean)up._1()).booleanValue() ? (TreeMap)up._2() : set(k, v);
    }

    public P3 split(Object k)
    {
        F getSome = F1Functions.mapSet(F1Functions.o(Option.fromSome(), P2.__2()), tree.ord().comap(F1Functions.o((F)P.p2().f(k), Option.some_())));
        return tree.split(P.p(k, Option.none())).map1(getSome).map3(getSome).map2(F1Functions.o(Option.join(), F1Functions.mapOption(P2.__2())));
    }

    public TreeMap map(F f)
    {
        F g = P2.map2_(F1Functions.mapOption(f));
        F coord = (F)Function.flip(P.p2()).f(Option.none());
        Ord o = tree.ord().comap(coord);
        return new TreeMap(tree.map(ord(o), g));
    }

    private final fj.data.Set tree;
}
