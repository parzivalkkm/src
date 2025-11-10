// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackedSwitchPayload.java

package soot.toDex.instructions;

import java.util.ArrayList;
import java.util.List;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderPackedSwitchPayload;
import soot.jimple.Stmt;
import soot.toDex.LabelAssigner;

// Referenced classes of package soot.toDex.instructions:
//            SwitchPayload

public class PackedSwitchPayload extends SwitchPayload
{

    public PackedSwitchPayload(int firstKey, List targets)
    {
        super(targets);
        this.firstKey = firstKey;
    }

    public int getSize()
    {
        return 4 + targets.size() * 2;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        List elements = new ArrayList();
        for(int i = 0; i < targets.size(); i++)
            elements.add(assigner.getOrCreateLabel((Stmt)targets.get(i)));

        return new BuilderPackedSwitchPayload(firstKey, elements);
    }

    private int firstKey;
}
