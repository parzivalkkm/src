// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SignatureWriter.java

package org.objectweb.asm.signature;


// Referenced classes of package org.objectweb.asm.signature:
//            SignatureVisitor

public class SignatureWriter extends SignatureVisitor
{

    public SignatureWriter()
    {
        this(new StringBuilder());
    }

    private SignatureWriter(StringBuilder stringBuilder)
    {
        super(0x90000);
        argumentStack = 1;
        this.stringBuilder = stringBuilder;
    }

    public void visitFormalTypeParameter(String name)
    {
        if(!hasFormals)
        {
            hasFormals = true;
            stringBuilder.append('<');
        }
        stringBuilder.append(name);
        stringBuilder.append(':');
    }

    public SignatureVisitor visitClassBound()
    {
        return this;
    }

    public SignatureVisitor visitInterfaceBound()
    {
        stringBuilder.append(':');
        return this;
    }

    public SignatureVisitor visitSuperclass()
    {
        endFormals();
        return this;
    }

    public SignatureVisitor visitInterface()
    {
        return this;
    }

    public SignatureVisitor visitParameterType()
    {
        endFormals();
        if(!hasParameters)
        {
            hasParameters = true;
            stringBuilder.append('(');
        }
        return this;
    }

    public SignatureVisitor visitReturnType()
    {
        endFormals();
        if(!hasParameters)
            stringBuilder.append('(');
        stringBuilder.append(')');
        return this;
    }

    public SignatureVisitor visitExceptionType()
    {
        stringBuilder.append('^');
        return this;
    }

    public void visitBaseType(char descriptor)
    {
        stringBuilder.append(descriptor);
    }

    public void visitTypeVariable(String name)
    {
        stringBuilder.append('T');
        stringBuilder.append(name);
        stringBuilder.append(';');
    }

    public SignatureVisitor visitArrayType()
    {
        stringBuilder.append('[');
        return this;
    }

    public void visitClassType(String name)
    {
        stringBuilder.append('L');
        stringBuilder.append(name);
        argumentStack <<= 1;
    }

    public void visitInnerClassType(String name)
    {
        endArguments();
        stringBuilder.append('.');
        stringBuilder.append(name);
        argumentStack <<= 1;
    }

    public void visitTypeArgument()
    {
        if((argumentStack & 1) == 0)
        {
            argumentStack |= 1;
            stringBuilder.append('<');
        }
        stringBuilder.append('*');
    }

    public SignatureVisitor visitTypeArgument(char wildcard)
    {
        if((argumentStack & 1) == 0)
        {
            argumentStack |= 1;
            stringBuilder.append('<');
        }
        if(wildcard != '=')
            stringBuilder.append(wildcard);
        return (argumentStack & 0x80000000) != 0 ? new SignatureWriter(stringBuilder) : this;
    }

    public void visitEnd()
    {
        endArguments();
        stringBuilder.append(';');
    }

    public String toString()
    {
        return stringBuilder.toString();
    }

    private void endFormals()
    {
        if(hasFormals)
        {
            hasFormals = false;
            stringBuilder.append('>');
        }
    }

    private void endArguments()
    {
        if((argumentStack & 1) == 1)
            stringBuilder.append('>');
        argumentStack >>>= 1;
    }

    private final StringBuilder stringBuilder;
    private boolean hasFormals;
    private boolean hasParameters;
    private int argumentStack;
}
