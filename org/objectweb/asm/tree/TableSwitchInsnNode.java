// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TableSwitchInsnNode.java

package org.objectweb.asm.tree;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, Util, LabelNode

public class TableSwitchInsnNode extends AbstractInsnNode
{

    public transient TableSwitchInsnNode(int min, int max, LabelNode dflt, LabelNode labels[])
    {
        super(170);
        this.min = min;
        this.max = max;
        this.dflt = dflt;
        this.labels = Util.asArrayList(labels);
    }

    public int getType()
    {
        return 11;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        Label labelsArray[] = new Label[labels.size()];
        int i = 0;
        for(int n = labelsArray.length; i < n; i++)
            labelsArray[i] = ((LabelNode)labels.get(i)).getLabel();

        methodVisitor.visitTableSwitchInsn(min, max, dflt.getLabel(), labelsArray);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        return (new TableSwitchInsnNode(min, max, clone(dflt, clonedLabels), clone(labels, clonedLabels))).cloneAnnotations(this);
    }

    public int min;
    public int max;
    public LabelNode dflt;
    public List labels;
}
