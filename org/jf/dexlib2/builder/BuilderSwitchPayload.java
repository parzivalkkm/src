// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderSwitchPayload.java

package org.jf.dexlib2.builder;

import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.SwitchPayload;

// Referenced classes of package org.jf.dexlib2.builder:
//            BuilderInstruction, MethodLocation

public abstract class BuilderSwitchPayload extends BuilderInstruction
    implements SwitchPayload
{

    protected BuilderSwitchPayload(Opcode opcode)
    {
        super(opcode);
    }

    public MethodLocation getReferrer()
    {
        if(referrer == null)
            throw new IllegalStateException("The referrer has not been set yet");
        else
            return referrer;
    }

    public abstract List getSwitchElements();

    MethodLocation referrer;
}
