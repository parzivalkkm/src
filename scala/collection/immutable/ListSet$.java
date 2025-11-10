// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListSet.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.immutable:
//            ListSet

public final class ListSet$ extends ImmutableSetFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public ListSet empty()
    {
        return ListSet.EmptyListSet..MODULE$;
    }

    public Builder newBuilder()
    {
        return new ListSet.ListSetBuilder();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private ListSet$()
    {
    }

    public static final ListSet$ MODULE$ = this;

    static 
    {
        new ListSet$();
    }

    // Unreferenced inner class scala/collection/immutable/ListSet$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private ListSet that()
        {
            return that;
        }

        private void that_$eq(ListSet x$1)
        {
            that = x$1;
        }

        public boolean hasNext()
        {
            return that().nonEmpty();
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Object res;
            res = that().head();
            that_$eq(that().tail());
            res;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private ListSet that;

            public 
            {
                that = $outer;
            }
    }

}
