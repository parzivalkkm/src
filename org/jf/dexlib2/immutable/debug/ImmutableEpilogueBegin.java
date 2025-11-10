// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEpilogueBegin.java

package org.jf.dexlib2.immutable.debug;

import org.jf.dexlib2.DebugItemType;
import org.jf.dexlib2.iface.debug.EpilogueBegin;

// Referenced classes of package org.jf.dexlib2.immutable.debug:
//            ImmutableDebugItem

public class ImmutableEpilogueBegin extends ImmutableDebugItem
    implements EpilogueBegin
{

    public ImmutableEpilogueBegin(int codeAddress)
    {
        super(codeAddress);
    }

    public static ImmutableEpilogueBegin of(EpilogueBegin epilogueBegin)
    {
        if(epilogueBegin instanceof ImmutableEpilogueBegin)
            return (ImmutableEpilogueBegin)epilogueBegin;
        else
            return new ImmutableEpilogueBegin(epilogueBegin.getCodeAddress());
    }

    public int getDebugItemType()
    {
        return 8;
    }
}
