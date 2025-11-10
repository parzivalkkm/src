// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecordComponentRemapper.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper, AnnotationRemapper

public class RecordComponentRemapper extends RecordComponentVisitor
{

    public RecordComponentRemapper(RecordComponentVisitor recordComponentVisitor, Remapper remapper)
    {
        this(0x90000, recordComponentVisitor, remapper);
    }

    protected RecordComponentRemapper(int api, RecordComponentVisitor recordComponentVisitor, Remapper remapper)
    {
        super(api, recordComponentVisitor);
        this.remapper = remapper;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitAnnotation(remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : null;
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        AnnotationVisitor annotationVisitor = super.visitTypeAnnotation(typeRef, typePath, remapper.mapDesc(descriptor), visible);
        return annotationVisitor != null ? createAnnotationRemapper(descriptor, annotationVisitor) : null;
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

    protected final Remapper remapper;
}
