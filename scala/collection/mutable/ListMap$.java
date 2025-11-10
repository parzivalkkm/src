// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListMap.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.Tuple2;
import scala.collection.GenMap;
import scala.collection.Map;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            ListMap

public final class ListMap$ extends MutableMapFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public ListMap empty()
    {
        return new ListMap();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private ListMap$()
    {
    }

    public static final ListMap$ MODULE$ = this;

    static 
    {
        new ListMap$();
    }

    // Unreferenced inner class scala/collection/mutable/ListMap$$anonfun$get$1

/* anonymous class */
    public class anonfun.get._cls1 extends AbstractFunction1
        implements Serializable
    {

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

}
