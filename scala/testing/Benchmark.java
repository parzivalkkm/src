// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Benchmark.scala

package scala.testing;

import scala.Serializable;
import scala.collection.immutable.List;
import scala.compat.Platform$;
import scala.runtime.BoxesRunTime;

/**
 * @deprecated Interface Benchmark is deprecated
 */

public interface Benchmark
{

    public abstract void run();

    public abstract int multiplier();

    public abstract void multiplier_$eq(int i);

    public abstract List runBenchmark(int i);

    public abstract void setUp();

    public abstract void tearDown();

    public abstract String prefix();

    public abstract void main(String args[]);

    // Unreferenced inner class scala/testing/Benchmark$$anonfun$runBenchmark$1

/* anonymous class */
    public class .anonfun.runBenchmark._cls1 extends scala.runtime.AbstractFunction1.mcJI.sp
        implements Serializable
    {

        public final long apply(int i)
        {
            return apply$mcJI$sp(i);
        }

        public long apply$mcJI$sp(int i)
        {
            $outer.setUp();
            Platform$ platform$ = Platform$.MODULE$;
            long startTime = System.currentTimeMillis();
            for(int i = 0; i < $outer.multiplier(); i++)
                $outer.run();

            Platform$ platform$1 = Platform$.MODULE$;
            long stopTime = System.currentTimeMillis();
            $outer.tearDown();
            Platform$ platform$2 = Platform$.MODULE$;
            System.gc();
            return stopTime - startTime;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToLong(apply(BoxesRunTime.unboxToInt(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final Benchmark $outer;

            public 
            {
                if(Benchmark.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Benchmark.this;
                    super();
                    return;
                }
            }
    }

}
