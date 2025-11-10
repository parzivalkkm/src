// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableDebugItem.java

package org.jf.dexlib2.immutable.debug;

import com.google.common.collect.ImmutableList;
import org.jf.dexlib2.iface.debug.*;
import org.jf.util.ExceptionWithContext;
import org.jf.util.ImmutableConverter;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableStartLocal, ImmutableEndLocal, ImmutableRestartLocal, ImmutablePrologueEnd, 
//            ImmutableEpilogueBegin, ImmutableSetSourceFile, ImmutableLineNumber

public abstract class ImmutableDebugItem
    implements DebugItem
{

    public ImmutableDebugItem(int codeAddress)
    {
        this.codeAddress = codeAddress;
    }

    public static ImmutableDebugItem of(DebugItem debugItem)
    {
        if(debugItem instanceof ImmutableDebugItem)
            return (ImmutableDebugItem)debugItem;
        switch(debugItem.getDebugItemType())
        {
        case 3: // '\003'
            return ImmutableStartLocal.of((StartLocal)debugItem);

        case 5: // '\005'
            return ImmutableEndLocal.of((EndLocal)debugItem);

        case 6: // '\006'
            return ImmutableRestartLocal.of((RestartLocal)debugItem);

        case 7: // '\007'
            return ImmutablePrologueEnd.of((PrologueEnd)debugItem);

        case 8: // '\b'
            return ImmutableEpilogueBegin.of((EpilogueBegin)debugItem);

        case 9: // '\t'
            return ImmutableSetSourceFile.of((SetSourceFile)debugItem);

        case 10: // '\n'
            return ImmutableLineNumber.of((LineNumber)debugItem);

        case 4: // '\004'
        default:
            throw new ExceptionWithContext("Invalid debug item type: %d", new Object[] {
                Integer.valueOf(debugItem.getDebugItemType())
            });
        }
    }

    public int getCodeAddress()
    {
        return codeAddress;
    }

    public static ImmutableList immutableListOf(Iterable list)
    {
        return CONVERTER.toList(list);
    }

    protected final int codeAddress;
    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(DebugItem item)
        {
            return item instanceof ImmutableDebugItem;
        }

        protected ImmutableDebugItem makeImmutable(DebugItem item)
        {
            return ImmutableDebugItem.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((DebugItem)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((DebugItem)obj);
        }

    }
;

}
