// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMap.scala

package scala.collection.parallel.immutable;

import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.ParMapFactory;
import scala.collection.parallel.Combiner;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.parallel.immutable:
//            ParHashMap, HashMapCombiner$, ParMap

public final class ParMap$ extends ParMapFactory
{

    public ParMap empty()
    {
        return new ParHashMap();
    }

    public Combiner newCombiner()
    {
        return HashMapCombiner$.MODULE$.apply();
    }

    public CanCombineFrom canBuildFrom()
    {
        return new scala.collection.generic.ParMapFactory.CanCombineFromMap(this);
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    private ParMap$()
    {
    }

    public static final ParMap$ MODULE$ = this;

    static 
    {
        new ParMap$();
    }

    // Unreferenced inner class scala/collection/parallel/immutable/ParMap$$anonfun$withDefaultValue$1

/* anonymous class */
    public class anonfun.withDefaultValue._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Object x)
        {
            return d$2;
        }

        public static final long serialVersionUID = 0L;
        private final Object d$2;

            public 
            {
                this.d$2 = d$2;
                super();
            }
    }

}
