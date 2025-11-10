// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableSparseSwitchPayload.java

package org.jf.dexlib2.immutable.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.formats.SparseSwitchPayload;
import org.jf.util.ImmutableUtils;

// Referenced classes of package org.jf.dexlib2.immutable.instruction:
//            ImmutableInstruction, ImmutableSwitchElement

public class ImmutableSparseSwitchPayload extends ImmutableInstruction
    implements SparseSwitchPayload
{

    public ImmutableSparseSwitchPayload(List switchElements)
    {
        super(OPCODE);
        this.switchElements = ImmutableSwitchElement.immutableListOf(switchElements);
    }

    public ImmutableSparseSwitchPayload(ImmutableList switchElements)
    {
        super(OPCODE);
        this.switchElements = ImmutableUtils.nullToEmptyList(switchElements);
    }

    public static ImmutableSparseSwitchPayload of(SparseSwitchPayload instruction)
    {
        if(instruction instanceof ImmutableSparseSwitchPayload)
            return (ImmutableSparseSwitchPayload)instruction;
        else
            return new ImmutableSparseSwitchPayload(instruction.getSwitchElements());
    }

    public List getSwitchElements()
    {
        return switchElements;
    }

    public int getCodeUnits()
    {
        return 2 + switchElements.size() * 4;
    }

    public Format getFormat()
    {
        return OPCODE.format;
    }

    public static final Opcode OPCODE;
    protected final ImmutableList switchElements;

    static 
    {
        OPCODE = Opcode.SPARSE_SWITCH_PAYLOAD;
    }
}
