// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.GenMap;
import scala.collection.Map;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.GenMapFactory;
import scala.collection.generic.ImmutableMapFactory;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.immutable:
//            Map

public final class Map$ extends ImmutableMapFactory
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public scala.collection.immutable.Map empty()
    {
        return Map.EmptyMap..MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private Map$()
    {
    }

    public static final Map$ MODULE$ = this;

    static 
    {
        new Map$();
    }

    // Unreferenced inner class scala/collection/immutable/Map$$anonfun$withDefaultValue$1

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
