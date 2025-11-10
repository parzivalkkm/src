// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockContext.scala

package scala.concurrent;

import scala.Function0;

// Referenced classes of package scala.concurrent:
//            CanAwait

public interface BlockContext
{
    public static class DefaultBlockContext.
        implements BlockContext
    {

        public Object blockOn(Function0 thunk, CanAwait permission)
        {
            return thunk.apply();
        }

        public static final DefaultBlockContext. MODULE$ = this;

        static 
        {
            new DefaultBlockContext.();
        }

        public DefaultBlockContext.()
        {
        }
    }


    public abstract Object blockOn(Function0 function0, CanAwait canawait);
}
