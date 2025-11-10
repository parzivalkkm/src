// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsTraversableOnce.scala

package scala.collection.generic;

import scala.Function1;

// Referenced classes of package scala.collection.generic:
//            IsTraversableOnce

public final class IsTraversableOnce$
{

    public IsTraversableOnce stringRepr()
    {
        return stringRepr;
    }

    public IsTraversableOnce genTraversableLikeRepr(final Function1 conv)
    {
        return new IsTraversableOnce() {

            public Function1 conversion()
            {
                return conversion;
            }

            private final Function1 conversion;

            public 
            {
                conversion = conv$1;
            }
        }
;
    }

    private IsTraversableOnce$()
    {
    }

    public static final IsTraversableOnce$ MODULE$ = this;
    private final IsTraversableOnce stringRepr = new anon._cls1();

    static 
    {
        new IsTraversableOnce$();
    }
}
