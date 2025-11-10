// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsTraversableOnce.scala

package scala.collection.generic;

import scala.*;
import scala.collection.immutable.StringOps;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.generic:
//            IsTraversableOnce$

public interface IsTraversableOnce
{

    public abstract Function1 conversion();

    // Unreferenced inner class scala/collection/generic/IsTraversableOnce$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements IsTraversableOnce
    {

        public Function1 conversion()
        {
            return conversion;
        }

        private final Function1 conversion;

            public 
            {
                Serializable serializable = new Serializable() {

                    public final String apply(String x)
                    {
                        Predef$ predef$1 = Predef$.MODULE$;
                        return x;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return new StringOps(apply((String)v1));
                    }

                    public static final long serialVersionUID = 0L;

                }
;
                Predef$ predef$ = Predef$.MODULE$;
                conversion = (Function1)serializable;
            }
    }


    // Unreferenced inner class scala/collection/generic/IsTraversableOnce$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements IsTraversableOnce
    {

        public Function1 conversion()
        {
            return conversion;
        }

        private final Function1 conversion;

            public 
            {
                conversion = conv$1;
            }
    }

}
