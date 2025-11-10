// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DualReferenceInstruction.java

package org.jf.dexlib2.iface.instruction;

import org.jf.dexlib2.iface.reference.Reference;

// Referenced classes of package org.jf.dexlib2.iface.instruction:
//            ReferenceInstruction

public interface DualReferenceInstruction
    extends ReferenceInstruction
{

    public abstract Reference getReference2();

    public abstract int getReferenceType2();
}
