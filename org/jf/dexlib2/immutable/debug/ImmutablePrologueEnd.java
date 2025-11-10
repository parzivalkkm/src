// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutablePrologueEnd.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.iface.debug.PrologueEnd;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutablePrologueEnd extends ImmutableDebugItem
    implements PrologueEnd
{

    public ImmutablePrologueEnd(int codeAddress)
    {
        super(codeAddress);
    }

    public static ImmutablePrologueEnd of(PrologueEnd prologueEnd)
    {
        if(prologueEnd instanceof ImmutablePrologueEnd)
            return (ImmutablePrologueEnd)prologueEnd;
        else
            return new ImmutablePrologueEnd(prologueEnd.getCodeAddress());
    }

    public int getDebugItemType()
    {
        return 7;
    }
}
