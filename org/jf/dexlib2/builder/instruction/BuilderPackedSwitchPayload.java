// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderPackedSwitchPayload.java

package org.jf.dexlib2.builder.instruction;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderSwitchPayload;
import org.jf.dexlib2.builder.Label;
import org.jf.dexlib2.iface.instruction.formats.PackedSwitchPayload;

// Referenced classes of package org.jf.dexlib2.builder.instruction:
//            BuilderSwitchElement

public class BuilderPackedSwitchPayload extends BuilderSwitchPayload
    implements PackedSwitchPayload
{

    public BuilderPackedSwitchPayload(int startKey, List switchElements)
    {
        super(OPCODE);
        if(switchElements == null)
        {
            this.switchElements = ImmutableList.of();
        } else
        {
            this.switchElements = Lists.newArrayList();
            int key = startKey;
            Label target;
            for(Iterator iterator = switchElements.iterator(); iterator.hasNext(); this.switchElements.add(new BuilderSwitchElement(this, key++, target)))
                target = (Label)iterator.next();

        }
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
    protected final List switchElements;

    static 
    {
        OPCODE = Opcode.PACKED_SWITCH_PAYLOAD;
    }
}
