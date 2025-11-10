// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractPayload.java

package soot.toDex.instructions;

import org.jf.dexlib2.Opcode;

// Referenced classes of package soot.toDex.instructions:
//            InsnWithOffset

public abstract class AbstractPayload extends InsnWithOffset
{

    public AbstractPayload()
    {
        super(Opcode.NOP);
    }
}
