// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAnnotationNode.java

package org.objectweb.asm.tree;

import org.objectweb.asm.TypePath;

// Referenced classes of package org.objectweb.asm.tree:
//            AnnotationNode

public class TypeAnnotationNode extends AnnotationNode
{

    public TypeAnnotationNode(int typeRef, TypePath typePath, String descriptor)
    {
        this(0x90000, typeRef, typePath, descriptor);
        if(getClass() != org/objectweb/asm/tree/TypeAnnotationNode)
            throw new IllegalStateException();
        else
            return;
    }

    public TypeAnnotationNode(int api, int typeRef, TypePath typePath, String descriptor)
    {
        super(api, descriptor);
        this.typeRef = typeRef;
        this.typePath = typePath;
    }

    public int typeRef;
    public TypePath typePath;
}
