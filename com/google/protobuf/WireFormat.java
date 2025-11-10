// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WireFormat.java

package com.google.protobuf;

import java.io.IOException;

// Referenced classes of package com.google.protobuf:
//            CodedInputStream, ByteString

public final class WireFormat
{
    static abstract class Utf8Validation extends Enum
    {

        public static Utf8Validation[] values()
        {
            return (Utf8Validation[])$VALUES.clone();
        }

        public static Utf8Validation valueOf(String name)
        {
            return (Utf8Validation)Enum.valueOf(com/google/protobuf/WireFormat$Utf8Validation, name);
        }

        abstract Object readString(CodedInputStream codedinputstream)
            throws IOException;

        public static final Utf8Validation LOOSE;
        public static final Utf8Validation STRICT;
        public static final Utf8Validation LAZY;
        private static final Utf8Validation $VALUES[];

        static 
        {
            LOOSE = new Utf8Validation("LOOSE", 0) {

                Object readString(CodedInputStream input)
                    throws IOException
                {
                    return input.readString();
                }

            }
;
            STRICT = new Utf8Validation("STRICT", 1) {

                Object readString(CodedInputStream input)
                    throws IOException
                {
                    return input.readStringRequireUtf8();
                }

            }
;
            LAZY = new Utf8Validation("LAZY", 2) {

                Object readString(CodedInputStream input)
                    throws IOException
                {
                    return input.readBytes();
                }

            }
;
            $VALUES = (new Utf8Validation[] {
                LOOSE, STRICT, LAZY
            });
        }

        private Utf8Validation(String s, int i)
        {
            super(s, i);
        }

    }

    public static class FieldType extends Enum
    {

        public static FieldType[] values()
        {
            return (FieldType[])$VALUES.clone();
        }

        public static FieldType valueOf(String name)
        {
            return (FieldType)Enum.valueOf(com/google/protobuf/WireFormat$FieldType, name);
        }

        public JavaType getJavaType()
        {
            return javaType;
        }

        public int getWireType()
        {
            return wireType;
        }

        public boolean isPackable()
        {
            return true;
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
        public static final FieldType GROUP;
        public static final FieldType MESSAGE;
        public static final FieldType BYTES;
        public static final FieldType UINT32;
        public static final FieldType ENUM;
        public static final FieldType SFIXED32;
        public static final FieldType SFIXED64;
        public static final FieldType SINT32;
        public static final FieldType SINT64;
        private final JavaType javaType;
        private final int wireType;
        private static final FieldType $VALUES[];

        static 
        {
            DOUBLE = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            FLOAT = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            INT64 = new FieldType("INT64", 2, JavaType.LONG, 0);
            UINT64 = new FieldType("UINT64", 3, JavaType.LONG, 0);
            INT32 = new FieldType("INT32", 4, JavaType.INT, 0);
            FIXED64 = new FieldType("FIXED64", 5, JavaType.LONG, 1);
            FIXED32 = new FieldType("FIXED32", 6, JavaType.INT, 5);
            BOOL = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            STRING = new FieldType("STRING", 8, JavaType.STRING, 2) {

                public boolean isPackable()
                {
                    return false;
                }

            }
;
            GROUP = new FieldType("GROUP", 9, JavaType.MESSAGE, 3) {

                public boolean isPackable()
                {
                    return false;
                }

            }
;
            MESSAGE = new FieldType("MESSAGE", 10, JavaType.MESSAGE, 2) {

                public boolean isPackable()
                {
                    return false;
                }

            }
;
            BYTES = new FieldType("BYTES", 11, JavaType.BYTE_STRING, 2) {

                public boolean isPackable()
                {
                    return false;
                }

            }
;
            UINT32 = new FieldType("UINT32", 12, JavaType.INT, 0);
            ENUM = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            SFIXED32 = new FieldType("SFIXED32", 14, JavaType.INT, 5);
            SFIXED64 = new FieldType("SFIXED64", 15, JavaType.LONG, 1);
            SINT32 = new FieldType("SINT32", 16, JavaType.INT, 0);
            SINT64 = new FieldType("SINT64", 17, JavaType.LONG, 0);
            $VALUES = (new FieldType[] {
                DOUBLE, FLOAT, INT64, UINT64, INT32, FIXED64, FIXED32, BOOL, STRING, GROUP, 
                MESSAGE, BYTES, UINT32, ENUM, SFIXED32, SFIXED64, SINT32, SINT64
            });
        }

        private FieldType(String s, int i, JavaType javaType, int wireType)
        {
            super(s, i);
            this.javaType = javaType;
            this.wireType = wireType;
        }

    }

    public static final class JavaType extends Enum
    {

        public static JavaType[] values()
        {
            return (JavaType[])$VALUES.clone();
        }

        public static JavaType valueOf(String name)
        {
            return (JavaType)Enum.valueOf(com/google/protobuf/WireFormat$JavaType, name);
        }

        Object getDefaultDefault()
        {
            return defaultDefault;
        }

        public static final JavaType INT;
        public static final JavaType LONG;
        public static final JavaType FLOAT;
        public static final JavaType DOUBLE;
        public static final JavaType BOOLEAN;
        public static final JavaType STRING;
        public static final JavaType BYTE_STRING;
        public static final JavaType ENUM;
        public static final JavaType MESSAGE;
        private final Object defaultDefault;
        private static final JavaType $VALUES[];

        static 
        {
            INT = new JavaType("INT", 0, Integer.valueOf(0));
            LONG = new JavaType("LONG", 1, Long.valueOf(0L));
            FLOAT = new JavaType("FLOAT", 2, Float.valueOf(0.0F));
            DOUBLE = new JavaType("DOUBLE", 3, Double.valueOf(0.0D));
            BOOLEAN = new JavaType("BOOLEAN", 4, Boolean.valueOf(false));
            STRING = new JavaType("STRING", 5, "");
            BYTE_STRING = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
            ENUM = new JavaType("ENUM", 7, null);
            MESSAGE = new JavaType("MESSAGE", 8, null);
            $VALUES = (new JavaType[] {
                INT, LONG, FLOAT, DOUBLE, BOOLEAN, STRING, BYTE_STRING, ENUM, MESSAGE
            });
        }

        private JavaType(String s, int i, Object defaultDefault)
        {
            super(s, i);
            this.defaultDefault = defaultDefault;
        }
    }


    private WireFormat()
    {
    }

    public static int getTagWireType(int tag)
    {
        return tag & 7;
    }

    public static int getTagFieldNumber(int tag)
    {
        return tag >>> 3;
    }

    static int makeTag(int fieldNumber, int wireType)
    {
        return fieldNumber << 3 | wireType;
    }

    static Object readPrimitiveField(CodedInputStream input, FieldType type, Utf8Validation utf8Validation)
        throws IOException
    {
        static class _cls1
        {

            static final int $SwitchMap$com$google$protobuf$WireFormat$FieldType[];

            static 
            {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.DOUBLE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FLOAT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BYTES.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.GROUP.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
            }
        }

        switch(_cls1..SwitchMap.com.google.protobuf.WireFormat.FieldType[type.ordinal()])
        {
        case 1: // '\001'
            return Double.valueOf(input.readDouble());

        case 2: // '\002'
            return Float.valueOf(input.readFloat());

        case 3: // '\003'
            return Long.valueOf(input.readInt64());

        case 4: // '\004'
            return Long.valueOf(input.readUInt64());

        case 5: // '\005'
            return Integer.valueOf(input.readInt32());

        case 6: // '\006'
            return Long.valueOf(input.readFixed64());

        case 7: // '\007'
            return Integer.valueOf(input.readFixed32());

        case 8: // '\b'
            return Boolean.valueOf(input.readBool());

        case 9: // '\t'
            return input.readBytes();

        case 10: // '\n'
            return Integer.valueOf(input.readUInt32());

        case 11: // '\013'
            return Integer.valueOf(input.readSFixed32());

        case 12: // '\f'
            return Long.valueOf(input.readSFixed64());

        case 13: // '\r'
            return Integer.valueOf(input.readSInt32());

        case 14: // '\016'
            return Long.valueOf(input.readSInt64());

        case 15: // '\017'
            return utf8Validation.readString(input);

        case 16: // '\020'
            throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");

        case 17: // '\021'
            throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");

        case 18: // '\022'
            throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
        }
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    }

    static final int FIXED32_SIZE = 4;
    static final int FIXED64_SIZE = 8;
    static final int MAX_VARINT32_SIZE = 5;
    static final int MAX_VARINT64_SIZE = 10;
    static final int MAX_VARINT_SIZE = 10;
    public static final int WIRETYPE_VARINT = 0;
    public static final int WIRETYPE_FIXED64 = 1;
    public static final int WIRETYPE_LENGTH_DELIMITED = 2;
    public static final int WIRETYPE_START_GROUP = 3;
    public static final int WIRETYPE_END_GROUP = 4;
    public static final int WIRETYPE_FIXED32 = 5;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    static final int MESSAGE_SET_ITEM = 1;
    static final int MESSAGE_SET_TYPE_ID = 2;
    static final int MESSAGE_SET_MESSAGE = 3;
    static final int MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
    static final int MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
    static final int MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
    static final int MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);

}
