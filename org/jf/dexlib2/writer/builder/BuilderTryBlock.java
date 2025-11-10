// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTryBlock.java

package org.jf.dexlib2.writer.builder;

import java.util.List;
import org.jf.dexlib2.base.BaseTryBlock;

public class BuilderTryBlock extends BaseTryBlock
{

    public BuilderTryBlock(int startCodeAddress, int codeUnitCount, List exceptionHandlers)
    {
        this.startCodeAddress = startCodeAddress;
        this.codeUnitCount = codeUnitCount;
        this.exceptionHandlers = exceptionHandlers;
    }

    public int getStartCodeAddress()
    {
        return startCodeAddress;
    }

    public int getCodeUnitCount()
    {
        return codeUnitCount;
    }

    public List getExceptionHandlers()
    {
        return exceptionHandlers;
    }

    private final int startCodeAddress;
    private final int codeUnitCount;
    private final List exceptionHandlers;
}
