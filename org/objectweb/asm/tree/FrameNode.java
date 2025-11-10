// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FrameNode.java

package org.objectweb.asm.tree;

import java.util.*;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, Util, LabelNode

public class FrameNode extends AbstractInsnNode
{

    private FrameNode()
    {
        super(-1);
    }

    public FrameNode(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        super(-1);
        this.type = type;
        switch(type)
        {
        case -1: 
        case 0: // '\0'
            this.local = Util.asArrayList(numLocal, local);
            this.stack = Util.asArrayList(numStack, stack);
            break;

        case 1: // '\001'
            this.local = Util.asArrayList(numLocal, local);
            break;

        case 2: // '\002'
            this.local = Util.asArrayList(numLocal);
            break;

        case 4: // '\004'
            this.stack = Util.asArrayList(1, stack);
            break;

        default:
            throw new IllegalArgumentException();

        case 3: // '\003'
            break;
        }
    }

    public int getType()
    {
        return 14;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        switch(type)
        {
        case -1: 
        case 0: // '\0'
            methodVisitor.visitFrame(type, local.size(), asArray(local), stack.size(), asArray(stack));
            break;

        case 1: // '\001'
            methodVisitor.visitFrame(type, local.size(), asArray(local), 0, null);
            break;

        case 2: // '\002'
            methodVisitor.visitFrame(type, local.size(), null, 0, null);
            break;

        case 3: // '\003'
            methodVisitor.visitFrame(type, 0, null, 0, null);
            break;

        case 4: // '\004'
            methodVisitor.visitFrame(type, 0, null, 1, asArray(stack));
            break;

        default:
            throw new IllegalArgumentException();
        }
    }

    public AbstractInsnNode clone(Map clonedLabels)
    {
        FrameNode clone = new FrameNode();
        clone.type = type;
        if(local != null)
        {
            clone.local = new ArrayList();
            int i = 0;
            for(int n = local.size(); i < n; i++)
            {
                Object localElement = local.get(i);
                if(localElement instanceof LabelNode)
                    localElement = clonedLabels.get(localElement);
                clone.local.add(localElement);
            }

        }
        if(stack != null)
        {
            clone.stack = new ArrayList();
            int i = 0;
            for(int n = stack.size(); i < n; i++)
            {
                Object stackElement = stack.get(i);
                if(stackElement instanceof LabelNode)
                    stackElement = clonedLabels.get(stackElement);
                clone.stack.add(stackElement);
            }

        }
        return clone;
    }

    private static Object[] asArray(List list)
    {
        Object array[] = new Object[list.size()];
        int i = 0;
        for(int n = array.length; i < n; i++)
        {
            Object o = list.get(i);
            if(o instanceof LabelNode)
                o = ((LabelNode)o).getLabel();
            array[i] = o;
        }

        return array;
    }

    public int type;
    public List local;
    public List stack;
}
