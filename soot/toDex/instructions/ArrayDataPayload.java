// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayDataPayload.java

package soot.toDex.instructions;

import java.util.List;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.builder.instruction.BuilderArrayPayload;
import soot.toDex.LabelAssigner;

// Referenced classes of package soot.toDex.instructions:
//            AbstractPayload

public class ArrayDataPayload extends AbstractPayload
{

    public ArrayDataPayload(int elementWidth, List arrayElements)
    {
        this.elementWidth = elementWidth;
        this.arrayElements = arrayElements;
    }

    public int getSize()
    {
        return 4 + (arrayElements.size() * elementWidth + 1) / 2;
    }

    public int getMaxJumpOffset()
    {
        return 32767;
    }

    protected BuilderInstruction getRealInsn0(LabelAssigner assigner)
    {
        return new BuilderArrayPayload(elementWidth, arrayElements);
    }

    private final int elementWidth;
    private final List arrayElements;
}
