// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldType.java

package com.google.protobuf;

import java.lang.reflect.*;
import java.util.List;

// Referenced classes of package com.google.protobuf:
//            JavaType

public final class FieldType extends Enum
{
    static final class Collection extends Enum
    {

        public static Collection[] values()
        {
            return (Collection[])$VALUES.clone();
        }

        public static Collection valueOf(String name)
        {
            return (Collection)Enum.valueOf(com/google/protobuf/FieldType$Collection, name);
        }

        public boolean isList()
        {
            return isList;
        }

        public static final Collection SCALAR;
        public static final Collection VECTOR;
        public static final Collection PACKED_VECTOR;
        public static final Collection MAP;
        private final boolean isList;
        private static final Collection $VALUES[];

        static 
        {
            SCALAR = new Collection("SCALAR", 0, false);
            VECTOR = new Collection("VECTOR", 1, true);
            PACKED_VECTOR = new Collection("PACKED_VECTOR", 2, true);
            MAP = new Collection("MAP", 3, false);
            $VALUES = (new Collection[] {
                SCALAR, VECTOR, PACKED_VECTOR, MAP
            });
        }

        private Collection(String s, int i, boolean isList)
        {
            super(s, i);
            this.isList = isList;
        }
    }


    public static FieldType[] values()
    {
        return (FieldType[])$VALUES.clone();
    }

    public static FieldType valueOf(String name)
    {
        return (FieldType)Enum.valueOf(com/google/protobuf/FieldType, name);
    }

    private FieldType(String s, int i, int id, Collection collection, JavaType javaType)
    {
        super(s, i);
        this.id = id;
        this.collection = collection;
        this.javaType = javaType;
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$FieldType$Collection[];
            static final int $SwitchMap$com$google$protobuf$JavaType[];

            static 
            {
                $SwitchMap$com$google$protobuf$JavaType = new int[JavaType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.BYTE_STRING.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.MESSAGE.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$JavaType[JavaType.STRING.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                $SwitchMap$com$google$protobuf$FieldType$Collection = new int[Collection.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.MAP.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.VECTOR.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$FieldType$Collection[Collection.SCALAR.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.FieldType.Collection[collection.ordinal()])
        {
        case 1: // '\001'
            elementType = javaType.getBoxedType();
            break;

        case 2: // '\002'
            elementType = javaType.getBoxedType();
            break;

        case 3: // '\003'
        default:
            elementType = null;
            break;
        }
        boolean primitiveScalar = false;
        if(collection == Collection.SCALAR)
            switch(_cls1..SwitchMap.com.google.protobuf.JavaType[javaType.ordinal()])
            {
            default:
                primitiveScalar = true;
                break;

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
                break;
            }
        this.primitiveScalar = primitiveScalar;
    }

    public int id()
    {
        return id;
    }

    public JavaType getJavaType()
    {
        return javaType;
    }

    public boolean isPacked()
    {
        return Collection.PACKED_VECTOR.equals(collection);
    }

    public boolean isPrimitiveScalar()
    {
        return primitiveScalar;
    }

    public boolean isScalar()
    {
        return collection == Collection.SCALAR;
    }

    public boolean isList()
    {
        return collection.isList();
    }

    public boolean isMap()
    {
        return collection == Collection.MAP;
    }

    public boolean isValidForField(Field field)
    {
        if(Collection.VECTOR.equals(collection))
            return isValidForList(field);
        else
            return javaType.getType().isAssignableFrom(field.getType());
    }

    private boolean isValidForList(Field field)
    {
        Class clazz = field.getType();
        if(!javaType.getType().isAssignableFrom(clazz))
            return false;
        Type types[] = EMPTY_TYPES;
        Type genericType = field.getGenericType();
        if(genericType instanceof ParameterizedType)
            types = ((ParameterizedType)field.getGenericType()).getActualTypeArguments();
        Type listParameter = getListParameter(clazz, types);
        if(!(listParameter instanceof Class))
            return true;
        else
            return elementType.isAssignableFrom((Class)listParameter);
    }

    public static FieldType forId(int id)
    {
        if(id < 0 || id >= VALUES.length)
            return null;
        else
            return VALUES[id];
    }

    private static Type getGenericSuperList(Class clazz)
    {
        Type genericInterfaces[] = clazz.getGenericInterfaces();
        Type atype[] = genericInterfaces;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type genericInterface = atype[j];
            if(!(genericInterface instanceof ParameterizedType))
                continue;
            ParameterizedType parameterizedType = (ParameterizedType)genericInterface;
            Class rawType = (Class)parameterizedType.getRawType();
            if(java/util/List.isAssignableFrom(rawType))
                return genericInterface;
        }

        Type type = clazz.getGenericSuperclass();
        if(type instanceof ParameterizedType)
        {
            ParameterizedType parameterizedType = (ParameterizedType)type;
            Class rawType = (Class)parameterizedType.getRawType();
            if(java/util/List.isAssignableFrom(rawType))
                return type;
        }
        return null;
    }

    private static Type getListParameter(Class clazz, Type realTypes[])
    {
label0:
        do
        {
            if(clazz == java/util/List)
                break;
            Type genericType = getGenericSuperList(clazz);
            if(genericType instanceof ParameterizedType)
            {
                ParameterizedType parameterizedType = (ParameterizedType)genericType;
                Type superArgs[] = parameterizedType.getActualTypeArguments();
                for(int i = 0; i < superArgs.length; i++)
                {
                    Type superArg = superArgs[i];
                    if(!(superArg instanceof TypeVariable))
                        continue;
                    TypeVariable clazzParams[] = clazz.getTypeParameters();
                    if(realTypes.length != clazzParams.length)
                        throw new RuntimeException("Type array mismatch");
                    boolean foundReplacement = false;
                    int j = 0;
                    do
                    {
                        if(j >= clazzParams.length)
                            break;
                        if(superArg == clazzParams[j])
                        {
                            Type realType = realTypes[j];
                            superArgs[i] = realType;
                            foundReplacement = true;
                            break;
                        }
                        j++;
                    } while(true);
                    if(!foundReplacement)
                        throw new RuntimeException((new StringBuilder()).append("Unable to find replacement for ").append(superArg).toString());
                }

                Class parent = (Class)parameterizedType.getRawType();
                realTypes = superArgs;
                clazz = parent;
                continue;
            }
            realTypes = EMPTY_TYPES;
            Class aclass[] = clazz.getInterfaces();
            int k = aclass.length;
            int l = 0;
            do
            {
                if(l >= k)
                    break;
                Class iface = aclass[l];
                if(java/util/List.isAssignableFrom(iface))
                {
                    clazz = iface;
                    continue label0;
                }
                l++;
            } while(true);
            clazz = clazz.getSuperclass();
        } while(true);
        if(realTypes.length != 1)
            throw new RuntimeException("Unable to identify parameter type for List<T>");
        else
            return realTypes[0];
    }

    public static final FieldType DOUBLE;
    public static final FieldType FLOAT;
    public static final FieldType INT64;
    public static final FieldType UINT64;
    public static final FieldType INT32;
    public static final FieldType FIXED64;
    public static final FieldType FIXED32;
    public static final FieldType BOOL;
    public static final FieldType STRING;
    public static final FieldType MESSAGE;
    public static final FieldType BYTES;
    public static final FieldType UINT32;
    public static final FieldType ENUM;
    public static final FieldType SFIXED32;
    public static final FieldType SFIXED64;
    public static final FieldType SINT32;
    public static final FieldType SINT64;
    public static final FieldType GROUP;
    public static final FieldType DOUBLE_LIST;
    public static final FieldType FLOAT_LIST;
    public static final FieldType INT64_LIST;
    public static final FieldType UINT64_LIST;
    public static final FieldType INT32_LIST;
    public static final FieldType FIXED64_LIST;
    public static final FieldType FIXED32_LIST;
    public static final FieldType BOOL_LIST;
    public static final FieldType STRING_LIST;
    public static final FieldType MESSAGE_LIST;
    public static final FieldType BYTES_LIST;
    public static final FieldType UINT32_LIST;
    public static final FieldType ENUM_LIST;
    public static final FieldType SFIXED32_LIST;
    public static final FieldType SFIXED64_LIST;
    public static final FieldType SINT32_LIST;
    public static final FieldType SINT64_LIST;
    public static final FieldType DOUBLE_LIST_PACKED;
    public static final FieldType FLOAT_LIST_PACKED;
    public static final FieldType INT64_LIST_PACKED;
    public static final FieldType UINT64_LIST_PACKED;
    public static final FieldType INT32_LIST_PACKED;
    public static final FieldType FIXED64_LIST_PACKED;
    public static final FieldType FIXED32_LIST_PACKED;
    public static final FieldType BOOL_LIST_PACKED;
    public static final FieldType UINT32_LIST_PACKED;
    public static final FieldType ENUM_LIST_PACKED;
    public static final FieldType SFIXED32_LIST_PACKED;
    public static final FieldType SFIXED64_LIST_PACKED;
    public static final FieldType SINT32_LIST_PACKED;
    public static final FieldType SINT64_LIST_PACKED;
    public static final FieldType GROUP_LIST;
    public static final FieldType MAP;
    private final JavaType javaType;
    private final int id;
    private final Collection collection;
    private final Class elementType;
    private final boolean primitiveScalar;
    private static final FieldType VALUES[];
    private static final Type EMPTY_TYPES[] = new Type[0];
    private static final FieldType $VALUES[];

    static 
    {
        DOUBLE = new FieldType("DOUBLE", 0, 0, Collection.SCALAR, JavaType.DOUBLE);
        FLOAT = new FieldType("FLOAT", 1, 1, Collection.SCALAR, JavaType.FLOAT);
        INT64 = new FieldType("INT64", 2, 2, Collection.SCALAR, JavaType.LONG);
        UINT64 = new FieldType("UINT64", 3, 3, Collection.SCALAR, JavaType.LONG);
        INT32 = new FieldType("INT32", 4, 4, Collection.SCALAR, JavaType.INT);
        FIXED64 = new FieldType("FIXED64", 5, 5, Collection.SCALAR, JavaType.LONG);
        FIXED32 = new FieldType("FIXED32", 6, 6, Collection.SCALAR, JavaType.INT);
        BOOL = new FieldType("BOOL", 7, 7, Collection.SCALAR, JavaType.BOOLEAN);
        STRING = new FieldType("STRING", 8, 8, Collection.SCALAR, JavaType.STRING);
        MESSAGE = new FieldType("MESSAGE", 9, 9, Collection.SCALAR, JavaType.MESSAGE);
        BYTES = new FieldType("BYTES", 10, 10, Collection.SCALAR, JavaType.BYTE_STRING);
        UINT32 = new FieldType("UINT32", 11, 11, Collection.SCALAR, JavaType.INT);
        ENUM = new FieldType("ENUM", 12, 12, Collection.SCALAR, JavaType.ENUM);
        SFIXED32 = new FieldType("SFIXED32", 13, 13, Collection.SCALAR, JavaType.INT);
        SFIXED64 = new FieldType("SFIXED64", 14, 14, Collection.SCALAR, JavaType.LONG);
        SINT32 = new FieldType("SINT32", 15, 15, Collection.SCALAR, JavaType.INT);
        SINT64 = new FieldType("SINT64", 16, 16, Collection.SCALAR, JavaType.LONG);
        GROUP = new FieldType("GROUP", 17, 17, Collection.SCALAR, JavaType.MESSAGE);
        DOUBLE_LIST = new FieldType("DOUBLE_LIST", 18, 18, Collection.VECTOR, JavaType.DOUBLE);
        FLOAT_LIST = new FieldType("FLOAT_LIST", 19, 19, Collection.VECTOR, JavaType.FLOAT);
        INT64_LIST = new FieldType("INT64_LIST", 20, 20, Collection.VECTOR, JavaType.LONG);
        UINT64_LIST = new FieldType("UINT64_LIST", 21, 21, Collection.VECTOR, JavaType.LONG);
        INT32_LIST = new FieldType("INT32_LIST", 22, 22, Collection.VECTOR, JavaType.INT);
        FIXED64_LIST = new FieldType("FIXED64_LIST", 23, 23, Collection.VECTOR, JavaType.LONG);
        FIXED32_LIST = new FieldType("FIXED32_LIST", 24, 24, Collection.VECTOR, JavaType.INT);
        BOOL_LIST = new FieldType("BOOL_LIST", 25, 25, Collection.VECTOR, JavaType.BOOLEAN);
        STRING_LIST = new FieldType("STRING_LIST", 26, 26, Collection.VECTOR, JavaType.STRING);
        MESSAGE_LIST = new FieldType("MESSAGE_LIST", 27, 27, Collection.VECTOR, JavaType.MESSAGE);
        BYTES_LIST = new FieldType("BYTES_LIST", 28, 28, Collection.VECTOR, JavaType.BYTE_STRING);
        UINT32_LIST = new FieldType("UINT32_LIST", 29, 29, Collection.VECTOR, JavaType.INT);
        ENUM_LIST = new FieldType("ENUM_LIST", 30, 30, Collection.VECTOR, JavaType.ENUM);
        SFIXED32_LIST = new FieldType("SFIXED32_LIST", 31, 31, Collection.VECTOR, JavaType.INT);
        SFIXED64_LIST = new FieldType("SFIXED64_LIST", 32, 32, Collection.VECTOR, JavaType.LONG);
        SINT32_LIST = new FieldType("SINT32_LIST", 33, 33, Collection.VECTOR, JavaType.INT);
        SINT64_LIST = new FieldType("SINT64_LIST", 34, 34, Collection.VECTOR, JavaType.LONG);
        DOUBLE_LIST_PACKED = new FieldType("DOUBLE_LIST_PACKED", 35, 35, Collection.PACKED_VECTOR, JavaType.DOUBLE);
        FLOAT_LIST_PACKED = new FieldType("FLOAT_LIST_PACKED", 36, 36, Collection.PACKED_VECTOR, JavaType.FLOAT);
        INT64_LIST_PACKED = new FieldType("INT64_LIST_PACKED", 37, 37, Collection.PACKED_VECTOR, JavaType.LONG);
        UINT64_LIST_PACKED = new FieldType("UINT64_LIST_PACKED", 38, 38, Collection.PACKED_VECTOR, JavaType.LONG);
        INT32_LIST_PACKED = new FieldType("INT32_LIST_PACKED", 39, 39, Collection.PACKED_VECTOR, JavaType.INT);
        FIXED64_LIST_PACKED = new FieldType("FIXED64_LIST_PACKED", 40, 40, Collection.PACKED_VECTOR, JavaType.LONG);
        FIXED32_LIST_PACKED = new FieldType("FIXED32_LIST_PACKED", 41, 41, Collection.PACKED_VECTOR, JavaType.INT);
        BOOL_LIST_PACKED = new FieldType("BOOL_LIST_PACKED", 42, 42, Collection.PACKED_VECTOR, JavaType.BOOLEAN);
        UINT32_LIST_PACKED = new FieldType("UINT32_LIST_PACKED", 43, 43, Collection.PACKED_VECTOR, JavaType.INT);
        ENUM_LIST_PACKED = new FieldType("ENUM_LIST_PACKED", 44, 44, Collection.PACKED_VECTOR, JavaType.ENUM);
        SFIXED32_LIST_PACKED = new FieldType("SFIXED32_LIST_PACKED", 45, 45, Collection.PACKED_VECTOR, JavaType.INT);
        SFIXED64_LIST_PACKED = new FieldType("SFIXED64_LIST_PACKED", 46, 46, Collection.PACKED_VECTOR, JavaType.LONG);
        SINT32_LIST_PACKED = new FieldType("SINT32_LIST_PACKED", 47, 47, Collection.PACKED_VECTOR, JavaType.INT);
        SINT64_LIST_PACKED = new FieldType("SINT64_LIST_PACKED", 48, 48, Collection.PACKED_VECTOR, JavaType.LONG);
        GROUP_LIST = new FieldType("GROUP_LIST", 49, 49, Collection.VECTOR, JavaType.MESSAGE);
        MAP = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.VOID);
        $VALUES = (new FieldType[] {
            DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, MESSAGE, 
            BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64, GROUP, DOUBLE_LIST, FLOAT_LIST, 
            INT64_LIST, UINT64_LIST, INT32_LIST, FIXED64_LIST, FIXED32_LIST, BOOL_LIST, STRING_LIST, MESSAGE_LIST, BYTES_LIST, UINT32_LIST, 
            ENUM_LIST, SFIXED32_LIST, SFIXED64_LIST, SINT32_LIST, SINT64_LIST, DOUBLE_LIST_PACKED, FLOAT_LIST_PACKED, INT64_LIST_PACKED, UINT64_LIST_PACKED, INT32_LIST_PACKED, 
            FIXED64_LIST_PACKED, FIXED32_LIST_PACKED, BOOL_LIST_PACKED, UINT32_LIST_PACKED, ENUM_LIST_PACKED, SFIXED32_LIST_PACKED, SFIXED64_LIST_PACKED, SINT32_LIST_PACKED, SINT64_LIST_PACKED, GROUP_LIST, 
            MAP
        });
        FieldType values[] = values();
        VALUES = new FieldType[values.length];
        FieldType afieldtype[] = values;
        int i = afieldtype.length;
        for(int j = 0; j < i; j++)
        {
            FieldType type = afieldtype[j];
            VALUES[type.id] = type;
        }

    }
}
