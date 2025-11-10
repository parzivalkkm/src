// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SyntheticAccessorFSM.java

package org.jf.dexlib2.util;

import java.util.List;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.instruction.*;

// Referenced classes of package org.jf.dexlib2.util:
//            SyntheticAccessorResolver

public class SyntheticAccessorFSM
{

    private static byte[] init__SyntheticAccessorFSM_actions_0()
    {
        return (new byte[] {
            0, 1, 0, 1, 1, 1, 2, 1, 13, 1, 
            14, 1, 15, 1, 16, 1, 17, 1, 18, 1, 
            19, 1, 20, 1, 21, 1, 25, 2, 3, 7, 
            2, 4, 7, 2, 5, 7, 2, 6, 7, 2, 
            8, 12, 2, 9, 12, 2, 10, 12, 2, 11, 
            12, 2, 22, 23, 2, 22, 24, 2, 22, 25, 
            2, 22, 26, 2, 22, 27, 2, 22, 28
        });
    }

    private static short[] init__SyntheticAccessorFSM_key_offsets_0()
    {
        return (new short[] {
            0, 0, 12, 82, 98, 102, 104, 166, 172, 174, 
            180, 184, 190, 192, 196, 198, 201, 203
        });
    }

    private static short[] init__SyntheticAccessorFSM_trans_keys_0()
    {
        return (new short[] {
            82, 88, 89, 95, 96, 102, 103, 109, 110, 114, 
            116, 120, 145, 146, 147, 148, 149, 150, 151, 152, 
            153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 
            163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 
            173, 174, 175, 177, 179, 180, 181, 182, 183, 184, 
            185, 186, 187, 188, 190, 191, 192, 193, 194, 195, 
            196, 197, 198, 199, 201, 202, 203, 204, 206, 207, 
            208, 216, 15, 17, 18, 25, 129, 143, 144, 176, 
            178, 205, 144, 145, 155, 156, 166, 167, 171, 172, 
            176, 177, 187, 188, 198, 199, 203, 204, 89, 95, 
            103, 109, 15, 17, 145, 146, 147, 148, 149, 150, 
            151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 
            161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 
            171, 172, 173, 174, 175, 177, 179, 180, 181, 182, 
            183, 184, 185, 186, 187, 188, 190, 191, 192, 193, 
            194, 195, 196, 197, 198, 199, 201, 202, 203, 204, 
            206, 207, 144, 176, 178, 205, 89, 95, 103, 109, 
            129, 143, 15, 17, 89, 95, 103, 109, 129, 143, 
            89, 95, 103, 109, 89, 95, 103, 109, 129, 143, 
            15, 17, 89, 95, 103, 109, 15, 17, 14, 10, 
            12, 15, 17, 0
        });
    }

    private static byte[] init__SyntheticAccessorFSM_single_lengths_0()
    {
        return (new byte[] {
            0, 0, 60, 16, 0, 0, 58, 0, 0, 0, 
            0, 0, 0, 0, 0, 1, 0, 0
        });
    }

    private static byte[] init__SyntheticAccessorFSM_range_lengths_0()
    {
        return (new byte[] {
            0, 6, 5, 0, 2, 1, 2, 3, 1, 3, 
            2, 3, 1, 2, 1, 1, 1, 0
        });
    }

    private static short[] init__SyntheticAccessorFSM_index_offsets_0()
    {
        return (new short[] {
            0, 0, 7, 73, 90, 93, 95, 156, 160, 162, 
            166, 169, 173, 175, 178, 180, 183, 185
        });
    }

    private static byte[] init__SyntheticAccessorFSM_indicies_0()
    {
        return (new byte[] {
            0, 2, 0, 2, 3, 3, 1, 8, 9, 10, 
            11, 12, 13, 14, 15, 16, 17, 18, 19, 9, 
            10, 11, 12, 13, 14, 15, 16, 17, 20, 21, 
            9, 10, 11, 22, 23, 9, 10, 11, 8, 10, 
            11, 12, 13, 14, 15, 16, 17, 18, 19, 10, 
            11, 12, 13, 14, 15, 16, 17, 20, 21, 10, 
            11, 22, 23, 10, 11, 24, 24, 4, 5, 6, 
            7, 9, 1, 25, 26, 27, 28, 29, 30, 31, 
            32, 25, 26, 27, 28, 29, 30, 31, 32, 1, 
            33, 33, 1, 34, 1, 8, 9, 10, 11, 12, 
            13, 14, 15, 16, 17, 18, 19, 9, 10, 11, 
            12, 13, 14, 15, 16, 17, 20, 21, 9, 10, 
            11, 22, 23, 9, 10, 11, 8, 10, 11, 12, 
            13, 14, 15, 16, 17, 18, 19, 10, 11, 12, 
            13, 14, 15, 16, 17, 20, 21, 10, 11, 22, 
            23, 10, 11, 7, 9, 1, 35, 35, 36, 1, 
            37, 1, 35, 35, 38, 1, 35, 35, 1, 39, 
            39, 40, 1, 41, 1, 39, 39, 1, 42, 1, 
            44, 43, 1, 45, 1, 1, 0
        });
    }

    private static byte[] init__SyntheticAccessorFSM_trans_targs_0()
    {
        return (new byte[] {
            2, 0, 14, 15, 17, 3, 6, 7, 7, 7, 
            7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 
            7, 7, 7, 7, 11, 4, 4, 4, 4, 4, 
            4, 4, 4, 5, 17, 8, 9, 17, 10, 12, 
            13, 17, 17, 16, 17, 17
        });
    }

    private static byte[] init__SyntheticAccessorFSM_trans_actions_0()
    {
        return (new byte[] {
            0, 0, 1, 0, 51, 3, 0, 27, 39, 7, 
            9, 11, 13, 15, 17, 19, 21, 23, 30, 42, 
            33, 45, 36, 48, 5, 27, 39, 30, 42, 33, 
            45, 36, 48, 1, 63, 1, 0, 66, 0, 1, 
            0, 60, 54, 0, 25, 57
        });
    }

    public SyntheticAccessorFSM(Opcodes opcodes)
    {
        this.opcodes = opcodes;
    }

    public int test(List instructions)
    {
        int accessorType;
        int cs;
        int p;
        int pe;
        int mathOp;
        int mathType;
        long constantValue;
        int putRegister;
        int returnRegister;
        int _trans;
        int _goto_targ;
        accessorType = -1;
        p = 0;
        pe = instructions.size();
        mathOp = -1;
        mathType = -1;
        constantValue = 0L;
        putRegister = -1;
        returnRegister = -1;
        cs = 1;
        _trans = 0;
        _goto_targ = 0;
_L7:
        _goto_targ;
        JVM INSTR tableswitch 0 5: default 952
    //                   0 76
    //                   1 99
    //                   2 926
    //                   3 952
    //                   4 952
    //                   5 952;
           goto _L1 _L2 _L3 _L4 _L1 _L1 _L1
_L2:
        if(p != pe) goto _L6; else goto _L5
_L5:
        _goto_targ = 4;
          goto _L7
_L6:
        if(cs != 0) goto _L3; else goto _L8
_L8:
        _goto_targ = 5;
          goto _L7
_L3:
label0:
        {
            int _keys = _SyntheticAccessorFSM_key_offsets[cs];
            _trans = _SyntheticAccessorFSM_index_offsets[cs];
            int _klen = _SyntheticAccessorFSM_single_lengths[cs];
            int _lower;
            if(_klen > 0)
            {
                _lower = _keys;
                for(int _upper = (_keys + _klen) - 1; _upper >= _lower;)
                {
                    int _mid = _lower + (_upper - _lower >> 1);
                    if(opcodes.getOpcodeValue(((Instruction)instructions.get(p)).getOpcode()).shortValue() < _SyntheticAccessorFSM_trans_keys[_mid])
                        _upper = _mid - 1;
                    else
                    if(opcodes.getOpcodeValue(((Instruction)instructions.get(p)).getOpcode()).shortValue() > _SyntheticAccessorFSM_trans_keys[_mid])
                    {
                        _lower = _mid + 1;
                    } else
                    {
                        _trans += _mid - _keys;
                        break label0;
                    }
                }

                _keys += _klen;
                _trans += _klen;
            }
            _klen = _SyntheticAccessorFSM_range_lengths[cs];
            if(_klen <= 0)
                break label0;
            _lower = _keys;
            for(int _upper = (_keys + (_klen << 1)) - 2; _upper >= _lower;)
            {
                int _mid = _lower + (_upper - _lower >> 1 & -2);
                if(opcodes.getOpcodeValue(((Instruction)instructions.get(p)).getOpcode()).shortValue() < _SyntheticAccessorFSM_trans_keys[_mid])
                    _upper = _mid - 2;
                else
                if(opcodes.getOpcodeValue(((Instruction)instructions.get(p)).getOpcode()).shortValue() > _SyntheticAccessorFSM_trans_keys[_mid + 1])
                {
                    _lower = _mid + 2;
                } else
                {
                    _trans += _mid - _keys >> 1;
                    break label0;
                }
            }

            _trans += _klen;
        }
        _trans = _SyntheticAccessorFSM_indicies[_trans];
        cs = _SyntheticAccessorFSM_trans_targs[_trans];
        if(_SyntheticAccessorFSM_trans_actions[_trans] == 0) goto _L4; else goto _L9
_L9:
        int _acts;
        int _nacts;
        _acts = _SyntheticAccessorFSM_trans_actions[_trans];
        _nacts = _SyntheticAccessorFSM_actions[_acts++];
_L11:
        if(_nacts-- <= 0) goto _L4; else goto _L10
_L10:
        _SyntheticAccessorFSM_actions[_acts++];
        JVM INSTR tableswitch 0 28: default 923
    //                   0 628
    //                   1 649
    //                   2 670
    //                   3 698
    //                   4 704
    //                   5 710
    //                   6 716
    //                   7 722
    //                   8 729
    //                   9 735
    //                   10 741
    //                   11 747
    //                   12 753
    //                   13 760
    //                   14 767
    //                   15 774
    //                   16 781
    //                   17 788
    //                   18 795
    //                   19 802
    //                   20 809
    //                   21 816
    //                   22 823
    //                   23 844
    //                   24 855
    //                   25 866
    //                   26 877
    //                   27 894
    //                   28 911;
           goto _L11 _L12 _L13 _L14 _L15 _L16 _L17 _L18 _L19 _L20 _L21 _L22 _L23 _L24 _L25 _L26 _L27 _L28 _L29 _L30 _L31 _L32 _L33 _L34 _L35 _L36 _L37 _L38 _L39 _L40
_L12:
        putRegister = ((OneRegisterInstruction)instructions.get(p)).getRegisterA();
          goto _L11
_L13:
        constantValue = ((WideLiteralInstruction)instructions.get(p)).getWideLiteral();
          goto _L11
_L14:
        mathType = 0;
        mathOp = 7;
        constantValue = ((WideLiteralInstruction)instructions.get(p)).getWideLiteral();
          goto _L11
_L15:
        mathType = 0;
          goto _L11
_L16:
        mathType = 1;
          goto _L11
_L17:
        mathType = 2;
          goto _L11
_L18:
        mathType = 3;
          goto _L11
_L19:
        mathOp = 7;
          goto _L11
_L20:
        mathType = 0;
          goto _L11
_L21:
        mathType = 1;
          goto _L11
_L22:
        mathType = 2;
          goto _L11
_L23:
        mathType = 3;
          goto _L11
_L24:
        mathOp = 8;
          goto _L11
_L25:
        mathOp = 9;
          goto _L11
_L26:
        mathOp = 10;
          goto _L11
_L27:
        mathOp = 11;
          goto _L11
_L28:
        mathOp = 12;
          goto _L11
_L29:
        mathOp = 13;
          goto _L11
_L30:
        mathOp = 14;
          goto _L11
_L31:
        mathOp = 15;
          goto _L11
_L32:
        mathOp = 16;
          goto _L11
_L33:
        mathOp = 17;
          goto _L11
_L34:
        returnRegister = ((OneRegisterInstruction)instructions.get(p)).getRegisterA();
          goto _L11
_L35:
        accessorType = 1;
        p++;
        _goto_targ = 5;
          goto _L7
_L36:
        accessorType = 2;
        p++;
        _goto_targ = 5;
          goto _L7
_L37:
        accessorType = 0;
        p++;
        _goto_targ = 5;
          goto _L7
_L38:
        accessorType = getIncrementType(mathOp, mathType, constantValue, putRegister, returnRegister);
          goto _L11
_L39:
        accessorType = getIncrementType(mathOp, mathType, constantValue, putRegister, returnRegister);
          goto _L11
_L40:
        accessorType = mathOp;
        p++;
        _goto_targ = 5;
          goto _L7
_L4:
        if(cs != 0) goto _L42; else goto _L41
_L41:
        _goto_targ = 5;
          goto _L7
_L42:
        if(++p == pe) goto _L1; else goto _L43
_L43:
        _goto_targ = 1;
          goto _L7
_L1:
        return accessorType;
    }

    private static int getIncrementType(int mathOp, int mathType, long constantValue, int putRegister, int returnRegister)
    {
        boolean isPrefix = putRegister == returnRegister;
        boolean negativeConstant = false;
        switch(mathType)
        {
        default:
            break;

        case 0: // '\0'
        case 1: // '\001'
        {
            if(constantValue == 1L)
            {
                negativeConstant = false;
                break;
            }
            if(constantValue == -1L)
                negativeConstant = true;
            else
                return -1;
            break;
        }

        case 2: // '\002'
        {
            float val = Float.intBitsToFloat((int)constantValue);
            if(val == 1.0F)
            {
                negativeConstant = false;
                break;
            }
            if(val == -1F)
                negativeConstant = true;
            else
                return -1;
            break;
        }

        case 3: // '\003'
        {
            double val = Double.longBitsToDouble(constantValue);
            if(val == 1.0D)
            {
                negativeConstant = false;
                break;
            }
            if(val == -1D)
                negativeConstant = true;
            else
                return -1;
            break;
        }
        }
        boolean isAdd = mathOp == 7 && !negativeConstant || mathOp == 8 && negativeConstant;
        if(isPrefix)
            return !isAdd ? 6 : 4;
        return !isAdd ? 5 : 3;
    }

    private static final byte _SyntheticAccessorFSM_actions[] = init__SyntheticAccessorFSM_actions_0();
    private static final short _SyntheticAccessorFSM_key_offsets[] = init__SyntheticAccessorFSM_key_offsets_0();
    private static final short _SyntheticAccessorFSM_trans_keys[] = init__SyntheticAccessorFSM_trans_keys_0();
    private static final byte _SyntheticAccessorFSM_single_lengths[] = init__SyntheticAccessorFSM_single_lengths_0();
    private static final byte _SyntheticAccessorFSM_range_lengths[] = init__SyntheticAccessorFSM_range_lengths_0();
    private static final short _SyntheticAccessorFSM_index_offsets[] = init__SyntheticAccessorFSM_index_offsets_0();
    private static final byte _SyntheticAccessorFSM_indicies[] = init__SyntheticAccessorFSM_indicies_0();
    private static final byte _SyntheticAccessorFSM_trans_targs[] = init__SyntheticAccessorFSM_trans_targs_0();
    private static final byte _SyntheticAccessorFSM_trans_actions[] = init__SyntheticAccessorFSM_trans_actions_0();
    static final int SyntheticAccessorFSM_start = 1;
    static final int SyntheticAccessorFSM_first_final = 17;
    static final int SyntheticAccessorFSM_error = 0;
    static final int SyntheticAccessorFSM_en_main = 1;
    public static final int ADD = 7;
    public static final int SUB = 8;
    public static final int MUL = 9;
    public static final int DIV = 10;
    public static final int REM = 11;
    public static final int AND = 12;
    public static final int OR = 13;
    public static final int XOR = 14;
    public static final int SHL = 15;
    public static final int SHR = 16;
    public static final int USHR = 17;
    public static final int INT = 0;
    public static final int LONG = 1;
    public static final int FLOAT = 2;
    public static final int DOUBLE = 3;
    public static final int POSITIVE_ONE = 1;
    public static final int NEGATIVE_ONE = -1;
    public static final int OTHER = 0;
    private final Opcodes opcodes;

}
