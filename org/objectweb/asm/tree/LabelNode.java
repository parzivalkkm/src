// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabelNode.java

package org.objectweb.asm.tree;

import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode

public class LabelNode extends AbstractInsnNode
{

    public LabelNode()
    {
        super(-1);
    }

    public LabelNode(Label label)
    {
        super(-1);
        value = label;
    }

    public int getType()
    {
        return 8;
    }

    public Label getLabel()
    {
        if(value == null)
            value = new Label();
        return value;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitLabel(getLabel());
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (AbstractInsnNode)clonedLabels.get(this);
    }

    public void resetLabel()
    {
        value = null;
    }

    private Label value;
}
