// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OdexedFieldInstructionMapper.java

package org.jf.dexlib2.analysis;

import java.util.HashMap;
import java.util.Map;
import org.jf.dexlib2.Opcode;

// Referenced classes of package org.jf.dexlib2.analysis:
//            AnalysisException

public class OdexedFieldInstructionMapper
{
    private static class FieldOpcode
    {

        public final char type;
        public final boolean isStatic;
        public final Opcode normalOpcode;
        public final Opcode quickOpcode;
        public final Opcode volatileOpcode;

        public FieldOpcode(char type, Opcode normalOpcode, Opcode quickOpcode, Opcode volatileOpcode)
        {
            this.type = type;
            isStatic = false;
            this.normalOpcode = normalOpcode;
            this.quickOpcode = quickOpcode;
            this.volatileOpcode = volatileOpcode;
        }

        public FieldOpcode(char type, boolean isStatic, Opcode normalOpcode, Opcode volatileOpcode)
        {
            this.type = type;
            this.isStatic = isStatic;
            this.normalOpcode = normalOpcode;
            quickOpcode = null;
            this.volatileOpcode = volatileOpcode;
        }

        public FieldOpcode(char type, Opcode normalOpcode, Opcode quickOpcode)
        {
            this.type = type;
            isStatic = false;
            this.normalOpcode = normalOpcode;
            this.quickOpcode = quickOpcode;
            volatileOpcode = null;
        }
    }


    private static int getValueType(char type)
    {
        switch(type)
        {
        case 66: // 'B'
        case 67: // 'C'
        case 70: // 'F'
        case 73: // 'I'
        case 83: // 'S'
        case 90: // 'Z'
            return 0;

        case 68: // 'D'
        case 74: // 'J'
            return 1;

        case 76: // 'L'
        case 91: // '['
            return 2;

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
            throw new RuntimeException(String.format("Unknown type %s: ", new Object[] {
                Character.valueOf(type)
            }));
        }
    }

    private static int getTypeIndex(char type)
    {
        switch(type)
        {
        case 90: // 'Z'
            return 0;

        case 66: // 'B'
            return 1;

        case 83: // 'S'
            return 2;

        case 67: // 'C'
            return 3;

        case 73: // 'I'
            return 4;

        case 70: // 'F'
            return 5;

        case 74: // 'J'
            return 6;

        case 68: // 'D'
            return 7;

        case 76: // 'L'
            return 8;

        case 91: // '['
            return 9;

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
            throw new RuntimeException(String.format("Unknown type %s: ", new Object[] {
                Character.valueOf(type)
            }));
        }
    }

    private static boolean isGet(Opcode opcode)
    {
        return (opcode.flags & 0x10) != 0;
    }

    private static boolean isStatic(Opcode opcode)
    {
        return (opcode.flags & 0x100) != 0;
    }

    public OdexedFieldInstructionMapper(boolean isArt)
    {
        FieldOpcode opcodes[];
        if(isArt)
            opcodes = artFieldOpcodes;
        else
            opcodes = dalvikFieldOpcodes;
        FieldOpcode afieldopcode[] = opcodes;
        int i = afieldopcode.length;
        for(int j = 0; j < i; j++)
        {
            FieldOpcode fieldOpcode = afieldopcode[j];
            opcodeMap[isGet(fieldOpcode.normalOpcode) ? 0 : 1][isStatic(fieldOpcode.normalOpcode) ? 1 : 0][getTypeIndex(fieldOpcode.type)] = fieldOpcode;
            if(fieldOpcode.quickOpcode != null)
                opcodeValueTypeMap.put(fieldOpcode.quickOpcode, Integer.valueOf(getValueType(fieldOpcode.type)));
            if(fieldOpcode.volatileOpcode != null)
                opcodeValueTypeMap.put(fieldOpcode.volatileOpcode, Integer.valueOf(getValueType(fieldOpcode.type)));
        }

    }

    public Opcode getAndCheckDeodexedOpcode(String fieldType, Opcode odexedOpcode)
    {
        FieldOpcode fieldOpcode = opcodeMap[isGet(odexedOpcode) ? 0 : 1][isStatic(odexedOpcode) ? 1 : 0][getTypeIndex(fieldType.charAt(0))];
        if(!isCompatible(odexedOpcode, fieldOpcode.type))
            throw new AnalysisException(String.format("Incorrect field type \"%s\" for %s", new Object[] {
                fieldType, odexedOpcode.name
            }), new Object[0]);
        else
            return fieldOpcode.normalOpcode;
    }

    private boolean isCompatible(Opcode opcode, char type)
    {
        Integer valueType = (Integer)opcodeValueTypeMap.get(opcode);
        if(valueType == null)
            throw new RuntimeException((new StringBuilder()).append("Unexpected opcode: ").append(opcode.name).toString());
        else
            return valueType.intValue() == getValueType(type);
    }

    private static final int GET = 0;
    private static final int PUT = 1;
    private static final int INSTANCE = 0;
    private static final int STATIC = 1;
    private static final int PRIMITIVE = 0;
    private static final int WIDE = 1;
    private static final int REFERENCE = 2;
    private static final FieldOpcode dalvikFieldOpcodes[];
    private static final FieldOpcode artFieldOpcodes[];
    private final FieldOpcode opcodeMap[][][] = new FieldOpcode[2][2][10];
    private final Map opcodeValueTypeMap = new HashMap(30);

    static 
    {
        dalvikFieldOpcodes = (new FieldOpcode[] {
            new FieldOpcode('Z', Opcode.IGET_BOOLEAN, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('B', Opcode.IGET_BYTE, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('S', Opcode.IGET_SHORT, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('C', Opcode.IGET_CHAR, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('I', Opcode.IGET, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('F', Opcode.IGET, Opcode.IGET_QUICK, Opcode.IGET_VOLATILE), new FieldOpcode('J', Opcode.IGET_WIDE, Opcode.IGET_WIDE_QUICK, Opcode.IGET_WIDE_VOLATILE), new FieldOpcode('D', Opcode.IGET_WIDE, Opcode.IGET_WIDE_QUICK, Opcode.IGET_WIDE_VOLATILE), new FieldOpcode('L', Opcode.IGET_OBJECT, Opcode.IGET_OBJECT_QUICK, Opcode.IGET_OBJECT_VOLATILE), new FieldOpcode('[', Opcode.IGET_OBJECT, Opcode.IGET_OBJECT_QUICK, Opcode.IGET_OBJECT_VOLATILE), 
            new FieldOpcode('Z', Opcode.IPUT_BOOLEAN, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('B', Opcode.IPUT_BYTE, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('S', Opcode.IPUT_SHORT, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('C', Opcode.IPUT_CHAR, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('I', Opcode.IPUT, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('F', Opcode.IPUT, Opcode.IPUT_QUICK, Opcode.IPUT_VOLATILE), new FieldOpcode('J', Opcode.IPUT_WIDE, Opcode.IPUT_WIDE_QUICK, Opcode.IPUT_WIDE_VOLATILE), new FieldOpcode('D', Opcode.IPUT_WIDE, Opcode.IPUT_WIDE_QUICK, Opcode.IPUT_WIDE_VOLATILE), new FieldOpcode('L', Opcode.IPUT_OBJECT, Opcode.IPUT_OBJECT_QUICK, Opcode.IPUT_OBJECT_VOLATILE), new FieldOpcode('[', Opcode.IPUT_OBJECT, Opcode.IPUT_OBJECT_QUICK, Opcode.IPUT_OBJECT_VOLATILE), 
            new FieldOpcode('Z', true, Opcode.SPUT_BOOLEAN, Opcode.SPUT_VOLATILE), new FieldOpcode('B', true, Opcode.SPUT_BYTE, Opcode.SPUT_VOLATILE), new FieldOpcode('S', true, Opcode.SPUT_SHORT, Opcode.SPUT_VOLATILE), new FieldOpcode('C', true, Opcode.SPUT_CHAR, Opcode.SPUT_VOLATILE), new FieldOpcode('I', true, Opcode.SPUT, Opcode.SPUT_VOLATILE), new FieldOpcode('F', true, Opcode.SPUT, Opcode.SPUT_VOLATILE), new FieldOpcode('J', true, Opcode.SPUT_WIDE, Opcode.SPUT_WIDE_VOLATILE), new FieldOpcode('D', true, Opcode.SPUT_WIDE, Opcode.SPUT_WIDE_VOLATILE), new FieldOpcode('L', true, Opcode.SPUT_OBJECT, Opcode.SPUT_OBJECT_VOLATILE), new FieldOpcode('[', true, Opcode.SPUT_OBJECT, Opcode.SPUT_OBJECT_VOLATILE), 
            new FieldOpcode('Z', true, Opcode.SGET_BOOLEAN, Opcode.SGET_VOLATILE), new FieldOpcode('B', true, Opcode.SGET_BYTE, Opcode.SGET_VOLATILE), new FieldOpcode('S', true, Opcode.SGET_SHORT, Opcode.SGET_VOLATILE), new FieldOpcode('C', true, Opcode.SGET_CHAR, Opcode.SGET_VOLATILE), new FieldOpcode('I', true, Opcode.SGET, Opcode.SGET_VOLATILE), new FieldOpcode('F', true, Opcode.SGET, Opcode.SGET_VOLATILE), new FieldOpcode('J', true, Opcode.SGET_WIDE, Opcode.SGET_WIDE_VOLATILE), new FieldOpcode('D', true, Opcode.SGET_WIDE, Opcode.SGET_WIDE_VOLATILE), new FieldOpcode('L', true, Opcode.SGET_OBJECT, Opcode.SGET_OBJECT_VOLATILE), new FieldOpcode('[', true, Opcode.SGET_OBJECT, Opcode.SGET_OBJECT_VOLATILE)
        });
        artFieldOpcodes = (new FieldOpcode[] {
            new FieldOpcode('Z', Opcode.IGET_BOOLEAN, Opcode.IGET_BOOLEAN_QUICK), new FieldOpcode('B', Opcode.IGET_BYTE, Opcode.IGET_BYTE_QUICK), new FieldOpcode('S', Opcode.IGET_SHORT, Opcode.IGET_SHORT_QUICK), new FieldOpcode('C', Opcode.IGET_CHAR, Opcode.IGET_CHAR_QUICK), new FieldOpcode('I', Opcode.IGET, Opcode.IGET_QUICK), new FieldOpcode('F', Opcode.IGET, Opcode.IGET_QUICK), new FieldOpcode('J', Opcode.IGET_WIDE, Opcode.IGET_WIDE_QUICK), new FieldOpcode('D', Opcode.IGET_WIDE, Opcode.IGET_WIDE_QUICK), new FieldOpcode('L', Opcode.IGET_OBJECT, Opcode.IGET_OBJECT_QUICK), new FieldOpcode('[', Opcode.IGET_OBJECT, Opcode.IGET_OBJECT_QUICK), 
            new FieldOpcode('Z', Opcode.IPUT_BOOLEAN, Opcode.IPUT_BOOLEAN_QUICK), new FieldOpcode('B', Opcode.IPUT_BYTE, Opcode.IPUT_BYTE_QUICK), new FieldOpcode('S', Opcode.IPUT_SHORT, Opcode.IPUT_SHORT_QUICK), new FieldOpcode('C', Opcode.IPUT_CHAR, Opcode.IPUT_CHAR_QUICK), new FieldOpcode('I', Opcode.IPUT, Opcode.IPUT_QUICK), new FieldOpcode('F', Opcode.IPUT, Opcode.IPUT_QUICK), new FieldOpcode('J', Opcode.IPUT_WIDE, Opcode.IPUT_WIDE_QUICK), new FieldOpcode('D', Opcode.IPUT_WIDE, Opcode.IPUT_WIDE_QUICK), new FieldOpcode('L', Opcode.IPUT_OBJECT, Opcode.IPUT_OBJECT_QUICK), new FieldOpcode('[', Opcode.IPUT_OBJECT, Opcode.IPUT_OBJECT_QUICK)
        });
    }
}
