// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseSwitchPayload.java

package soot.toDex.instructions;

import java.util.ArrayList;
import java.util.List;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.SwitchLabelElement;
import org.jf.dexlib2.builder.instruction.BuilderSparseSwitchPayload;
import soot.jimple.Stmt;
import soot.toDex.LabelAssigner;

// Referenced classes of package soot.toDex.instructions:
//            SwitchPayload

public class SparseSwitchPayload extends SwitchPayload
{

    public SparseSwitchPayload(int keys[], List targets)
    {
        super(targets);
        this.keys = keys;
    }

    public int getSize()
    {
        return 2 + targets.size() * 4;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        List elements = new ArrayList();
        for(int i = 0; i < keys.length; i++)
            elements.add(new SwitchLabelElement(keys[i], assigner.getOrCreateLabel((Stmt)targets.get(i))));

        return new BuilderSparseSwitchPayload(elements);
    }

    private int keys[];
}
