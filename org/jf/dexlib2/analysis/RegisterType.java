// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegisterType.java

package org.jf.dexlib2.analysis;

import java.io.IOException;
import java.io.Writer;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.analysis:
//            AnalysisException, TypeProto, ClassPath

public class RegisterType
{

    private RegisterType(byte category, TypeProto type)
    {
        if(!$assertionsDisabled && (category != 18 && category != 16 && category != 17 || type == null) && (category == 18 || category == 16 || category == 17 || type != null))
        {
            throw new AssertionError();
        } else
        {
            this.category = category;
            this.type = type;
            return;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(CATEGORY_NAMES[category]).append(type != null ? (new StringBuilder()).append(",").append(type).toString() : "").append(")").toString();
    }

    public void writeTo(Writer writer)
        throws IOException
    {
        writer.write(40);
        writer.write(CATEGORY_NAMES[category]);
        if(type != null)
        {
            writer.write(44);
            writer.write(type.getType());
        }
        writer.write(41);
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        RegisterType that = (RegisterType)o;
        if(category != that.category)
            return false;
        if(category == 16 || category == 17)
            return false;
        else
            return type == null ? that.type == null : type.equals(that.type);
    }

    public int hashCode()
    {
        int result = category;
        result = 31 * result + (type == null ? 0 : type.hashCode());
        return result;
    }

    public static RegisterType getWideRegisterType(CharSequence type, boolean firstRegister)
    {
        switch(type.charAt(0))
        {
        case 74: // 'J'
            if(firstRegister)
                return getRegisterType((byte)12, ((TypeProto) (null)));
            else
                return getRegisterType((byte)13, ((TypeProto) (null)));

        case 68: // 'D'
            if(firstRegister)
                return getRegisterType((byte)14, ((TypeProto) (null)));
            else
                return getRegisterType((byte)15, ((TypeProto) (null)));
        }
        throw new ExceptionWithContext("Cannot use this method for narrow register type: %s", new Object[] {
            type
        });
    }

    public static RegisterType getRegisterType(ClassPath classPath, CharSequence type)
    {
        switch(type.charAt(0))
        {
        case 90: // 'Z'
            return BOOLEAN_TYPE;

        case 66: // 'B'
            return BYTE_TYPE;

        case 83: // 'S'
            return SHORT_TYPE;

        case 67: // 'C'
            return CHAR_TYPE;

        case 73: // 'I'
            return INTEGER_TYPE;

        case 70: // 'F'
            return FLOAT_TYPE;

        case 74: // 'J'
            return LONG_LO_TYPE;

        case 68: // 'D'
            return DOUBLE_LO_TYPE;

        case 76: // 'L'
        case 91: // '['
            return getRegisterType((byte)18, classPath.getClass(type));

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new AnalysisException((new StringBuilder()).append("Invalid type: ").append(type).toString(), new Object[0]);
        }
    }

    public static RegisterType getRegisterTypeForLiteral(int literalValue)
    {
        if(literalValue < -32768)
            return INTEGER_TYPE;
        if(literalValue < -128)
            return SHORT_TYPE;
        if(literalValue < 0)
            return BYTE_TYPE;
        if(literalValue == 0)
            return NULL_TYPE;
        if(literalValue == 1)
            return ONE_TYPE;
        if(literalValue < 128)
            return POS_BYTE_TYPE;
        if(literalValue < 32768)
            return POS_SHORT_TYPE;
        if(literalValue < 0x10000)
            return CHAR_TYPE;
        else
            return INTEGER_TYPE;
    }

    public RegisterType merge(RegisterType other)
    {
        if(other.equals(this))
            return this;
        byte mergedCategory = mergeTable[category][other.category];
        TypeProto mergedType = null;
        if(mergedCategory == 18)
        {
            TypeProto type = this.type;
            if(type != null)
            {
                if(other.type != null)
                    mergedType = type.getCommonSuperclass(other.type);
                else
                    mergedType = type;
            } else
            {
                mergedType = other.type;
            }
        } else
        if(mergedCategory == 16 || mergedCategory == 17)
        {
            if(category == 0)
                return other;
            if(!$assertionsDisabled && other.category != 0)
                throw new AssertionError();
            else
                return this;
        }
        if(mergedType != null)
        {
            if(mergedType.equals(this.type))
                return this;
            if(mergedType.equals(other.type))
                return other;
        }
        return getRegisterType(mergedCategory, mergedType);
    }

    public static RegisterType getRegisterType(byte category, TypeProto typeProto)
    {
        switch(category)
        {
        case 0: // '\0'
            return UNKNOWN_TYPE;

        case 1: // '\001'
            return UNINIT_TYPE;

        case 2: // '\002'
            return NULL_TYPE;

        case 3: // '\003'
            return ONE_TYPE;

        case 4: // '\004'
            return BOOLEAN_TYPE;

        case 5: // '\005'
            return BYTE_TYPE;

        case 6: // '\006'
            return POS_BYTE_TYPE;

        case 7: // '\007'
            return SHORT_TYPE;

        case 8: // '\b'
            return POS_SHORT_TYPE;

        case 9: // '\t'
            return CHAR_TYPE;

        case 10: // '\n'
            return INTEGER_TYPE;

        case 11: // '\013'
            return FLOAT_TYPE;

        case 12: // '\f'
            return LONG_LO_TYPE;

        case 13: // '\r'
            return LONG_HI_TYPE;

        case 14: // '\016'
            return DOUBLE_LO_TYPE;

        case 15: // '\017'
            return DOUBLE_HI_TYPE;

        case 19: // '\023'
            return CONFLICTED_TYPE;

        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
        default:
            return new RegisterType(category, typeProto);
        }
    }

    public final byte category;
    public final TypeProto type;
    public static final byte UNKNOWN = 0;
    public static final byte UNINIT = 1;
    public static final byte NULL = 2;
    public static final byte ONE = 3;
    public static final byte BOOLEAN = 4;
    public static final byte BYTE = 5;
    public static final byte POS_BYTE = 6;
    public static final byte SHORT = 7;
    public static final byte POS_SHORT = 8;
    public static final byte CHAR = 9;
    public static final byte INTEGER = 10;
    public static final byte FLOAT = 11;
    public static final byte LONG_LO = 12;
    public static final byte LONG_HI = 13;
    public static final byte DOUBLE_LO = 14;
    public static final byte DOUBLE_HI = 15;
    public static final byte UNINIT_REF = 16;
    public static final byte UNINIT_THIS = 17;
    public static final byte REFERENCE = 18;
    public static final byte CONFLICTED = 19;
    public static final String CATEGORY_NAMES[] = {
        "Unknown", "Uninit", "Null", "One", "Boolean", "Byte", "PosByte", "Short", "PosShort", "Char", 
        "Integer", "Float", "LongLo", "LongHi", "DoubleLo", "DoubleHi", "UninitRef", "UninitThis", "Reference", "Conflicted"
    };
    protected static byte mergeTable[][] = {
        {
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 
            10, 11, 12, 13, 14, 15, 16, 17, 18, 19
        }, {
            1, 1, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            2, 19, 2, 4, 4, 5, 6, 7, 8, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 18, 19
        }, {
            3, 19, 4, 3, 4, 5, 6, 7, 8, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            4, 19, 4, 4, 4, 5, 6, 7, 8, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            5, 19, 5, 5, 5, 5, 5, 7, 7, 10, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            6, 19, 6, 6, 6, 5, 6, 7, 8, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            7, 19, 7, 7, 7, 7, 7, 7, 7, 10, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            8, 19, 8, 8, 8, 7, 8, 7, 8, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            9, 19, 9, 9, 9, 10, 9, 10, 9, 9, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            10, 19, 10, 10, 10, 10, 10, 10, 10, 10, 
            10, 10, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            11, 19, 11, 11, 11, 11, 11, 11, 11, 11, 
            10, 11, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            12, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 12, 19, 12, 19, 19, 19, 19, 19
        }, {
            13, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 13, 19, 13, 19, 19, 19, 19
        }, {
            14, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 12, 19, 14, 19, 19, 19, 19, 19
        }, {
            15, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 13, 19, 15, 19, 19, 19, 19
        }, {
            16, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 19, 19, 19, 19, 19, 19, 19
        }, {
            17, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 19, 19, 19, 19, 17, 19, 19
        }, {
            18, 19, 18, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 19, 19, 19, 19, 19, 18, 19
        }, {
            19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 
            19, 19, 19, 19, 19, 19, 19, 19, 19, 19
        }
    };
    public static final RegisterType UNKNOWN_TYPE = new RegisterType((byte)0, null);
    public static final RegisterType UNINIT_TYPE = new RegisterType((byte)1, null);
    public static final RegisterType NULL_TYPE = new RegisterType((byte)2, null);
    public static final RegisterType ONE_TYPE = new RegisterType((byte)3, null);
    public static final RegisterType BOOLEAN_TYPE = new RegisterType((byte)4, null);
    public static final RegisterType BYTE_TYPE = new RegisterType((byte)5, null);
    public static final RegisterType POS_BYTE_TYPE = new RegisterType((byte)6, null);
    public static final RegisterType SHORT_TYPE = new RegisterType((byte)7, null);
    public static final RegisterType POS_SHORT_TYPE = new RegisterType((byte)8, null);
    public static final RegisterType CHAR_TYPE = new RegisterType((byte)9, null);
    public static final RegisterType INTEGER_TYPE = new RegisterType((byte)10, null);
    public static final RegisterType FLOAT_TYPE = new RegisterType((byte)11, null);
    public static final RegisterType LONG_LO_TYPE = new RegisterType((byte)12, null);
    public static final RegisterType LONG_HI_TYPE = new RegisterType((byte)13, null);
    public static final RegisterType DOUBLE_LO_TYPE = new RegisterType((byte)14, null);
    public static final RegisterType DOUBLE_HI_TYPE = new RegisterType((byte)15, null);
    public static final RegisterType CONFLICTED_TYPE = new RegisterType((byte)19, null);
    static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/RegisterType.desiredAssertionStatus();

}
