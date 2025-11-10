// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IsTraversableLike.scala

package scala.collection.generic;

import scala.Function1;

// Referenced classes of package scala.collection.generic:
//            IsTraversableLike

public final class IsTraversableLike$
{

    public IsTraversableLike stringRepr()
    {
        return stringRepr;
    }

    public IsTraversableLike genTraversableLikeRepr(final Function1 conv)
    {
        return new IsTraversableLike() {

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

    private IsTraversableLike$()
    {
    }

    public static final IsTraversableLike$ MODULE$ = this;
    private final IsTraversableLike stringRepr = new anon._cls1();

    static 
    {
        new IsTraversableLike$();
    }
}
