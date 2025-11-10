// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.concurrent;

import scala.Function0;

// Referenced classes of package scala.concurrent:
//            package$, Promise, ExecutionContext, Future

public final class package
{

    public static Object blocking(Function0 function0)
        throws Exception
    {
        return package$.MODULE$.blocking(function0);
    }

    public static Promise promise()
    {
        return package$.MODULE$.promise();
    }

    public static Future future(Function0 function0, ExecutionContext executioncontext)
    {
        return package$.MODULE$.future(function0, executioncontext);
    }
}
