// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationNode.java

package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            Util

public class AnnotationNode extends AnnotationVisitor
{

    public AnnotationNode(String descriptor)
    {
        this(0x90000, descriptor);
        if(getClass() != org/objectweb/asm/tree/AnnotationNode)
            throw new IllegalStateException();
        else
            return;
    }

    public AnnotationNode(int api, String descriptor)
    {
        super(api);
        desc = descriptor;
    }

    AnnotationNode(List values)
    {
        super(0x90000);
        this.values = values;
    }

    public void visit(String name, Object value)
    {
        if(values == null)
            values = new ArrayList(desc == null ? 1 : 2);
        if(desc != null)
            values.add(name);
        if(value instanceof byte[])
            values.add(Util.asArrayList((byte[])value));
        else
        if(value instanceof boolean[])
            values.add(Util.asArrayList((boolean[])value));
        else
        if(value instanceof short[])
            values.add(Util.asArrayList((short[])value));
        else
        if(value instanceof char[])
            values.add(Util.asArrayList((char[])value));
        else
        if(value instanceof int[])
            values.add(Util.asArrayList((int[])value));
        else
        if(value instanceof long[])
            values.add(Util.asArrayList((long[])value));
        else
        if(value instanceof float[])
            values.add(Util.asArrayList((float[])value));
        else
        if(value instanceof double[])
            values.add(Util.asArrayList((double[])value));
        else
            values.add(value);
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        if(values == null)
            values = new ArrayList(desc == null ? 1 : 2);
        if(desc != null)
            values.add(name);
        values.add(new String[] {
            descriptor, value
        });
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        if(values == null)
            values = new ArrayList(desc == null ? 1 : 2);
        if(desc != null)
            values.add(name);
        AnnotationNode annotation = new AnnotationNode(descriptor);
        values.add(annotation);
        return annotation;
    }

    public AnnotationVisitor visitArray(String name)
    {
        if(values == null)
            values = new ArrayList(desc == null ? 1 : 2);
        if(desc != null)
            values.add(name);
        List array = new ArrayList();
        values.add(array);
        return new AnnotationNode(array);
    }

    public void visitEnd()
    {
    }

    public void check(int i)
    {
    }

    public void accept(AnnotationVisitor annotationVisitor)
    {
        if(annotationVisitor != null)
        {
            if(values != null)
            {
                int i = 0;
                for(int n = values.size(); i < n; i += 2)
                {
                    String name = (String)values.get(i);
                    Object value = values.get(i + 1);
                    accept(annotationVisitor, name, value);
                }

            }
            annotationVisitor.visitEnd();
        }
    }

    static void accept(AnnotationVisitor annotationVisitor, String name, Object value)
    {
        if(annotationVisitor != null)
            if(value instanceof String[])
            {
                String typeValue[] = (String[])value;
                annotationVisitor.visitEnum(name, typeValue[0], typeValue[1]);
            } else
            if(value instanceof AnnotationNode)
            {
                AnnotationNode annotationValue = (AnnotationNode)value;
                annotationValue.accept(annotationVisitor.visitAnnotation(name, annotationValue.desc));
            } else
            if(value instanceof List)
            {
                AnnotationVisitor arrayAnnotationVisitor = annotationVisitor.visitArray(name);
                if(arrayAnnotationVisitor != null)
                {
                    List arrayValue = (List)value;
                    int i = 0;
                    for(int n = arrayValue.size(); i < n; i++)
                        accept(arrayAnnotationVisitor, null, arrayValue.get(i));

                    arrayAnnotationVisitor.visitEnd();
                }
            } else
            {
                annotationVisitor.visit(name, value);
            }
    }

    public String desc;
    public List values;
}
