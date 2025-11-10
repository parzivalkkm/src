// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashSet.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.GenTraversable;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.mutable:
//            HashSet

public final class HashSet$ extends MutableSetFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public HashSet empty()
    {
        return new HashSet();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private HashSet$()
    {
    }

    public static final HashSet$ MODULE$ = this;

    static 
    {
        new HashSet$();
    }

    // Unreferenced inner class scala/collection/mutable/HashSet$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object obj)
        {
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }

}
