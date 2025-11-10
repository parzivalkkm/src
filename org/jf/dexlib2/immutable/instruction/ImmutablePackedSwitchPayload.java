// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutablePackedSwitchPayload.java

package org.jf.dexlib2.immutable.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.PackedSwitchPayload;
import org.jf.dexlib2.util.Preconditions;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction, ImmutableSwitchElement

public class ImmutablePackedSwitchPayload extends ImmutableInstruction
    implements PackedSwitchPayload
{

    public ImmutablePackedSwitchPayload(List switchElements)
    {
        super(OPCODE);
        this.switchElements = (ImmutableList)Preconditions.checkSequentialOrderedKeys(ImmutableSwitchElement.immutableListOf(switchElements));
    }

    public ImmutablePackedSwitchPayload(ImmutableList switchElements)
    {
        super(OPCODE);
        this.switchElements = (ImmutableList)Preconditions.checkSequentialOrderedKeys(ImmutableUtils.nullToEmptyList(switchElements));
    }

    public static ImmutablePackedSwitchPayload of(PackedSwitchPayload instruction)
    {
        if(instruction instanceof ImmutablePackedSwitchPayload)
            return (ImmutablePackedSwitchPayload)instruction;
        else
            return new ImmutablePackedSwitchPayload(instruction.getSwitchElements());
    }

    public List getSwitchElements()
    {
        return switchElements;
    }

    public int getCodeUnits()
    {
        return 4 + switchElements.size() * 2;
    }

    public Format getFormat()
    {
        return OPCODE.format;
    }

    public static final Opcode OPCODE;
    protected final ImmutableList switchElements;

    static 
    {
        OPCODE = Opcode.PACKED_SWITCH_PAYLOAD;
    }
}
