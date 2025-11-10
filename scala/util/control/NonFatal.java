// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonFatal.scala

package scala.util.control;

import scala.Option;

// Referenced classes of package scala.util.control:
//            NonFatal$

public final class NonFatal
{

    public static Option unapply(Throwable throwable)
    {
        return NonFatal$.MODULE$.unapply(throwable);
    }

    public static boolean apply(Throwable throwable)
    {
        return NonFatal$.MODULE$.apply(throwable);
    }
}
