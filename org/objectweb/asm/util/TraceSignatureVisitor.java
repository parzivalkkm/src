// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraceSignatureVisitor.java

package org.objectweb.asm.util;

import java.util.*;
import org.objectweb.asm.signature.SignatureVisitor;

public final class TraceSignatureVisitor extends SignatureVisitor
{

    public TraceSignatureVisitor(int accessFlags)
    {
        super(0x90000);
        separator = "";
        isInterface = (accessFlags & 0x200) != 0;
        declaration = new StringBuilder();
    }

    private TraceSignatureVisitor(StringBuilder stringBuilder)
    {
        super(0x90000);
        separator = "";
        isInterface = false;
        declaration = stringBuilder;
    }

    public void visitFormalTypeParameter(String name)
    {
        declaration.append(formalTypeParameterVisited ? ", " : "<").append(name);
        formalTypeParameterVisited = true;
        interfaceBoundVisited = false;
    }

    public SignatureVisitor visitClassBound()
    {
        separator = " extends ";
        startType();
        return this;
    }

    public SignatureVisitor visitInterfaceBound()
    {
        separator = interfaceBoundVisited ? ", " : " extends ";
        interfaceBoundVisited = true;
        startType();
        return this;
    }

    public SignatureVisitor visitSuperclass()
    {
        endFormals();
        separator = " extends ";
        startType();
        return this;
    }

    public SignatureVisitor visitInterface()
    {
        if(interfaceVisited)
        {
            separator = ", ";
        } else
        {
            separator = isInterface ? " extends " : " implements ";
            interfaceVisited = true;
        }
        startType();
        return this;
    }

    public SignatureVisitor visitParameterType()
    {
        endFormals();
        if(parameterTypeVisited)
        {
            declaration.append(", ");
        } else
        {
            declaration.append('(');
            parameterTypeVisited = true;
        }
        startType();
        return this;
    }

    public SignatureVisitor visitReturnType()
    {
        endFormals();
        if(parameterTypeVisited)
            parameterTypeVisited = false;
        else
            declaration.append('(');
        declaration.append(')');
        returnType = new StringBuilder();
        return new TraceSignatureVisitor(returnType);
    }

    public SignatureVisitor visitExceptionType()
    {
        if(exceptions == null)
            exceptions = new StringBuilder();
        else
            exceptions.append(", ");
        return new TraceSignatureVisitor(exceptions);
    }

    public void visitBaseType(char descriptor)
    {
        String baseType = (String)BASE_TYPES.get(Character.valueOf(descriptor));
        if(baseType == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            declaration.append(baseType);
            endType();
            return;
        }
    }

    public void visitTypeVariable(String name)
    {
        declaration.append(separator).append(name);
        separator = "";
        endType();
    }

    public SignatureVisitor visitArrayType()
    {
        startType();
        arrayStack |= 1;
        return this;
    }

    public void visitClassType(String name)
    {
        if("java/lang/Object".equals(name))
        {
            boolean needObjectClass = argumentStack % 2 != 0 || parameterTypeVisited;
            if(needObjectClass)
                declaration.append(separator).append(name.replace('/', '.'));
        } else
        {
            declaration.append(separator).append(name.replace('/', '.'));
        }
        separator = "";
        argumentStack *= 2;
    }

    public void visitInnerClassType(String name)
    {
        if(argumentStack % 2 != 0)
            declaration.append('>');
        argumentStack /= 2;
        declaration.append('.');
        declaration.append(separator).append(name.replace('/', '.'));
        separator = "";
        argumentStack *= 2;
    }

    public void visitTypeArgument()
    {
        if(argumentStack % 2 == 0)
        {
            argumentStack++;
            declaration.append('<');
        } else
        {
            declaration.append(", ");
        }
        declaration.append('?');
    }

    public SignatureVisitor visitTypeArgument(char tag)
    {
        if(argumentStack % 2 == 0)
        {
            argumentStack++;
            declaration.append('<');
        } else
        {
            declaration.append(", ");
        }
        if(tag == '+')
            declaration.append("? extends ");
        else
        if(tag == '-')
            declaration.append("? super ");
        startType();
        return this;
    }

    public void visitEnd()
    {
        if(argumentStack % 2 != 0)
            declaration.append('>');
        argumentStack /= 2;
        endType();
    }

    public String getDeclaration()
    {
        return declaration.toString();
    }

    public String getReturnType()
    {
        return returnType != null ? returnType.toString() : null;
    }

    public String getExceptions()
    {
        return exceptions != null ? exceptions.toString() : null;
    }

    private void endFormals()
    {
        if(formalTypeParameterVisited)
        {
            declaration.append('>');
            formalTypeParameterVisited = false;
        }
    }

    private void startType()
    {
        arrayStack *= 2;
    }

    private void endType()
    {
        if(arrayStack % 2 == 0)
            arrayStack /= 2;
        else
            while(arrayStack % 2 != 0) 
            {
                arrayStack /= 2;
                declaration.append("[]");
            }
    }

    private static final String COMMA_SEPARATOR = ", ";
    private static final String EXTENDS_SEPARATOR = " extends ";
    private static final String IMPLEMENTS_SEPARATOR = " implements ";
    private static final Map BASE_TYPES;
    private final boolean isInterface;
    private final StringBuilder declaration;
    private StringBuilder returnType;
    private StringBuilder exceptions;
    private boolean formalTypeParameterVisited;
    private boolean interfaceBoundVisited;
    private boolean parameterTypeVisited;
    private boolean interfaceVisited;
    private int argumentStack;
    private int arrayStack;
    private String separator;

    static 
    {
        HashMap baseTypes = new HashMap();
        baseTypes.put(Character.valueOf('Z'), "boolean");
        baseTypes.put(Character.valueOf('B'), "byte");
        baseTypes.put(Character.valueOf('C'), "char");
        baseTypes.put(Character.valueOf('S'), "short");
        baseTypes.put(Character.valueOf('I'), "int");
        baseTypes.put(Character.valueOf('J'), "long");
        baseTypes.put(Character.valueOf('F'), "float");
        baseTypes.put(Character.valueOf('D'), "double");
        baseTypes.put(Character.valueOf('V'), "void");
        BASE_TYPES = Collections.unmodifiableMap(baseTypes);
    }
}
