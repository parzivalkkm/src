// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedString.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.*;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.immutable:
//            WrappedString

public final class WrappedString$
{

    public CanBuildFrom canBuildFrom()
    {
        return new CanBuildFrom() {

            public Builder apply(WrappedString from)
            {
                return WrappedString$.MODULE$.newBuilder();
            }

            public Builder apply()
            {
                return WrappedString$.MODULE$.newBuilder();
            }

            public volatile Builder apply(Object from)
            {
                return apply((WrappedString)from);
            }

        }
;
    }

    public Builder newBuilder()
    {
        StringBuilder$ stringbuilder$ = StringBuilder$.MODULE$;
        return scala.collection.mutable.Builder.class.mapResult(new StringBuilder(), new Serializable() {

            public final WrappedString apply(String x)
            {
                return new WrappedString(x);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((String)v1);
            }

            public static final long serialVersionUID = 0L;

        }
);
    }

    private WrappedString$()
    {
    }

    public static final WrappedString$ MODULE$ = this;

    static 
    {
        new WrappedString$();
    }
}
