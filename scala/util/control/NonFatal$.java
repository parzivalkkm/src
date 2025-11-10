// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonFatal.scala

package scala.util.control;

import scala.*;

// Referenced classes of package scala.util.control:
//            ControlThrowable

public final class NonFatal$
{

    public boolean apply(Throwable t)
    {
        boolean flag1;
        if(t instanceof StackOverflowError)
        {
            flag1 = true;
        } else
        {
            boolean flag;
            if(t instanceof VirtualMachineError)
                flag = true;
            else
            if(t instanceof ThreadDeath)
                flag = true;
            else
            if(t instanceof InterruptedException)
                flag = true;
            else
            if(t instanceof LinkageError)
                flag = true;
            else
            if(t instanceof ControlThrowable)
                flag = true;
            else
            if(t instanceof NotImplementedError)
                flag = true;
            else
                flag = false;
            if(flag)
                flag1 = false;
            else
                flag1 = true;
        }
        return flag1;
    }

    public Option unapply(Throwable t)
    {
        return ((Option) (apply(t) ? new Some(t) : None$.MODULE$));
    }

    private NonFatal$()
    {
    }

    public static final NonFatal$ MODULE$ = this;

    static 
    {
        new NonFatal$();
    }
}
