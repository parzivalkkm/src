// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorAccess.java

package com.esotericsoftware.reflectasm;

import com.esotericsoftware.asm.ClassWriter;
import com.esotericsoftware.asm.MethodVisitor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

// Referenced classes of package com.esotericsoftware.reflectasm:
//            AccessClassLoader, PublicConstructorAccess

public abstract class ConstructorAccess
{

    public ConstructorAccess()
    {
    }

    public boolean isNonStaticMemberClass()
    {
        return isNonStaticMemberClass;
    }

    public abstract Object newInstance();

    public abstract Object newInstance(Object obj);

    public static ConstructorAccess get(Class type)
    {
        Class enclosingType = type.getEnclosingClass();
        boolean isNonStaticMemberClass = enclosingType != null && type.isMemberClass() && !Modifier.isStatic(type.getModifiers());
        String className = type.getName();
        String accessClassName = (new StringBuilder()).append(className).append("ConstructorAccess").toString();
        if(accessClassName.startsWith("java."))
            accessClassName = (new StringBuilder()).append("reflectasm.").append(accessClassName).toString();
        AccessClassLoader loader = AccessClassLoader.get(type);
        Class accessClass;
        synchronized(loader)
        {
            accessClass = loader.loadAccessClass(accessClassName);
            if(accessClass == null)
            {
                String accessClassNameInternal = accessClassName.replace('.', '/');
                String classNameInternal = className.replace('.', '/');
                Constructor constructor = null;
                int modifiers = 0;
                String enclosingClassNameInternal;
                if(!isNonStaticMemberClass)
                {
                    enclosingClassNameInternal = null;
                    try
                    {
                        constructor = type.getDeclaredConstructor((Class[])null);
                        modifiers = constructor.getModifiers();
                    }
                    catch(Exception ex)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Class cannot be created (missing no-arg constructor): ").append(type.getName()).toString(), ex);
                    }
                    if(Modifier.isPrivate(modifiers))
                        throw new RuntimeException((new StringBuilder()).append("Class cannot be created (the no-arg constructor is private): ").append(type.getName()).toString());
                } else
                {
                    enclosingClassNameInternal = enclosingType.getName().replace('.', '/');
                    try
                    {
                        constructor = type.getDeclaredConstructor(new Class[] {
                            enclosingType
                        });
                        modifiers = constructor.getModifiers();
                    }
                    catch(Exception ex)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Non-static member class cannot be created (missing enclosing class constructor): ").append(type.getName()).toString(), ex);
                    }
                    if(Modifier.isPrivate(modifiers))
                        throw new RuntimeException((new StringBuilder()).append("Non-static member class cannot be created (the enclosing class constructor is private): ").append(type.getName()).toString());
                }
                String superclassNameInternal = Modifier.isPublic(modifiers) ? "com/esotericsoftware/reflectasm/PublicConstructorAccess" : "com/esotericsoftware/reflectasm/ConstructorAccess";
                ClassWriter cw = new ClassWriter(0);
                cw.visit(0x3002d, 33, accessClassNameInternal, null, superclassNameInternal, null);
                insertConstructor(cw, superclassNameInternal);
                insertNewInstance(cw, classNameInternal);
                insertNewInstanceInner(cw, classNameInternal, enclosingClassNameInternal);
                cw.visitEnd();
                accessClass = loader.defineAccessClass(accessClassName, cw.toByteArray());
            }
        }
        ConstructorAccess access;
        try
        {
            access = (ConstructorAccess)accessClass.newInstance();
        }
        catch(Throwable t)
        {
            throw new RuntimeException((new StringBuilder()).append("Exception constructing constructor access class: ").append(accessClassName).toString(), t);
        }
        if(!(access instanceof PublicConstructorAccess) && !AccessClassLoader.areInSameRuntimeClassLoader(type, accessClass))
        {
            throw new RuntimeException((new StringBuilder()).append(isNonStaticMemberClass ? "Non-static member class cannot be created (the enclosing class constructor is protected or package-protected, and its ConstructorAccess could not be defined in the same class loader): " : "Class cannot be created (the no-arg constructor is protected or package-protected, and its ConstructorAccess could not be defined in the same class loader): ").append(type.getName()).toString());
        } else
        {
            access.isNonStaticMemberClass = isNonStaticMemberClass;
            return access;
        }
    }

    private static void insertConstructor(ClassWriter cw, String superclassNameInternal)
    {
        MethodVisitor mv = cw.visitMethod(1, "<init>", "()V", null, null);
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitMethodInsn(183, superclassNameInternal, "<init>", "()V");
        mv.visitInsn(177);
        mv.visitMaxs(1, 1);
        mv.visitEnd();
    }

    static void insertNewInstance(ClassWriter cw, String classNameInternal)
    {
        MethodVisitor mv = cw.visitMethod(1, "newInstance", "()Ljava/lang/Object;", null, null);
        mv.visitCode();
        mv.visitTypeInsn(187, classNameInternal);
        mv.visitInsn(89);
        mv.visitMethodInsn(183, classNameInternal, "<init>", "()V");
        mv.visitInsn(176);
        mv.visitMaxs(2, 1);
        mv.visitEnd();
    }

    static void insertNewInstanceInner(ClassWriter cw, String classNameInternal, String enclosingClassNameInternal)
    {
        MethodVisitor mv = cw.visitMethod(1, "newInstance", "(Ljava/lang/Object;)Ljava/lang/Object;", null, null);
        mv.visitCode();
        if(enclosingClassNameInternal != null)
        {
            mv.visitTypeInsn(187, classNameInternal);
            mv.visitInsn(89);
            mv.visitVarInsn(25, 1);
            mv.visitTypeInsn(192, enclosingClassNameInternal);
            mv.visitInsn(89);
            mv.visitMethodInsn(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            mv.visitInsn(87);
            mv.visitMethodInsn(183, classNameInternal, "<init>", (new StringBuilder()).append("(L").append(enclosingClassNameInternal).append(";)V").toString());
            mv.visitInsn(176);
            mv.visitMaxs(4, 2);
        } else
        {
            mv.visitTypeInsn(187, "java/lang/UnsupportedOperationException");
            mv.visitInsn(89);
            mv.visitLdcInsn("Not an inner class.");
            mv.visitMethodInsn(183, "java/lang/UnsupportedOperationException", "<init>", "(Ljava/lang/String;)V");
            mv.visitInsn(191);
            mv.visitMaxs(3, 2);
        }
        mv.visitEnd();
    }

    boolean isNonStaticMemberClass;
}
