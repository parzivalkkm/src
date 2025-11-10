// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.*;
import scala.collection.Iterator;
import scala.collection.TraversableOnce;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.collection.concurrent:
//            MainNode, TNode, TrieMap

public final class LNode extends MainNode
{

    public final ListMap listmap()
    {
        return listmap;
    }

    public LNode inserted(Object k, Object v)
    {
        return new LNode(listmap().$plus(new Tuple2(k, v)));
    }

    public MainNode removed(Object k, TrieMap ct)
    {
        ListMap updmap = listmap().$minus(k);
        if(updmap.size() <= 1) goto _L2; else goto _L1
_L1:
        new LNode(updmap);
          goto _L3
_L2:
        Tuple2 tuple2_1 = (Tuple2)updmap.iterator().next();
        if(tuple2_1 == null) goto _L5; else goto _L4
_L4:
        Object v;
        Object k;
        Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
        k = tuple2._1();
        v = tuple2._2();
        new TNode(k, v, ct.computeHash(k));
_L3:
        return;
_L5:
        throw new MatchError(tuple2_1);
    }

    public Option get(Object k)
    {
        return listmap().get(k);
    }

    public int cachedSize(Object ct)
    {
        return listmap().size();
    }

    public String string(int lev)
    {
        Predef$ predef$ = Predef$.MODULE$;
        Predef$ predef$1 = Predef$.MODULE$;
        return (new StringBuilder()).append((new StringOps(" ")).$times(lev)).append((new StringOps("LNode(%s)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            listmap().mkString(", ")
        }))))).toString();
    }

    public LNode(ListMap listmap)
    {
        this.listmap = listmap;
        super();
    }

    public LNode(Object k, Object v)
    {
        Tuple2 atuple2[] = new Tuple2[1];
        Predef$ predef$ = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(k, v);
        this((ListMap)ListMap$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])atuple2)));
    }

    public LNode(Object k1, Object v1, Object k2, Object v2)
    {
        this;
        ListMap$.MODULE$;
        Predef$.MODULE$;
        Tuple2 atuple2[] = new Tuple2[2];
        atuple2;
        Predef$ predef$ = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
        atuple2[0] = new Tuple2(k1, v1);
        atuple2;
_L3:
        1;
        if(false) goto _L2; else goto _L1
_L1:
        break MISSING_BLOCK_LABEL_45;
_L2:
        Predef$ predef$1 = Predef$.MODULE$;
        scala.Predef.ArrowAssoc. 2 = scala.Predef.ArrowAssoc..MODULE$;
          goto _L3
        new Tuple2(k2, v2);
        JVM INSTR aastore ;
        (Object[]);
        wrapRefArray();
        apply();
        (ListMap);
        LNode();
    }

    private final ListMap listmap;
}
