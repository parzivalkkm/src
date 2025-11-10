// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetTypeFactory.java

package soot.dotnet.types;

import java.util.*;
import soot.*;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.jimple.*;

// Referenced classes of package soot.dotnet.types:
//            DotnetBasicTypes

public class DotnetTypeFactory
{

    public DotnetTypeFactory()
    {
    }

    public static Type toSootType(String type)
    {
        if(type.equals(IntType.v().getTypeAsString()) || type.equals("System.IntPtr") || type.equals("System.UIntPtr") || type.equals("nint") || type.equals("nuint"))
            return IntType.v();
        if(type.equals(ByteType.v().getTypeAsString()))
            return ByteType.v();
        if(type.equals(CharType.v().getTypeAsString()))
            return CharType.v();
        if(type.equals(DoubleType.v().getTypeAsString()))
            return DoubleType.v();
        if(type.equals(FloatType.v().getTypeAsString()))
            return FloatType.v();
        if(type.equals(LongType.v().getTypeAsString()))
            return LongType.v();
        if(type.equals(ShortType.v().getTypeAsString()))
            return ShortType.v();
        if(type.equals(BooleanType.v().getTypeAsString()))
            return BooleanType.v();
        if(type.equals("System.Void"))
            return VoidType.v();
        if(type.equals("System.UInt32"))
            return IntType.v();
        if(type.equals("System.SByte"))
            return ByteType.v();
        if(type.equals("System.Decimal"))
            return DoubleType.v();
        if(type.equals("System.UInt64"))
            return LongType.v();
        if(type.equals("System.UInt16"))
            return ShortType.v();
        if(type.startsWith("`") || type.startsWith("``"))
            return RefType.v("System.Object");
        else
            return RefType.v(type);
    }

    public static Type toSootType(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeDefinition dotnetType)
    {
        if(dotnetType.getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.ARRAY) || dotnetType.getTypeKind().equals(soot.dotnet.proto.ProtoAssemblyAllTypes.TypeKindDef.BY_REF_AND_ARRAY))
            return ArrayType.v(toSootType(dotnetType.getFullname()), dotnetType.getArrayDimensions());
        else
            return toSootType(dotnetType.getFullname());
    }

    public static Type toSootType(Type type)
    {
        if(type instanceof RefType)
            return toSootType(type.toString());
        else
            return type;
    }

    public static List toSootTypeList(List types)
    {
        ArrayList ret = new ArrayList();
        String type;
        for(Iterator iterator = types.iterator(); iterator.hasNext(); ret.add(toSootType(type)))
            type = (String)iterator.next();

        return ret;
    }

    public static Value initType(Local variable)
    {
        Type t = variable.getType();
        return initType(t);
    }

    public static Value initType(Type t)
    {
        if(t instanceof IntType)
            return IntConstant.v(0);
        if(t instanceof FloatType)
            return FloatConstant.v(0.0F);
        if(t instanceof DoubleType)
            return DoubleConstant.v(0.0D);
        if(t instanceof LongType)
            return LongConstant.v(0L);
        if((t instanceof ByteType) || (t instanceof BooleanType) || (t instanceof ShortType) || (t instanceof CharType))
            return IntConstant.v(0);
        else
            return NullConstant.v();
    }

    public static List listOfCilPrimitives()
    {
        ArrayList lst = new ArrayList();
        lst.add("System.IntPtr");
        lst.add("System.UIntPtr");
        lst.add("nint");
        lst.add("nuint");
        lst.add("System.UInt32");
        lst.add("System.SByte");
        lst.add("System.Decimal");
        lst.add("System.UInt64");
        lst.add("System.UInt16");
        return lst;
    }
}
