// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.concurrent;


// Referenced classes of package scala.concurrent:
//            CanAwait

public final class AwaitPermission$
    implements CanAwait
{

    private AwaitPermission$()
    {
    }

    public static final AwaitPermission$ MODULE$ = this;

    static 
    {
        new AwaitPermission$();
    }
}
