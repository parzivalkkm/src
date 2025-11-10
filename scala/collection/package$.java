// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

public final class package$
{

    public CanBuildFrom breakOut(CanBuildFrom b)
    {
        return new CanBuildFrom(b) {

            public Builder apply(Object from)
            {
                return b$1.apply();
            }

            public Builder apply()
            {
                return b$1.apply();
            }

            private final CanBuildFrom b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
        }
;
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}
