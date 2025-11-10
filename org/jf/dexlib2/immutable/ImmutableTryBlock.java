// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableTryBlock.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.BaseTryBlock;
import org.jf.dexlib2.iface.TryBlock;
import org.jf.util.ImmutableConverter;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableExceptionHandler

public class ImmutableTryBlock extends BaseTryBlock
{

    public ImmutableTryBlock(int startCodeAddress, int codeUnitCount, List exceptionHandlers)
    {
        this.startCodeAddress = startCodeAddress;
        this.codeUnitCount = codeUnitCount;
        this.exceptionHandlers = ImmutableExceptionHandler.immutableListOf(exceptionHandlers);
    }

    public ImmutableTryBlock(int startCodeAddress, int codeUnitCount, ImmutableList exceptionHandlers)
    {
        this.startCodeAddress = startCodeAddress;
        this.codeUnitCount = codeUnitCount;
        this.exceptionHandlers = ImmutableUtils.nullToEmptyList(exceptionHandlers);
    }

    public static ImmutableTryBlock of(TryBlock tryBlock)
    {
        if(tryBlock instanceof ImmutableTryBlock)
            return (ImmutableTryBlock)tryBlock;
        else
            return new ImmutableTryBlock(tryBlock.getStartCodeAddress(), tryBlock.getCodeUnitCount(), tryBlock.getExceptionHandlers());
    }

    public int getStartCodeAddress()
    {
        return startCodeAddress;
    }

    public int getCodeUnitCount()
    {
        return codeUnitCount;
    }

    public ImmutableList getExceptionHandlers()
    {
        return exceptionHandlers;
    }

    public static ImmutableList immutableListOf(List list)
    {
        return CONVERTER.toList(list);
    }

    public volatile List getExceptionHandlers()
    {
        return getExceptionHandlers();
    }

    protected final int startCodeAddress;
    protected final int codeUnitCount;
    protected final ImmutableList exceptionHandlers;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(TryBlock item)
        {
            return item instanceof ImmutableTryBlock;
        }

        protected ImmutableTryBlock makeImmutable(TryBlock item)
        {
            return ImmutableTryBlock.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((TryBlock)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((TryBlock)obj);
        }

    }
;

}
