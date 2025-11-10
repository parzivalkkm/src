// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticInitMerger.java

package org.objectweb.asm.commons;

import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;

public class StaticInitMerger extends ClassVisitor
{

    public StaticInitMerger(String prefix, ClassVisitor classVisitor)
    {
        this(0x90000, prefix, classVisitor);
    }

    protected StaticInitMerger(int api, String prefix, ClassVisitor classVisitor)
    {
        super(api, classVisitor);
        renamedClinitMethodPrefix = prefix;
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        super.visit(version, access, name, signature, superName, interfaces);
        owner = name;
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        MethodVisitor methodVisitor;
        if("<clinit>".equals(name))
        {
            int newAccess = 10;
            String newName = (new StringBuilder()).append(renamedClinitMethodPrefix).append(numClinitMethods++).toString();
            methodVisitor = super.visitMethod(newAccess, newName, descriptor, signature, exceptions);
            if(mergedClinitVisitor == null)
                mergedClinitVisitor = super.visitMethod(newAccess, name, descriptor, null, null);
            mergedClinitVisitor.visitMethodInsn(184, owner, newName, descriptor, false);
        } else
        {
            methodVisitor = super.visitMethod(access, name, descriptor, signature, exceptions);
        }
        return methodVisitor;
    }

    public void visitEnd()
    {
        if(mergedClinitVisitor != null)
        {
            mergedClinitVisitor.visitInsn(177);
            mergedClinitVisitor.visitMaxs(0, 0);
        }
        super.visitEnd();
    }

    private String owner;
    private final String renamedClinitMethodPrefix;
    private int numClinitMethods;
    private MethodVisitor mergedClinitVisitor;
}
