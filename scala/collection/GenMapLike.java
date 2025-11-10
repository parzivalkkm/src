// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenMapLike.scala

package scala.collection;

import scala.*;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            GenIterableLike, Map, GenMap, GenSet, 
//            GenIterable, Iterator

public interface GenMapLike
    extends GenIterableLike, Equals
{

    public abstract Object _mthdefault(Object obj);

    public abstract Option get(Object obj);

    public abstract Object apply(Object obj);

    public abstract Map seq();

    public abstract GenMap $plus(Tuple2 tuple2);

    public abstract Object $minus(Object obj);

    public abstract int hashCode();

    public abstract Object getOrElse(Object obj, Function0 function0);

    public abstract boolean contains(Object obj);

    public abstract boolean isDefinedAt(Object obj);

    public abstract GenSet keySet();

    public abstract GenIterable keys();

    public abstract GenIterable values();

    public abstract Iterator keysIterator();

    public abstract Iterator valuesIterator();

    public abstract GenMap filterKeys(Function1 function1);

    public abstract GenMap mapValues(Function1 function1);

    public abstract boolean equals(Object obj);

    // Unreferenced inner class scala/collection/GenMapLike$$anonfun$liftedTree1$1$1

/* anonymous class */
    public class .anonfun.liftedTree1._cls1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Tuple2 x0$1)
        {
            Object obj2;
label0:
            {
                boolean flag;
label1:
                {
                    if(x0$1 == null)
                        break label0;
                    Option option = x2$1.get(x0$1._1());
                    if(option instanceof Some)
                    {
                        Some some = (Some)option;
                        Object obj;
                        Object obj1;
                        obj2 = x0$1._2();
                        obj1 = some.x();
                        obj = obj2;
                        if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? BoxesRunTime.equalsCharObject((Character)obj, obj1) : obj.equals(obj1) : false : true)
                        {
                            flag = true;
                            break label1;
                        }
                    }
                    flag = false;
                }
                return flag;
            }
            throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
        }

        public static final long serialVersionUID = 0L;
        private final GenMap x2$1;

            public 
            {
                this.x2$1 = x2$1;
                super();
            }
    }

}
