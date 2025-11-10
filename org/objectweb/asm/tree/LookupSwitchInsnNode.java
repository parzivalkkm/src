// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LookupSwitchInsnNode.java

package org.objectweb.asm.tree;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, Util, LabelNode

public class LookupSwitchInsnNode extends AbstractInsnNode
{

    public LookupSwitchInsnNode(LabelNode dflt, int keys[], LabelNode labels[])
    {
        super(171);
        this.dflt = dflt;
        this.keys = Util.asArrayList(keys);
        this.labels = Util.asArrayList(labels);
    }

    public int getType()
    {
        return 12;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        int keysArray[] = new int[keys.size()];
        int i = 0;
        for(int n = keysArray.length; i < n; i++)
            keysArray[i] = ((Integer)keys.get(i)).intValue();

        Label labelsArray[] = new Label[labels.size()];
        int i = 0;
        for(int n = labelsArray.length; i < n; i++)
            labelsArray[i] = ((LabelNode)labels.get(i)).getLabel();

        methodVisitor.visitLookupSwitchInsn(dflt.getLabel(), keysArray, labelsArray);
        acceptAnnotations(methodVisitor);
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        LookupSwitchInsnNode clone = new LookupSwitchInsnNode(clone(dflt, clonedLabels), null, clone(labels, clonedLabels));
        clone.keys.addAll(keys);
        return clone.cloneAnnotations(this);
    }

    public LabelNode dflt;
    public List keys;
    public List labels;
}
