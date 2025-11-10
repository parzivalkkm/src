// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Newarray.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            Instruction, ByteCode, cp_info

class Instruction_Newarray extends Instruction
{

    public Instruction_Newarray()
    {
        super((byte)-68);
        name = "newarray";
    }

    public String toString(cp_info constant_pool[])
    {
        String args;
        switch(atype)
        {
        case 4: // '\004'
            args = "boolean";
            break;

        case 5: // '\005'
            args = "char";
            break;

        case 6: // '\006'
            args = "float";
            break;

        case 7: // '\007'
            args = "double";
            break;

        case 8: // '\b'
            args = "byte";
            break;

        case 9: // '\t'
            args = "short";
            break;

        case 10: // '\n'
            args = "int";
            break;

        case 11: // '\013'
            args = "long";
            break;

        default:
            args = Integer.toString(atype);
            break;
        }
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append(args).toString();
    }

    public int nextOffset(int curr)
    {
        return curr + 2;
    }

    public int parse(byte bc[], int index)
    {
        atype = bc[index];
        return index + 1;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        bc[index] = atype;
        return index + 1;
    }

    public static final int T_BOOLEAN = 4;
    public static final int T_CHAR = 5;
    public static final int T_FLOAT = 6;
    public static final int T_DOUBLE = 7;
    public static final int T_BYTE = 8;
    public static final int T_SHORT = 9;
    public static final int T_INT = 10;
    public static final int T_LONG = 11;
    public byte atype;
}
