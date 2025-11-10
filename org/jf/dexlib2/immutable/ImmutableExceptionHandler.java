// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableExceptionHandler.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableList;
import org.jf.dexlib2.base.BaseExceptionHandler;
import org.jf.dexlib2.iface.ExceptionHandler;
import org.jf.util.ImmutableConverter;

public class ImmutableExceptionHandler extends BaseExceptionHandler
    implements ExceptionHandler
{

    public ImmutableExceptionHandler(String exceptionType, int handlerCodeAddress)
    {
        this.exceptionType = exceptionType;
        this.handlerCodeAddress = handlerCodeAddress;
    }

    public static ImmutableExceptionHandler of(ExceptionHandler exceptionHandler)
    {
        if(exceptionHandler instanceof ImmutableExceptionHandler)
            return (ImmutableExceptionHandler)exceptionHandler;
        else
            return new ImmutableExceptionHandler(exceptionHandler.getExceptionType(), exceptionHandler.getHandlerCodeAddress());
    }

    public String getExceptionType()
    {
        return exceptionType;
    }

    public int getHandlerCodeAddress()
    {
        return handlerCodeAddress;
    }

    public static ImmutableList immutableListOf(Iterable list)
    {
        return CONVERTER.toList(list);
    }

    protected final String exceptionType;
    protected final int handlerCodeAddress;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(ExceptionHandler item)
        {
            return item instanceof ImmutableExceptionHandler;
        }

        protected ImmutableExceptionHandler makeImmutable(ExceptionHandler item)
        {
            return ImmutableExceptionHandler.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((ExceptionHandler)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((ExceptionHandler)obj);
        }

    }
;

}
