// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilInstructionFactory.java

package soot.dotnet.instructions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;

// Referenced classes of package soot.dotnet.instructions:
//            CilCallVirtInstruction, CilLeaveInstruction, CilStLocInstruction, CilStObjInstruction, 
//            CilNopInstruction, CilBranchInstruction, CilIfInstruction, CilTryCatchInstruction, 
//            CilTryFinallyInstruction, CilTryFaultInstruction, CilRethrowInstruction, CilThrowInstruction, 
//            CilDebugBreakInstruction, CilSwitchInstruction, CilCkFiniteInstruction, CilLdLocInstruction, 
//            CilLdcI4Instruction, CilLdcI8Instruction, CilLdcR4Instruction, CilLdcR8Instruction, 
//            CilLdStrInstruction, CilLdsFldaInstruction, CilLdFldaInstruction, CilNewObjInstruction, 
//            CilBinaryNumericInstruction, CilCompInstruction, CilLdNullInstruction, CilLdLenInstruction, 
//            CilConvInstruction, CilNewArrInstruction, CilLdElemaInstruction, CilIsInstInstruction, 
//            CilCastClassUnBoxInstruction, CilNotInstruction, CilDefaultValueInstruction, CilLdMemberTokenInstruction, 
//            CilLdTypeTokenInstruction, CilLocAllocInstruction, CilLdFtnInstruction, CilRefAnyInstruction, 
//            CilRefTypeInstruction, CilSizeOfInstruction, CilBlock, CilInstruction

public class CilInstructionFactory
{

    public CilInstructionFactory()
    {
    }

    public static CilInstruction fromInstructionMsg(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        if(instruction == null)
            throw new RuntimeException("Cannot instantiate null instruction!");
        static class _cls1
        {

            static final int $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[];

            static 
            {
                $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode = new int[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.values().length];
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.CALL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.CALLVIRT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LEAVE.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.STLOC.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.STOBJ.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.NOP.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.BRANCH.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.IF_INSTRUCTION.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.TRY_CATCH.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.TRY_FINALLY.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.TRY_FAULT.ordinal()] = 11;
                }
                catch(NoSuchFieldError nosuchfielderror10) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.RETHROW.ordinal()] = 12;
                }
                catch(NoSuchFieldError nosuchfielderror11) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.THROW.ordinal()] = 13;
                }
                catch(NoSuchFieldError nosuchfielderror12) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.DEBUG_BREAK.ordinal()] = 14;
                }
                catch(NoSuchFieldError nosuchfielderror13) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.SWITCH.ordinal()] = 15;
                }
                catch(NoSuchFieldError nosuchfielderror14) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.CK_FINITE.ordinal()] = 16;
                }
                catch(NoSuchFieldError nosuchfielderror15) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDLOCA.ordinal()] = 17;
                }
                catch(NoSuchFieldError nosuchfielderror16) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDLOC.ordinal()] = 18;
                }
                catch(NoSuchFieldError nosuchfielderror17) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDC_I4.ordinal()] = 19;
                }
                catch(NoSuchFieldError nosuchfielderror18) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDC_I8.ordinal()] = 20;
                }
                catch(NoSuchFieldError nosuchfielderror19) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDC_R4.ordinal()] = 21;
                }
                catch(NoSuchFieldError nosuchfielderror20) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDC_R8.ordinal()] = 22;
                }
                catch(NoSuchFieldError nosuchfielderror21) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDSTR.ordinal()] = 23;
                }
                catch(NoSuchFieldError nosuchfielderror22) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDSFLDA.ordinal()] = 24;
                }
                catch(NoSuchFieldError nosuchfielderror23) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDFLDA.ordinal()] = 25;
                }
                catch(NoSuchFieldError nosuchfielderror24) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDOBJ.ordinal()] = 26;
                }
                catch(NoSuchFieldError nosuchfielderror25) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.NEWOBJ.ordinal()] = 27;
                }
                catch(NoSuchFieldError nosuchfielderror26) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.BINARY_NUMERIC_INSTRUCTION.ordinal()] = 28;
                }
                catch(NoSuchFieldError nosuchfielderror27) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.COMP.ordinal()] = 29;
                }
                catch(NoSuchFieldError nosuchfielderror28) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDNULL.ordinal()] = 30;
                }
                catch(NoSuchFieldError nosuchfielderror29) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDLEN.ordinal()] = 31;
                }
                catch(NoSuchFieldError nosuchfielderror30) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.CONV.ordinal()] = 32;
                }
                catch(NoSuchFieldError nosuchfielderror31) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.NEWARR.ordinal()] = 33;
                }
                catch(NoSuchFieldError nosuchfielderror32) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LDELEMA.ordinal()] = 34;
                }
                catch(NoSuchFieldError nosuchfielderror33) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.ISINST.ordinal()] = 35;
                }
                catch(NoSuchFieldError nosuchfielderror34) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.CASTCLASS.ordinal()] = 36;
                }
                catch(NoSuchFieldError nosuchfielderror35) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.BOX.ordinal()] = 37;
                }
                catch(NoSuchFieldError nosuchfielderror36) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.UNBOX.ordinal()] = 38;
                }
                catch(NoSuchFieldError nosuchfielderror37) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.UNBOXANY.ordinal()] = 39;
                }
                catch(NoSuchFieldError nosuchfielderror38) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.NOT.ordinal()] = 40;
                }
                catch(NoSuchFieldError nosuchfielderror39) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.DEFAULT_VALUE.ordinal()] = 41;
                }
                catch(NoSuchFieldError nosuchfielderror40) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LD_MEMBER_TOKEN.ordinal()] = 42;
                }
                catch(NoSuchFieldError nosuchfielderror41) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LD_TYPE_TOKEN.ordinal()] = 43;
                }
                catch(NoSuchFieldError nosuchfielderror42) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LOC_ALLOC.ordinal()] = 44;
                }
                catch(NoSuchFieldError nosuchfielderror43) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LD_FTN.ordinal()] = 45;
                }
                catch(NoSuchFieldError nosuchfielderror44) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.LD_VIRT_FTN.ordinal()] = 46;
                }
                catch(NoSuchFieldError nosuchfielderror45) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.MK_REF_ANY.ordinal()] = 47;
                }
                catch(NoSuchFieldError nosuchfielderror46) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.REF_ANY_VAL.ordinal()] = 48;
                }
                catch(NoSuchFieldError nosuchfielderror47) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.REF_ANY_TYPE.ordinal()] = 49;
                }
                catch(NoSuchFieldError nosuchfielderror48) { }
                try
                {
                    $SwitchMap$soot$dotnet$proto$ProtoIlInstructions$IlInstructionMsg$IlOpCode[soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode.SIZE_OF.ordinal()] = 50;
                }
                catch(NoSuchFieldError nosuchfielderror49) { }
            }
        }

        switch(_cls1..SwitchMap.soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg.IlOpCode[instruction.getOpCode().ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
            return new CilCallVirtInstruction(instruction, dotnetBody, cilBlock);

        case 3: // '\003'
            return new CilLeaveInstruction(instruction, dotnetBody, cilBlock);

        case 4: // '\004'
            return new CilStLocInstruction(instruction, dotnetBody, cilBlock);

        case 5: // '\005'
            return new CilStObjInstruction(instruction, dotnetBody, cilBlock);

        case 6: // '\006'
            return new CilNopInstruction(instruction, dotnetBody, cilBlock);

        case 7: // '\007'
            return new CilBranchInstruction(instruction, dotnetBody, cilBlock);

        case 8: // '\b'
            return new CilIfInstruction(instruction, dotnetBody, cilBlock);

        case 9: // '\t'
            return new CilTryCatchInstruction(instruction, dotnetBody, cilBlock);

        case 10: // '\n'
            return new CilTryFinallyInstruction(instruction, dotnetBody, cilBlock);

        case 11: // '\013'
            return new CilTryFaultInstruction(instruction, dotnetBody, cilBlock);

        case 12: // '\f'
            return new CilRethrowInstruction(instruction, dotnetBody, cilBlock);

        case 13: // '\r'
            return new CilThrowInstruction(instruction, dotnetBody, cilBlock);

        case 14: // '\016'
            return new CilDebugBreakInstruction(instruction, dotnetBody, cilBlock);

        case 15: // '\017'
            return new CilSwitchInstruction(instruction, dotnetBody, cilBlock);

        case 16: // '\020'
            return new CilCkFiniteInstruction(instruction, dotnetBody, cilBlock);

        case 17: // '\021'
        case 18: // '\022'
            return new CilLdLocInstruction(instruction, dotnetBody, cilBlock);

        case 19: // '\023'
            return new CilLdcI4Instruction(instruction, dotnetBody, cilBlock);

        case 20: // '\024'
            return new CilLdcI8Instruction(instruction, dotnetBody, cilBlock);

        case 21: // '\025'
            return new CilLdcR4Instruction(instruction, dotnetBody, cilBlock);

        case 22: // '\026'
            return new CilLdcR8Instruction(instruction, dotnetBody, cilBlock);

        case 23: // '\027'
            return new CilLdStrInstruction(instruction, dotnetBody, cilBlock);

        case 24: // '\030'
            return new CilLdsFldaInstruction(instruction, dotnetBody, cilBlock);

        case 25: // '\031'
            return new CilLdFldaInstruction(instruction, dotnetBody, cilBlock);

        case 26: // '\032'
            return fromInstructionMsg(instruction.getTarget(), dotnetBody, cilBlock);

        case 27: // '\033'
            return new CilNewObjInstruction(instruction, dotnetBody, cilBlock);

        case 28: // '\034'
            return new CilBinaryNumericInstruction(instruction, dotnetBody, cilBlock);

        case 29: // '\035'
            return new CilCompInstruction(instruction, dotnetBody, cilBlock);

        case 30: // '\036'
            return new CilLdNullInstruction(instruction, dotnetBody, cilBlock);

        case 31: // '\037'
            return new CilLdLenInstruction(instruction, dotnetBody, cilBlock);

        case 32: // ' '
            return new CilConvInstruction(instruction, dotnetBody, cilBlock);

        case 33: // '!'
            return new CilNewArrInstruction(instruction, dotnetBody, cilBlock);

        case 34: // '"'
            return new CilLdElemaInstruction(instruction, dotnetBody, cilBlock);

        case 35: // '#'
            return new CilIsInstInstruction(instruction, dotnetBody, cilBlock);

        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
            return new CilCastClassUnBoxInstruction(instruction, dotnetBody, cilBlock);

        case 40: // '('
            return new CilNotInstruction(instruction, dotnetBody, cilBlock);

        case 41: // ')'
            return new CilDefaultValueInstruction(instruction, dotnetBody, cilBlock);

        case 42: // '*'
            return new CilLdMemberTokenInstruction(instruction, dotnetBody, cilBlock);

        case 43: // '+'
            return new CilLdTypeTokenInstruction(instruction, dotnetBody, cilBlock);

        case 44: // ','
            return new CilLocAllocInstruction(instruction, dotnetBody, cilBlock);

        case 45: // '-'
        case 46: // '.'
            return new CilLdFtnInstruction(instruction, dotnetBody, cilBlock);

        case 47: // '/'
        case 48: // '0'
            return new CilRefAnyInstruction(instruction, dotnetBody, cilBlock);

        case 49: // '1'
            return new CilRefTypeInstruction(instruction, dotnetBody, cilBlock);

        case 50: // '2'
            return new CilSizeOfInstruction(instruction, dotnetBody, cilBlock);
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Opcode ").append(instruction.getOpCode().name()).append(" is not implemented!").toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dotnet/instructions/CilInstructionFactory);

}
