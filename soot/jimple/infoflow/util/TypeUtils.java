// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeUtils.java

package soot.jimple.infoflow.util;

import soot.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;

public class TypeUtils
{

    public TypeUtils(InfoflowManager manager)
    {
        this.manager = manager;
    }

    public static boolean isStringType(Type tp)
    {
        if(!(tp instanceof RefType))
        {
            return false;
        } else
        {
            RefType refType = (RefType)tp;
            return refType.getClassName().equals("java.lang.String");
        }
    }

    public static boolean isObjectLikeType(Type tp)
    {
        if(!(tp instanceof RefType))
        {
            return false;
        } else
        {
            RefType rt = (RefType)tp;
            String className = rt.getSootClass().getName();
            return className.equals("java.lang.Object") || className.equals("java.io.Serializable") || className.equals("java.lang.Cloneable");
        }
    }

    public boolean checkCast(Type destType, Type sourceType)
    {
        if(!manager.getConfig().getEnableTypeChecking())
            return true;
        if(sourceType == null)
            return true;
        if(sourceType == destType)
            return true;
        FastHierarchy hierarchy = manager.getHierarchy();
        if(hierarchy != null && (hierarchy.canStoreType(destType, sourceType) || manager.getHierarchy().canStoreType(sourceType, destType)))
            return true;
        return (destType instanceof PrimType) && (sourceType instanceof PrimType);
    }

    public boolean checkCast(AccessPath accessPath, Type type)
    {
        if(!manager.getConfig().getEnableTypeChecking())
            return true;
        int fieldStartIdx = 0;
        if(accessPath.isStaticFieldRef())
        {
            if(!checkCast(type, accessPath.getFirstFieldType()))
                return false;
            if(isPrimitiveArray(type) && accessPath.getFieldCount() > 1)
                return false;
            fieldStartIdx = 1;
        } else
        {
            if(!checkCast(type, accessPath.getBaseType()))
                return false;
            if(isPrimitiveArray(type) && !accessPath.isLocal())
                return false;
        }
        return !accessPath.isFieldRef() || accessPath.getFieldCount() <= fieldStartIdx || checkCast(type, ((Type) (accessPath.getFields()[fieldStartIdx].getDeclaringClass().getType())));
    }

    public static boolean isPrimitiveArray(Type type)
    {
        if(type instanceof ArrayType)
        {
            ArrayType at = (ArrayType)type;
            if(at.getArrayElementType() instanceof PrimType)
                return true;
        }
        return false;
    }

    public boolean hasCompatibleTypesForCall(AccessPath apBase, SootClass dest)
    {
        if(!manager.getConfig().getEnableTypeChecking())
            return true;
        if(apBase.getBaseType() instanceof PrimType)
            return false;
        if(apBase.getBaseType() instanceof ArrayType)
            return dest.getName().equals("java.lang.Object");
        else
            return checkCast(apBase, dest.getType());
    }

    public static Type getMorePreciseType(Type tp1, Type tp2)
    {
        FastHierarchy fastHierarchy = Scene.v().getOrMakeFastHierarchy();
        if(tp1 == null)
            return tp2;
        if(tp2 == null)
            return tp1;
        if(tp1 == tp2)
            return tp1;
        if(isObjectLikeType(tp1))
            return tp2;
        if(isObjectLikeType(tp2))
            return tp1;
        if((tp1 instanceof PrimType) && (tp2 instanceof PrimType))
            return tp1;
        if(fastHierarchy.canStoreType(tp2, tp1))
            return tp2;
        if(fastHierarchy.canStoreType(tp1, tp2))
            return tp1;
        if((tp1 instanceof ArrayType) && (tp2 instanceof ArrayType))
        {
            ArrayType at1 = (ArrayType)tp1;
            ArrayType at2 = (ArrayType)tp2;
            if(at1.numDimensions != at2.numDimensions)
                return null;
            Type preciseType = getMorePreciseType(at1.getElementType(), at2.getElementType());
            if(preciseType == null)
                return null;
            else
                return ArrayType.v(preciseType, at1.numDimensions);
        }
        if(tp1 instanceof ArrayType)
        {
            ArrayType at = (ArrayType)tp1;
            return getMorePreciseType(at.getElementType(), tp2);
        }
        if(tp2 instanceof ArrayType)
        {
            ArrayType at = (ArrayType)tp2;
            return getMorePreciseType(tp1, at.getElementType());
        } else
        {
            return null;
        }
    }

    public static String getMorePreciseType(String tp1, String tp2)
    {
        Type newType = getMorePreciseType(getTypeFromString(tp1), getTypeFromString(tp2));
        return newType != null ? (new StringBuilder()).append("").append(newType).toString() : null;
    }

    public static Type getTypeFromString(String type)
    {
        if(type == null || type.isEmpty())
            return null;
        int numDimensions = 0;
        for(; type.endsWith("[]"); type = type.substring(0, type.length() - 2))
            numDimensions++;

        Type t;
        if(type.equals("int"))
            t = IntType.v();
        else
        if(type.equals("long"))
            t = LongType.v();
        else
        if(type.equals("float"))
            t = FloatType.v();
        else
        if(type.equals("double"))
            t = DoubleType.v();
        else
        if(type.equals("boolean"))
            t = BooleanType.v();
        else
        if(type.equals("char"))
            t = CharType.v();
        else
        if(type.equals("short"))
            t = ShortType.v();
        else
        if(type.equals("byte"))
            t = ByteType.v();
        else
        if(Scene.v().containsClass(type))
            t = RefType.v(type);
        else
            return null;
        if(numDimensions == 0)
            return t;
        else
            return ArrayType.v(t, numDimensions);
    }

    public static Type buildArrayOrAddDimension(Type type, Type arrayType)
    {
        if(!(type instanceof ArrayType))
            return arrayType;
        if(type instanceof ArrayType)
        {
            ArrayType array = (ArrayType)type;
            if(array.numDimensions >= 3)
                return null;
            else
                return array.makeArrayType();
        } else
        {
            return ArrayType.v(type, 1);
        }
    }

    private final InfoflowManager manager;
}
