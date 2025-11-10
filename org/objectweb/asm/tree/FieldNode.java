// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldNode.java

package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.tree:
//            AnnotationNode, Util, TypeAnnotationNode, UnsupportedClassVersionException

public class FieldNode extends FieldVisitor
{

    public FieldNode(int access, String name, String descriptor, String signature, Object value)
    {
        this(0x90000, access, name, descriptor, signature, value);
        if(getClass() != org/objectweb/asm/tree/FieldNode)
            throw new IllegalStateException();
        else
            return;
    }

    public FieldNode(int api, int access, String name, String descriptor, String signature, Object value)
    {
        super(api);
        this.access = access;
        this.name = name;
        desc = descriptor;
        this.signature = signature;
        this.value = value;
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
        if(api == 0x40000)
        {
            if(visibleTypeAnnotations != null && !visibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
            if(invisibleTypeAnnotations != null && !invisibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
        }
    }

    public void accept(ClassVisitor classVisitor)
    {
        FieldVisitor fieldVisitor = classVisitor.visitField(access, name, desc, signature, value);
        if(fieldVisitor == null)
            return;
        if(visibleAnnotations != null)
        {
            int i = 0;
            for(int n = visibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)visibleAnnotations.get(i);
                annotation.accept(fieldVisitor.visitAnnotation(annotation.desc, true));
            }

        }
        if(invisibleAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)invisibleAnnotations.get(i);
                annotation.accept(fieldVisitor.visitAnnotation(annotation.desc, false));
            }

        }
        if(visibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(fieldVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            int i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(fieldVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
        if(attrs != null)
        {
            int i = 0;
            for(int n = attrs.size(); i < n; i++)
                fieldVisitor.visitAttribute((Attribute)attrs.get(i));

        }
        fieldVisitor.visitEnd();
    }

    public int access;
    public String name;
    public String desc;
    public String signature;
    public Object value;
    public List visibleAnnotations;
    public List invisibleAnnotations;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
    public List attrs;
}
