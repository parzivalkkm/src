// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayProto.java

package org.jf.dexlib2.analysis;

import com.google.common.base.Strings;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.reference.FieldReference;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;
import org.jf.dexlib2.util.TypeUtils;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.analysis:
//            ClassProto, UnresolvedClassException, TypeProto, ClassPath

public class ArrayProto
    implements TypeProto
{

    public ArrayProto(ClassPath classPath, String type)
    {
        this.classPath = classPath;
        int i;
        for(i = 0; type.charAt(i) == '[';)
            if(++i == type.length())
                throw new ExceptionWithContext("Invalid array type: %s", new Object[] {
                    type
                });

        if(i == 0)
        {
            throw new ExceptionWithContext("Invalid array type: %s", new Object[] {
                type
            });
        } else
        {
            dimensions = i;
            elementType = type.substring(i);
            return;
        }
    }

    public String toString()
    {
        return getType();
    }

    public ClassPath getClassPath()
    {
        return classPath;
    }

    public String getType()
    {
        return makeArrayType(elementType, dimensions);
    }

    public int getDimensions()
    {
        return dimensions;
    }

    public boolean isInterface()
    {
        return false;
    }

    public String getElementType()
    {
        return elementType;
    }

    public String getImmediateElementType()
    {
        if(dimensions > 1)
            return makeArrayType(elementType, dimensions - 1);
        else
            return elementType;
    }

    public boolean implementsInterface(String iface)
    {
        return iface.equals("Ljava/lang/Cloneable;") || iface.equals("Ljava/io/Serializable;");
    }

    public String getSuperclass()
    {
        return "Ljava/lang/Object;";
    }

    public TypeProto getCommonSuperclass(TypeProto other)
    {
        if(other instanceof ArrayProto)
        {
            if(TypeUtils.isPrimitiveType(getElementType()) || TypeUtils.isPrimitiveType(((ArrayProto)other).getElementType()))
                if(this.dimensions == ((ArrayProto)other).dimensions && getElementType().equals(((ArrayProto)other).getElementType()))
                    return this;
                else
                    return classPath.getClass("Ljava/lang/Object;");
            if(this.dimensions == ((ArrayProto)other).dimensions)
            {
                TypeProto thisClass = classPath.getClass(elementType);
                TypeProto otherClass = classPath.getClass(((ArrayProto)other).elementType);
                TypeProto mergedClass = thisClass.getCommonSuperclass(otherClass);
                if(thisClass == mergedClass)
                    return this;
                if(otherClass == mergedClass)
                    return other;
                else
                    return classPath.getClass(makeArrayType(mergedClass.getType(), this.dimensions));
            } else
            {
                int dimensions = Math.min(this.dimensions, ((ArrayProto)other).dimensions);
                return classPath.getClass(makeArrayType("Ljava/lang/Object;", dimensions));
            }
        }
        if(other instanceof ClassProto)
        {
            try
            {
                if(other.isInterface() && implementsInterface(other.getType()))
                    return other;
            }
            catch(UnresolvedClassException unresolvedclassexception) { }
            return classPath.getClass("Ljava/lang/Object;");
        } else
        {
            return other.getCommonSuperclass(this);
        }
    }

    private static String makeArrayType(String elementType, int dimensions)
    {
        return (new StringBuilder()).append(BRACKETS.substring(0, dimensions)).append(elementType).toString();
    }

    public FieldReference getFieldByOffset(int fieldOffset)
    {
        if(fieldOffset == 8)
            return new ImmutableFieldReference(getType(), "length", "int");
        else
            return null;
    }

    public Method getMethodByVtableIndex(int vtableIndex)
    {
        return classPath.getClass("Ljava/lang/Object;").getMethodByVtableIndex(vtableIndex);
    }

    public int findMethodIndexInVtable(MethodReference method)
    {
        return classPath.getClass("Ljava/lang/Object;").findMethodIndexInVtable(method);
    }

    protected final ClassPath classPath;
    protected final int dimensions;
    protected final String elementType;
    private static final String BRACKETS = Strings.repeat("[", 256);

}
