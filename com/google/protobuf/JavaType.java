// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaType.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            ByteString

public final class JavaType extends Enum
{

    public static JavaType[] values()
    {
        return (JavaType[])$VALUES.clone();
    }

    public static JavaType valueOf(String name)
    {
        return (JavaType)Enum.valueOf(com/google/protobuf/JavaType, name);
    }

    private JavaType(String s, int i, Class type, Class boxedType, Object defaultDefault)
    {
        super(s, i);
        this.type = type;
        this.boxedType = boxedType;
        this.defaultDefault = defaultDefault;
    }

    public Object getDefaultDefault()
    {
        return defaultDefault;
    }

    public Class getType()
    {
        return type;
    }

    public Class getBoxedType()
    {
        return boxedType;
    }

    public boolean isValidType(Class t)
    {
        return type.isAssignableFrom(t);
    }

    public static final JavaType VOID;
    public static final JavaType INT;
    public static final JavaType LONG;
    public static final JavaType FLOAT;
    public static final JavaType DOUBLE;
    public static final JavaType BOOLEAN;
    public static final JavaType STRING;
    public static final JavaType BYTE_STRING;
    public static final JavaType ENUM;
    public static final JavaType MESSAGE;
    private final Class type;
    private final Class boxedType;
    private final Object defaultDefault;
    private static final JavaType $VALUES[];

    static 
    {
        VOID = new JavaType("VOID", 0, java/lang/Void, java/lang/Void, null);
        INT = new JavaType("INT", 1, Integer.TYPE, java/lang/Integer, Integer.valueOf(0));
        LONG = new JavaType("LONG", 2, Long.TYPE, java/lang/Long, Long.valueOf(0L));
        FLOAT = new JavaType("FLOAT", 3, Float.TYPE, java/lang/Float, Float.valueOf(0.0F));
        DOUBLE = new JavaType("DOUBLE", 4, Double.TYPE, java/lang/Double, Double.valueOf(0.0D));
        BOOLEAN = new JavaType("BOOLEAN", 5, Boolean.TYPE, java/lang/Boolean, Boolean.valueOf(false));
        STRING = new JavaType("STRING", 6, java/lang/String, java/lang/String, "");
        BYTE_STRING = new JavaType("BYTE_STRING", 7, com/google/protobuf/ByteString, com/google/protobuf/ByteString, ByteString.EMPTY);
        ENUM = new JavaType("ENUM", 8, Integer.TYPE, java/lang/Integer, null);
        MESSAGE = new JavaType("MESSAGE", 9, java/lang/Object, java/lang/Object, null);
        $VALUES = (new JavaType[] {
            VOID, INT, LONG, FLOAT, DOUBLE, BOOLEAN, STRING, BYTE_STRING, ENUM, MESSAGE
        });
    }
}
