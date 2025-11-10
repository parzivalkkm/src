// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureRemapper.java

package org.objectweb.asm.commons;

import java.util.ArrayList;
import org.objectweb.asm.signature.SignatureVisitor;

// Referenced classes of package org.objectweb.asm.commons:
//            Remapper

public class SignatureRemapper extends SignatureVisitor
{

    public SignatureRemapper(SignatureVisitor signatureVisitor, Remapper remapper)
    {
        this(0x90000, signatureVisitor, remapper);
    }

    protected SignatureRemapper(int api, SignatureVisitor signatureVisitor, Remapper remapper)
    {
        super(api);
        classNames = new ArrayList();
        this.signatureVisitor = signatureVisitor;
        this.remapper = remapper;
    }

    public void visitClassType(String name)
    {
        classNames.add(name);
        signatureVisitor.visitClassType(remapper.mapType(name));
    }

    public void visitInnerClassType(String name)
    {
        String outerClassName = (String)classNames.remove(classNames.size() - 1);
        String className = (new StringBuilder()).append(outerClassName).append('$').append(name).toString();
        classNames.add(className);
        String remappedOuter = (new StringBuilder()).append(remapper.mapType(outerClassName)).append('$').toString();
        String remappedName = remapper.mapType(className);
        int index = remappedName.startsWith(remappedOuter) ? remappedOuter.length() : remappedName.lastIndexOf('$') + 1;
        signatureVisitor.visitInnerClassType(remappedName.substring(index));
    }

    public void visitFormalTypeParameter(String name)
    {
        signatureVisitor.visitFormalTypeParameter(name);
    }

    public void visitTypeVariable(String name)
    {
        signatureVisitor.visitTypeVariable(name);
    }

    public SignatureVisitor visitArrayType()
    {
        signatureVisitor.visitArrayType();
        return this;
    }

    public void visitBaseType(char descriptor)
    {
        signatureVisitor.visitBaseType(descriptor);
    }

    public SignatureVisitor visitClassBound()
    {
        signatureVisitor.visitClassBound();
        return this;
    }

    public SignatureVisitor visitExceptionType()
    {
        signatureVisitor.visitExceptionType();
        return this;
    }

    public SignatureVisitor visitInterface()
    {
        signatureVisitor.visitInterface();
        return this;
    }

    public SignatureVisitor visitInterfaceBound()
    {
        signatureVisitor.visitInterfaceBound();
        return this;
    }

    public SignatureVisitor visitParameterType()
    {
        signatureVisitor.visitParameterType();
        return this;
    }

    public SignatureVisitor visitReturnType()
    {
        signatureVisitor.visitReturnType();
        return this;
    }

    public SignatureVisitor visitSuperclass()
    {
        signatureVisitor.visitSuperclass();
        return this;
    }

    public void visitTypeArgument()
    {
        signatureVisitor.visitTypeArgument();
    }

    public SignatureVisitor visitTypeArgument(char wildcard)
    {
        signatureVisitor.visitTypeArgument(wildcard);
        return this;
    }

    public void visitEnd()
    {
        signatureVisitor.visitEnd();
        classNames.remove(classNames.size() - 1);
    }

    private final SignatureVisitor signatureVisitor;
    private final Remapper remapper;
    private ArrayList classNames;
}
