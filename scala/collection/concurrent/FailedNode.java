// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.LowPriorityImplicits;
import scala.Predef$;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.Nothing$;

// Referenced classes of package scala.collection.concurrent:
//            MainNode

public final class FailedNode extends MainNode
{

    public Nothing$ string(int lev)
    {
        throw new UnsupportedOperationException();
    }

    public int cachedSize(Object ct)
    {
        throw new UnsupportedOperationException();
    }

    public String toString()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("FailedNode(%s)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            p
        }))));
    }

    public volatile String string(int x$1)
    {
        throw string(x$1);
    }

    public FailedNode(MainNode p)
    {
        this.p = p;
        super();
        WRITE_PREV(p);
    }

    private final MainNode p;
}
