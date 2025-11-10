// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodAnalyzer.java

package org.jf.dexlib2.analysis;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.*;
import org.jf.dexlib2.*;
import org.jf.dexlib2.base.reference.BaseMethodReference;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.immutable.instruction.*;
import org.jf.dexlib2.immutable.reference.ImmutableFieldReference;
import org.jf.dexlib2.immutable.reference.ImmutableMethodReference;
import org.jf.dexlib2.util.MethodUtil;
import org.jf.dexlib2.util.TypeUtils;
import org.jf.dexlib2.writer.util.TryListBuilder;
import org.jf.util.*;

// Referenced classes of package org.jf.dexlib2.analysis:
//            RegisterType, AnalyzedInstruction, AnalysisException, UnresolvedOdexInstruction, 
//            UnresolvedClassException, ArrayProto, ClassProto, ClassPath, 
//            InlineMethodResolver, TypeProto, OdexedFieldInstructionMapper, AnalyzedMethodUtil

public class MethodAnalyzer
{
    private static class ReparentedMethodReference extends BaseMethodReference
    {

        public String getName()
        {
            return baseReference.getName();
        }

        public List getParameterTypes()
        {
            return baseReference.getParameterTypes();
        }

        public String getReturnType()
        {
            return baseReference.getReturnType();
        }

        public String getDefiningClass()
        {
            return definingClass;
        }

        private final MethodReference baseReference;
        private final String definingClass;

        public ReparentedMethodReference(MethodReference baseReference, String definingClass)
        {
            this.baseReference = baseReference;
            this.definingClass = definingClass;
        }
    }


    public MethodAnalyzer(ClassPath classPath, Method method, InlineMethodResolver inlineResolver, boolean normalizeVirtualMethods)
    {
        analysisException = null;
        this.classPath = classPath;
        this.inlineResolver = inlineResolver;
        this.normalizeVirtualMethods = normalizeVirtualMethods;
        this.method = method;
        MethodImplementation methodImpl = method.getImplementation();
        if(methodImpl == null)
        {
            throw new IllegalArgumentException("The method has no implementation");
        } else
        {
            this.methodImpl = methodImpl;
            startOfMethod = new AnalyzedInstruction(this, new ImmutableInstruction10x(Opcode.NOP), -1, methodImpl.getRegisterCount()) {

                protected boolean addPredecessor(AnalyzedInstruction predecessor)
                {
                    throw new UnsupportedOperationException();
                }

                public RegisterType getPredecessorRegisterType(AnalyzedInstruction predecessor, int registerNumber)
                {
                    throw new UnsupportedOperationException();
                }

                final MethodAnalyzer this$0;

            
            {
                this.this$0 = MethodAnalyzer.this;
                super(methodAnalyzer, instruction, instructionIndex, registerCount);
            }
            }
;
            buildInstructionList();
            analyzedState = new BitSet(analyzedInstructions.size());
            paramRegisterCount = MethodUtil.getParameterRegisterCount(method);
            analyze();
            return;
        }
    }

    public ClassPath getClassPath()
    {
        return classPath;
    }

    private void analyze()
    {
        Method method;
        BitSet instructionsToAnalyze;
        BitSet undeodexedInstructions;
        method = this.method;
        MethodImplementation methodImpl = this.methodImpl;
        int totalRegisters = methodImpl.getRegisterCount();
        int parameterRegisters = paramRegisterCount;
        int nonParameterRegisters = totalRegisters - parameterRegisters;
        if(!MethodUtil.isStatic(method))
        {
            int thisRegister = totalRegisters - parameterRegisters;
            if(MethodUtil.isConstructor(method))
                setPostRegisterTypeAndPropagateChanges(startOfMethod, thisRegister, RegisterType.getRegisterType((byte)17, classPath.getClass(method.getDefiningClass())));
            else
                setPostRegisterTypeAndPropagateChanges(startOfMethod, thisRegister, RegisterType.getRegisterType((byte)18, classPath.getClass(method.getDefiningClass())));
            propagateParameterTypes((totalRegisters - parameterRegisters) + 1);
        } else
        {
            propagateParameterTypes(totalRegisters - parameterRegisters);
        }
        RegisterType uninit = RegisterType.getRegisterType((byte)1, null);
        for(int i = 0; i < nonParameterRegisters; i++)
            setPostRegisterTypeAndPropagateChanges(startOfMethod, i, uninit);

        instructionsToAnalyze = new BitSet(analyzedInstructions.size());
        AnalyzedInstruction successor;
        for(Iterator iterator = startOfMethod.successors.iterator(); iterator.hasNext(); instructionsToAnalyze.set(successor.instructionIndex))
            successor = (AnalyzedInstruction)iterator.next();

        undeodexedInstructions = new BitSet(analyzedInstructions.size());
_L7:
        boolean didSomething = false;
_L5:
        int i;
        if(instructionsToAnalyze.isEmpty())
            break; /* Loop/switch isn't completed */
        i = instructionsToAnalyze.nextSetBit(0);
_L3:
        if(i < 0) goto _L2; else goto _L1
_L1:
        AnalyzedInstruction instructionToAnalyze;
        instructionsToAnalyze.clear(i);
        if(analyzedState.get(i))
            continue; /* Loop/switch isn't completed */
        instructionToAnalyze = (AnalyzedInstruction)analyzedInstructions.valueAt(i);
        try
        {
            if(instructionToAnalyze.originalInstruction.getOpcode().odexOnly())
                instructionToAnalyze.restoreOdexedInstruction();
            if(!analyzeInstruction(instructionToAnalyze))
            {
                undeodexedInstructions.set(i);
                continue; /* Loop/switch isn't completed */
            }
        }
        catch(AnalysisException ex)
        {
            analysisException = ex;
            int codeAddress = getInstructionAddress(instructionToAnalyze);
            ex.codeAddress = codeAddress;
            ex.addContext(String.format("opcode: %s", new Object[] {
                instructionToAnalyze.instruction.getOpcode().name
            }));
            ex.addContext(String.format("code address: %d", new Object[] {
                Integer.valueOf(codeAddress)
            }));
            ex.addContext(String.format("method: %s", new Object[] {
                method
            }));
            break; /* Loop/switch isn't completed */
        }
        didSomething = true;
        undeodexedInstructions.clear(i);
        analyzedState.set(instructionToAnalyze.getInstructionIndex());
        AnalyzedInstruction successor;
        for(Iterator iterator1 = instructionToAnalyze.successors.iterator(); iterator1.hasNext(); instructionsToAnalyze.set(successor.getInstructionIndex()))
            successor = (AnalyzedInstruction)iterator1.next();

        i = instructionsToAnalyze.nextSetBit(i + 1);
          goto _L3
_L2:
        if(analysisException == null) goto _L5; else goto _L4
_L4:
        if(!didSomething)
            break; /* Loop/switch isn't completed */
        if(!undeodexedInstructions.isEmpty())
        {
            i = undeodexedInstructions.nextSetBit(0);
            while(i >= 0) 
            {
                instructionsToAnalyze.set(i);
                i = undeodexedInstructions.nextSetBit(i + 1);
            }
        }
        if(true) goto _L7; else goto _L6
_L6:
        int i = 0;
label0:
        do
        {
label1:
            {
                if(i >= analyzedInstructions.size())
                    break label0;
                AnalyzedInstruction analyzedInstruction = (AnalyzedInstruction)analyzedInstructions.valueAt(i);
                Instruction instruction = analyzedInstruction.getInstruction();
                if(!instruction.getOpcode().odexOnly())
                    break label1;
                static class _cls3
                {

                    static final int $SwitchMap$org$jf$dexlib2$Format[];
                    static final int $SwitchMap$org$jf$dexlib2$Opcode[];

                    static 
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOP.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_FROM16.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror2) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_16.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror3) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror4) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_FROM16.ordinal()] = 6;
                        }
                        catch(NoSuchFieldError nosuchfielderror5) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_16.ordinal()] = 7;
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
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT.ordinal()] = 11;
                        }
                        catch(NoSuchFieldError nosuchfielderror10) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT_WIDE.ordinal()] = 12;
                        }
                        catch(NoSuchFieldError nosuchfielderror11) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_RESULT_OBJECT.ordinal()] = 13;
                        }
                        catch(NoSuchFieldError nosuchfielderror12) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_EXCEPTION.ordinal()] = 14;
                        }
                        catch(NoSuchFieldError nosuchfielderror13) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_VOID.ordinal()] = 15;
                        }
                        catch(NoSuchFieldError nosuchfielderror14) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN.ordinal()] = 16;
                        }
                        catch(NoSuchFieldError nosuchfielderror15) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_WIDE.ordinal()] = 17;
                        }
                        catch(NoSuchFieldError nosuchfielderror16) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_OBJECT.ordinal()] = 18;
                        }
                        catch(NoSuchFieldError nosuchfielderror17) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_VOID_BARRIER.ordinal()] = 19;
                        }
                        catch(NoSuchFieldError nosuchfielderror18) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RETURN_VOID_NO_BARRIER.ordinal()] = 20;
                        }
                        catch(NoSuchFieldError nosuchfielderror19) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_4.ordinal()] = 21;
                        }
                        catch(NoSuchFieldError nosuchfielderror20) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_16.ordinal()] = 22;
                        }
                        catch(NoSuchFieldError nosuchfielderror21) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST.ordinal()] = 23;
                        }
                        catch(NoSuchFieldError nosuchfielderror22) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_HIGH16.ordinal()] = 24;
                        }
                        catch(NoSuchFieldError nosuchfielderror23) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_16.ordinal()] = 25;
                        }
                        catch(NoSuchFieldError nosuchfielderror24) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_32.ordinal()] = 26;
                        }
                        catch(NoSuchFieldError nosuchfielderror25) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE.ordinal()] = 27;
                        }
                        catch(NoSuchFieldError nosuchfielderror26) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_WIDE_HIGH16.ordinal()] = 28;
                        }
                        catch(NoSuchFieldError nosuchfielderror27) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_STRING.ordinal()] = 29;
                        }
                        catch(NoSuchFieldError nosuchfielderror28) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_STRING_JUMBO.ordinal()] = 30;
                        }
                        catch(NoSuchFieldError nosuchfielderror29) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CONST_CLASS.ordinal()] = 31;
                        }
                        catch(NoSuchFieldError nosuchfielderror30) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MONITOR_ENTER.ordinal()] = 32;
                        }
                        catch(NoSuchFieldError nosuchfielderror31) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MONITOR_EXIT.ordinal()] = 33;
                        }
                        catch(NoSuchFieldError nosuchfielderror32) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CHECK_CAST.ordinal()] = 34;
                        }
                        catch(NoSuchFieldError nosuchfielderror33) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INSTANCE_OF.ordinal()] = 35;
                        }
                        catch(NoSuchFieldError nosuchfielderror34) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ARRAY_LENGTH.ordinal()] = 36;
                        }
                        catch(NoSuchFieldError nosuchfielderror35) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEW_INSTANCE.ordinal()] = 37;
                        }
                        catch(NoSuchFieldError nosuchfielderror36) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEW_ARRAY.ordinal()] = 38;
                        }
                        catch(NoSuchFieldError nosuchfielderror37) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILLED_NEW_ARRAY.ordinal()] = 39;
                        }
                        catch(NoSuchFieldError nosuchfielderror38) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILLED_NEW_ARRAY_RANGE.ordinal()] = 40;
                        }
                        catch(NoSuchFieldError nosuchfielderror39) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FILL_ARRAY_DATA.ordinal()] = 41;
                        }
                        catch(NoSuchFieldError nosuchfielderror40) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.THROW.ordinal()] = 42;
                        }
                        catch(NoSuchFieldError nosuchfielderror41) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO.ordinal()] = 43;
                        }
                        catch(NoSuchFieldError nosuchfielderror42) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO_16.ordinal()] = 44;
                        }
                        catch(NoSuchFieldError nosuchfielderror43) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO_32.ordinal()] = 45;
                        }
                        catch(NoSuchFieldError nosuchfielderror44) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.PACKED_SWITCH.ordinal()] = 46;
                        }
                        catch(NoSuchFieldError nosuchfielderror45) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPARSE_SWITCH.ordinal()] = 47;
                        }
                        catch(NoSuchFieldError nosuchfielderror46) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPL_FLOAT.ordinal()] = 48;
                        }
                        catch(NoSuchFieldError nosuchfielderror47) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPG_FLOAT.ordinal()] = 49;
                        }
                        catch(NoSuchFieldError nosuchfielderror48) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPL_DOUBLE.ordinal()] = 50;
                        }
                        catch(NoSuchFieldError nosuchfielderror49) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMPG_DOUBLE.ordinal()] = 51;
                        }
                        catch(NoSuchFieldError nosuchfielderror50) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.CMP_LONG.ordinal()] = 52;
                        }
                        catch(NoSuchFieldError nosuchfielderror51) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQ.ordinal()] = 53;
                        }
                        catch(NoSuchFieldError nosuchfielderror52) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NE.ordinal()] = 54;
                        }
                        catch(NoSuchFieldError nosuchfielderror53) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LT.ordinal()] = 55;
                        }
                        catch(NoSuchFieldError nosuchfielderror54) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GE.ordinal()] = 56;
                        }
                        catch(NoSuchFieldError nosuchfielderror55) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GT.ordinal()] = 57;
                        }
                        catch(NoSuchFieldError nosuchfielderror56) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LE.ordinal()] = 58;
                        }
                        catch(NoSuchFieldError nosuchfielderror57) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LTZ.ordinal()] = 59;
                        }
                        catch(NoSuchFieldError nosuchfielderror58) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GEZ.ordinal()] = 60;
                        }
                        catch(NoSuchFieldError nosuchfielderror59) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_GTZ.ordinal()] = 61;
                        }
                        catch(NoSuchFieldError nosuchfielderror60) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_LEZ.ordinal()] = 62;
                        }
                        catch(NoSuchFieldError nosuchfielderror61) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_EQZ.ordinal()] = 63;
                        }
                        catch(NoSuchFieldError nosuchfielderror62) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IF_NEZ.ordinal()] = 64;
                        }
                        catch(NoSuchFieldError nosuchfielderror63) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET.ordinal()] = 65;
                        }
                        catch(NoSuchFieldError nosuchfielderror64) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_BOOLEAN.ordinal()] = 66;
                        }
                        catch(NoSuchFieldError nosuchfielderror65) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_BYTE.ordinal()] = 67;
                        }
                        catch(NoSuchFieldError nosuchfielderror66) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_CHAR.ordinal()] = 68;
                        }
                        catch(NoSuchFieldError nosuchfielderror67) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_SHORT.ordinal()] = 69;
                        }
                        catch(NoSuchFieldError nosuchfielderror68) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_WIDE.ordinal()] = 70;
                        }
                        catch(NoSuchFieldError nosuchfielderror69) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AGET_OBJECT.ordinal()] = 71;
                        }
                        catch(NoSuchFieldError nosuchfielderror70) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT.ordinal()] = 72;
                        }
                        catch(NoSuchFieldError nosuchfielderror71) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_BOOLEAN.ordinal()] = 73;
                        }
                        catch(NoSuchFieldError nosuchfielderror72) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_BYTE.ordinal()] = 74;
                        }
                        catch(NoSuchFieldError nosuchfielderror73) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_CHAR.ordinal()] = 75;
                        }
                        catch(NoSuchFieldError nosuchfielderror74) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_SHORT.ordinal()] = 76;
                        }
                        catch(NoSuchFieldError nosuchfielderror75) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_WIDE.ordinal()] = 77;
                        }
                        catch(NoSuchFieldError nosuchfielderror76) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.APUT_OBJECT.ordinal()] = 78;
                        }
                        catch(NoSuchFieldError nosuchfielderror77) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET.ordinal()] = 79;
                        }
                        catch(NoSuchFieldError nosuchfielderror78) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BOOLEAN.ordinal()] = 80;
                        }
                        catch(NoSuchFieldError nosuchfielderror79) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BYTE.ordinal()] = 81;
                        }
                        catch(NoSuchFieldError nosuchfielderror80) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_CHAR.ordinal()] = 82;
                        }
                        catch(NoSuchFieldError nosuchfielderror81) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_SHORT.ordinal()] = 83;
                        }
                        catch(NoSuchFieldError nosuchfielderror82) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_WIDE.ordinal()] = 84;
                        }
                        catch(NoSuchFieldError nosuchfielderror83) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_OBJECT.ordinal()] = 85;
                        }
                        catch(NoSuchFieldError nosuchfielderror84) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT.ordinal()] = 86;
                        }
                        catch(NoSuchFieldError nosuchfielderror85) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BOOLEAN.ordinal()] = 87;
                        }
                        catch(NoSuchFieldError nosuchfielderror86) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BYTE.ordinal()] = 88;
                        }
                        catch(NoSuchFieldError nosuchfielderror87) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_CHAR.ordinal()] = 89;
                        }
                        catch(NoSuchFieldError nosuchfielderror88) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_SHORT.ordinal()] = 90;
                        }
                        catch(NoSuchFieldError nosuchfielderror89) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_WIDE.ordinal()] = 91;
                        }
                        catch(NoSuchFieldError nosuchfielderror90) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_OBJECT.ordinal()] = 92;
                        }
                        catch(NoSuchFieldError nosuchfielderror91) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET.ordinal()] = 93;
                        }
                        catch(NoSuchFieldError nosuchfielderror92) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_BOOLEAN.ordinal()] = 94;
                        }
                        catch(NoSuchFieldError nosuchfielderror93) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_BYTE.ordinal()] = 95;
                        }
                        catch(NoSuchFieldError nosuchfielderror94) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_CHAR.ordinal()] = 96;
                        }
                        catch(NoSuchFieldError nosuchfielderror95) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_SHORT.ordinal()] = 97;
                        }
                        catch(NoSuchFieldError nosuchfielderror96) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_WIDE.ordinal()] = 98;
                        }
                        catch(NoSuchFieldError nosuchfielderror97) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_OBJECT.ordinal()] = 99;
                        }
                        catch(NoSuchFieldError nosuchfielderror98) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT.ordinal()] = 100;
                        }
                        catch(NoSuchFieldError nosuchfielderror99) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_BOOLEAN.ordinal()] = 101;
                        }
                        catch(NoSuchFieldError nosuchfielderror100) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_BYTE.ordinal()] = 102;
                        }
                        catch(NoSuchFieldError nosuchfielderror101) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_CHAR.ordinal()] = 103;
                        }
                        catch(NoSuchFieldError nosuchfielderror102) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_SHORT.ordinal()] = 104;
                        }
                        catch(NoSuchFieldError nosuchfielderror103) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_WIDE.ordinal()] = 105;
                        }
                        catch(NoSuchFieldError nosuchfielderror104) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_OBJECT.ordinal()] = 106;
                        }
                        catch(NoSuchFieldError nosuchfielderror105) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL.ordinal()] = 107;
                        }
                        catch(NoSuchFieldError nosuchfielderror106) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER.ordinal()] = 108;
                        }
                        catch(NoSuchFieldError nosuchfielderror107) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_DIRECT.ordinal()] = 109;
                        }
                        catch(NoSuchFieldError nosuchfielderror108) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_STATIC.ordinal()] = 110;
                        }
                        catch(NoSuchFieldError nosuchfielderror109) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_INTERFACE.ordinal()] = 111;
                        }
                        catch(NoSuchFieldError nosuchfielderror110) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL_RANGE.ordinal()] = 112;
                        }
                        catch(NoSuchFieldError nosuchfielderror111) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER_RANGE.ordinal()] = 113;
                        }
                        catch(NoSuchFieldError nosuchfielderror112) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_DIRECT_RANGE.ordinal()] = 114;
                        }
                        catch(NoSuchFieldError nosuchfielderror113) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_STATIC_RANGE.ordinal()] = 115;
                        }
                        catch(NoSuchFieldError nosuchfielderror114) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_INTERFACE_RANGE.ordinal()] = 116;
                        }
                        catch(NoSuchFieldError nosuchfielderror115) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_INT.ordinal()] = 117;
                        }
                        catch(NoSuchFieldError nosuchfielderror116) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_INT.ordinal()] = 118;
                        }
                        catch(NoSuchFieldError nosuchfielderror117) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_LONG.ordinal()] = 119;
                        }
                        catch(NoSuchFieldError nosuchfielderror118) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NOT_LONG.ordinal()] = 120;
                        }
                        catch(NoSuchFieldError nosuchfielderror119) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_FLOAT.ordinal()] = 121;
                        }
                        catch(NoSuchFieldError nosuchfielderror120) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.NEG_DOUBLE.ordinal()] = 122;
                        }
                        catch(NoSuchFieldError nosuchfielderror121) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_LONG.ordinal()] = 123;
                        }
                        catch(NoSuchFieldError nosuchfielderror122) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_FLOAT.ordinal()] = 124;
                        }
                        catch(NoSuchFieldError nosuchfielderror123) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_DOUBLE.ordinal()] = 125;
                        }
                        catch(NoSuchFieldError nosuchfielderror124) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_INT.ordinal()] = 126;
                        }
                        catch(NoSuchFieldError nosuchfielderror125) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_INT.ordinal()] = 127;
                        }
                        catch(NoSuchFieldError nosuchfielderror126) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_FLOAT.ordinal()] = 128;
                        }
                        catch(NoSuchFieldError nosuchfielderror127) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_FLOAT.ordinal()] = 129;
                        }
                        catch(NoSuchFieldError nosuchfielderror128) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.LONG_TO_DOUBLE.ordinal()] = 130;
                        }
                        catch(NoSuchFieldError nosuchfielderror129) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.FLOAT_TO_INT.ordinal()] = 131;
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
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DOUBLE_TO_LONG.ordinal()] = 134;
                        }
                        catch(NoSuchFieldError nosuchfielderror133) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_BYTE.ordinal()] = 135;
                        }
                        catch(NoSuchFieldError nosuchfielderror134) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_CHAR.ordinal()] = 136;
                        }
                        catch(NoSuchFieldError nosuchfielderror135) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INT_TO_SHORT.ordinal()] = 137;
                        }
                        catch(NoSuchFieldError nosuchfielderror136) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT.ordinal()] = 138;
                        }
                        catch(NoSuchFieldError nosuchfielderror137) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_INT.ordinal()] = 139;
                        }
                        catch(NoSuchFieldError nosuchfielderror138) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT.ordinal()] = 140;
                        }
                        catch(NoSuchFieldError nosuchfielderror139) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT.ordinal()] = 141;
                        }
                        catch(NoSuchFieldError nosuchfielderror140) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT.ordinal()] = 142;
                        }
                        catch(NoSuchFieldError nosuchfielderror141) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT.ordinal()] = 143;
                        }
                        catch(NoSuchFieldError nosuchfielderror142) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT.ordinal()] = 144;
                        }
                        catch(NoSuchFieldError nosuchfielderror143) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT.ordinal()] = 145;
                        }
                        catch(NoSuchFieldError nosuchfielderror144) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT.ordinal()] = 146;
                        }
                        catch(NoSuchFieldError nosuchfielderror145) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT.ordinal()] = 147;
                        }
                        catch(NoSuchFieldError nosuchfielderror146) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT.ordinal()] = 148;
                        }
                        catch(NoSuchFieldError nosuchfielderror147) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_LONG.ordinal()] = 149;
                        }
                        catch(NoSuchFieldError nosuchfielderror148) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_LONG.ordinal()] = 150;
                        }
                        catch(NoSuchFieldError nosuchfielderror149) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_LONG.ordinal()] = 151;
                        }
                        catch(NoSuchFieldError nosuchfielderror150) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_LONG.ordinal()] = 152;
                        }
                        catch(NoSuchFieldError nosuchfielderror151) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_LONG.ordinal()] = 153;
                        }
                        catch(NoSuchFieldError nosuchfielderror152) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_LONG.ordinal()] = 154;
                        }
                        catch(NoSuchFieldError nosuchfielderror153) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_LONG.ordinal()] = 155;
                        }
                        catch(NoSuchFieldError nosuchfielderror154) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_LONG.ordinal()] = 156;
                        }
                        catch(NoSuchFieldError nosuchfielderror155) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_LONG.ordinal()] = 157;
                        }
                        catch(NoSuchFieldError nosuchfielderror156) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_LONG.ordinal()] = 158;
                        }
                        catch(NoSuchFieldError nosuchfielderror157) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_LONG.ordinal()] = 159;
                        }
                        catch(NoSuchFieldError nosuchfielderror158) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_FLOAT.ordinal()] = 160;
                        }
                        catch(NoSuchFieldError nosuchfielderror159) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_FLOAT.ordinal()] = 161;
                        }
                        catch(NoSuchFieldError nosuchfielderror160) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_FLOAT.ordinal()] = 162;
                        }
                        catch(NoSuchFieldError nosuchfielderror161) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_FLOAT.ordinal()] = 163;
                        }
                        catch(NoSuchFieldError nosuchfielderror162) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_FLOAT.ordinal()] = 164;
                        }
                        catch(NoSuchFieldError nosuchfielderror163) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_DOUBLE.ordinal()] = 165;
                        }
                        catch(NoSuchFieldError nosuchfielderror164) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_DOUBLE.ordinal()] = 166;
                        }
                        catch(NoSuchFieldError nosuchfielderror165) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_DOUBLE.ordinal()] = 167;
                        }
                        catch(NoSuchFieldError nosuchfielderror166) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_DOUBLE.ordinal()] = 168;
                        }
                        catch(NoSuchFieldError nosuchfielderror167) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_DOUBLE.ordinal()] = 169;
                        }
                        catch(NoSuchFieldError nosuchfielderror168) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_2ADDR.ordinal()] = 170;
                        }
                        catch(NoSuchFieldError nosuchfielderror169) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_INT_2ADDR.ordinal()] = 171;
                        }
                        catch(NoSuchFieldError nosuchfielderror170) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_2ADDR.ordinal()] = 172;
                        }
                        catch(NoSuchFieldError nosuchfielderror171) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_2ADDR.ordinal()] = 173;
                        }
                        catch(NoSuchFieldError nosuchfielderror172) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_2ADDR.ordinal()] = 174;
                        }
                        catch(NoSuchFieldError nosuchfielderror173) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT_2ADDR.ordinal()] = 175;
                        }
                        catch(NoSuchFieldError nosuchfielderror174) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT_2ADDR.ordinal()] = 176;
                        }
                        catch(NoSuchFieldError nosuchfielderror175) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT_2ADDR.ordinal()] = 177;
                        }
                        catch(NoSuchFieldError nosuchfielderror176) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_2ADDR.ordinal()] = 178;
                        }
                        catch(NoSuchFieldError nosuchfielderror177) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_2ADDR.ordinal()] = 179;
                        }
                        catch(NoSuchFieldError nosuchfielderror178) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_2ADDR.ordinal()] = 180;
                        }
                        catch(NoSuchFieldError nosuchfielderror179) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_LONG_2ADDR.ordinal()] = 181;
                        }
                        catch(NoSuchFieldError nosuchfielderror180) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_LONG_2ADDR.ordinal()] = 182;
                        }
                        catch(NoSuchFieldError nosuchfielderror181) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_LONG_2ADDR.ordinal()] = 183;
                        }
                        catch(NoSuchFieldError nosuchfielderror182) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_LONG_2ADDR.ordinal()] = 184;
                        }
                        catch(NoSuchFieldError nosuchfielderror183) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_LONG_2ADDR.ordinal()] = 185;
                        }
                        catch(NoSuchFieldError nosuchfielderror184) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_LONG_2ADDR.ordinal()] = 186;
                        }
                        catch(NoSuchFieldError nosuchfielderror185) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_LONG_2ADDR.ordinal()] = 187;
                        }
                        catch(NoSuchFieldError nosuchfielderror186) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_LONG_2ADDR.ordinal()] = 188;
                        }
                        catch(NoSuchFieldError nosuchfielderror187) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_LONG_2ADDR.ordinal()] = 189;
                        }
                        catch(NoSuchFieldError nosuchfielderror188) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_LONG_2ADDR.ordinal()] = 190;
                        }
                        catch(NoSuchFieldError nosuchfielderror189) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_LONG_2ADDR.ordinal()] = 191;
                        }
                        catch(NoSuchFieldError nosuchfielderror190) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_FLOAT_2ADDR.ordinal()] = 192;
                        }
                        catch(NoSuchFieldError nosuchfielderror191) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_FLOAT_2ADDR.ordinal()] = 193;
                        }
                        catch(NoSuchFieldError nosuchfielderror192) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_FLOAT_2ADDR.ordinal()] = 194;
                        }
                        catch(NoSuchFieldError nosuchfielderror193) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_FLOAT_2ADDR.ordinal()] = 195;
                        }
                        catch(NoSuchFieldError nosuchfielderror194) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_FLOAT_2ADDR.ordinal()] = 196;
                        }
                        catch(NoSuchFieldError nosuchfielderror195) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_DOUBLE_2ADDR.ordinal()] = 197;
                        }
                        catch(NoSuchFieldError nosuchfielderror196) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SUB_DOUBLE_2ADDR.ordinal()] = 198;
                        }
                        catch(NoSuchFieldError nosuchfielderror197) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_DOUBLE_2ADDR.ordinal()] = 199;
                        }
                        catch(NoSuchFieldError nosuchfielderror198) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_DOUBLE_2ADDR.ordinal()] = 200;
                        }
                        catch(NoSuchFieldError nosuchfielderror199) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_DOUBLE_2ADDR.ordinal()] = 201;
                        }
                        catch(NoSuchFieldError nosuchfielderror200) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT16.ordinal()] = 202;
                        }
                        catch(NoSuchFieldError nosuchfielderror201) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT.ordinal()] = 203;
                        }
                        catch(NoSuchFieldError nosuchfielderror202) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT16.ordinal()] = 204;
                        }
                        catch(NoSuchFieldError nosuchfielderror203) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT16.ordinal()] = 205;
                        }
                        catch(NoSuchFieldError nosuchfielderror204) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT16.ordinal()] = 206;
                        }
                        catch(NoSuchFieldError nosuchfielderror205) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT16.ordinal()] = 207;
                        }
                        catch(NoSuchFieldError nosuchfielderror206) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT16.ordinal()] = 208;
                        }
                        catch(NoSuchFieldError nosuchfielderror207) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT16.ordinal()] = 209;
                        }
                        catch(NoSuchFieldError nosuchfielderror208) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ADD_INT_LIT8.ordinal()] = 210;
                        }
                        catch(NoSuchFieldError nosuchfielderror209) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.RSUB_INT_LIT8.ordinal()] = 211;
                        }
                        catch(NoSuchFieldError nosuchfielderror210) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MUL_INT_LIT8.ordinal()] = 212;
                        }
                        catch(NoSuchFieldError nosuchfielderror211) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.DIV_INT_LIT8.ordinal()] = 213;
                        }
                        catch(NoSuchFieldError nosuchfielderror212) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.REM_INT_LIT8.ordinal()] = 214;
                        }
                        catch(NoSuchFieldError nosuchfielderror213) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHL_INT_LIT8.ordinal()] = 215;
                        }
                        catch(NoSuchFieldError nosuchfielderror214) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.AND_INT_LIT8.ordinal()] = 216;
                        }
                        catch(NoSuchFieldError nosuchfielderror215) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.OR_INT_LIT8.ordinal()] = 217;
                        }
                        catch(NoSuchFieldError nosuchfielderror216) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.XOR_INT_LIT8.ordinal()] = 218;
                        }
                        catch(NoSuchFieldError nosuchfielderror217) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SHR_INT_LIT8.ordinal()] = 219;
                        }
                        catch(NoSuchFieldError nosuchfielderror218) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.USHR_INT_LIT8.ordinal()] = 220;
                        }
                        catch(NoSuchFieldError nosuchfielderror219) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_VOLATILE.ordinal()] = 221;
                        }
                        catch(NoSuchFieldError nosuchfielderror220) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_VOLATILE.ordinal()] = 222;
                        }
                        catch(NoSuchFieldError nosuchfielderror221) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_VOLATILE.ordinal()] = 223;
                        }
                        catch(NoSuchFieldError nosuchfielderror222) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_VOLATILE.ordinal()] = 224;
                        }
                        catch(NoSuchFieldError nosuchfielderror223) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_OBJECT_VOLATILE.ordinal()] = 225;
                        }
                        catch(NoSuchFieldError nosuchfielderror224) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_WIDE_VOLATILE.ordinal()] = 226;
                        }
                        catch(NoSuchFieldError nosuchfielderror225) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_WIDE_VOLATILE.ordinal()] = 227;
                        }
                        catch(NoSuchFieldError nosuchfielderror226) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_WIDE_VOLATILE.ordinal()] = 228;
                        }
                        catch(NoSuchFieldError nosuchfielderror227) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_WIDE_VOLATILE.ordinal()] = 229;
                        }
                        catch(NoSuchFieldError nosuchfielderror228) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.THROW_VERIFICATION_ERROR.ordinal()] = 230;
                        }
                        catch(NoSuchFieldError nosuchfielderror229) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.EXECUTE_INLINE.ordinal()] = 231;
                        }
                        catch(NoSuchFieldError nosuchfielderror230) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.EXECUTE_INLINE_RANGE.ordinal()] = 232;
                        }
                        catch(NoSuchFieldError nosuchfielderror231) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_DIRECT_EMPTY.ordinal()] = 233;
                        }
                        catch(NoSuchFieldError nosuchfielderror232) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_OBJECT_INIT_RANGE.ordinal()] = 234;
                        }
                        catch(NoSuchFieldError nosuchfielderror233) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_QUICK.ordinal()] = 235;
                        }
                        catch(NoSuchFieldError nosuchfielderror234) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_WIDE_QUICK.ordinal()] = 236;
                        }
                        catch(NoSuchFieldError nosuchfielderror235) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_OBJECT_QUICK.ordinal()] = 237;
                        }
                        catch(NoSuchFieldError nosuchfielderror236) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_QUICK.ordinal()] = 238;
                        }
                        catch(NoSuchFieldError nosuchfielderror237) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_WIDE_QUICK.ordinal()] = 239;
                        }
                        catch(NoSuchFieldError nosuchfielderror238) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_OBJECT_QUICK.ordinal()] = 240;
                        }
                        catch(NoSuchFieldError nosuchfielderror239) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BOOLEAN_QUICK.ordinal()] = 241;
                        }
                        catch(NoSuchFieldError nosuchfielderror240) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_BYTE_QUICK.ordinal()] = 242;
                        }
                        catch(NoSuchFieldError nosuchfielderror241) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_CHAR_QUICK.ordinal()] = 243;
                        }
                        catch(NoSuchFieldError nosuchfielderror242) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_SHORT_QUICK.ordinal()] = 244;
                        }
                        catch(NoSuchFieldError nosuchfielderror243) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BOOLEAN_QUICK.ordinal()] = 245;
                        }
                        catch(NoSuchFieldError nosuchfielderror244) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_BYTE_QUICK.ordinal()] = 246;
                        }
                        catch(NoSuchFieldError nosuchfielderror245) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_CHAR_QUICK.ordinal()] = 247;
                        }
                        catch(NoSuchFieldError nosuchfielderror246) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IGET_SHORT_QUICK.ordinal()] = 248;
                        }
                        catch(NoSuchFieldError nosuchfielderror247) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL_QUICK.ordinal()] = 249;
                        }
                        catch(NoSuchFieldError nosuchfielderror248) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER_QUICK.ordinal()] = 250;
                        }
                        catch(NoSuchFieldError nosuchfielderror249) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_VIRTUAL_QUICK_RANGE.ordinal()] = 251;
                        }
                        catch(NoSuchFieldError nosuchfielderror250) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.INVOKE_SUPER_QUICK_RANGE.ordinal()] = 252;
                        }
                        catch(NoSuchFieldError nosuchfielderror251) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.IPUT_OBJECT_VOLATILE.ordinal()] = 253;
                        }
                        catch(NoSuchFieldError nosuchfielderror252) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SGET_OBJECT_VOLATILE.ordinal()] = 254;
                        }
                        catch(NoSuchFieldError nosuchfielderror253) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPUT_OBJECT_VOLATILE.ordinal()] = 255;
                        }
                        catch(NoSuchFieldError nosuchfielderror254) { }
                        $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format10x.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror255) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format21c.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror256) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22c.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror257) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror258) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror259) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format22cs.ordinal()] = 6;
                        }
                        catch(NoSuchFieldError nosuchfielderror260) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35mi.ordinal()] = 7;
                        }
                        catch(NoSuchFieldError nosuchfielderror261) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35ms.ordinal()] = 8;
                        }
                        catch(NoSuchFieldError nosuchfielderror262) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rmi.ordinal()] = 9;
                        }
                        catch(NoSuchFieldError nosuchfielderror263) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rms.ordinal()] = 10;
                        }
                        catch(NoSuchFieldError nosuchfielderror264) { }
                    }
                }

                int objectRegisterNumber;
                switch(_cls3..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
                {
                default:
                    break label1;

                case 1: // '\001'
                    analyzeOdexReturnVoid(analyzedInstruction, false);
                    break label1;

                case 2: // '\002'
                case 3: // '\003'
                    analyzePutGetVolatile(analyzedInstruction, false);
                    break label1;

                case 4: // '\004'
                    analyzeInvokeDirectEmpty(analyzedInstruction, false);
                    break label1;

                case 5: // '\005'
                    analyzeInvokeObjectInitRange(analyzedInstruction, false);
                    break label1;

                case 6: // '\006'
                    objectRegisterNumber = ((Instruction22cs)instruction).getRegisterB();
                    break;

                case 7: // '\007'
                case 8: // '\b'
                    objectRegisterNumber = ((FiveRegisterInstruction)instruction).getRegisterC();
                    break;

                case 9: // '\t'
                case 10: // '\n'
                    objectRegisterNumber = ((RegisterRangeInstruction)instruction).getStartRegister();
                    break;
                }
                analyzedInstruction.setDeodexedInstruction(new UnresolvedOdexInstruction(instruction, objectRegisterNumber));
            }
            i++;
        } while(true);
        return;
    }

    private void propagateParameterTypes(int parameterStartRegister)
    {
        int i = 0;
        for(Iterator iterator = method.getParameters().iterator(); iterator.hasNext();)
        {
            MethodParameter parameter = (MethodParameter)iterator.next();
            if(TypeUtils.isWideType(parameter))
            {
                setPostRegisterTypeAndPropagateChanges(startOfMethod, parameterStartRegister + i++, RegisterType.getWideRegisterType(parameter, true));
                setPostRegisterTypeAndPropagateChanges(startOfMethod, parameterStartRegister + i++, RegisterType.getWideRegisterType(parameter, false));
            } else
            {
                setPostRegisterTypeAndPropagateChanges(startOfMethod, parameterStartRegister + i++, RegisterType.getRegisterType(classPath, parameter));
            }
        }

    }

    public List getAnalyzedInstructions()
    {
        return analyzedInstructions.getValues();
    }

    public List getInstructions()
    {
        return Lists.transform(analyzedInstructions.getValues(), new Function() {

            public Instruction apply(AnalyzedInstruction input)
            {
                if(input == null)
                    return null;
                else
                    return input.instruction;
            }

            public volatile Object apply(Object obj)
            {
                return apply((AnalyzedInstruction)obj);
            }

            final MethodAnalyzer this$0;

            
            {
                this.this$0 = MethodAnalyzer.this;
                super();
            }
        }
);
    }

    public AnalysisException getAnalysisException()
    {
        return analysisException;
    }

    public int getParamRegisterCount()
    {
        return paramRegisterCount;
    }

    public int getInstructionAddress(AnalyzedInstruction instruction)
    {
        return analyzedInstructions.keyAt(instruction.instructionIndex);
    }

    private void setDestinationRegisterTypeAndPropagateChanges(AnalyzedInstruction analyzedInstruction, RegisterType registerType)
    {
        setPostRegisterTypeAndPropagateChanges(analyzedInstruction, analyzedInstruction.getDestinationRegister(), registerType);
    }

    private void propagateChanges(BitSet changedInstructions, int registerNumber, boolean override)
    {
        while(!changedInstructions.isEmpty()) 
        {
            int instructionIndex = changedInstructions.nextSetBit(0);
            while(instructionIndex >= 0) 
            {
                changedInstructions.clear(instructionIndex);
                propagateRegisterToSuccessors((AnalyzedInstruction)analyzedInstructions.valueAt(instructionIndex), registerNumber, changedInstructions, override);
                instructionIndex = changedInstructions.nextSetBit(instructionIndex + 1);
            }
        }
    }

    private void overridePredecessorRegisterTypeAndPropagateChanges(AnalyzedInstruction analyzedInstruction, AnalyzedInstruction predecessor, int registerNumber, RegisterType registerType)
    {
        BitSet changedInstructions = new BitSet(analyzedInstructions.size());
        if(!analyzedInstruction.overridePredecessorRegisterType(predecessor, registerNumber, registerType, analyzedState))
            return;
        changedInstructions.set(analyzedInstruction.instructionIndex);
        propagateChanges(changedInstructions, registerNumber, true);
        if(registerType.category == 12)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            overridePredecessorRegisterTypeAndPropagateChanges(analyzedInstruction, predecessor, registerNumber + 1, RegisterType.LONG_HI_TYPE);
        } else
        if(registerType.category == 14)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            overridePredecessorRegisterTypeAndPropagateChanges(analyzedInstruction, predecessor, registerNumber + 1, RegisterType.DOUBLE_HI_TYPE);
        }
    }

    private void initializeRefAndPropagateChanges(AnalyzedInstruction analyzedInstruction, int registerNumber, RegisterType registerType)
    {
        BitSet changedInstructions = new BitSet(analyzedInstructions.size());
        if(!analyzedInstruction.setPostRegisterType(registerNumber, registerType))
            return;
        propagateRegisterToSuccessors(analyzedInstruction, registerNumber, changedInstructions, false);
        propagateChanges(changedInstructions, registerNumber, false);
        if(registerType.category == 12)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            setPostRegisterTypeAndPropagateChanges(analyzedInstruction, registerNumber + 1, RegisterType.LONG_HI_TYPE);
        } else
        if(registerType.category == 14)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            setPostRegisterTypeAndPropagateChanges(analyzedInstruction, registerNumber + 1, RegisterType.DOUBLE_HI_TYPE);
        }
    }

    private void setPostRegisterTypeAndPropagateChanges(AnalyzedInstruction analyzedInstruction, int registerNumber, RegisterType registerType)
    {
        BitSet changedInstructions = new BitSet(analyzedInstructions.size());
        if(!analyzedInstruction.setPostRegisterType(registerNumber, registerType))
            return;
        propagateRegisterToSuccessors(analyzedInstruction, registerNumber, changedInstructions, false);
        propagateChanges(changedInstructions, registerNumber, false);
        if(registerType.category == 12)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            setPostRegisterTypeAndPropagateChanges(analyzedInstruction, registerNumber + 1, RegisterType.LONG_HI_TYPE);
        } else
        if(registerType.category == 14)
        {
            checkWidePair(registerNumber, analyzedInstruction);
            setPostRegisterTypeAndPropagateChanges(analyzedInstruction, registerNumber + 1, RegisterType.DOUBLE_HI_TYPE);
        }
    }

    private void propagateRegisterToSuccessors(AnalyzedInstruction instruction, int registerNumber, BitSet changedInstructions, boolean override)
    {
        RegisterType postRegisterType = instruction.getPostInstructionRegisterType(registerNumber);
        Iterator iterator = instruction.successors.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AnalyzedInstruction successor = (AnalyzedInstruction)iterator.next();
            if(successor.mergeRegister(registerNumber, postRegisterType, analyzedState, override))
                changedInstructions.set(successor.instructionIndex);
        } while(true);
    }

    private void buildInstructionList()
    {
        int registerCount = methodImpl.getRegisterCount();
        ImmutableList instructions = ImmutableList.copyOf(methodImpl.getInstructions());
        analyzedInstructions.ensureCapacity(instructions.size());
        int currentCodeAddress = 0;
        for(int i = 0; i < instructions.size(); i++)
        {
            Instruction instruction = (Instruction)instructions.get(i);
            analyzedInstructions.append(currentCodeAddress, new AnalyzedInstruction(this, instruction, i, registerCount));
            if(!$assertionsDisabled && analyzedInstructions.indexOfKey(currentCodeAddress) != i)
                throw new AssertionError();
            currentCodeAddress += instruction.getCodeUnits();
        }

        List tries = methodImpl.getTryBlocks();
        tries = TryListBuilder.massageTryBlocks(tries);
        int triesIndex = 0;
        TryBlock currentTry = null;
        AnalyzedInstruction currentExceptionHandlers[] = null;
        AnalyzedInstruction exceptionHandlers[][] = new AnalyzedInstruction[instructions.size()][];
        if(tries != null)
        {
            for(int i = 0; i < analyzedInstructions.size(); i++)
            {
                AnalyzedInstruction instruction = (AnalyzedInstruction)analyzedInstructions.valueAt(i);
                Opcode instructionOpcode = instruction.instruction.getOpcode();
                currentCodeAddress = getInstructionAddress(instruction);
                if(currentTry != null && currentTry.getStartCodeAddress() + currentTry.getCodeUnitCount() <= currentCodeAddress)
                {
                    currentTry = null;
                    triesIndex++;
                }
                if(currentTry == null && triesIndex < tries.size())
                {
                    TryBlock tryBlock = (TryBlock)tries.get(triesIndex);
                    if(tryBlock.getStartCodeAddress() <= currentCodeAddress)
                    {
                        if(!$assertionsDisabled && tryBlock.getStartCodeAddress() + tryBlock.getCodeUnitCount() <= currentCodeAddress)
                            throw new AssertionError();
                        currentTry = tryBlock;
                        currentExceptionHandlers = buildExceptionHandlerArray(tryBlock);
                    }
                }
                if(currentTry != null && instructionOpcode.canThrow())
                    exceptionHandlers[i] = currentExceptionHandlers;
            }

        }
        if(!$assertionsDisabled && analyzedInstructions.size() <= 0)
            throw new AssertionError();
        BitSet instructionsToProcess = new BitSet(instructions.size());
        addPredecessorSuccessor(startOfMethod, (AnalyzedInstruction)analyzedInstructions.valueAt(0), exceptionHandlers, instructionsToProcess);
        do
        {
            if(instructionsToProcess.isEmpty())
                break;
            int currentInstructionIndex = instructionsToProcess.nextSetBit(0);
            instructionsToProcess.clear(currentInstructionIndex);
            AnalyzedInstruction instruction = (AnalyzedInstruction)analyzedInstructions.valueAt(currentInstructionIndex);
            Opcode instructionOpcode = instruction.instruction.getOpcode();
            int instructionCodeAddress = getInstructionAddress(instruction);
            if(instruction.instruction.getOpcode().canContinue())
            {
                if(currentInstructionIndex == analyzedInstructions.size() - 1)
                    throw new AnalysisException("Execution can continue past the last instruction", new Object[0]);
                AnalyzedInstruction nextInstruction = (AnalyzedInstruction)analyzedInstructions.valueAt(currentInstructionIndex + 1);
                addPredecessorSuccessor(instruction, nextInstruction, exceptionHandlers, instructionsToProcess);
            }
            if(instruction.instruction instanceof OffsetInstruction)
            {
                OffsetInstruction offsetInstruction = (OffsetInstruction)instruction.instruction;
                if(instructionOpcode == Opcode.PACKED_SWITCH || instructionOpcode == Opcode.SPARSE_SWITCH)
                {
                    AnalyzedInstruction analyzedSwitchPayload = (AnalyzedInstruction)analyzedInstructions.get(instructionCodeAddress + offsetInstruction.getCodeOffset());
                    if(analyzedSwitchPayload == null)
                        throw new AnalysisException("Invalid switch payload offset", new Object[0]);
                    SwitchPayload switchPayload = (SwitchPayload)analyzedSwitchPayload.instruction;
                    Iterator iterator = switchPayload.getSwitchElements().iterator();
                    while(iterator.hasNext()) 
                    {
                        SwitchElement switchElement = (SwitchElement)iterator.next();
                        AnalyzedInstruction targetInstruction = (AnalyzedInstruction)analyzedInstructions.get(instructionCodeAddress + switchElement.getOffset());
                        if(targetInstruction == null)
                            throw new AnalysisException("Invalid switch target offset", new Object[0]);
                        addPredecessorSuccessor(instruction, targetInstruction, exceptionHandlers, instructionsToProcess);
                    }
                } else
                if(instructionOpcode != Opcode.FILL_ARRAY_DATA)
                {
                    int targetAddressOffset = offsetInstruction.getCodeOffset();
                    AnalyzedInstruction targetInstruction = (AnalyzedInstruction)analyzedInstructions.get(instructionCodeAddress + targetAddressOffset);
                    addPredecessorSuccessor(instruction, targetInstruction, exceptionHandlers, instructionsToProcess);
                }
            }
        } while(true);
    }

    private void addPredecessorSuccessor(AnalyzedInstruction predecessor, AnalyzedInstruction successor, AnalyzedInstruction exceptionHandlers[][], BitSet instructionsToProcess)
    {
        addPredecessorSuccessor(predecessor, successor, exceptionHandlers, instructionsToProcess, false);
    }

    private void addPredecessorSuccessor(AnalyzedInstruction predecessor, AnalyzedInstruction successor, AnalyzedInstruction exceptionHandlers[][], BitSet instructionsToProcess, boolean allowMoveException)
    {
        if(!allowMoveException && successor.instruction.getOpcode() == Opcode.MOVE_EXCEPTION)
            throw new AnalysisException((new StringBuilder()).append("Execution can pass from the ").append(predecessor.instruction.getOpcode().name).append(" instruction at code address 0x").append(Integer.toHexString(getInstructionAddress(predecessor))).append(" to the move-exception instruction at address 0x").append(Integer.toHexString(getInstructionAddress(successor))).toString(), new Object[0]);
        if(!successor.addPredecessor(predecessor))
            return;
        predecessor.addSuccessor(successor);
        instructionsToProcess.set(successor.getInstructionIndex());
        AnalyzedInstruction exceptionHandlersForSuccessor[] = exceptionHandlers[successor.instructionIndex];
        if(exceptionHandlersForSuccessor != null)
        {
            if(!$assertionsDisabled && !successor.instruction.getOpcode().canThrow())
                throw new AssertionError();
            AnalyzedInstruction aanalyzedinstruction[] = exceptionHandlersForSuccessor;
            int i = aanalyzedinstruction.length;
            for(int j = 0; j < i; j++)
            {
                AnalyzedInstruction exceptionHandler = aanalyzedinstruction[j];
                addPredecessorSuccessor(predecessor, exceptionHandler, exceptionHandlers, instructionsToProcess, true);
            }

        }
    }

    private AnalyzedInstruction[] buildExceptionHandlerArray(TryBlock tryBlock)
    {
        List exceptionHandlers = tryBlock.getExceptionHandlers();
        AnalyzedInstruction handlerInstructions[] = new AnalyzedInstruction[exceptionHandlers.size()];
        for(int i = 0; i < exceptionHandlers.size(); i++)
            handlerInstructions[i] = (AnalyzedInstruction)analyzedInstructions.get(((ExceptionHandler)exceptionHandlers.get(i)).getHandlerCodeAddress());

        return handlerInstructions;
    }

    private boolean analyzeInstruction(AnalyzedInstruction analyzedInstruction)
    {
        Instruction instruction = analyzedInstruction.instruction;
        switch(_cls3..SwitchMap.org.jf.dexlib2.Opcode[instruction.getOpcode().ordinal()])
        {
        case 1: // '\001'
            return true;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
            analyzeMove(analyzedInstruction);
            return true;

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
            analyzeMoveResult(analyzedInstruction);
            return true;

        case 14: // '\016'
            analyzeMoveException(analyzedInstruction);
            return true;

        case 15: // '\017'
        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
            return true;

        case 19: // '\023'
        case 20: // '\024'
            analyzeOdexReturnVoid(analyzedInstruction);
            return true;

        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
            analyzeConst(analyzedInstruction);
            return true;

        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
            analyzeWideConst(analyzedInstruction);
            return true;

        case 29: // '\035'
        case 30: // '\036'
            analyzeConstString(analyzedInstruction);
            return true;

        case 31: // '\037'
            analyzeConstClass(analyzedInstruction);
            return true;

        case 32: // ' '
        case 33: // '!'
            return true;

        case 34: // '"'
            analyzeCheckCast(analyzedInstruction);
            return true;

        case 35: // '#'
            analyzeInstanceOf(analyzedInstruction);
            return true;

        case 36: // '$'
            analyzeArrayLength(analyzedInstruction);
            return true;

        case 37: // '%'
            analyzeNewInstance(analyzedInstruction);
            return true;

        case 38: // '&'
            analyzeNewArray(analyzedInstruction);
            return true;

        case 39: // '\''
        case 40: // '('
            return true;

        case 41: // ')'
            return true;

        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
            return true;

        case 46: // '.'
        case 47: // '/'
            return true;

        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
            analyzeFloatWideCmp(analyzedInstruction);
            return true;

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
            return true;

        case 63: // '?'
        case 64: // '@'
            analyzeIfEqzNez(analyzedInstruction);
            return true;

        case 65: // 'A'
            analyze32BitPrimitiveAget(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 66: // 'B'
            analyze32BitPrimitiveAget(analyzedInstruction, RegisterType.BOOLEAN_TYPE);
            return true;

        case 67: // 'C'
            analyze32BitPrimitiveAget(analyzedInstruction, RegisterType.BYTE_TYPE);
            return true;

        case 68: // 'D'
            analyze32BitPrimitiveAget(analyzedInstruction, RegisterType.CHAR_TYPE);
            return true;

        case 69: // 'E'
            analyze32BitPrimitiveAget(analyzedInstruction, RegisterType.SHORT_TYPE);
            return true;

        case 70: // 'F'
            analyzeAgetWide(analyzedInstruction);
            return true;

        case 71: // 'G'
            analyzeAgetObject(analyzedInstruction);
            return true;

        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
            return true;

        case 79: // 'O'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 80: // 'P'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.BOOLEAN_TYPE);
            return true;

        case 81: // 'Q'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.BYTE_TYPE);
            return true;

        case 82: // 'R'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.CHAR_TYPE);
            return true;

        case 83: // 'S'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.SHORT_TYPE);
            return true;

        case 84: // 'T'
        case 85: // 'U'
            analyzeIgetSgetWideObject(analyzedInstruction);
            return true;

        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
            return true;

        case 93: // ']'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 94: // '^'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.BOOLEAN_TYPE);
            return true;

        case 95: // '_'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.BYTE_TYPE);
            return true;

        case 96: // '`'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.CHAR_TYPE);
            return true;

        case 97: // 'a'
            analyze32BitPrimitiveIgetSget(analyzedInstruction, RegisterType.SHORT_TYPE);
            return true;

        case 98: // 'b'
        case 99: // 'c'
            analyzeIgetSgetWideObject(analyzedInstruction);
            return true;

        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
            return true;

        case 107: // 'k'
            analyzeInvokeVirtual(analyzedInstruction, false);
            return true;

        case 108: // 'l'
            analyzeInvokeVirtual(analyzedInstruction, false);
            return true;

        case 109: // 'm'
            analyzeInvokeDirect(analyzedInstruction);
            return true;

        case 110: // 'n'
            return true;

        case 111: // 'o'
            return true;

        case 112: // 'p'
            analyzeInvokeVirtual(analyzedInstruction, true);
            return true;

        case 113: // 'q'
            analyzeInvokeVirtual(analyzedInstruction, true);
            return true;

        case 114: // 'r'
            analyzeInvokeDirectRange(analyzedInstruction);
            return true;

        case 115: // 's'
            return true;

        case 116: // 't'
            return true;

        case 117: // 'u'
        case 118: // 'v'
            analyzeUnaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 119: // 'w'
        case 120: // 'x'
            analyzeUnaryOp(analyzedInstruction, RegisterType.LONG_LO_TYPE);
            return true;

        case 121: // 'y'
            analyzeUnaryOp(analyzedInstruction, RegisterType.FLOAT_TYPE);
            return true;

        case 122: // 'z'
            analyzeUnaryOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE);
            return true;

        case 123: // '{'
            analyzeUnaryOp(analyzedInstruction, RegisterType.LONG_LO_TYPE);
            return true;

        case 124: // '|'
            analyzeUnaryOp(analyzedInstruction, RegisterType.FLOAT_TYPE);
            return true;

        case 125: // '}'
            analyzeUnaryOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE);
            return true;

        case 126: // '~'
        case 127: // '\177'
            analyzeUnaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 128: 
        case 129: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.FLOAT_TYPE);
            return true;

        case 130: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE);
            return true;

        case 131: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE);
            return true;

        case 132: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.LONG_LO_TYPE);
            return true;

        case 133: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE);
            return true;

        case 134: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.LONG_LO_TYPE);
            return true;

        case 135: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.BYTE_TYPE);
            return true;

        case 136: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.CHAR_TYPE);
            return true;

        case 137: 
            analyzeUnaryOp(analyzedInstruction, RegisterType.SHORT_TYPE);
            return true;

        case 138: 
        case 139: 
        case 140: 
        case 141: 
        case 142: 
        case 143: 
        case 144: 
        case 145: 
            analyzeBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, false);
            return true;

        case 146: 
        case 147: 
        case 148: 
            analyzeBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, true);
            return true;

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
            analyzeBinaryOp(analyzedInstruction, RegisterType.LONG_LO_TYPE, false);
            return true;

        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
            analyzeBinaryOp(analyzedInstruction, RegisterType.FLOAT_TYPE, false);
            return true;

        case 165: 
        case 166: 
        case 167: 
        case 168: 
        case 169: 
            analyzeBinaryOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE, false);
            return true;

        case 170: 
        case 171: 
        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        case 177: 
            analyzeBinary2AddrOp(analyzedInstruction, RegisterType.INTEGER_TYPE, false);
            return true;

        case 178: 
        case 179: 
        case 180: 
            analyzeBinary2AddrOp(analyzedInstruction, RegisterType.INTEGER_TYPE, true);
            return true;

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
            analyzeBinary2AddrOp(analyzedInstruction, RegisterType.LONG_LO_TYPE, false);
            return true;

        case 192: 
        case 193: 
        case 194: 
        case 195: 
        case 196: 
            analyzeBinary2AddrOp(analyzedInstruction, RegisterType.FLOAT_TYPE, false);
            return true;

        case 197: 
        case 198: 
        case 199: 
        case 200: 
        case 201: 
            analyzeBinary2AddrOp(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE, false);
            return true;

        case 202: 
        case 203: 
        case 204: 
        case 205: 
        case 206: 
            analyzeLiteralBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, false);
            return true;

        case 207: 
        case 208: 
        case 209: 
            analyzeLiteralBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, true);
            return true;

        case 210: 
        case 211: 
        case 212: 
        case 213: 
        case 214: 
        case 215: 
            analyzeLiteralBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, false);
            return true;

        case 216: 
        case 217: 
        case 218: 
            analyzeLiteralBinaryOp(analyzedInstruction, RegisterType.INTEGER_TYPE, true);
            return true;

        case 219: 
            analyzeLiteralBinaryOp(analyzedInstruction, getDestTypeForLiteralShiftRight(analyzedInstruction, true), false);
            return true;

        case 220: 
            analyzeLiteralBinaryOp(analyzedInstruction, getDestTypeForLiteralShiftRight(analyzedInstruction, false), false);
            return true;

        case 221: 
        case 222: 
        case 223: 
        case 224: 
        case 225: 
        case 226: 
        case 227: 
        case 228: 
        case 229: 
            analyzePutGetVolatile(analyzedInstruction);
            return true;

        case 230: 
            return true;

        case 231: 
            analyzeExecuteInline(analyzedInstruction);
            return true;

        case 232: 
            analyzeExecuteInlineRange(analyzedInstruction);
            return true;

        case 233: 
            analyzeInvokeDirectEmpty(analyzedInstruction);
            return true;

        case 234: 
            analyzeInvokeObjectInitRange(analyzedInstruction);
            return true;

        case 235: 
        case 236: 
        case 237: 
        case 238: 
        case 239: 
        case 240: 
        case 241: 
        case 242: 
        case 243: 
        case 244: 
        case 245: 
        case 246: 
        case 247: 
        case 248: 
            return analyzeIputIgetQuick(analyzedInstruction);

        case 249: 
            return analyzeInvokeVirtualQuick(analyzedInstruction, false, false);

        case 250: 
            return analyzeInvokeVirtualQuick(analyzedInstruction, true, false);

        case 251: 
            return analyzeInvokeVirtualQuick(analyzedInstruction, false, true);

        case 252: 
            return analyzeInvokeVirtualQuick(analyzedInstruction, true, true);

        case 253: 
        case 254: 
        case 255: 
            analyzePutGetVolatile(analyzedInstruction);
            return true;
        }
        if(!$assertionsDisabled)
            throw new AssertionError();
        else
            return true;
    }

    private void analyzeMove(AnalyzedInstruction analyzedInstruction)
    {
        TwoRegisterInstruction instruction = (TwoRegisterInstruction)analyzedInstruction.instruction;
        RegisterType sourceRegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, sourceRegisterType);
    }

    private void analyzeMoveResult(AnalyzedInstruction analyzedInstruction)
    {
        AnalyzedInstruction previousInstruction = null;
        if(analyzedInstruction.instructionIndex > 0)
            previousInstruction = (AnalyzedInstruction)analyzedInstructions.valueAt(analyzedInstruction.instructionIndex - 1);
        if(previousInstruction == null || !previousInstruction.instruction.getOpcode().setsResult())
            throw new AnalysisException((new StringBuilder()).append(analyzedInstruction.instruction.getOpcode().name).append(" must occur after an invoke-*/fill-new-array instruction").toString(), new Object[0]);
        ReferenceInstruction invokeInstruction = (ReferenceInstruction)previousInstruction.instruction;
        Reference reference = invokeInstruction.getReference();
        RegisterType resultRegisterType;
        if(reference instanceof MethodReference)
            resultRegisterType = RegisterType.getRegisterType(classPath, ((MethodReference)reference).getReturnType());
        else
            resultRegisterType = RegisterType.getRegisterType(classPath, (TypeReference)reference);
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, resultRegisterType);
    }

    private void analyzeMoveException(AnalyzedInstruction analyzedInstruction)
    {
        int instructionAddress = getInstructionAddress(analyzedInstruction);
        RegisterType exceptionType = RegisterType.UNKNOWN_TYPE;
        for(Iterator iterator = methodImpl.getTryBlocks().iterator(); iterator.hasNext();)
        {
            TryBlock tryBlock = (TryBlock)iterator.next();
            Iterator iterator1 = tryBlock.getExceptionHandlers().iterator();
            while(iterator1.hasNext()) 
            {
                ExceptionHandler handler = (ExceptionHandler)iterator1.next();
                if(handler.getHandlerCodeAddress() == instructionAddress)
                {
                    String type = handler.getExceptionType();
                    if(type == null)
                        exceptionType = RegisterType.getRegisterType((byte)18, classPath.getClass("Ljava/lang/Throwable;"));
                    else
                        exceptionType = RegisterType.getRegisterType((byte)18, classPath.getClass(type)).merge(exceptionType);
                }
            }
        }

        if(exceptionType.category == 0)
        {
            throw new AnalysisException("move-exception must be the first instruction in an exception handler block", new Object[0]);
        } else
        {
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, exceptionType);
            return;
        }
    }

    private void analyzeOdexReturnVoid(AnalyzedInstruction analyzedInstruction)
    {
        analyzeOdexReturnVoid(analyzedInstruction, true);
    }

    private void analyzeOdexReturnVoid(AnalyzedInstruction analyzedInstruction, boolean analyzeResult)
    {
        Instruction10x deodexedInstruction = new ImmutableInstruction10x(Opcode.RETURN_VOID);
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        if(analyzeResult)
            analyzeInstruction(analyzedInstruction);
    }

    private void analyzeConst(AnalyzedInstruction analyzedInstruction)
    {
        NarrowLiteralInstruction instruction = (NarrowLiteralInstruction)analyzedInstruction.instruction;
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.getRegisterTypeForLiteral(instruction.getNarrowLiteral()));
    }

    private void analyzeWideConst(AnalyzedInstruction analyzedInstruction)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.LONG_LO_TYPE);
    }

    private void analyzeConstString(AnalyzedInstruction analyzedInstruction)
    {
        TypeProto stringClass = classPath.getClass("Ljava/lang/String;");
        RegisterType stringType = RegisterType.getRegisterType((byte)18, stringClass);
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, stringType);
    }

    private void analyzeConstClass(AnalyzedInstruction analyzedInstruction)
    {
        TypeProto classClass = classPath.getClass("Ljava/lang/Class;");
        RegisterType classType = RegisterType.getRegisterType((byte)18, classClass);
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, classType);
    }

    private void analyzeCheckCast(AnalyzedInstruction analyzedInstruction)
    {
        ReferenceInstruction instruction = (ReferenceInstruction)analyzedInstruction.instruction;
        TypeReference reference = (TypeReference)instruction.getReference();
        RegisterType castRegisterType = RegisterType.getRegisterType(classPath, reference);
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, castRegisterType);
    }

    public static boolean isNotWideningConversion(RegisterType originalType, RegisterType newType)
    {
        if(originalType.type == null || newType.type == null)
            return true;
        if(originalType.type.isInterface())
            return newType.type.implementsInterface(originalType.type.getType());
        TypeProto commonSuperclass = newType.type.getCommonSuperclass(originalType.type);
        if(commonSuperclass.getType().equals(originalType.type.getType()))
            return true;
        return !commonSuperclass.getType().equals(newType.type.getType());
    }

    static boolean canPropagateTypeAfterInstanceOf(AnalyzedInstruction analyzedInstanceOfInstruction, AnalyzedInstruction analyzedIfInstruction, ClassPath classPath)
    {
        if(!classPath.isArt())
            return false;
        Instruction ifInstruction = analyzedIfInstruction.instruction;
        if(((Instruction21t)ifInstruction).getRegisterA() == analyzedInstanceOfInstruction.getDestinationRegister())
        {
            Reference reference = ((Instruction22c)analyzedInstanceOfInstruction.getInstruction()).getReference();
            RegisterType registerType = RegisterType.getRegisterType(classPath, (TypeReference)reference);
            try
            {
                if(registerType.type != null && !registerType.type.isInterface())
                {
                    int objectRegister = ((TwoRegisterInstruction)analyzedInstanceOfInstruction.getInstruction()).getRegisterB();
                    RegisterType originalType = analyzedIfInstruction.getPreInstructionRegisterType(objectRegister);
                    return isNotWideningConversion(originalType, registerType);
                }
            }
            catch(UnresolvedClassException ex)
            {
                return false;
            }
        }
        return false;
    }

    private void analyzeIfEqzNez(AnalyzedInstruction analyzedInstruction)
    {
        if(classPath.isArt())
        {
            int instructionIndex = analyzedInstruction.getInstructionIndex();
            if(instructionIndex > 0)
            {
                if(analyzedInstruction.getPredecessorCount() != 1)
                    return;
                AnalyzedInstruction prevAnalyzedInstruction = (AnalyzedInstruction)analyzedInstruction.getPredecessors().first();
                if(prevAnalyzedInstruction.instruction.getOpcode() == Opcode.INSTANCE_OF)
                {
                    AnalyzedInstruction fallthroughInstruction = (AnalyzedInstruction)analyzedInstructions.valueAt(analyzedInstruction.getInstructionIndex() + 1);
                    int nextAddress = getInstructionAddress(analyzedInstruction) + ((Instruction21t)analyzedInstruction.instruction).getCodeOffset();
                    AnalyzedInstruction branchInstruction = (AnalyzedInstruction)analyzedInstructions.get(nextAddress);
                    int narrowingRegister = ((Instruction22c)prevAnalyzedInstruction.instruction).getRegisterB();
                    RegisterType originalType = analyzedInstruction.getPreInstructionRegisterType(narrowingRegister);
                    Instruction22c instanceOfInstruction = (Instruction22c)prevAnalyzedInstruction.instruction;
                    RegisterType newType = RegisterType.getRegisterType(classPath, (TypeReference)instanceOfInstruction.getReference());
                    for(Iterator iterator = analyzedInstruction.getSetRegisters().iterator(); iterator.hasNext();)
                    {
                        int register = ((Integer)iterator.next()).intValue();
                        if(analyzedInstruction.instruction.getOpcode() == Opcode.IF_EQZ)
                        {
                            overridePredecessorRegisterTypeAndPropagateChanges(fallthroughInstruction, analyzedInstruction, register, newType);
                            overridePredecessorRegisterTypeAndPropagateChanges(branchInstruction, analyzedInstruction, register, originalType);
                        } else
                        {
                            overridePredecessorRegisterTypeAndPropagateChanges(fallthroughInstruction, analyzedInstruction, register, originalType);
                            overridePredecessorRegisterTypeAndPropagateChanges(branchInstruction, analyzedInstruction, register, newType);
                        }
                    }

                }
            }
        }
    }

    private void analyzeInstanceOf(AnalyzedInstruction analyzedInstruction)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.BOOLEAN_TYPE);
    }

    private void analyzeArrayLength(AnalyzedInstruction analyzedInstruction)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.INTEGER_TYPE);
    }

    private void analyzeNewInstance(AnalyzedInstruction analyzedInstruction)
    {
        ReferenceInstruction instruction = (ReferenceInstruction)analyzedInstruction.instruction;
        int register = ((OneRegisterInstruction)analyzedInstruction.instruction).getRegisterA();
        RegisterType destRegisterType = analyzedInstruction.getPostInstructionRegisterType(register);
        if(destRegisterType.category != 0)
        {
            if(!$assertionsDisabled && destRegisterType.category != 16)
                throw new AssertionError();
            else
                return;
        } else
        {
            TypeReference typeReference = (TypeReference)instruction.getReference();
            RegisterType classType = RegisterType.getRegisterType(classPath, typeReference);
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.getRegisterType((byte)16, classType.type));
            return;
        }
    }

    private void analyzeNewArray(AnalyzedInstruction analyzedInstruction)
    {
        ReferenceInstruction instruction = (ReferenceInstruction)analyzedInstruction.instruction;
        TypeReference type = (TypeReference)instruction.getReference();
        if(type.getType().charAt(0) != '[')
        {
            throw new AnalysisException("new-array used with non-array type", new Object[0]);
        } else
        {
            RegisterType arrayType = RegisterType.getRegisterType(classPath, type);
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, arrayType);
            return;
        }
    }

    private void analyzeFloatWideCmp(AnalyzedInstruction analyzedInstruction)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.BYTE_TYPE);
    }

    private void analyze32BitPrimitiveAget(AnalyzedInstruction analyzedInstruction, RegisterType registerType)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, registerType);
    }

    private void analyzeAgetWide(AnalyzedInstruction analyzedInstruction)
    {
        ThreeRegisterInstruction instruction = (ThreeRegisterInstruction)analyzedInstruction.instruction;
        RegisterType arrayRegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
        if(arrayRegisterType.category != 2)
        {
            if(arrayRegisterType.category != 18 || !(arrayRegisterType.type instanceof ArrayProto))
                throw new AnalysisException("aget-wide used with non-array register: %s", new Object[] {
                    arrayRegisterType.toString()
                });
            ArrayProto arrayProto = (ArrayProto)arrayRegisterType.type;
            if(arrayProto.dimensions != 1)
                throw new AnalysisException("aget-wide used with multi-dimensional array: %s", new Object[] {
                    arrayRegisterType.toString()
                });
            char arrayBaseType = arrayProto.getElementType().charAt(0);
            if(arrayBaseType == 'J')
                setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.LONG_LO_TYPE);
            else
            if(arrayBaseType == 'D')
                setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.DOUBLE_LO_TYPE);
            else
                throw new AnalysisException("aget-wide used with narrow array: %s", new Object[] {
                    arrayRegisterType
                });
        } else
        {
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.LONG_LO_TYPE);
        }
    }

    private void analyzeAgetObject(AnalyzedInstruction analyzedInstruction)
    {
        ThreeRegisterInstruction instruction = (ThreeRegisterInstruction)analyzedInstruction.instruction;
        RegisterType arrayRegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
        if(arrayRegisterType.category != 2)
        {
            if(arrayRegisterType.category != 18 || !(arrayRegisterType.type instanceof ArrayProto))
                throw new AnalysisException("aget-object used with non-array register: %s", new Object[] {
                    arrayRegisterType.toString()
                });
            ArrayProto arrayProto = (ArrayProto)arrayRegisterType.type;
            String elementType = arrayProto.getImmediateElementType();
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.getRegisterType((byte)18, classPath.getClass(elementType)));
        } else
        {
            setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, RegisterType.NULL_TYPE);
        }
    }

    private void analyze32BitPrimitiveIgetSget(AnalyzedInstruction analyzedInstruction, RegisterType registerType)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, registerType);
    }

    private void analyzeIgetSgetWideObject(AnalyzedInstruction analyzedInstruction)
    {
        ReferenceInstruction referenceInstruction = (ReferenceInstruction)analyzedInstruction.instruction;
        FieldReference fieldReference = (FieldReference)referenceInstruction.getReference();
        RegisterType fieldType = RegisterType.getRegisterType(classPath, fieldReference.getType());
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, fieldType);
    }

    private void analyzeInvokeDirect(AnalyzedInstruction analyzedInstruction)
    {
        FiveRegisterInstruction instruction = (FiveRegisterInstruction)analyzedInstruction.instruction;
        analyzeInvokeDirectCommon(analyzedInstruction, instruction.getRegisterC());
    }

    private void analyzeInvokeDirectRange(AnalyzedInstruction analyzedInstruction)
    {
        RegisterRangeInstruction instruction = (RegisterRangeInstruction)analyzedInstruction.instruction;
        analyzeInvokeDirectCommon(analyzedInstruction, instruction.getStartRegister());
    }

    private void analyzeInvokeDirectCommon(AnalyzedInstruction analyzedInstruction, int objectRegister)
    {
        if(analyzedInstruction.isInvokeInit())
        {
            RegisterType uninitRef = analyzedInstruction.getPreInstructionRegisterType(objectRegister);
            if(uninitRef.category != 16 && uninitRef.category != 17)
                if(!$assertionsDisabled && !analyzedInstruction.getSetRegisters().isEmpty())
                    throw new AssertionError();
                else
                    return;
            RegisterType initRef = RegisterType.getRegisterType((byte)18, uninitRef.type);
            for(Iterator iterator = analyzedInstruction.getSetRegisters().iterator(); iterator.hasNext();)
            {
                int register = ((Integer)iterator.next()).intValue();
                RegisterType registerType = analyzedInstruction.getPreInstructionRegisterType(register);
                if(registerType == uninitRef)
                    setPostRegisterTypeAndPropagateChanges(analyzedInstruction, register, initRef);
                else
                    setPostRegisterTypeAndPropagateChanges(analyzedInstruction, register, registerType);
            }

        }
    }

    private void analyzeUnaryOp(AnalyzedInstruction analyzedInstruction, RegisterType destRegisterType)
    {
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, destRegisterType);
    }

    private void analyzeBinaryOp(AnalyzedInstruction analyzedInstruction, RegisterType destRegisterType, boolean checkForBoolean)
    {
        if(checkForBoolean)
        {
            ThreeRegisterInstruction instruction = (ThreeRegisterInstruction)analyzedInstruction.instruction;
            RegisterType source1RegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
            RegisterType source2RegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterC());
            if(BooleanCategories.get(source1RegisterType.category) && BooleanCategories.get(source2RegisterType.category))
                destRegisterType = RegisterType.BOOLEAN_TYPE;
        }
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, destRegisterType);
    }

    private void analyzeBinary2AddrOp(AnalyzedInstruction analyzedInstruction, RegisterType destRegisterType, boolean checkForBoolean)
    {
        if(checkForBoolean)
        {
            TwoRegisterInstruction instruction = (TwoRegisterInstruction)analyzedInstruction.instruction;
            RegisterType source1RegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterA());
            RegisterType source2RegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
            if(BooleanCategories.get(source1RegisterType.category) && BooleanCategories.get(source2RegisterType.category))
                destRegisterType = RegisterType.BOOLEAN_TYPE;
        }
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, destRegisterType);
    }

    private void analyzeLiteralBinaryOp(AnalyzedInstruction analyzedInstruction, RegisterType destRegisterType, boolean checkForBoolean)
    {
        if(checkForBoolean)
        {
            TwoRegisterInstruction instruction = (TwoRegisterInstruction)analyzedInstruction.instruction;
            RegisterType sourceRegisterType = analyzedInstruction.getPreInstructionRegisterType(instruction.getRegisterB());
            if(BooleanCategories.get(sourceRegisterType.category))
            {
                int literal = ((NarrowLiteralInstruction)analyzedInstruction.instruction).getNarrowLiteral();
                if(literal == 0 || literal == 1)
                    destRegisterType = RegisterType.BOOLEAN_TYPE;
            }
        }
        setDestinationRegisterTypeAndPropagateChanges(analyzedInstruction, destRegisterType);
    }

    private RegisterType getDestTypeForLiteralShiftRight(AnalyzedInstruction analyzedInstruction, boolean signedShift)
    {
        TwoRegisterInstruction instruction = (TwoRegisterInstruction)analyzedInstruction.instruction;
        RegisterType sourceRegisterType = getAndCheckSourceRegister(analyzedInstruction, instruction.getRegisterB(), Primitive32BitCategories);
        long literalShift = ((NarrowLiteralInstruction)analyzedInstruction.instruction).getNarrowLiteral();
        if(literalShift == 0L)
            return sourceRegisterType;
        RegisterType destRegisterType;
        if(!signedShift)
            destRegisterType = RegisterType.INTEGER_TYPE;
        else
            destRegisterType = sourceRegisterType;
        literalShift &= 31L;
        switch(sourceRegisterType.category)
        {
        case 5: // '\005'
            break;

        case 10: // '\n'
        case 11: // '\013'
            if(!signedShift)
            {
                if(literalShift > 24L)
                    return RegisterType.POS_BYTE_TYPE;
                if(literalShift >= 16L)
                    return RegisterType.CHAR_TYPE;
                break;
            }
            if(literalShift >= 24L)
                return RegisterType.BYTE_TYPE;
            if(literalShift >= 16L)
                return RegisterType.SHORT_TYPE;
            break;

        case 7: // '\007'
            if(signedShift && literalShift >= 8L)
                return RegisterType.BYTE_TYPE;
            break;

        case 8: // '\b'
            if(literalShift >= 8L)
                return RegisterType.POS_BYTE_TYPE;
            break;

        case 9: // '\t'
            if(literalShift > 8L)
                return RegisterType.POS_BYTE_TYPE;
            break;

        case 6: // '\006'
            return RegisterType.POS_BYTE_TYPE;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
            return RegisterType.NULL_TYPE;

        default:
            if(!$assertionsDisabled)
                throw new AssertionError();
            break;
        }
        return destRegisterType;
    }

    private void analyzeExecuteInline(AnalyzedInstruction analyzedInstruction)
    {
        if(inlineResolver == null)
            throw new AnalysisException("Cannot analyze an odexed instruction unless we are deodexing", new Object[0]);
        Instruction35mi instruction = (Instruction35mi)analyzedInstruction.instruction;
        Method resolvedMethod = inlineResolver.resolveExecuteInline(analyzedInstruction);
        int acccessFlags = resolvedMethod.getAccessFlags();
        Opcode deodexedOpcode;
        if(AccessFlags.STATIC.isSet(acccessFlags))
            deodexedOpcode = Opcode.INVOKE_STATIC;
        else
        if(AccessFlags.PRIVATE.isSet(acccessFlags))
            deodexedOpcode = Opcode.INVOKE_DIRECT;
        else
            deodexedOpcode = Opcode.INVOKE_VIRTUAL;
        Instruction35c deodexedInstruction = new ImmutableInstruction35c(deodexedOpcode, instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), resolvedMethod);
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        analyzeInstruction(analyzedInstruction);
    }

    private void analyzeExecuteInlineRange(AnalyzedInstruction analyzedInstruction)
    {
        if(inlineResolver == null)
            throw new AnalysisException("Cannot analyze an odexed instruction unless we are deodexing", new Object[0]);
        Instruction3rmi instruction = (Instruction3rmi)analyzedInstruction.instruction;
        Method resolvedMethod = inlineResolver.resolveExecuteInline(analyzedInstruction);
        int acccessFlags = resolvedMethod.getAccessFlags();
        Opcode deodexedOpcode;
        if(AccessFlags.STATIC.isSet(acccessFlags))
            deodexedOpcode = Opcode.INVOKE_STATIC_RANGE;
        else
        if(AccessFlags.PRIVATE.isSet(acccessFlags))
            deodexedOpcode = Opcode.INVOKE_DIRECT_RANGE;
        else
            deodexedOpcode = Opcode.INVOKE_VIRTUAL_RANGE;
        Instruction3rc deodexedInstruction = new ImmutableInstruction3rc(deodexedOpcode, instruction.getStartRegister(), instruction.getRegisterCount(), resolvedMethod);
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        analyzeInstruction(analyzedInstruction);
    }

    private void analyzeInvokeDirectEmpty(AnalyzedInstruction analyzedInstruction)
    {
        analyzeInvokeDirectEmpty(analyzedInstruction, true);
    }

    private void analyzeInvokeDirectEmpty(AnalyzedInstruction analyzedInstruction, boolean analyzeResult)
    {
        Instruction35c instruction = (Instruction35c)analyzedInstruction.instruction;
        Instruction35c deodexedInstruction = new ImmutableInstruction35c(Opcode.INVOKE_DIRECT, instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getReference());
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        if(analyzeResult)
            analyzeInstruction(analyzedInstruction);
    }

    private void analyzeInvokeObjectInitRange(AnalyzedInstruction analyzedInstruction)
    {
        analyzeInvokeObjectInitRange(analyzedInstruction, true);
    }

    private void analyzeInvokeObjectInitRange(AnalyzedInstruction analyzedInstruction, boolean analyzeResult)
    {
        Instruction3rc instruction = (Instruction3rc)analyzedInstruction.instruction;
        int startRegister = instruction.getStartRegister();
        int registerCount = 1;
        Instruction deodexedInstruction;
        if(startRegister < 16)
            deodexedInstruction = new ImmutableInstruction35c(Opcode.INVOKE_DIRECT, registerCount, startRegister, 0, 0, 0, 0, instruction.getReference());
        else
            deodexedInstruction = new ImmutableInstruction3rc(Opcode.INVOKE_DIRECT_RANGE, startRegister, registerCount, instruction.getReference());
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        if(analyzeResult)
            analyzeInstruction(analyzedInstruction);
    }

    private boolean analyzeIputIgetQuick(AnalyzedInstruction analyzedInstruction)
    {
        Instruction22cs instruction = (Instruction22cs)analyzedInstruction.instruction;
        int fieldOffset = instruction.getFieldOffset();
        RegisterType objectRegisterType = getAndCheckSourceRegister(analyzedInstruction, instruction.getRegisterB(), ReferenceOrUninitCategories);
        if(objectRegisterType.category == 2)
            return false;
        TypeProto objectRegisterTypeProto = objectRegisterType.type;
        if(!$assertionsDisabled && objectRegisterTypeProto == null)
            throw new AssertionError();
        TypeProto classTypeProto = classPath.getClass(objectRegisterTypeProto.getType());
        FieldReference resolvedField = classTypeProto.getFieldByOffset(fieldOffset);
        if(resolvedField == null)
            throw new AnalysisException("Could not resolve the field in class %s at offset %d", new Object[] {
                objectRegisterType.type.getType(), Integer.valueOf(fieldOffset)
            });
        ClassDef thisClass = classPath.getClassDef(method.getDefiningClass());
        if(!TypeUtils.canAccessClass(thisClass.getType(), classPath.getClassDef(resolvedField.getDefiningClass())))
        {
            ClassDef fieldClass;
            String superclass;
            for(fieldClass = classPath.getClassDef(objectRegisterTypeProto.getType()); !TypeUtils.canAccessClass(thisClass.getType(), fieldClass); fieldClass = classPath.getClassDef(superclass))
            {
                superclass = fieldClass.getSuperclass();
                if(superclass == null)
                    throw new ExceptionWithContext("Couldn't find accessible class while resolving field %s", new Object[] {
                        resolvedField
                    });
            }

            FieldReference newResolvedField = classPath.getClass(fieldClass.getType()).getFieldByOffset(fieldOffset);
            if(newResolvedField == null)
                throw new ExceptionWithContext("Couldn't find accessible class while resolving field %s", new Object[] {
                    resolvedField
                });
            resolvedField = new ImmutableFieldReference(fieldClass.getType(), newResolvedField.getName(), newResolvedField.getType());
        }
        String fieldType = resolvedField.getType();
        Opcode opcode = classPath.getFieldInstructionMapper().getAndCheckDeodexedOpcode(fieldType, instruction.getOpcode());
        Instruction22c deodexedInstruction = new ImmutableInstruction22c(opcode, (byte)instruction.getRegisterA(), (byte)instruction.getRegisterB(), resolvedField);
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        analyzeInstruction(analyzedInstruction);
        return true;
    }

    private boolean analyzeInvokeVirtual(AnalyzedInstruction analyzedInstruction, boolean isRange)
    {
        if(!normalizeVirtualMethods)
            return true;
        MethodReference targetMethod;
        if(isRange)
        {
            Instruction3rc instruction = (Instruction3rc)analyzedInstruction.instruction;
            targetMethod = (MethodReference)instruction.getReference();
        } else
        {
            Instruction35c instruction = (Instruction35c)analyzedInstruction.instruction;
            targetMethod = (MethodReference)instruction.getReference();
        }
        MethodReference replacementMethod = normalizeMethodReference(targetMethod);
        if(replacementMethod == null || replacementMethod.equals(targetMethod))
            return true;
        Instruction deodexedInstruction;
        if(isRange)
        {
            Instruction3rc instruction = (Instruction3rc)analyzedInstruction.instruction;
            deodexedInstruction = new ImmutableInstruction3rc(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), replacementMethod);
        } else
        {
            Instruction35c instruction = (Instruction35c)analyzedInstruction.instruction;
            deodexedInstruction = new ImmutableInstruction35c(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), replacementMethod);
        }
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        return true;
    }

    private boolean analyzeInvokeVirtualQuick(AnalyzedInstruction analyzedInstruction, boolean isSuper, boolean isRange)
    {
        int methodIndex;
        int objectRegister;
        if(isRange)
        {
            Instruction3rms instruction = (Instruction3rms)analyzedInstruction.instruction;
            methodIndex = instruction.getVtableIndex();
            objectRegister = instruction.getStartRegister();
        } else
        {
            Instruction35ms instruction = (Instruction35ms)analyzedInstruction.instruction;
            methodIndex = instruction.getVtableIndex();
            objectRegister = instruction.getRegisterC();
        }
        RegisterType objectRegisterType = getAndCheckSourceRegister(analyzedInstruction, objectRegister, ReferenceOrUninitCategories);
        TypeProto objectRegisterTypeProto = objectRegisterType.type;
        if(objectRegisterType.category == 2)
            return false;
        if(!$assertionsDisabled && objectRegisterTypeProto == null)
            throw new AssertionError();
        MethodReference resolvedMethod;
        if(isSuper)
        {
            TypeProto typeProto = classPath.getClass(method.getDefiningClass());
            String superclassType = typeProto.getSuperclass();
            TypeProto superType;
            if(superclassType != null)
                superType = classPath.getClass(superclassType);
            else
                superType = typeProto;
            resolvedMethod = superType.getMethodByVtableIndex(methodIndex);
        } else
        {
            resolvedMethod = objectRegisterTypeProto.getMethodByVtableIndex(methodIndex);
        }
        if(resolvedMethod == null)
            throw new AnalysisException("Could not resolve the method in class %s at index %d", new Object[] {
                objectRegisterType.type.getType(), Integer.valueOf(methodIndex)
            });
        ClassDef thisClass = classPath.getClassDef(method.getDefiningClass());
        if(classPath.getClass(resolvedMethod.getDefiningClass()).isInterface())
            resolvedMethod = new ReparentedMethodReference(resolvedMethod, objectRegisterTypeProto.getType());
        else
        if(!isSuper && !TypeUtils.canAccessClass(thisClass.getType(), classPath.getClassDef(resolvedMethod.getDefiningClass())))
        {
            ClassDef methodClass;
            String superclass;
            for(methodClass = classPath.getClassDef(objectRegisterTypeProto.getType()); !TypeUtils.canAccessClass(thisClass.getType(), methodClass); methodClass = classPath.getClassDef(superclass))
            {
                superclass = methodClass.getSuperclass();
                if(superclass == null)
                    throw new ExceptionWithContext("Couldn't find accessible class while resolving method %s", new Object[] {
                        resolvedMethod
                    });
            }

            MethodReference newResolvedMethod = classPath.getClass(methodClass.getType()).getMethodByVtableIndex(methodIndex);
            if(newResolvedMethod == null)
                throw new ExceptionWithContext("Couldn't find accessible class while resolving method %s", new Object[] {
                    resolvedMethod
                });
            resolvedMethod = newResolvedMethod;
            resolvedMethod = new ImmutableMethodReference(methodClass.getType(), resolvedMethod.getName(), resolvedMethod.getParameterTypes(), resolvedMethod.getReturnType());
        }
        if(normalizeVirtualMethods)
        {
            MethodReference replacementMethod = normalizeMethodReference(resolvedMethod);
            if(replacementMethod != null)
                resolvedMethod = replacementMethod;
        }
        Instruction deodexedInstruction;
        if(isRange)
        {
            Instruction3rms instruction = (Instruction3rms)analyzedInstruction.instruction;
            Opcode opcode;
            if(isSuper)
                opcode = Opcode.INVOKE_SUPER_RANGE;
            else
                opcode = Opcode.INVOKE_VIRTUAL_RANGE;
            deodexedInstruction = new ImmutableInstruction3rc(opcode, instruction.getStartRegister(), instruction.getRegisterCount(), resolvedMethod);
        } else
        {
            Instruction35ms instruction = (Instruction35ms)analyzedInstruction.instruction;
            Opcode opcode;
            if(isSuper)
                opcode = Opcode.INVOKE_SUPER;
            else
                opcode = Opcode.INVOKE_VIRTUAL;
            deodexedInstruction = new ImmutableInstruction35c(opcode, instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), resolvedMethod);
        }
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        analyzeInstruction(analyzedInstruction);
        return true;
    }

    private boolean analyzePutGetVolatile(AnalyzedInstruction analyzedInstruction)
    {
        return analyzePutGetVolatile(analyzedInstruction, true);
    }

    private boolean analyzePutGetVolatile(AnalyzedInstruction analyzedInstruction, boolean analyzeResult)
    {
        FieldReference field = (FieldReference)((ReferenceInstruction)analyzedInstruction.instruction).getReference();
        String fieldType = field.getType();
        Opcode originalOpcode = analyzedInstruction.instruction.getOpcode();
        Opcode opcode = classPath.getFieldInstructionMapper().getAndCheckDeodexedOpcode(fieldType, originalOpcode);
        Instruction deodexedInstruction;
        if(originalOpcode.isStaticFieldAccessor())
        {
            OneRegisterInstruction instruction = (OneRegisterInstruction)analyzedInstruction.instruction;
            deodexedInstruction = new ImmutableInstruction21c(opcode, instruction.getRegisterA(), field);
        } else
        {
            TwoRegisterInstruction instruction = (TwoRegisterInstruction)analyzedInstruction.instruction;
            deodexedInstruction = new ImmutableInstruction22c(opcode, instruction.getRegisterA(), instruction.getRegisterB(), field);
        }
        analyzedInstruction.setDeodexedInstruction(deodexedInstruction);
        if(analyzeResult)
            analyzeInstruction(analyzedInstruction);
        return true;
    }

    private static RegisterType getAndCheckSourceRegister(AnalyzedInstruction analyzedInstruction, int registerNumber, BitSet validCategories)
    {
        if(!$assertionsDisabled && (registerNumber < 0 || registerNumber >= analyzedInstruction.postRegisterMap.length))
            throw new AssertionError();
        RegisterType registerType = analyzedInstruction.getPreInstructionRegisterType(registerNumber);
        checkRegister(registerType, registerNumber, validCategories);
        if(validCategories == WideLowCategories)
        {
            checkRegister(registerType, registerNumber, WideLowCategories);
            checkWidePair(registerNumber, analyzedInstruction);
            RegisterType secondRegisterType = analyzedInstruction.getPreInstructionRegisterType(registerNumber + 1);
            checkRegister(secondRegisterType, registerNumber + 1, WideHighCategories);
        }
        return registerType;
    }

    private static void checkRegister(RegisterType registerType, int registerNumber, BitSet validCategories)
    {
        if(!validCategories.get(registerType.category))
            throw new AnalysisException(String.format("Invalid register type %s for register v%d.", new Object[] {
                registerType.toString(), Integer.valueOf(registerNumber)
            }), new Object[0]);
        else
            return;
    }

    private static void checkWidePair(int registerNumber, AnalyzedInstruction analyzedInstruction)
    {
        if(registerNumber + 1 >= analyzedInstruction.postRegisterMap.length)
            throw new AnalysisException(String.format("v%d cannot be used as the first register in a wide registerpair because it is the last register.", new Object[] {
                Integer.valueOf(registerNumber)
            }), new Object[0]);
        else
            return;
    }

    private MethodReference normalizeMethodReference(MethodReference methodRef)
    {
        TypeProto typeProto = classPath.getClass(methodRef.getDefiningClass());
        int methodIndex;
        try
        {
            methodIndex = typeProto.findMethodIndexInVtable(methodRef);
        }
        catch(UnresolvedClassException ex)
        {
            return null;
        }
        if(methodIndex < 0)
            return null;
        ClassProto thisClass = (ClassProto)classPath.getClass(method.getDefiningClass());
        Method replacementMethod = typeProto.getMethodByVtableIndex(methodIndex);
        if(!$assertionsDisabled && replacementMethod == null)
            throw new AssertionError();
        do
        {
            String superType = typeProto.getSuperclass();
            if(superType == null)
                break;
            typeProto = classPath.getClass(superType);
            Method resolvedMethod = typeProto.getMethodByVtableIndex(methodIndex);
            if(resolvedMethod == null)
                break;
            if(!resolvedMethod.equals(replacementMethod) && AnalyzedMethodUtil.canAccess(thisClass, resolvedMethod, false, false, true))
                replacementMethod = resolvedMethod;
        } while(true);
        return replacementMethod;
    }

    private final Method method;
    private final MethodImplementation methodImpl;
    private final boolean normalizeVirtualMethods;
    private final int paramRegisterCount;
    private final ClassPath classPath;
    private final InlineMethodResolver inlineResolver;
    private final SparseArray analyzedInstructions = new SparseArray(0);
    private final BitSet analyzedState;
    private AnalysisException analysisException;
    private final AnalyzedInstruction startOfMethod;
    private static final BitSet Primitive32BitCategories = BitSetUtils.bitSetOfIndexes(new int[] {
        2, 3, 4, 5, 6, 7, 8, 9, 10, 11
    });
    private static final BitSet WideLowCategories = BitSetUtils.bitSetOfIndexes(new int[] {
        12, 14
    });
    private static final BitSet WideHighCategories = BitSetUtils.bitSetOfIndexes(new int[] {
        13, 15
    });
    private static final BitSet ReferenceOrUninitCategories = BitSetUtils.bitSetOfIndexes(new int[] {
        2, 16, 17, 18
    });
    private static final BitSet BooleanCategories = BitSetUtils.bitSetOfIndexes(new int[] {
        2, 3, 4
    });
    static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/MethodAnalyzer.desiredAssertionStatus();

}
