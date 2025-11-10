// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeReference.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            ByteVector

public class TypeReference
{

    public TypeReference(int typeRef)
    {
        targetTypeAndInfo = typeRef;
    }

    public static TypeReference newTypeReference(int sort)
    {
        return new TypeReference(sort << 24);
    }

    public static TypeReference newTypeParameterReference(int sort, int paramIndex)
    {
        return new TypeReference(sort << 24 | paramIndex << 16);
    }

    public static TypeReference newTypeParameterBoundReference(int sort, int paramIndex, int boundIndex)
    {
        return new TypeReference(sort << 24 | paramIndex << 16 | boundIndex << 8);
    }

    public static TypeReference newSuperTypeReference(int itfIndex)
    {
        return new TypeReference(0x10000000 | (itfIndex & 0xffff) << 8);
    }

    public static TypeReference newFormalParameterReference(int paramIndex)
    {
        return new TypeReference(0x16000000 | paramIndex << 16);
    }

    public static TypeReference newExceptionReference(int exceptionIndex)
    {
        return new TypeReference(0x17000000 | exceptionIndex << 8);
    }

    public static TypeReference newTryCatchReference(int tryCatchBlockIndex)
    {
        return new TypeReference(0x42000000 | tryCatchBlockIndex << 8);
    }

    public static TypeReference newTypeArgumentReference(int sort, int argIndex)
    {
        return new TypeReference(sort << 24 | argIndex);
    }

    public int getSort()
    {
        return targetTypeAndInfo >>> 24;
    }

    public int getTypeParameterIndex()
    {
        return (targetTypeAndInfo & 0xff0000) >> 16;
    }

    public int getTypeParameterBoundIndex()
    {
        return (targetTypeAndInfo & 0xff00) >> 8;
    }

    public int getSuperTypeIndex()
    {
        return (short)((targetTypeAndInfo & 0xffff00) >> 8);
    }

    public int getFormalParameterIndex()
    {
        return (targetTypeAndInfo & 0xff0000) >> 16;
    }

    public int getExceptionIndex()
    {
        return (targetTypeAndInfo & 0xffff00) >> 8;
    }

    public int getTryCatchBlockIndex()
    {
        return (targetTypeAndInfo & 0xffff00) >> 8;
    }

    public int getTypeArgumentIndex()
    {
        return targetTypeAndInfo & 0xff;
    }

    public int getValue()
    {
        return targetTypeAndInfo;
    }

    static void putTarget(int targetTypeAndInfo, ByteVector output)
    {
        switch(targetTypeAndInfo >>> 24)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 22: // '\026'
            output.putShort(targetTypeAndInfo >>> 16);
            break;

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
            output.putByte(targetTypeAndInfo >>> 24);
            break;

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
            output.putInt(targetTypeAndInfo);
            break;

        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
        case 23: // '\027'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
            output.put12(targetTypeAndInfo >>> 24, (targetTypeAndInfo & 0xffff00) >> 8);
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        default:
            throw new IllegalArgumentException();
        }
    }

    public static final int CLASS_TYPE_PARAMETER = 0;
    public static final int METHOD_TYPE_PARAMETER = 1;
    public static final int CLASS_EXTENDS = 16;
    public static final int CLASS_TYPE_PARAMETER_BOUND = 17;
    public static final int METHOD_TYPE_PARAMETER_BOUND = 18;
    public static final int FIELD = 19;
    public static final int METHOD_RETURN = 20;
    public static final int METHOD_RECEIVER = 21;
    public static final int METHOD_FORMAL_PARAMETER = 22;
    public static final int THROWS = 23;
    public static final int LOCAL_VARIABLE = 64;
    public static final int RESOURCE_VARIABLE = 65;
    public static final int EXCEPTION_PARAMETER = 66;
    public static final int INSTANCEOF = 67;
    public static final int NEW = 68;
    public static final int CONSTRUCTOR_REFERENCE = 69;
    public static final int METHOD_REFERENCE = 70;
    public static final int CAST = 71;
    public static final int CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT = 72;
    public static final int METHOD_INVOCATION_TYPE_ARGUMENT = 73;
    public static final int CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT = 74;
    public static final int METHOD_REFERENCE_TYPE_ARGUMENT = 75;
    private final int targetTypeAndInfo;
}
