// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.concurrent:
//            MainNode, KVNode, SNode

public final class TNode extends MainNode
    implements KVNode
{

    public final Object k()
    {
        return k;
    }

    public final Object v()
    {
        return v;
    }

    public final int hc()
    {
        return hc;
    }

    public final TNode copy()
    {
        return new TNode(k(), v(), hc());
    }

    public final TNode copyTombed()
    {
        return new TNode(k(), v(), hc());
    }

    public final SNode copyUntombed()
    {
        return new SNode(k(), v(), hc());
    }

    public final Tuple2 kvPair()
    {
        return new Tuple2(k(), v());
    }

    public final int cachedSize(Object ct)
    {
        return 1;
    }

    public final String string(int lev)
    {
        Predef$ predef$ = Predef$.MODULE$;
        Predef$ predef$1 = Predef$.MODULE$;
        return (new StringBuilder()).append((new StringOps("  ")).$times(lev)).append((new StringOps("TNode(%s, %s, %x, !)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            k(), v(), BoxesRunTime.boxToInteger(hc())
        }))))).toString();
    }

    public TNode(Object k, Object v, int hc)
    {
        this.k = k;
        this.v = v;
        this.hc = hc;
        super();
    }

    private final Object k;
    private final Object v;
    private final int hc;
}
