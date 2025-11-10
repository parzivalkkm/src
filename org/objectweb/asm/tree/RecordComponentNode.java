// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecordComponentNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.tree:
//            AnnotationNode, Util, TypeAnnotationNode, UnsupportedClassVersionException

public class RecordComponentNode extends RecordComponentVisitor
{

    public RecordComponentNode(String name, String descriptor, String signature)
    {
        this(0x90000, name, descriptor, signature);
        if(getClass() != org/objectweb/asm/tree/RecordComponentNode)
            throw new IllegalStateException();
        else
            return;
    }

    public RecordComponentNode(int api, String name, String descriptor, String signature)
    {
        super(api);
        this.name = name;
        this.descriptor = descriptor;
        this.signature = signature;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        AnnotationNode annotation = new AnnotationNode(descriptor);
        if(visible)
            visibleAnnotations = Util.add(visibleAnnotations, annotation);
        else
            invisibleAnnotations = Util.add(invisibleAnnotations, annotation);
        return annotation;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        TypeAnnotationNode typeAnnotation = new TypeAnnotationNode(typeRef, typePath, descriptor);
        if(visible)
            visibleTypeAnnotations = Util.add(visibleTypeAnnotations, typeAnnotation);
        else
            invisibleTypeAnnotations = Util.add(invisibleTypeAnnotations, typeAnnotation);
        return typeAnnotation;
    }

    public void visitAttribute(Attribute attribute)
    {
        attrs = Util.add(attrs, attribute);
    }

    public void visitEnd()
    {
    }

    public void check(int api)
    {
        if(api < 0x80000)
            throw new UnsupportedClassVersionException();
        else
            return;
    }

    public void accept(ClassVisitor classVisitor)
    {
        RecordComponentVisitor recordComponentVisitor = classVisitor.visitRecordComponent(name, descriptor, signature);
        if(recordComponentVisitor == null)
            return;
        if(visibleAnnotations != null)
        {
            int i = 0;
            for(int n = visibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)visibleAnnotations.get(i);
                annotation.accept(recordComponentVisitor.visitAnnotation(annotation.desc, true));
            }

        }
        if(invisibleAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)invisibleAnnotations.get(i);
                annotation.accept(recordComponentVisitor.visitAnnotation(annotation.desc, false));
            }

        }
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(recordComponentVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(recordComponentVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
        if(attrs != null)
        {
            int i = 0;
            for(int n = attrs.size(); i < n; i++)
                recordComponentVisitor.visitAttribute((Attribute)attrs.get(i));

        }
        recordComponentVisitor.visitEnd();
    }

    public String name;
    public String descriptor;
    public String signature;
    public List visibleAnnotations;
    public List invisibleAnnotations;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
    public List attrs;
}
