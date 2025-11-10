// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Breaks.scala

package scala.util.control;


// Referenced classes of package scala.util.control:
//            ControlThrowable

public class BreakControl extends Throwable
    implements ControlThrowable
{

    public Throwable scala$util$control$NoStackTrace$$super$fillInStackTrace()
    {
        return super.fillInStackTrace();
    }

    public Throwable fillInStackTrace()
    {
        return NoStackTrace.class.fillInStackTrace(this);
    }

    public BreakControl()
    {
        NoStackTrace.class.$init$(this);
    }
}
