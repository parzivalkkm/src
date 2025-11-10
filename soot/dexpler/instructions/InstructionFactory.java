// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionFactory.java

package soot.dexpler.instructions;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;

// Referenced classes of package soot.dexpler.instructions:
//            NopInstruction, MoveInstruction, MoveResultInstruction, MoveExceptionInstruction, 
//            ReturnVoidInstruction, ReturnInstruction, ConstInstruction, ConstStringInstruction, 
//            ConstClassInstruction, MonitorEnterInstruction, MonitorExitInstruction, CheckCastInstruction, 
//            InstanceOfInstruction, ArrayLengthInstruction, NewInstanceInstruction, NewArrayInstruction, 
//            FilledNewArrayInstruction, FilledNewArrayRangeInstruction, FillArrayDataInstruction, ThrowInstruction, 
//            GotoInstruction, PackedSwitchInstruction, SparseSwitchInstruction, CmpInstruction, 
//            IfTestInstruction, IfTestzInstruction, AgetInstruction, AputInstruction, 
//            IgetInstruction, IputInstruction, SgetInstruction, SputInstruction, 
//            InvokeVirtualInstruction, InvokeInterfaceInstruction, InvokeSpecialInstruction, InvokeStaticInstruction, 
//            ExecuteInlineInstruction, InvokePolymorphicInstruction, InvokeCustomInstruction, UnopInstruction, 
//            CastInstruction, BinopInstruction, Binop2addrInstruction, BinopLitInstruction, 
//            DexlibAbstractInstruction

public class InstructionFactory
{

    public InstructionFactory()
    {
    }

    public static DexlibAbstractInstruction fromInstruction(Instruction instruction, int codeAddress)
    {
        return fromOpcode(instruction.getOpcode(), instruction, codeAddress);
    }

    public static DexlibAbstractInstruction fromOpcode(Opcode op, Instruction instruction, int codeAddress)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Opcode[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPARSE_SWITCH_PAYLOAD.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.PACKED_SWITCH_PAYLOAD.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ARRAY_PAYLOAD.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOP.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_FROM16.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_16.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT_FROM16.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT_16.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_FROM16.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_16.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT_OBJECT.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT_WIDE.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_EXCEPTION.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_VOID.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN.ordinal()] = 19;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_OBJECT.ordinal()] = 20;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_WIDE.ordinal()] = 21;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST.ordinal()] = 22;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_4.ordinal()] = 23;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_16.ordinal()] = 24;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_HIGH16.ordinal()] = 25;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE.ordinal()] = 26;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_16.ordinal()] = 27;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_32.ordinal()] = 28;
                }
                catch(NoSuchFieldError nosuchfielderror27) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_HIGH16.ordinal()] = 29;
                }
                catch(NoSuchFieldError nosuchfielderror28) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_STRING.ordinal()] = 30;
                }
                catch(NoSuchFieldError nosuchfielderror29) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_STRING_JUMBO.ordinal()] = 31;
                }
                catch(NoSuchFieldError nosuchfielderror30) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_CLASS.ordinal()] = 32;
                }
                catch(NoSuchFieldError nosuchfielderror31) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MONITOR_ENTER.ordinal()] = 33;
                }
                catch(NoSuchFieldError nosuchfielderror32) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MONITOR_EXIT.ordinal()] = 34;
                }
                catch(NoSuchFieldError nosuchfielderror33) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CHECK_CAST.ordinal()] = 35;
                }
                catch(NoSuchFieldError nosuchfielderror34) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INSTANCE_OF.ordinal()] = 36;
                }
                catch(NoSuchFieldError nosuchfielderror35) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ARRAY_LENGTH.ordinal()] = 37;
                }
                catch(NoSuchFieldError nosuchfielderror36) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEW_INSTANCE.ordinal()] = 38;
                }
                catch(NoSuchFieldError nosuchfielderror37) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEW_ARRAY.ordinal()] = 39;
                }
                catch(NoSuchFieldError nosuchfielderror38) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILLED_NEW_ARRAY.ordinal()] = 40;
                }
                catch(NoSuchFieldError nosuchfielderror39) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILLED_NEW_ARRAY_RANGE.ordinal()] = 41;
                }
                catch(NoSuchFieldError nosuchfielderror40) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILL_ARRAY_DATA.ordinal()] = 42;
                }
                catch(NoSuchFieldError nosuchfielderror41) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.THROW.ordinal()] = 43;
                }
                catch(NoSuchFieldError nosuchfielderror42) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO.ordinal()] = 44;
                }
                catch(NoSuchFieldError nosuchfielderror43) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO_16.ordinal()] = 45;
                }
                catch(NoSuchFieldError nosuchfielderror44) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO_32.ordinal()] = 46;
                }
                catch(NoSuchFieldError nosuchfielderror45) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.PACKED_SWITCH.ordinal()] = 47;
                }
                catch(NoSuchFieldError nosuchfielderror46) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPARSE_SWITCH.ordinal()] = 48;
                }
                catch(NoSuchFieldError nosuchfielderror47) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPL_FLOAT.ordinal()] = 49;
                }
                catch(NoSuchFieldError nosuchfielderror48) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPG_FLOAT.ordinal()] = 50;
                }
                catch(NoSuchFieldError nosuchfielderror49) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPL_DOUBLE.ordinal()] = 51;
                }
                catch(NoSuchFieldError nosuchfielderror50) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPG_DOUBLE.ordinal()] = 52;
                }
                catch(NoSuchFieldError nosuchfielderror51) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMP_LONG.ordinal()] = 53;
                }
                catch(NoSuchFieldError nosuchfielderror52) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQ.ordinal()] = 54;
                }
                catch(NoSuchFieldError nosuchfielderror53) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NE.ordinal()] = 55;
                }
                catch(NoSuchFieldError nosuchfielderror54) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LT.ordinal()] = 56;
                }
                catch(NoSuchFieldError nosuchfielderror55) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GE.ordinal()] = 57;
                }
                catch(NoSuchFieldError nosuchfielderror56) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GT.ordinal()] = 58;
                }
                catch(NoSuchFieldError nosuchfielderror57) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LE.ordinal()] = 59;
                }
                catch(NoSuchFieldError nosuchfielderror58) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQZ.ordinal()] = 60;
                }
                catch(NoSuchFieldError nosuchfielderror59) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NEZ.ordinal()] = 61;
                }
                catch(NoSuchFieldError nosuchfielderror60) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LTZ.ordinal()] = 62;
                }
                catch(NoSuchFieldError nosuchfielderror61) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GEZ.ordinal()] = 63;
                }
                catch(NoSuchFieldError nosuchfielderror62) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GTZ.ordinal()] = 64;
                }
                catch(NoSuchFieldError nosuchfielderror63) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LEZ.ordinal()] = 65;
                }
                catch(NoSuchFieldError nosuchfielderror64) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET.ordinal()] = 66;
                }
                catch(NoSuchFieldError nosuchfielderror65) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_OBJECT.ordinal()] = 67;
                }
                catch(NoSuchFieldError nosuchfielderror66) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_BOOLEAN.ordinal()] = 68;
                }
                catch(NoSuchFieldError nosuchfielderror67) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_BYTE.ordinal()] = 69;
                }
                catch(NoSuchFieldError nosuchfielderror68) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_CHAR.ordinal()] = 70;
                }
                catch(NoSuchFieldError nosuchfielderror69) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_SHORT.ordinal()] = 71;
                }
                catch(NoSuchFieldError nosuchfielderror70) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_WIDE.ordinal()] = 72;
                }
                catch(NoSuchFieldError nosuchfielderror71) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT.ordinal()] = 73;
                }
                catch(NoSuchFieldError nosuchfielderror72) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_OBJECT.ordinal()] = 74;
                }
                catch(NoSuchFieldError nosuchfielderror73) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_BOOLEAN.ordinal()] = 75;
                }
                catch(NoSuchFieldError nosuchfielderror74) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_BYTE.ordinal()] = 76;
                }
                catch(NoSuchFieldError nosuchfielderror75) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_CHAR.ordinal()] = 77;
                }
                catch(NoSuchFieldError nosuchfielderror76) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_SHORT.ordinal()] = 78;
                }
                catch(NoSuchFieldError nosuchfielderror77) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_WIDE.ordinal()] = 79;
                }
                catch(NoSuchFieldError nosuchfielderror78) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET.ordinal()] = 80;
                }
                catch(NoSuchFieldError nosuchfielderror79) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_OBJECT.ordinal()] = 81;
                }
                catch(NoSuchFieldError nosuchfielderror80) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BOOLEAN.ordinal()] = 82;
                }
                catch(NoSuchFieldError nosuchfielderror81) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BYTE.ordinal()] = 83;
                }
                catch(NoSuchFieldError nosuchfielderror82) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_CHAR.ordinal()] = 84;
                }
                catch(NoSuchFieldError nosuchfielderror83) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_SHORT.ordinal()] = 85;
                }
                catch(NoSuchFieldError nosuchfielderror84) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_WIDE.ordinal()] = 86;
                }
                catch(NoSuchFieldError nosuchfielderror85) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT.ordinal()] = 87;
                }
                catch(NoSuchFieldError nosuchfielderror86) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_OBJECT.ordinal()] = 88;
                }
                catch(NoSuchFieldError nosuchfielderror87) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BOOLEAN.ordinal()] = 89;
                }
                catch(NoSuchFieldError nosuchfielderror88) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BYTE.ordinal()] = 90;
                }
                catch(NoSuchFieldError nosuchfielderror89) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_CHAR.ordinal()] = 91;
                }
                catch(NoSuchFieldError nosuchfielderror90) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_SHORT.ordinal()] = 92;
                }
                catch(NoSuchFieldError nosuchfielderror91) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_WIDE.ordinal()] = 93;
                }
                catch(NoSuchFieldError nosuchfielderror92) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET.ordinal()] = 94;
                }
                catch(NoSuchFieldError nosuchfielderror93) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_OBJECT.ordinal()] = 95;
                }
                catch(NoSuchFieldError nosuchfielderror94) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_BOOLEAN.ordinal()] = 96;
                }
                catch(NoSuchFieldError nosuchfielderror95) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_BYTE.ordinal()] = 97;
                }
                catch(NoSuchFieldError nosuchfielderror96) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_CHAR.ordinal()] = 98;
                }
                catch(NoSuchFieldError nosuchfielderror97) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_SHORT.ordinal()] = 99;
                }
                catch(NoSuchFieldError nosuchfielderror98) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_WIDE.ordinal()] = 100;
                }
                catch(NoSuchFieldError nosuchfielderror99) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT.ordinal()] = 101;
                }
                catch(NoSuchFieldError nosuchfielderror100) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_OBJECT.ordinal()] = 102;
                }
                catch(NoSuchFieldError nosuchfielderror101) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_BOOLEAN.ordinal()] = 103;
                }
                catch(NoSuchFieldError nosuchfielderror102) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_BYTE.ordinal()] = 104;
                }
                catch(NoSuchFieldError nosuchfielderror103) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_CHAR.ordinal()] = 105;
                }
                catch(NoSuchFieldError nosuchfielderror104) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_SHORT.ordinal()] = 106;
                }
                catch(NoSuchFieldError nosuchfielderror105) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_WIDE.ordinal()] = 107;
                }
                catch(NoSuchFieldError nosuchfielderror106) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL.ordinal()] = 108;
                }
                catch(NoSuchFieldError nosuchfielderror107) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL_RANGE.ordinal()] = 109;
                }
                catch(NoSuchFieldError nosuchfielderror108) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_INTERFACE.ordinal()] = 110;
                }
                catch(NoSuchFieldError nosuchfielderror109) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_INTERFACE_RANGE.ordinal()] = 111;
                }
                catch(NoSuchFieldError nosuchfielderror110) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_DIRECT.ordinal()] = 112;
                }
                catch(NoSuchFieldError nosuchfielderror111) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_DIRECT_RANGE.ordinal()] = 113;
                }
                catch(NoSuchFieldError nosuchfielderror112) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER.ordinal()] = 114;
                }
                catch(NoSuchFieldError nosuchfielderror113) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER_RANGE.ordinal()] = 115;
                }
                catch(NoSuchFieldError nosuchfielderror114) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_STATIC.ordinal()] = 116;
                }
                catch(NoSuchFieldError nosuchfielderror115) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_STATIC_RANGE.ordinal()] = 117;
                }
                catch(NoSuchFieldError nosuchfielderror116) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.EXECUTE_INLINE.ordinal()] = 118;
                }
                catch(NoSuchFieldError nosuchfielderror117) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.EXECUTE_INLINE_RANGE.ordinal()] = 119;
                }
                catch(NoSuchFieldError nosuchfielderror118) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_POLYMORPHIC.ordinal()] = 120;
                }
                catch(NoSuchFieldError nosuchfielderror119) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_POLYMORPHIC_RANGE.ordinal()] = 121;
                }
                catch(NoSuchFieldError nosuchfielderror120) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_CUSTOM.ordinal()] = 122;
                }
                catch(NoSuchFieldError nosuchfielderror121) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_CUSTOM_RANGE.ordinal()] = 123;
                }
                catch(NoSuchFieldError nosuchfielderror122) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_INT.ordinal()] = 124;
                }
                catch(NoSuchFieldError nosuchfielderror123) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_INT.ordinal()] = 125;
                }
                catch(NoSuchFieldError nosuchfielderror124) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_FLOAT.ordinal()] = 126;
                }
                catch(NoSuchFieldError nosuchfielderror125) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_LONG.ordinal()] = 127;
                }
                catch(NoSuchFieldError nosuchfielderror126) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_LONG.ordinal()] = 128;
                }
                catch(NoSuchFieldError nosuchfielderror127) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_DOUBLE.ordinal()] = 129;
                }
                catch(NoSuchFieldError nosuchfielderror128) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_LONG.ordinal()] = 130;
                }
                catch(NoSuchFieldError nosuchfielderror129) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_DOUBLE.ordinal()] = 131;
                }
                catch(NoSuchFieldError nosuchfielderror130) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_LONG.ordinal()] = 132;
                }
                catch(NoSuchFieldError nosuchfielderror131) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_DOUBLE.ordinal()] = 133;
                }
                catch(NoSuchFieldError nosuchfielderror132) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_INT.ordinal()] = 134;
                }
                catch(NoSuchFieldError nosuchfielderror133) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_FLOAT.ordinal()] = 135;
                }
                catch(NoSuchFieldError nosuchfielderror134) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_INT.ordinal()] = 136;
                }
                catch(NoSuchFieldError nosuchfielderror135) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_FLOAT.ordinal()] = 137;
                }
                catch(NoSuchFieldError nosuchfielderror136) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_DOUBLE.ordinal()] = 138;
                }
                catch(NoSuchFieldError nosuchfielderror137) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_LONG.ordinal()] = 139;
                }
                catch(NoSuchFieldError nosuchfielderror138) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_FLOAT.ordinal()] = 140;
                }
                catch(NoSuchFieldError nosuchfielderror139) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_INT.ordinal()] = 141;
                }
                catch(NoSuchFieldError nosuchfielderror140) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_BYTE.ordinal()] = 142;
                }
                catch(NoSuchFieldError nosuchfielderror141) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_CHAR.ordinal()] = 143;
                }
                catch(NoSuchFieldError nosuchfielderror142) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_SHORT.ordinal()] = 144;
                }
                catch(NoSuchFieldError nosuchfielderror143) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT.ordinal()] = 145;
                }
                catch(NoSuchFieldError nosuchfielderror144) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_INT.ordinal()] = 146;
                }
                catch(NoSuchFieldError nosuchfielderror145) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT.ordinal()] = 147;
                }
                catch(NoSuchFieldError nosuchfielderror146) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT.ordinal()] = 148;
                }
                catch(NoSuchFieldError nosuchfielderror147) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT.ordinal()] = 149;
                }
                catch(NoSuchFieldError nosuchfielderror148) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT.ordinal()] = 150;
                }
                catch(NoSuchFieldError nosuchfielderror149) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT.ordinal()] = 151;
                }
                catch(NoSuchFieldError nosuchfielderror150) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT.ordinal()] = 152;
                }
                catch(NoSuchFieldError nosuchfielderror151) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT.ordinal()] = 153;
                }
                catch(NoSuchFieldError nosuchfielderror152) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT.ordinal()] = 154;
                }
                catch(NoSuchFieldError nosuchfielderror153) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT.ordinal()] = 155;
                }
                catch(NoSuchFieldError nosuchfielderror154) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_FLOAT.ordinal()] = 156;
                }
                catch(NoSuchFieldError nosuchfielderror155) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_FLOAT.ordinal()] = 157;
                }
                catch(NoSuchFieldError nosuchfielderror156) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_FLOAT.ordinal()] = 158;
                }
                catch(NoSuchFieldError nosuchfielderror157) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_FLOAT.ordinal()] = 159;
                }
                catch(NoSuchFieldError nosuchfielderror158) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_FLOAT.ordinal()] = 160;
                }
                catch(NoSuchFieldError nosuchfielderror159) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_LONG.ordinal()] = 161;
                }
                catch(NoSuchFieldError nosuchfielderror160) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_LONG.ordinal()] = 162;
                }
                catch(NoSuchFieldError nosuchfielderror161) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_LONG.ordinal()] = 163;
                }
                catch(NoSuchFieldError nosuchfielderror162) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_LONG.ordinal()] = 164;
                }
                catch(NoSuchFieldError nosuchfielderror163) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_LONG.ordinal()] = 165;
                }
                catch(NoSuchFieldError nosuchfielderror164) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_LONG.ordinal()] = 166;
                }
                catch(NoSuchFieldError nosuchfielderror165) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_LONG.ordinal()] = 167;
                }
                catch(NoSuchFieldError nosuchfielderror166) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_LONG.ordinal()] = 168;
                }
                catch(NoSuchFieldError nosuchfielderror167) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_LONG.ordinal()] = 169;
                }
                catch(NoSuchFieldError nosuchfielderror168) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_LONG.ordinal()] = 170;
                }
                catch(NoSuchFieldError nosuchfielderror169) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_LONG.ordinal()] = 171;
                }
                catch(NoSuchFieldError nosuchfielderror170) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_DOUBLE.ordinal()] = 172;
                }
                catch(NoSuchFieldError nosuchfielderror171) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_DOUBLE.ordinal()] = 173;
                }
                catch(NoSuchFieldError nosuchfielderror172) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_DOUBLE.ordinal()] = 174;
                }
                catch(NoSuchFieldError nosuchfielderror173) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_DOUBLE.ordinal()] = 175;
                }
                catch(NoSuchFieldError nosuchfielderror174) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_DOUBLE.ordinal()] = 176;
                }
                catch(NoSuchFieldError nosuchfielderror175) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_2ADDR.ordinal()] = 177;
                }
                catch(NoSuchFieldError nosuchfielderror176) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_INT_2ADDR.ordinal()] = 178;
                }
                catch(NoSuchFieldError nosuchfielderror177) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_2ADDR.ordinal()] = 179;
                }
                catch(NoSuchFieldError nosuchfielderror178) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_2ADDR.ordinal()] = 180;
                }
                catch(NoSuchFieldError nosuchfielderror179) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_2ADDR.ordinal()] = 181;
                }
                catch(NoSuchFieldError nosuchfielderror180) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_2ADDR.ordinal()] = 182;
                }
                catch(NoSuchFieldError nosuchfielderror181) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_2ADDR.ordinal()] = 183;
                }
                catch(NoSuchFieldError nosuchfielderror182) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_2ADDR.ordinal()] = 184;
                }
                catch(NoSuchFieldError nosuchfielderror183) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT_2ADDR.ordinal()] = 185;
                }
                catch(NoSuchFieldError nosuchfielderror184) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT_2ADDR.ordinal()] = 186;
                }
                catch(NoSuchFieldError nosuchfielderror185) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT_2ADDR.ordinal()] = 187;
                }
                catch(NoSuchFieldError nosuchfielderror186) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_FLOAT_2ADDR.ordinal()] = 188;
                }
                catch(NoSuchFieldError nosuchfielderror187) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_FLOAT_2ADDR.ordinal()] = 189;
                }
                catch(NoSuchFieldError nosuchfielderror188) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_FLOAT_2ADDR.ordinal()] = 190;
                }
                catch(NoSuchFieldError nosuchfielderror189) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_FLOAT_2ADDR.ordinal()] = 191;
                }
                catch(NoSuchFieldError nosuchfielderror190) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_FLOAT_2ADDR.ordinal()] = 192;
                }
                catch(NoSuchFieldError nosuchfielderror191) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_LONG_2ADDR.ordinal()] = 193;
                }
                catch(NoSuchFieldError nosuchfielderror192) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_LONG_2ADDR.ordinal()] = 194;
                }
                catch(NoSuchFieldError nosuchfielderror193) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_LONG_2ADDR.ordinal()] = 195;
                }
                catch(NoSuchFieldError nosuchfielderror194) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_LONG_2ADDR.ordinal()] = 196;
                }
                catch(NoSuchFieldError nosuchfielderror195) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_LONG_2ADDR.ordinal()] = 197;
                }
                catch(NoSuchFieldError nosuchfielderror196) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_LONG_2ADDR.ordinal()] = 198;
                }
                catch(NoSuchFieldError nosuchfielderror197) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_LONG_2ADDR.ordinal()] = 199;
                }
                catch(NoSuchFieldError nosuchfielderror198) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_LONG_2ADDR.ordinal()] = 200;
                }
                catch(NoSuchFieldError nosuchfielderror199) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_LONG_2ADDR.ordinal()] = 201;
                }
                catch(NoSuchFieldError nosuchfielderror200) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_LONG_2ADDR.ordinal()] = 202;
                }
                catch(NoSuchFieldError nosuchfielderror201) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_LONG_2ADDR.ordinal()] = 203;
                }
                catch(NoSuchFieldError nosuchfielderror202) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_DOUBLE_2ADDR.ordinal()] = 204;
                }
                catch(NoSuchFieldError nosuchfielderror203) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_DOUBLE_2ADDR.ordinal()] = 205;
                }
                catch(NoSuchFieldError nosuchfielderror204) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_DOUBLE_2ADDR.ordinal()] = 206;
                }
                catch(NoSuchFieldError nosuchfielderror205) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_DOUBLE_2ADDR.ordinal()] = 207;
                }
                catch(NoSuchFieldError nosuchfielderror206) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_DOUBLE_2ADDR.ordinal()] = 208;
                }
                catch(NoSuchFieldError nosuchfielderror207) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT16.ordinal()] = 209;
                }
                catch(NoSuchFieldError nosuchfielderror208) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT.ordinal()] = 210;
                }
                catch(NoSuchFieldError nosuchfielderror209) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT16.ordinal()] = 211;
                }
                catch(NoSuchFieldError nosuchfielderror210) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT16.ordinal()] = 212;
                }
                catch(NoSuchFieldError nosuchfielderror211) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT16.ordinal()] = 213;
                }
                catch(NoSuchFieldError nosuchfielderror212) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT16.ordinal()] = 214;
                }
                catch(NoSuchFieldError nosuchfielderror213) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT16.ordinal()] = 215;
                }
                catch(NoSuchFieldError nosuchfielderror214) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT16.ordinal()] = 216;
                }
                catch(NoSuchFieldError nosuchfielderror215) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT8.ordinal()] = 217;
                }
                catch(NoSuchFieldError nosuchfielderror216) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT_LIT8.ordinal()] = 218;
                }
                catch(NoSuchFieldError nosuchfielderror217) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT8.ordinal()] = 219;
                }
                catch(NoSuchFieldError nosuchfielderror218) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT8.ordinal()] = 220;
                }
                catch(NoSuchFieldError nosuchfielderror219) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT8.ordinal()] = 221;
                }
                catch(NoSuchFieldError nosuchfielderror220) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT8.ordinal()] = 222;
                }
                catch(NoSuchFieldError nosuchfielderror221) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT8.ordinal()] = 223;
                }
                catch(NoSuchFieldError nosuchfielderror222) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT8.ordinal()] = 224;
                }
                catch(NoSuchFieldError nosuchfielderror223) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT_LIT8.ordinal()] = 225;
                }
                catch(NoSuchFieldError nosuchfielderror224) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT_LIT8.ordinal()] = 226;
                }
                catch(NoSuchFieldError nosuchfielderror225) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT_LIT8.ordinal()] = 227;
                }
                catch(NoSuchFieldError nosuchfielderror226) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[op.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            return new NopInstruction(instruction, codeAddress);

        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
            return new MoveInstruction(instruction, codeAddress);

        case 14: // '\016'
        case 15: // '\017'
        case 16: // '\020'
            return new MoveResultInstruction(instruction, codeAddress);

        case 17: // '\021'
            return new MoveExceptionInstruction(instruction, codeAddress);

        case 18: // '\022'
            return new ReturnVoidInstruction(instruction, codeAddress);

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
            return new ReturnInstruction(instruction, codeAddress);

        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
            return new ConstInstruction(instruction, codeAddress);

        case 30: // '\036'
        case 31: // '\037'
            return new ConstStringInstruction(instruction, codeAddress);

        case 32: // ' '
            return new ConstClassInstruction(instruction, codeAddress);

        case 33: // '!'
            return new MonitorEnterInstruction(instruction, codeAddress);

        case 34: // '"'
            return new MonitorExitInstruction(instruction, codeAddress);

        case 35: // '#'
            return new CheckCastInstruction(instruction, codeAddress);

        case 36: // '$'
            return new InstanceOfInstruction(instruction, codeAddress);

        case 37: // '%'
            return new ArrayLengthInstruction(instruction, codeAddress);

        case 38: // '&'
            return new NewInstanceInstruction(instruction, codeAddress);

        case 39: // '\''
            return new NewArrayInstruction(instruction, codeAddress);

        case 40: // '('
            return new FilledNewArrayInstruction(instruction, codeAddress);

        case 41: // ')'
            return new FilledNewArrayRangeInstruction(instruction, codeAddress);

        case 42: // '*'
            return new FillArrayDataInstruction(instruction, codeAddress);

        case 43: // '+'
            return new ThrowInstruction(instruction, codeAddress);

        case 44: // ','
        case 45: // '-'
        case 46: // '.'
            return new GotoInstruction(instruction, codeAddress);

        case 47: // '/'
            return new PackedSwitchInstruction(instruction, codeAddress);

        case 48: // '0'
            return new SparseSwitchInstruction(instruction, codeAddress);

        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
            return new CmpInstruction(instruction, codeAddress);

        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
            return new IfTestInstruction(instruction, codeAddress);

        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
            return new IfTestzInstruction(instruction, codeAddress);

        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
            return new AgetInstruction(instruction, codeAddress);

        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
            return new AputInstruction(instruction, codeAddress);

        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
            return new IgetInstruction(instruction, codeAddress);

        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
            return new IputInstruction(instruction, codeAddress);

        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 100: // 'd'
            return new SgetInstruction(instruction, codeAddress);

        case 101: // 'e'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
            return new SputInstruction(instruction, codeAddress);

        case 108: // 'l'
        case 109: // 'm'
            return new InvokeVirtualInstruction(instruction, codeAddress);

        case 110: // 'n'
        case 111: // 'o'
            return new InvokeInterfaceInstruction(instruction, codeAddress);

        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
            return new InvokeSpecialInstruction(instruction, codeAddress);

        case 116: // 't'
        case 117: // 'u'
            return new InvokeStaticInstruction(instruction, codeAddress);

        case 118: // 'v'
        case 119: // 'w'
            return new ExecuteInlineInstruction(instruction, codeAddress);

        case 120: // 'x'
        case 121: // 'y'
            return new InvokePolymorphicInstruction(instruction, codeAddress);

        case 122: // 'z'
        case 123: // '{'
            return new InvokeCustomInstruction(instruction, codeAddress);

        case 124: // '|'
        case 125: // '}'
        case 126: // '~'
        case 127: // '\177'
        case 128: 
        case 129: 
            return new UnopInstruction(instruction, codeAddress);

        case 130: 
        case 131: 
        case 132: 
        case 133: 
        case 134: 
        case 135: 
        case 136: 
        case 137: 
        case 138: 
        case 139: 
        case 140: 
        case 141: 
        case 142: 
        case 143: 
        case 144: 
            return new CastInstruction(instruction, codeAddress);

        case 145: 
        case 146: 
        case 147: 
        case 148: 
        case 149: 
        case 150: 
        case 151: 
        case 152: 
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 167: 
        case 168: 
        case 169: 
        case 170: 
        case 171: 
        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
            return new BinopInstruction(instruction, codeAddress);

        case 177: 
        case 178: 
        case 179: 
        case 180: 
        case 181: 
        case 182: 
        case 183: 
        case 184: 
        case 185: 
        case 186: 
        case 187: 
        case 188: 
        case 189: 
        case 190: 
        case 191: 
        case 192: 
        case 193: 
        case 194: 
        case 195: 
        case 196: 
        case 197: 
        case 198: 
        case 199: 
        case 200: 
        case 201: 
        case 202: 
        case 203: 
        case 204: 
        case 205: 
        case 206: 
        case 207: 
        case 208: 
            return new Binop2addrInstruction(instruction, codeAddress);

        case 209: 
        case 210: 
        case 211: 
        case 212: 
        case 213: 
        case 214: 
        case 215: 
        case 216: 
        case 217: 
        case 218: 
        case 219: 
        case 220: 
        case 221: 
        case 222: 
        case 223: 
        case 224: 
        case 225: 
        case 226: 
        case 227: 
            return new BinopLitInstruction(instruction, codeAddress);
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Opcode: ").append(op).append(" @ 0x").append(Integer.toHexString(codeAddress)).toString());
    }
}
