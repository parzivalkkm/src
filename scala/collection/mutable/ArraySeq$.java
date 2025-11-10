// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArraySeq.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.TraversableOnce;
import scala.collection.generic.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            ArrayBuffer, Builder, ArraySeq, ResizableArray

public final class ArraySeq$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return (new ArrayBuffer()).mapResult(new Serializable() {

            public final ArraySeq apply(ArrayBuffer buf)
            {
                ArraySeq result = new ArraySeq(buf.length());
                buf.copyToArray(((Object) (result.array())), 0);
                return result;
            }

            public final volatile Object apply(Object v1)
            {
                return apply((ArrayBuffer)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ArraySeq$()
    {
    }

    public static final ArraySeq$ MODULE$ = this;

    static 
    {
        new ArraySeq$();
    }

    // Unreferenced inner class scala/collection/mutable/ArraySeq$$anon$1

/* anonymous class */
    public class anon._cls1 extends ArraySeq
    {

        public Object[] array()
        {
            return array;
        }

        private final Object array[];

            public 
            {
                array = cloned$1;
            }
    }

}
