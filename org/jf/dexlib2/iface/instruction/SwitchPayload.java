// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchPayload.java

package org.jf.dexlib2.iface.instruction;

import java.util.List;

// Referenced classes of package org.jf.dexlib2.iface.instruction:
//            PayloadInstruction

public interface SwitchPayload
    extends PayloadInstruction
{

    public abstract List getSwitchElements();
}
