// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassRemapper.java

package org.objectweb.asm.commons;

import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper, ModuleHashesAttribute, FieldRemapper, MethodRemapper, 
//            AnnotationRemapper, ModuleRemapper, RecordComponentRemapper

public class ClassRemapper extends ClassVisitor
{

    public ClassRemapper(ClassVisitor classVisitor, Remapper remapper)
    {
        this(0x90000, classVisitor, remapper);
    }

    protected ClassRemapper(int api, ClassVisitor classVisitor, Remapper remapper)
    {
        super(api, classVisitor);
        this.remapper = remapper;
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        className = name;
        super.visit(version, access, remapper.mapType(name), remapper.mapSignature(signature, false), remapper.mapType(superName), interfaces != null ? remapper.mapTypes(interfaces) : null);
    }

    public ModuleVisitor visitModule(String name, int flags, String version)
    {
        ModuleVisitor moduleVisitor = super.visitModule(remapper.mapModuleName(name), flags, version);
        return moduleVisitor != null ? createModuleRemapper(moduleVisitor) : null;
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

    public void visitAttribute(Attribute attribute)
    {
        if(attribute instanceof ModuleHashesAttribute)
        {
            ModuleHashesAttribute moduleHashesAttribute = (ModuleHashesAttribute)attribute;
            List modules = moduleHashesAttribute.modules;
            for(int i = 0; i < modules.size(); i++)
                modules.set(i, remapper.mapModuleName((String)modules.get(i)));

        }
        super.visitAttribute(attribute);
    }

    public RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature)
    {
        RecordComponentVisitor recordComponentVisitor = super.visitRecordComponent(remapper.mapRecordComponentName(className, name, descriptor), remapper.mapDesc(descriptor), remapper.mapSignature(signature, true));
        return recordComponentVisitor != null ? createRecordComponentRemapper(recordComponentVisitor) : null;
    }

    public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value)
    {
        FieldVisitor fieldVisitor = super.visitField(access, remapper.mapFieldName(className, name, descriptor), remapper.mapDesc(descriptor), remapper.mapSignature(signature, true), value != null ? remapper.mapValue(value) : null);
        return fieldVisitor != null ? createFieldRemapper(fieldVisitor) : null;
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        String remappedDescriptor = remapper.mapMethodDesc(descriptor);
        MethodVisitor methodVisitor = super.visitMethod(access, remapper.mapMethodName(className, name, descriptor), remappedDescriptor, remapper.mapSignature(signature, false), exceptions != null ? remapper.mapTypes(exceptions) : null);
        return methodVisitor != null ? createMethodRemapper(methodVisitor) : null;
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        super.visitInnerClass(remapper.mapType(name), outerName != null ? remapper.mapType(outerName) : null, innerName != null ? remapper.mapInnerClassName(name, outerName, innerName) : null, access);
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        super.visitOuterClass(remapper.mapType(owner), name != null ? remapper.mapMethodName(owner, name, descriptor) : null, descriptor != null ? remapper.mapMethodDesc(descriptor) : null);
    }

    public void visitNestHost(String nestHost)
    {
        super.visitNestHost(remapper.mapType(nestHost));
    }

    public void visitNestMember(String nestMember)
    {
        super.visitNestMember(remapper.mapType(nestMember));
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        super.visitPermittedSubclass(remapper.mapType(permittedSubclass));
    }

    protected FieldVisitor createFieldRemapper(FieldVisitor fieldVisitor)
    {
        return new FieldRemapper(api, fieldVisitor, remapper);
    }

    protected MethodVisitor createMethodRemapper(MethodVisitor methodVisitor)
    {
        return new MethodRemapper(api, methodVisitor, remapper);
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

    protected ModuleVisitor createModuleRemapper(ModuleVisitor moduleVisitor)
    {
        return new ModuleRemapper(api, moduleVisitor, remapper);
    }

    protected RecordComponentVisitor createRecordComponentRemapper(RecordComponentVisitor recordComponentVisitor)
    {
        return new RecordComponentRemapper(api, recordComponentVisitor, remapper);
    }

    protected final Remapper remapper;
    protected String className;
}
