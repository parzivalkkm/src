// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSeqLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            GenIterableLike, Seq, GenSeq

public interface GenSeqLike
    extends GenIterableLike, Equals
{

    public abstract Seq seq();

    public abstract Object apply(int i);

    public abstract int length();

    public abstract boolean isDefinedAt(int i);

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int prefixLength(Function1 function1);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int indexWhere(Function1 function1);

    public abstract int indexOf(Object obj);

    public abstract int indexOf(Object obj, int i);

    public abstract int lastIndexOf(Object obj);

    public abstract int lastIndexOf(Object obj, int i);

    public abstract int lastIndexWhere(Function1 function1);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract Object reverse();

    public abstract Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract boolean startsWith(GenSeq genseq);

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean endsWith(GenSeq genseq);

    public abstract Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom);

    public abstract Object updated(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $plus$colon(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $colon$plus(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object padTo(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    public abstract GenSeq toSeq();

    public abstract Object union(GenSeq genseq, CanBuildFrom canbuildfrom);

    public abstract Object diff(GenSeq genseq);

    public abstract Object intersect(GenSeq genseq);

    public abstract Object distinct();

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    // Unreferenced inner class scala/collection/GenSeqLike$$anonfun$indexOf$1

/* anonymous class */
    public class .anonfun.indexOf._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$1)
        {
            Object obj;
            return (obj = elem$1) != x$1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, x$1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, x$1) : !obj.equals(x$1) : true : false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/GenSeqLike$$anonfun$lastIndexOf$1

/* anonymous class */
    public class .anonfun.lastIndexOf._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$2)
        {
            Object obj;
            return (obj = elem$2) != x$2 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, x$2) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, x$2) : !obj.equals(x$2) : true : false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Object elem$2;

            public 
            {
                this.elem$2 = elem$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/GenSeqLike$$anonfun$lastIndexOf$2

/* anonymous class */
    public class .anonfun.lastIndexOf._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$3)
        {
            Object obj;
            return (obj = elem$3) != x$3 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, x$3) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, x$3) : !obj.equals(x$3) : true : false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Object elem$3;

            public 
            {
                this.elem$3 = elem$3;
                super();
            }
    }

}
