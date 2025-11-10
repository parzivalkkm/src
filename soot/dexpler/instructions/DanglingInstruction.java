// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DanglingInstruction.java

package soot.dexpler.instructions;

import soot.dexpler.DexBody;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction

public interface DanglingInstruction
{

    public abstract void finalize(DexBody dexbody, DexlibAbstractInstruction dexlibabstractinstruction);
}
