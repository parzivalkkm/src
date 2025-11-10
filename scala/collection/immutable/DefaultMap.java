// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMap.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.Tuple2;
import scala.collection.mutable.Builder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            Map

public interface DefaultMap
    extends Map
{

    public abstract Map $plus(Tuple2 tuple2);

    public abstract Map $minus(Object obj);

    // Unreferenced inner class scala/collection/immutable/DefaultMap$$anonfun$$minus$1

/* anonymous class */
    public class .anonfun..minus._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 kv)
        {
            Object obj;
            Object obj1;
            Object obj2 = kv._1();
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


    // Unreferenced inner class scala/collection/immutable/DefaultMap$$anonfun$$minus$2

/* anonymous class */
    public class .anonfun..minus._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Builder apply(Tuple2 kv)
        {
            return b$1.$plus$eq(kv);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Builder b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
    }

}
