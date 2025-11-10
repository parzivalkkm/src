// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackedSwitchPayload.java

package org.jf.dexlib2.iface.instruction.formats;

import java.util.List;
import org.jf.dexlib2.iface.instruction.SwitchPayload;

public interface PackedSwitchPayload
    extends SwitchPayload
{

    public abstract List getSwitchElements();
}
