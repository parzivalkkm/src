// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariableAnnotationNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.tree:
//            TypeAnnotationNode, Util, LabelNode

public class LocalVariableAnnotationNode extends TypeAnnotationNode
{

    public LocalVariableAnnotationNode(int typeRef, TypePath typePath, LabelNode start[], LabelNode end[], int index[], String descriptor)
    {
        this(0x90000, typeRef, typePath, start, end, index, descriptor);
    }

    public LocalVariableAnnotationNode(int api, int typeRef, TypePath typePath, LabelNode start[], LabelNode end[], int index[], String descriptor)
    {
        super(api, typeRef, typePath, descriptor);
        this.start = Util.asArrayList(start);
        this.end = Util.asArrayList(end);
        this.index = Util.asArrayList(index);
    }

    public void accept(MethodVisitor methodVisitor, boolean visible)
    {
        Label startLabels[] = new Label[start.size()];
        Label endLabels[] = new Label[end.size()];
        int indices[] = new int[index.size()];
        int i = 0;
        for(int n = startLabels.length; i < n; i++)
        {
            startLabels[i] = ((LabelNode)start.get(i)).getLabel();
            endLabels[i] = ((LabelNode)end.get(i)).getLabel();
            indices[i] = ((Integer)index.get(i)).intValue();
        }

        accept(methodVisitor.visitLocalVariableAnnotation(typeRef, typePath, startLabels, endLabels, indices, desc, visible));
    }

    public List start;
    public List end;
    public List index;
}
