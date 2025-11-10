// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryCatchBlockNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            TypeAnnotationNode, LabelNode

public class TryCatchBlockNode
{

    public TryCatchBlockNode(LabelNode start, LabelNode end, LabelNode handler, String type)
    {
        this.start = start;
        this.end = end;
        this.handler = handler;
        this.type = type;
    }

    public void updateIndex(int index)
    {
        int newTypeRef = 0x42000000 | index << 8;
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
                ((TypeAnnotationNode)visibleTypeAnnotations.get(i)).typeRef = newTypeRef;

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
                ((TypeAnnotationNode)invisibleTypeAnnotations.get(i)).typeRef = newTypeRef;

        }
    }

    public void accept(MethodVisitor methodVisitor)
    {
        methodVisitor.visitTryCatchBlock(start.getLabel(), end.getLabel(), handler != null ? handler.getLabel() : null, type);
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitTryCatchAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(methodVisitor.visitTryCatchAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
    }

    public LabelNode start;
    public LabelNode end;
    public LabelNode handler;
    public String type;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
}
