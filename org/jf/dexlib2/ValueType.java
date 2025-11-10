// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueType.java

package org.jf.dexlib2;


public final class ValueType
{

    private ValueType()
    {
    }

    public static String getValueTypeName(int valueType)
    {
        switch(valueType)
        {
        case 0: // '\0'
            return "byte";

        case 2: // '\002'
            return "short";

        case 3: // '\003'
            return "char";

        case 4: // '\004'
            return "int";

        case 6: // '\006'
            return "long";

        case 16: // '\020'
            return "float";

        case 17: // '\021'
            return "double";

        case 21: // '\025'
            return "method_type";

        case 22: // '\026'
            return "method_handle";

        case 23: // '\027'
            return "string";

        case 24: // '\030'
            return "type";

        case 25: // '\031'
            return "field";

        case 26: // '\032'
            return "method";

        case 27: // '\033'
            return "enum";

        case 28: // '\034'
            return "array";

        case 29: // '\035'
            return "annotation";

        case 30: // '\036'
            return "null";

        case 31: // '\037'
            return "boolean";

        case 1: // '\001'
        case 5: // '\005'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Unknown encoded value type: ").append(valueType).toString());
        }
    }

    public static final int BYTE = 0;
    public static final int SHORT = 2;
    public static final int CHAR = 3;
    public static final int INT = 4;
    public static final int LONG = 6;
    public static final int FLOAT = 16;
    public static final int DOUBLE = 17;
    public static final int METHOD_TYPE = 21;
    public static final int METHOD_HANDLE = 22;
    public static final int STRING = 23;
    public static final int TYPE = 24;
    public static final int FIELD = 25;
    public static final int METHOD = 26;
    public static final int ENUM = 27;
    public static final int ARRAY = 28;
    public static final int ANNOTATION = 29;
    public static final int NULL = 30;
    public static final int BOOLEAN = 31;
}
