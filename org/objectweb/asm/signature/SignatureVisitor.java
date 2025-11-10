// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureVisitor.java

package org.objectweb.asm.signature;


public abstract class SignatureVisitor
{

    protected SignatureVisitor(int api)
    {
        if(api != 0x90000 && api != 0x80000 && api != 0x70000 && api != 0x60000 && api != 0x50000 && api != 0x40000 && api != 0x10a0000)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported api ").append(api).toString());
        } else
        {
            this.api = api;
            return;
        }
    }

    public void visitFormalTypeParameter(String s)
    {
    }

    public SignatureVisitor visitClassBound()
    {
        return this;
    }

    public SignatureVisitor visitInterfaceBound()
    {
        return this;
    }

    public SignatureVisitor visitSuperclass()
    {
        return this;
    }

    public SignatureVisitor visitInterface()
    {
        return this;
    }

    public SignatureVisitor visitParameterType()
    {
        return this;
    }

    public SignatureVisitor visitReturnType()
    {
        return this;
    }

    public SignatureVisitor visitExceptionType()
    {
        return this;
    }

    public void visitBaseType(char c)
    {
    }

    public void visitTypeVariable(String s)
    {
    }

    public SignatureVisitor visitArrayType()
    {
        return this;
    }

    public void visitClassType(String s)
    {
    }

    public void visitInnerClassType(String s)
    {
    }

    public void visitTypeArgument()
    {
    }

    public SignatureVisitor visitTypeArgument(char wildcard)
    {
        return this;
    }

    public void visitEnd()
    {
    }

    public static final char EXTENDS = 43;
    public static final char SUPER = 45;
    public static final char INSTANCEOF = 61;
    protected final int api;
}
