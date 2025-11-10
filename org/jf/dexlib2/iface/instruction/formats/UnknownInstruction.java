// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownInstruction.java

package org.jf.dexlib2.iface.instruction.formats;


// Referenced classes of package org.jf.dexlib2.iface.instruction.formats:
//            Instruction10x

public interface UnknownInstruction
    extends Instruction10x
{

    public abstract int getOriginalOpcode();
}
