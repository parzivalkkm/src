// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OffsetPosition.scala

package scala.util.parsing.input;

import scala.*;
import scala.collection.mutable.ArrayBuffer;
import scala.runtime.*;

// Referenced classes of package scala.util.parsing.input:
//            OffsetPosition

public final class OffsetPosition$ extends AbstractFunction2
    implements Serializable
{

    public final String toString()
    {
        return "OffsetPosition";
    }

    public OffsetPosition apply(CharSequence source, int offset)
    {
        return new OffsetPosition(source, offset);
    }

    public Option unapply(OffsetPosition x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.source(), BoxesRunTime.boxToInteger(x$0.offset()))) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1, Object v2)
    {
        return apply((CharSequence)v1, BoxesRunTime.unboxToInt(v2));
    }

    private OffsetPosition$()
    {
    }

    public static final OffsetPosition$ MODULE$ = this;

    static 
    {
        new OffsetPosition$();
    }

    // Unreferenced inner class scala/util/parsing/input/OffsetPosition$$anonfun$index$1

/* anonymous class */
    public class anonfun.index._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(int i)
        {
            return $outer.source().charAt(i) != '\n' ? BoxedUnit.UNIT : ((ArrayBuffer)lineStarts$1.elem).$plus$eq(BoxesRunTime.boxToInteger(i + 1));
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        public final OffsetPosition $outer;
        public final ObjectRef lineStarts$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.lineStarts$1 = lineStarts$1;
                    super();
                    return;
                }
            }
    }

}
