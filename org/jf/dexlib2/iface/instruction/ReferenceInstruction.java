// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceInstruction.java

package org.jf.dexlib2.iface.instruction;

import org.jf.dexlib2.iface.reference.Reference;

// Referenced classes of package org.jf.dexlib2.iface.instruction:
//            Instruction

public interface ReferenceInstruction
    extends Instruction
{

    public abstract Reference getReference();

    public abstract int getReferenceType();
}
