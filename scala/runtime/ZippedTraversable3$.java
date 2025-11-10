// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple3Zipped.scala

package scala.runtime;

import scala.Function$;
import scala.Function1;
import scala.collection.AbstractTraversable;
import scala.collection.Traversable;

// Referenced classes of package scala.runtime:
//            ZippedTraversable3

public final class ZippedTraversable3$
{

    public Traversable zippedTraversable3ToTraversable(ZippedTraversable3 zz)
    {
        return new AbstractTraversable(zz) {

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
;
    }

    private ZippedTraversable3$()
    {
    }

    public static final ZippedTraversable3$ MODULE$ = this;

    static 
    {
        new ZippedTraversable3$();
    }
}
