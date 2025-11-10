// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple2Zipped.scala

package scala.runtime;

import scala.Function$;
import scala.Function1;
import scala.collection.AbstractTraversable;
import scala.collection.Traversable;

// Referenced classes of package scala.runtime:
//            ZippedTraversable2

public final class ZippedTraversable2$
{

    public Traversable zippedTraversable2ToTraversable(ZippedTraversable2 zz)
    {
        return new AbstractTraversable(zz) {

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
;
    }

    private ZippedTraversable2$()
    {
    }

    public static final ZippedTraversable2$ MODULE$ = this;

    static 
    {
        new ZippedTraversable2$();
    }
}
