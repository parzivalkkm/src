// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BlockContext.scala

package scala.concurrent;

import scala.Function0;

// Referenced classes of package scala.concurrent:
//            BlockContext

public final class BlockContext$
{

    private ThreadLocal contextLocal()
    {
        return contextLocal;
    }

    public BlockContext current()
    {
        BlockContext blockcontext = (BlockContext)contextLocal().get();
        Object obj1;
        if(blockcontext == null)
        {
            Thread thread = Thread.currentThread();
            Object obj;
            if(thread instanceof BlockContext)
                obj = (BlockContext)thread;
            else
                obj = BlockContext.DefaultBlockContext..MODULE$;
            obj1 = obj;
        } else
        {
            obj1 = blockcontext;
        }
        return ((BlockContext) (obj1));
    }

    public Object withBlockContext(BlockContext blockContext, Function0 body)
    {
        BlockContext old = (BlockContext)contextLocal().get();
        contextLocal().set(blockContext);
        contextLocal().set(old);
        return body.apply();
        Exception exception;
        exception;
        contextLocal().set(old);
        throw exception;
    }

    private BlockContext$()
    {
    }

    public static final BlockContext$ MODULE$ = this;
    private final ThreadLocal contextLocal = new ThreadLocal();

    static 
    {
        new BlockContext$();
    }
}
