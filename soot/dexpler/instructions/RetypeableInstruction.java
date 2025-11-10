// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RetypeableInstruction.java

package soot.dexpler.instructions;

import soot.Body;
import soot.Type;
import soot.dexpler.DexBody;

public interface RetypeableInstruction
{

    public abstract void setRealType(DexBody dexbody, Type type);

    public abstract void retype(Body body);
}
