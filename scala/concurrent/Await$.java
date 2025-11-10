// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.concurrent;

import java.util.concurrent.TimeoutException;
import scala.Serializable;
import scala.concurrent.duration.Duration;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.concurrent:
//            package$, BlockContext$, AwaitPermission$, BlockContext, 
//            Awaitable

public final class Await$
{

    public Awaitable ready(Awaitable awaitable, Duration atMost)
        throws TimeoutException, InterruptedException
    {
        Serializable serializable = new Serializable(awaitable, atMost) {

            public final Awaitable apply()
            {
                return awaitable$1.ready(atMost$1, AwaitPermission$.MODULE$);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Awaitable awaitable$1;
            private final Duration atMost$1;

            public 
            {
                this.awaitable$1 = awaitable$1;
                this.atMost$1 = atMost$1;
                super();
            }
        }
;
        package$ package$1 = package$.MODULE$;
        return (Awaitable)BlockContext$.MODULE$.current().blockOn(serializable, AwaitPermission$.MODULE$);
    }

    public Object result(Awaitable awaitable, Duration atMost)
        throws Exception
    {
        Serializable serializable = new Serializable(awaitable, atMost) {

            public final Object apply()
            {
                return awaitable$2.result(atMost$2, AwaitPermission$.MODULE$);
            }

            public static final long serialVersionUID = 0L;
            private final Awaitable awaitable$2;
            private final Duration atMost$2;

            public 
            {
                this.awaitable$2 = awaitable$2;
                this.atMost$2 = atMost$2;
                super();
            }
        }
;
        package$ package$1 = package$.MODULE$;
        return BlockContext$.MODULE$.current().blockOn(serializable, AwaitPermission$.MODULE$);
    }

    private Await$()
    {
    }

    public static final Await$ MODULE$ = this;

    static 
    {
        new Await$();
    }
}
