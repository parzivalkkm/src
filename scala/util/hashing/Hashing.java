// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hashing.scala

package scala.util.hashing;

import scala.Function1;
import scala.Serializable;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.hashing:
//            Hashing$

public interface Hashing
    extends Serializable
{
    public static class Default
        implements Hashing
    {

        public int hash(Object x)
        {
            return ScalaRunTime$.MODULE$.hash(x);
        }

        public Default()
        {
        }
    }


    public abstract int hash(Object obj);

    // Unreferenced inner class scala/util/hashing/Hashing$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements Hashing
    {

        public int hash(Object x)
        {
            return BoxesRunTime.unboxToInt(f$1.apply(x));
        }

        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }

}
