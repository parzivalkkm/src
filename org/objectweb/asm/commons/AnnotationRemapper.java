// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationRemapper.java

package org.objectweb.asm.commons;

import org.objectweb.asm.AnnotationVisitor;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper

public class AnnotationRemapper extends AnnotationVisitor
{

    /**
     * @deprecated Method AnnotationRemapper is deprecated
     */

    public AnnotationRemapper(AnnotationVisitor annotationVisitor, Remapper remapper)
    {
        this(((String) (null)), annotationVisitor, remapper);
    }

    public AnnotationRemapper(String descriptor, AnnotationVisitor annotationVisitor, Remapper remapper)
    {
        this(0x90000, descriptor, annotationVisitor, remapper);
    }

    /**
     * @deprecated Method AnnotationRemapper is deprecated
     */

    protected AnnotationRemapper(int api, AnnotationVisitor annotationVisitor, Remapper remapper)
    {
        this(api, null, annotationVisitor, remapper);
    }

    protected AnnotationRemapper(int api, String descriptor, AnnotationVisitor annotationVisitor, Remapper remapper)
    {
        super(api, annotationVisitor);
        this.descriptor = descriptor;
        this.remapper = remapper;
    }

    public void visit(String name, Object value)
    {
        super.visit(mapAnnotationAttributeName(name), remapper.mapValue(value));
    }

    public void visitEnum(String name, String descriptor, String value)
    {
        super.visitEnum(mapAnnotationAttributeName(name), remapper.mapDesc(descriptor), value);
    }

    public AnnotationVisitor visitAnnotation(String name, String descriptor)
    {
        AnnotationVisitor annotationVisitor = super.visitAnnotation(mapAnnotationAttributeName(name), remapper.mapDesc(descriptor));
        if(annotationVisitor == null)
            return null;
        else
            return ((AnnotationVisitor) (annotationVisitor != av ? createAnnotationRemapper(descriptor, annotationVisitor) : this));
    }

    public AnnotationVisitor visitArray(String name)
    {
        AnnotationVisitor annotationVisitor = super.visitArray(mapAnnotationAttributeName(name));
        if(annotationVisitor == null)
            return null;
        else
            return ((AnnotationVisitor) (annotationVisitor != av ? createAnnotationRemapper(null, annotationVisitor) : this));
    }

    /**
     * @deprecated Method createAnnotationRemapper is deprecated
     */

    protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor annotationVisitor)
    {
        return new AnnotationRemapper(api, null, annotationVisitor, remapper);
    }

    protected AnnotationVisitor createAnnotationRemapper(String descriptor, AnnotationVisitor annotationVisitor)
    {
        return (new AnnotationRemapper(api, descriptor, annotationVisitor, remapper)).orDeprecatedValue(createAnnotationRemapper(annotationVisitor));
    }

    final AnnotationVisitor orDeprecatedValue(AnnotationVisitor deprecatedAnnotationVisitor)
    {
        if(deprecatedAnnotationVisitor.getClass() == getClass())
        {
            AnnotationRemapper deprecatedAnnotationRemapper = (AnnotationRemapper)deprecatedAnnotationVisitor;
            if(deprecatedAnnotationRemapper.api == api && deprecatedAnnotationRemapper.av == av && deprecatedAnnotationRemapper.remapper == remapper)
                return this;
        }
        return deprecatedAnnotationVisitor;
    }

    private String mapAnnotationAttributeName(String name)
    {
        if(descriptor == null)
            return name;
        else
            return remapper.mapAnnotationAttributeName(descriptor, name);
    }

    protected final String descriptor;
    protected final Remapper remapper;
}
