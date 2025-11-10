// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeArray.java

package soot.coffi;

import java.io.PrintStream;
import soot.*;

// Referenced classes of package soot.coffi:
//            UnusuableType

class TypeArray
{

    private TypeArray()
    {
    }

    public static TypeArray v(int size)
    {
        TypeArray newArray = new TypeArray();
        newArray.types = new Type[size];
        for(int i = 0; i < size; i++)
            newArray.types[i] = UnusuableType.v();

        return newArray;
    }

    public Type get(int index)
    {
        return types[index];
    }

    public TypeArray set(int index, Type type)
    {
        TypeArray newArray = new TypeArray();
        newArray.types = (Type[])types.clone();
        newArray.types[index] = type;
        return newArray;
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof TypeArray)
        {
            TypeArray other = (TypeArray)obj;
            if(types.length != other.types.length)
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

    public TypeArray merge(TypeArray otherArray)
    {
        TypeArray newArray = new TypeArray();
        if(types.length != otherArray.types.length)
            throw new RuntimeException("Merging of type arrays failed; unequal array length");
        newArray.types = new Type[types.length];
        for(int i = 0; i < types.length; i++)
        {
            if(types[i].equals(otherArray.types[i]))
            {
                newArray.types[i] = types[i];
                continue;
            }
            if(((types[i] instanceof ArrayType) || (types[i] instanceof RefType)) && ((otherArray.types[i] instanceof ArrayType) || (otherArray.types[i] instanceof RefType)))
                newArray.types[i] = Scene.v().getObjectType();
            else
                newArray.types[i] = UnusuableType.v();
        }

        return newArray;
    }

    public void print(PrintStream out)
    {
        for(int i = 0; i < types.length; i++)
            out.println((new StringBuilder()).append(i).append(": ").append(types[i].toString()).toString());

    }

    private Type types[];
}
