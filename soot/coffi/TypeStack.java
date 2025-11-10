// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeStack.java

package soot.coffi;

import java.io.PrintStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

class TypeStack
{

    private TypeStack()
    {
    }

    public Object clone()
    {
        TypeStack newTypeStack = new TypeStack();
        newTypeStack.types = (Type[])types.clone();
        return newTypeStack;
    }

    public static TypeStack v()
    {
        TypeStack typeStack = new TypeStack();
        typeStack.types = new Type[0];
        return typeStack;
    }

    public TypeStack pop()
    {
        TypeStack newStack = new TypeStack();
        newStack.types = new Type[types.length - 1];
        System.arraycopy(types, 0, newStack.types, 0, types.length - 1);
        return newStack;
    }

    public TypeStack push(Type type)
    {
        TypeStack newStack = new TypeStack();
        newStack.types = new Type[types.length + 1];
        System.arraycopy(types, 0, newStack.types, 0, types.length);
        newStack.types[types.length] = type;
        return newStack;
    }

    public Type get(int index)
    {
        return types[index];
    }

    public int topIndex()
    {
        return types.length - 1;
    }

    public Type top()
    {
        if(types.length == 0)
            throw new RuntimeException("TypeStack is empty");
        else
            return types[types.length - 1];
    }

    public boolean equals(Object object)
    {
        if(object instanceof TypeStack)
        {
            TypeStack otherStack = (TypeStack)object;
            if(otherStack.types.length != types.length)
                return false;
            Type atype[] = types;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type element = atype[j];
                if(!element.equals(element))
                    return false;
            }

            return true;
        } else
        {
            return false;
        }
    }

    public TypeStack merge(TypeStack other)
    {
        if(types.length != other.types.length)
            throw new RuntimeException((new StringBuilder()).append("TypeStack merging failed; unequal stack lengths: ").append(types.length).append(" and ").append(other.types.length).toString());
        TypeStack newStack = new TypeStack();
        newStack.types = new Type[other.types.length];
        for(int i = 0; i < types.length; i++)
        {
            if(types[i].equals(other.types[i]))
            {
                newStack.types[i] = types[i];
                continue;
            }
            if(!(types[i] instanceof ArrayType) && !(types[i] instanceof RefType) || !(other.types[i] instanceof RefType) && !(other.types[i] instanceof ArrayType))
                throw new RuntimeException((new StringBuilder()).append("TypeStack merging failed; incompatible types ").append(types[i]).append(" and ").append(other.types[i]).toString());
            newStack.types[i] = RefType.v("java.lang.Object");
        }

        return newStack;
    }

    public void print(PrintStream out)
    {
        for(int i = types.length - 1; i >= 0; i--)
            out.println((new StringBuilder()).append(i).append(": ").append(types[i].toString()).toString());

        if(types.length == 0)
            out.println("<empty>");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/TypeStack);
    private Type types[];

}
