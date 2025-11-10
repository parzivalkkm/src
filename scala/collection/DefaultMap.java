// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMap.scala

package scala.collection;

import scala.Serializable;
import scala.Tuple2;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            Map

public interface DefaultMap
    extends Map
{

    public abstract Map $plus(Tuple2 tuple2);

    public abstract Map $minus(Object obj);

    // Unreferenced inner class scala/collection/DefaultMap$$anonfun$$minus$1

/* anonymous class */
    public class .anonfun..minus._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 x$1)
        {
            Object obj1 = x$1._1();
            Object obj = key$1;
            return key$1 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false;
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
