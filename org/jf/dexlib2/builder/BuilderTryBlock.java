// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderTryBlock.java

package org.jf.dexlib2.builder;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.base.BaseTryBlock;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.builder:
//            BuilderExceptionHandler, Label

public class BuilderTryBlock extends BaseTryBlock
{

    public BuilderTryBlock(Label start, Label end, String exceptionType, Label handler)
    {
        this.start = start;
        this.end = end;
        exceptionHandler = BuilderExceptionHandler.newExceptionHandler(exceptionType, handler);
    }

    public BuilderTryBlock(Label start, Label end, TypeReference exceptionType, Label handler)
    {
        this.start = start;
        this.end = end;
        exceptionHandler = BuilderExceptionHandler.newExceptionHandler(exceptionType, handler);
    }

    public BuilderTryBlock(Label start, Label end, Label handler)
    {
        this.start = start;
        this.end = end;
        exceptionHandler = BuilderExceptionHandler.newExceptionHandler(handler);
    }

    public int getStartCodeAddress()
    {
        return start.getCodeAddress();
    }

    public int getCodeUnitCount()
    {
        return end.getCodeAddress() - start.getCodeAddress();
    }

    public List getExceptionHandlers()
    {
        return ImmutableList.of(exceptionHandler);
    }

    public final BuilderExceptionHandler exceptionHandler;
    public final Label start;
    public final Label end;
}
