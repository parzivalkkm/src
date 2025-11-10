// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, LabelNode

public class LineNumberNode extends AbstractInsnNode
{

    public LineNumberNode(int line, LabelNode start)
    {
        super(-1);
        this.line = line;
        this.start = start;
    }

    public int getType()
    {
        return 15;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitLineNumber(line, start.getLabel());
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return new LineNumberNode(line, clone(start, clonedLabels));
    }

    public int line;
    public LabelNode start;
}
