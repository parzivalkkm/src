// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Hashing.scala

package scala.util.hashing;

import scala.Function1;
import scala.Serializable;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.util.hashing:
//            Hashing

public final class Hashing$
    implements Serializable
{

    public Hashing.Default _mthdefault()
    {
        return new Hashing.Default();
    }

    public Hashing fromFunction(Function1 f)
    {
        return new Hashing(f) {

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
;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Hashing$()
    {
    }

    public static final Hashing$ MODULE$ = this;

    static 
    {
        new Hashing$();
    }
}
