// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassNode.java

package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.tree:
//            Util, ModuleNode, AnnotationNode, TypeAnnotationNode, 
//            InnerClassNode, RecordComponentNode, FieldNode, MethodNode, 
//            UnsupportedClassVersionException

public class ClassNode extends ClassVisitor
{

    public ClassNode()
    {
        this(0x90000);
        if(getClass() != org/objectweb/asm/tree/ClassNode)
            throw new IllegalStateException();
        else
            return;
    }

    public ClassNode(int api)
    {
        super(api);
        interfaces = new ArrayList();
        innerClasses = new ArrayList();
        fields = new ArrayList();
        methods = new ArrayList();
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        this.version = version;
        this.access = access;
        this.name = name;
        this.signature = signature;
        this.superName = superName;
        this.interfaces = Util.asArrayList(interfaces);
    }

    public void visitSource(String file, String debug)
    {
        sourceFile = file;
        sourceDebug = debug;
    }

    public ModuleVisitor visitModule(String name, int access, String version)
    {
        module = new ModuleNode(name, access, version);
        return module;
    }

    public void visitNestHost(String nestHost)
    {
        nestHostClass = nestHost;
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        outerClass = owner;
        outerMethod = name;
        outerMethodDesc = descriptor;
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

    public void visitNestMember(String nestMember)
    {
        nestMembers = Util.add(nestMembers, nestMember);
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        permittedSubclasses = Util.add(permittedSubclasses, permittedSubclass);
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        InnerClassNode innerClass = new InnerClassNode(name, outerName, innerName, access);
        innerClasses.add(innerClass);
    }

    public RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature)
    {
        RecordComponentNode recordComponent = new RecordComponentNode(name, descriptor, signature);
        recordComponents = Util.add(recordComponents, recordComponent);
        return recordComponent;
    }

    public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value)
    {
        FieldNode field = new FieldNode(access, name, descriptor, signature, value);
        fields.add(field);
        return field;
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        MethodNode method = new MethodNode(access, name, descriptor, signature, exceptions);
        methods.add(method);
        return method;
    }

    public void visitEnd()
    {
    }

    public void check(int api)
    {
        if(api < 0x90000 && permittedSubclasses != null)
            throw new UnsupportedClassVersionException();
        if(api < 0x80000 && ((access & 0x10000) != 0 || recordComponents != null))
            throw new UnsupportedClassVersionException();
        if(api < 0x70000 && (nestHostClass != null || nestMembers != null))
            throw new UnsupportedClassVersionException();
        if(api < 0x60000 && module != null)
            throw new UnsupportedClassVersionException();
        if(api < 0x50000)
        {
            if(visibleTypeAnnotations != null && !visibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
            if(invisibleTypeAnnotations != null && !invisibleTypeAnnotations.isEmpty())
                throw new UnsupportedClassVersionException();
        }
        if(visibleAnnotations != null)
        {
            for(int i = visibleAnnotations.size() - 1; i >= 0; i--)
                ((AnnotationNode)visibleAnnotations.get(i)).check(api);

        }
        if(invisibleAnnotations != null)
        {
            for(int i = invisibleAnnotations.size() - 1; i >= 0; i--)
                ((AnnotationNode)invisibleAnnotations.get(i)).check(api);

        }
        if(visibleTypeAnnotations != null)
        {
            for(int i = visibleTypeAnnotations.size() - 1; i >= 0; i--)
                ((TypeAnnotationNode)visibleTypeAnnotations.get(i)).check(api);

        }
        if(invisibleTypeAnnotations != null)
        {
            for(int i = invisibleTypeAnnotations.size() - 1; i >= 0; i--)
                ((TypeAnnotationNode)invisibleTypeAnnotations.get(i)).check(api);

        }
        if(recordComponents != null)
        {
            for(int i = recordComponents.size() - 1; i >= 0; i--)
                ((RecordComponentNode)recordComponents.get(i)).check(api);

        }
        for(int i = fields.size() - 1; i >= 0; i--)
            ((FieldNode)fields.get(i)).check(api);

        for(int i = methods.size() - 1; i >= 0; i--)
            ((MethodNode)methods.get(i)).check(api);

    }

    public void accept(ClassVisitor classVisitor)
    {
        String interfacesArray[] = new String[interfaces.size()];
        interfaces.toArray(interfacesArray);
        classVisitor.visit(version, access, name, signature, superName, interfacesArray);
        if(sourceFile != null || sourceDebug != null)
            classVisitor.visitSource(sourceFile, sourceDebug);
        if(module != null)
            module.accept(classVisitor);
        if(nestHostClass != null)
            classVisitor.visitNestHost(nestHostClass);
        if(outerClass != null)
            classVisitor.visitOuterClass(outerClass, outerMethod, outerMethodDesc);
        int i;
        if(visibleAnnotations != null)
        {
            i = 0;
            for(int n = visibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)visibleAnnotations.get(i);
                annotation.accept(classVisitor.visitAnnotation(annotation.desc, true));
            }

        }
        if(invisibleAnnotations != null)
        {
            i = 0;
            for(int n = invisibleAnnotations.size(); i < n; i++)
            {
                AnnotationNode annotation = (AnnotationNode)invisibleAnnotations.get(i);
                annotation.accept(classVisitor.visitAnnotation(annotation.desc, false));
            }

        }
        if(visibleTypeAnnotations != null)
        {
            i = 0;
            for(int n = visibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)visibleTypeAnnotations.get(i);
                typeAnnotation.accept(classVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, true));
            }

        }
        if(invisibleTypeAnnotations != null)
        {
            i = 0;
            for(int n = invisibleTypeAnnotations.size(); i < n; i++)
            {
                TypeAnnotationNode typeAnnotation = (TypeAnnotationNode)invisibleTypeAnnotations.get(i);
                typeAnnotation.accept(classVisitor.visitTypeAnnotation(typeAnnotation.typeRef, typeAnnotation.typePath, typeAnnotation.desc, false));
            }

        }
        if(attrs != null)
        {
            i = 0;
            for(int n = attrs.size(); i < n; i++)
                classVisitor.visitAttribute((Attribute)attrs.get(i));

        }
        if(nestMembers != null)
        {
            i = 0;
            for(int n = nestMembers.size(); i < n; i++)
                classVisitor.visitNestMember((String)nestMembers.get(i));

        }
        if(permittedSubclasses != null)
        {
            i = 0;
            for(int n = permittedSubclasses.size(); i < n; i++)
                classVisitor.visitPermittedSubclass((String)permittedSubclasses.get(i));

        }
        i = 0;
        for(int n = innerClasses.size(); i < n; i++)
            ((InnerClassNode)innerClasses.get(i)).accept(classVisitor);

        if(recordComponents != null)
        {
            i = 0;
            for(int n = recordComponents.size(); i < n; i++)
                ((RecordComponentNode)recordComponents.get(i)).accept(classVisitor);

        }
        i = 0;
        for(int n = fields.size(); i < n; i++)
            ((FieldNode)fields.get(i)).accept(classVisitor);

        i = 0;
        for(int n = methods.size(); i < n; i++)
            ((MethodNode)methods.get(i)).accept(classVisitor);

        classVisitor.visitEnd();
    }

    public int version;
    public int access;
    public String name;
    public String signature;
    public String superName;
    public List interfaces;
    public String sourceFile;
    public String sourceDebug;
    public ModuleNode module;
    public String outerClass;
    public String outerMethod;
    public String outerMethodDesc;
    public List visibleAnnotations;
    public List invisibleAnnotations;
    public List visibleTypeAnnotations;
    public List invisibleTypeAnnotations;
    public List attrs;
    public List innerClasses;
    public String nestHostClass;
    public List nestMembers;
    public List permittedSubclasses;
    public List recordComponents;
    public List fields;
    public List methods;
}
