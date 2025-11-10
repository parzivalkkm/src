// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Either.scala

package scala.util;

import scala.Function0;

// Referenced classes of package scala.util:
//            Right, Left, Either

public final class Either$
{

    public Either.MergeableEither MergeableEither(Either x)
    {
        return new Either.MergeableEither(x);
    }

    /**
     * @deprecated Method either2mergeable is deprecated
     */

    public Either.MergeableEither either2mergeable(Either x)
    {
        return new Either.MergeableEither(x);
    }

    public Either cond(boolean test, Function0 right, Function0 left)
    {
        return ((Either) (test ? new Right(right.apply()) : new Left(left.apply())));
    }

    private Either$()
    {
    }

    public static final Either$ MODULE$ = this;

    static 
    {
        new Either$();
    }
}
