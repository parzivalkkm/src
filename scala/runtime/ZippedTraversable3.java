// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple3Zipped.scala

package scala.runtime;

import scala.*;
import scala.collection.AbstractTraversable;

// Referenced classes of package scala.runtime:
//            ZippedTraversable3$

public interface ZippedTraversable3
{

    public abstract void foreach(Function3 function3);

    // Unreferenced inner class scala/runtime/ZippedTraversable3$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends AbstractTraversable
    {

        public void foreach(Function1 f)
        {
            Function$ function$ = Function$.MODULE$;
            zz$1.foreach(new scala.Function..anonfun.untupled._cls2(f));
        }

        private final ZippedTraversable3 zz$1;

            public 
            {
                this.zz$1 = zz$1;
                super();
            }
    }

}
