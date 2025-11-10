// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeferableInstruction.java

package soot.dexpler.instructions;

import soot.dexpler.DexBody;

public interface DeferableInstruction
{

    public abstract void deferredJimplify(DexBody dexbody);
}
