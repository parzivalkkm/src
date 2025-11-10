// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqProxyLike.scala

package scala.collection;

import scala.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.immutable.Range;
import scala.math.Ordering;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection:
//            SeqLike, IterableProxyLike, Seq, Iterator, 
//            GenSeq, SeqView

public interface SeqProxyLike
    extends SeqLike, IterableProxyLike
{

    public abstract int size();

    public abstract Seq toSeq();

    public abstract int length();

    public abstract Object apply(int i);

    public abstract int lengthCompare(int i);

    public abstract boolean isDefinedAt(int i);

    public abstract int segmentLength(Function1 function1, int i);

    public abstract int prefixLength(Function1 function1);

    public abstract int indexWhere(Function1 function1);

    public abstract int indexWhere(Function1 function1, int i);

    public abstract int indexOf(Object obj);

    public abstract int indexOf(Object obj, int i);

    public abstract int lastIndexOf(Object obj);

    public abstract int lastIndexOf(Object obj, int i);

    public abstract int lastIndexWhere(Function1 function1);

    public abstract int lastIndexWhere(Function1 function1, int i);

    public abstract Seq reverse();

    public abstract Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Iterator reverseIterator();

    public abstract boolean startsWith(GenSeq genseq, int i);

    public abstract boolean startsWith(GenSeq genseq);

    public abstract boolean endsWith(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq);

    public abstract int indexOfSlice(GenSeq genseq, int i);

    public abstract int lastIndexOfSlice(GenSeq genseq);

    public abstract int lastIndexOfSlice(GenSeq genseq, int i);

    public abstract boolean containsSlice(GenSeq genseq);

    public abstract boolean contains(Object obj);

    public abstract Object union(GenSeq genseq, CanBuildFrom canbuildfrom);

    public abstract Seq diff(GenSeq genseq);

    public abstract Seq intersect(GenSeq genseq);

    public abstract Seq distinct();

    public abstract Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom);

    public abstract Object updated(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $plus$colon(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $colon$plus(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object padTo(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    public abstract Seq sortWith(Function2 function2);

    public abstract Seq sortBy(Function1 function1, Ordering ordering);

    public abstract Seq sorted(Ordering ordering);

    public abstract Range indices();

    public abstract SeqView view();

    public abstract SeqView view(int i, int j);

    // Unreferenced inner class scala/collection/SeqProxyLike$$anonfun$lastIndexOf$1

/* anonymous class */
    public class .anonfun.lastIndexOf._cls1 extends AbstractFunction1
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

}
