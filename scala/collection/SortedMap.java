// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMap.scala

package scala.collection;

import scala.Serializable;
import scala.Tuple2;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.SortedMapFactory;
import scala.collection.mutable.Builder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            Map, SortedMapLike, SortedMap$

public interface SortedMap
    extends Map, SortedMapLike
{
    public static interface Default
        extends SortedMap
    {

        public abstract SortedMap $plus(Tuple2 tuple2);

        public abstract SortedMap $minus(Object obj);

        // Unreferenced inner class scala/collection/SortedMap$Default$$anonfun$$minus$1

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


        // Unreferenced inner class scala/collection/SortedMap$Default$$anonfun$$minus$2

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

    public static abstract class Default.class
    {

        public static SortedMap $plus(Default $this, Tuple2 kv)
        {
            Builder b = SortedMap$.MODULE$.newBuilder($this.ordering());
            b.$plus$plus$eq($this);
            b.$plus$eq(new Tuple2(kv._1(), kv._2()));
            return (SortedMap)b.result();
        }

        public static SortedMap $minus(Default $this, Object key)
        {
            Builder b = $this.newBuilder();
            $this.withFilter($this. new Serializable(key)         public class .anonfun..minus._cls1 extends AbstractFunction1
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
).foreach($this. new Serializable(b)         public class .anonfun..minus._cls2 extends AbstractFunction1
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
);
            return (SortedMap)b.result();
        }

        public static void $init$(Default default1)
        {
        }
    }


    public abstract SortedMap empty();

    public abstract Builder newBuilder();
}
