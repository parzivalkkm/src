// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderSparseSwitchPayload.java

package org.jf.dexlib2.builder.instruction;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.List;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderSwitchPayload;
import org.jf.dexlib2.builder.SwitchLabelElement;
import org.jf.dexlib2.iface.instruction.formats.SparseSwitchPayload;

// Referenced classes of package org.jf.dexlib2.builder.instruction:
//            BuilderSwitchElement

public class BuilderSparseSwitchPayload extends BuilderSwitchPayload
    implements SparseSwitchPayload
{

    public BuilderSparseSwitchPayload(List switchElements)
    {
        super(OPCODE);
        if(switchElements == null)
            this.switchElements = ImmutableList.of();
        else
            this.switchElements = Lists.transform(switchElements, new Function() {

                public BuilderSwitchElement apply(SwitchLabelElement element)
                {
                    if(!$assertionsDisabled && element == null)
                        throw new AssertionError();
                    else
                        return new BuilderSwitchElement(BuilderSparseSwitchPayload.this, element.key, element.target);
                }

                public volatile Object apply(Object obj)
                {
                    return apply((SwitchLabelElement)obj);
                }

                static final boolean $assertionsDisabled = !org/jf/dexlib2/builder/instruction/BuilderSparseSwitchPayload.desiredAssertionStatus();
                final BuilderSparseSwitchPayload this$0;


            
            {
                this.this$0 = BuilderSparseSwitchPayload.this;
                super();
            }
            }
);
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
    protected final List switchElements;

    static 
    {
        OPCODE = Opcode.SPARSE_SWITCH_PAYLOAD;
    }
}
