// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderExceptionHandler.java

package org.jf.dexlib2.writer.builder;

import org.jf.dexlib2.base.BaseExceptionHandler;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderTypeReference

public class BuilderExceptionHandler extends BaseExceptionHandler
{

    BuilderExceptionHandler(BuilderTypeReference exceptionType, int handlerCodeAddress)
    {
        this.exceptionType = exceptionType;
        this.handlerCodeAddress = handlerCodeAddress;
    }

    public String getExceptionType()
    {
        return exceptionType != null ? exceptionType.getType() : null;
    }

    public int getHandlerCodeAddress()
    {
        return handlerCodeAddress;
    }

    final BuilderTypeReference exceptionType;
    final int handlerCodeAddress;
}
