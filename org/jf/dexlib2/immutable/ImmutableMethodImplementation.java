// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodImplementation.java

package org.jf.dexlib2.immutable;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.immutable.debug.ImmutableDebugItem;
import org.jf.dexlib2.immutable.instruction.ImmutableInstruction;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable:
//            ImmutableTryBlock

public class ImmutableMethodImplementation
    implements MethodImplementation
{

    public ImmutableMethodImplementation(int registerCount, Iterable instructions, List tryBlocks, Iterable debugItems)
    {
        this.registerCount = registerCount;
        this.instructions = ImmutableInstruction.immutableListOf(instructions);
        this.tryBlocks = ImmutableTryBlock.immutableListOf(tryBlocks);
        this.debugItems = ImmutableDebugItem.immutableListOf(debugItems);
    }

    public ImmutableMethodImplementation(int registerCount, ImmutableList instructions, ImmutableList tryBlocks, ImmutableList debugItems)
    {
        this.registerCount = registerCount;
        this.instructions = ImmutableUtils.nullToEmptyList(instructions);
        this.tryBlocks = ImmutableUtils.nullToEmptyList(tryBlocks);
        this.debugItems = ImmutableUtils.nullToEmptyList(debugItems);
    }

    public static ImmutableMethodImplementation of(MethodImplementation methodImplementation)
    {
        if(methodImplementation == null)
            return null;
        if(methodImplementation instanceof ImmutableMethodImplementation)
            return (ImmutableMethodImplementation)methodImplementation;
        else
            return new ImmutableMethodImplementation(methodImplementation.getRegisterCount(), methodImplementation.getInstructions(), methodImplementation.getTryBlocks(), methodImplementation.getDebugItems());
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public ImmutableList getInstructions()
    {
        return instructions;
    }

    public ImmutableList getTryBlocks()
    {
        return tryBlocks;
    }

    public ImmutableList getDebugItems()
    {
        return debugItems;
    }

    public volatile Iterable getDebugItems()
    {
        return getDebugItems();
    }

    public volatile List getTryBlocks()
    {
        return getTryBlocks();
    }

    public volatile Iterable getInstructions()
    {
        return getInstructions();
    }

    protected final int registerCount;
    protected final ImmutableList instructions;
    protected final ImmutableList tryBlocks;
    protected final ImmutableList debugItems;
}
