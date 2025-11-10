// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple2Zipped.scala

package scala.runtime;

import scala.*;
import scala.collection.AbstractTraversable;

// Referenced classes of package scala.runtime:
//            ZippedTraversable2$

public interface ZippedTraversable2
{

    public abstract void foreach(Function2 function2);

    // Unreferenced inner class scala/runtime/ZippedTraversable2$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends AbstractTraversable
    {

        public void foreach(Function1 f)
        {
            Function$ function$ = Function$.MODULE$;
            zz$1.foreach(new scala.Function..anonfun.untupled._cls1(f));
        }

        private final ZippedTraversable2 zz$1;

            public 
            {
                this.zz$1 = zz$1;
                super();
            }
    }

}
