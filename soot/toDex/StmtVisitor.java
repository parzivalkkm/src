// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtVisitor.java

package soot.toDex;

import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.reference.FieldReference;
import soot.*;
import soot.jimple.*;
import soot.toDex.instructions.AbstractPayload;
import soot.toDex.instructions.AddressInsn;
import soot.toDex.instructions.ArrayDataPayload;
import soot.toDex.instructions.Insn;
import soot.toDex.instructions.Insn10t;
import soot.toDex.instructions.Insn10x;
import soot.toDex.instructions.Insn11x;
import soot.toDex.instructions.Insn12x;
import soot.toDex.instructions.Insn21c;
import soot.toDex.instructions.Insn22c;
import soot.toDex.instructions.Insn22x;
import soot.toDex.instructions.Insn23x;
import soot.toDex.instructions.Insn31t;
import soot.toDex.instructions.Insn32x;
import soot.toDex.instructions.InsnWithOffset;
import soot.toDex.instructions.PackedSwitchPayload;
import soot.toDex.instructions.SparseSwitchPayload;
import soot.toDex.instructions.SwitchPayload;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.toDex:
//            ConstantVisitor, RegisterAllocator, ExprVisitor, Register, 
//            LocalRegisterAssignmentInformation, RegisterAssigner, DexArrayInitDetector, DexPrinter, 
//            SootToDexUtils, LabelAssigner

public class StmtVisitor
    implements StmtSwitch
{

    public StmtVisitor(SootMethod belongingMethod, DexArrayInitDetector arrayInitDetector)
    {
        insnStmtMap = new HashMap();
        instructionRegisterMap = new IdentityHashMap();
        instructionInsnMap = new IdentityHashMap();
        insnRegisterMap = new IdentityHashMap();
        instructionPayloadMap = new IdentityHashMap();
        parameterInstructionsList = new ArrayList();
        monitorRegs = new HashMap();
        this.belongingMethod = belongingMethod;
        this.arrayInitDetector = arrayInitDetector;
        constantV = new ConstantVisitor(this);
        regAlloc = new RegisterAllocator();
        exprV = new ExprVisitor(this, constantV, regAlloc);
        insns = new ArrayList();
        payloads = new ArrayList();
    }

    protected void setLastReturnTypeDescriptor(String typeDescriptor)
    {
        lastReturnTypeDescriptor = typeDescriptor;
    }

    protected SootClass getBelongingClass()
    {
        return belongingMethod.getDeclaringClass();
    }

    public Stmt getStmtForInstruction(Instruction instruction)
    {
        Insn insn = (Insn)instructionInsnMap.get(instruction);
        if(insn == null)
            return null;
        else
            return (Stmt)insnStmtMap.get(insn);
    }

    public Insn getInsnForInstruction(Instruction instruction)
    {
        return (Insn)instructionInsnMap.get(instruction);
    }

    public Map getInstructionRegisterMap()
    {
        return instructionRegisterMap;
    }

    public List getParameterInstructionsList()
    {
        return parameterInstructionsList;
    }

    public Map getInstructionPayloadMap()
    {
        return instructionPayloadMap;
    }

    public int getInstructionCount()
    {
        return insns.size();
    }

    public void addInsn(Insn insn, Stmt s)
    {
        insns.add(insn);
        if(s != null && insnStmtMap.put(insn, s) != null)
            throw new RuntimeException("Duplicate instruction");
        else
            return;
    }

    protected void beginNewStmt(Stmt s)
    {
        regAlloc.resetImmediateConstantsPool();
        addInsn(new AddressInsn(s), null);
    }

    public void finalizeInstructions(Set trapReferences)
    {
        addPayloads();
        finishRegs();
        reduceInstructions(trapReferences);
    }

    private void reduceInstructions(Set trapReferences)
    {
        MultiMap jumpsToTarget = new HashMultiMap();
        Iterator iterator = insns.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Insn insn = (Insn)iterator.next();
            if(insn instanceof InsnWithOffset)
            {
                Stmt t = ((InsnWithOffset)insn).getTarget();
                jumpsToTarget.put(t, insn);
            }
        } while(true);
        for(int i = 0; i < insns.size() - 1; i++)
        {
            Insn curInsn = (Insn)insns.get(i);
            if((curInsn instanceof AddressInsn) || !isReducableMoveInstruction(curInsn.getOpcode()))
                continue;
            Insn nextInsn = null;
            int nextIndex = -1;
            int j = i + 1;
            do
            {
                if(j >= insns.size())
                    break;
                Insn candidate = (Insn)insns.get(j);
                if(!(candidate instanceof AddressInsn))
                {
                    nextInsn = candidate;
                    nextIndex = j;
                    break;
                }
                j++;
            } while(true);
            if(nextInsn == null || !isReducableMoveInstruction(nextInsn.getOpcode()) || nextIndex == insns.size() - 1)
                continue;
            Register firstTarget = (Register)curInsn.getRegs().get(0);
            Register firstSource = (Register)curInsn.getRegs().get(1);
            Register secondTarget = (Register)nextInsn.getRegs().get(0);
            Register secondSource = (Register)nextInsn.getRegs().get(1);
            if(!firstTarget.equals(secondSource) || !secondTarget.equals(firstSource))
                continue;
            Stmt nextStmt = (Stmt)insnStmtMap.get(nextInsn);
            boolean isNotJumpTarget = jumpsToTarget.get(nextStmt).isEmpty();
            if(nextStmt != null && (!isNotJumpTarget || trapReferences.contains(nextStmt)))
                continue;
            Insn removed = (Insn)insns.remove(nextIndex);
            if(removed instanceof InsnWithOffset)
            {
                Stmt t = ((InsnWithOffset)removed).getTarget();
                jumpsToTarget.remove(t, removed);
            }
            if(nextStmt != null && nextIndex != insns.size() - 1)
            {
                Insn nextInst = (Insn)insns.get(nextIndex + 1);
                insnStmtMap.remove(nextInsn);
                insnStmtMap.put(nextInst, nextStmt);
            }
        }

    }

    private boolean isReducableMoveInstruction(Opcode opcode)
    {
        static class _cls1
        {

            static final int $SwitchMap$org$jf$dexlib2$Opcode[];

            static 
            {
                $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_16.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_FROM16.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT_16.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_OBJECT_FROM16.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_16.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$org$jf$dexlib2$Opcode[Opcode.MOVE_WIDE_FROM16.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
            }
        }

        switch(_cls1..SwitchMap.org.jf.dexlib2.Opcode[opcode.ordinal()])
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
            return true;
        }
        return false;
    }

    private void addPayloads()
    {
        AbstractPayload payload;
        for(Iterator iterator = payloads.iterator(); iterator.hasNext(); addInsn(payload, null))
        {
            payload = (AbstractPayload)iterator.next();
            addInsn(new AddressInsn(payload), null);
        }

    }

    public List getRealInsns(LabelAssigner labelAssigner)
    {
        List finalInsns = new ArrayList();
        Iterator iterator = insns.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Insn i = (Insn)iterator.next();
            if(!(i instanceof AddressInsn))
            {
                BuilderInstruction realInsn = i.getRealInsn(labelAssigner);
                finalInsns.add(realInsn);
                if(insnStmtMap.containsKey(i))
                    instructionInsnMap.put(realInsn, i);
                LocalRegisterAssignmentInformation assignmentInfo = (LocalRegisterAssignmentInformation)insnRegisterMap.get(i);
                if(assignmentInfo != null)
                    instructionRegisterMap.put(realInsn, assignmentInfo);
                if(i instanceof AbstractPayload)
                    instructionPayloadMap.put(realInsn, (AbstractPayload)i);
            }
        } while(true);
        return finalInsns;
    }

    public void fakeNewInsn(Stmt s, Insn insn, Instruction instruction)
    {
        insnStmtMap.put(insn, s);
        instructionInsnMap.put(instruction, insn);
    }

    private void finishRegs()
    {
        RegisterAssigner regAssigner = new RegisterAssigner(regAlloc);
        insns = regAssigner.finishRegs(insns, insnStmtMap, insnRegisterMap, parameterInstructionsList);
    }

    protected int getRegisterCount()
    {
        return regAlloc.getRegCount();
    }

    public void defaultCase(Object o)
    {
        throw new Error((new StringBuilder()).append("unknown Object (").append(o.getClass()).append(") as Stmt: ").append(o).toString());
    }

    public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
    {
    }

    public void caseNopStmt(NopStmt stmt)
    {
        addInsn(new Insn10x(Opcode.NOP), stmt);
    }

    public void caseRetStmt(RetStmt stmt)
    {
        throw new Error("ret statements are deprecated!");
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
    {
        addInsn(buildMonitorInsn(stmt, Opcode.MONITOR_ENTER), stmt);
    }

    public void caseExitMonitorStmt(ExitMonitorStmt stmt)
    {
        addInsn(buildMonitorInsn(stmt, Opcode.MONITOR_EXIT), stmt);
    }

    private Insn buildMonitorInsn(MonitorStmt stmt, Opcode opc)
    {
        Value lockValue = stmt.getOp();
        constantV.setOrigStmt(stmt);
        Register lockReg = null;
        if((lockValue instanceof Constant) && (lockReg = (Register)monitorRegs.get(lockValue)) != null)
            lockReg = lockReg.clone();
        if(lockReg == null)
        {
            lockReg = regAlloc.asImmediate(lockValue, constantV);
            regAlloc.lockRegister(lockReg);
            if(lockValue instanceof Constant)
            {
                monitorRegs.put((Constant)lockValue, lockReg);
                regAlloc.lockRegister(lockReg);
            }
        }
        return new Insn11x(opc, lockReg);
    }

    public void caseThrowStmt(ThrowStmt stmt)
    {
        Value exception = stmt.getOp();
        constantV.setOrigStmt(stmt);
        Register exceptionReg = regAlloc.asImmediate(exception, constantV);
        addInsn(new Insn11x(Opcode.THROW, exceptionReg), stmt);
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        List arrayValues = arrayInitDetector.getValuesForArrayInit(stmt);
        if(arrayValues != null)
        {
            Insn insn = buildArrayFillInsn((ArrayRef)stmt.getLeftOp(), arrayValues);
            if(insn != null)
            {
                addInsn(insn, stmt);
                return;
            }
        }
        if(arrayInitDetector.getIgnoreUnits().contains(stmt))
            return;
        constantV.setOrigStmt(stmt);
        exprV.setOrigStmt(stmt);
        Value lhs = stmt.getLeftOp();
        if(lhs instanceof ConcreteRef)
        {
            Value source = stmt.getRightOp();
            addInsn(buildPutInsn((ConcreteRef)lhs, source), stmt);
            return;
        }
        if(!(lhs instanceof Local))
            throw new Error((new StringBuilder()).append("left-hand side of AssignStmt is not a Local: ").append(lhs.getClass()).toString());
        Local lhsLocal = (Local)lhs;
        Register lhsReg = regAlloc.asLocal(lhsLocal);
        Value rhs = stmt.getRightOp();
        Insn newInsn;
        if(rhs instanceof Local)
        {
            Local rhsLocal = (Local)rhs;
            if(lhsLocal == rhsLocal)
                return;
            Register sourceReg = regAlloc.asLocal(rhsLocal);
            newInsn = buildMoveInsn(lhsReg, sourceReg);
            addInsn(newInsn, stmt);
        } else
        if(rhs instanceof Constant)
        {
            constantV.setDestination(lhsReg);
            rhs.apply(constantV);
            newInsn = (Insn)insns.get(insns.size() - 1);
        } else
        if(rhs instanceof ConcreteRef)
        {
            newInsn = buildGetInsn((ConcreteRef)rhs, lhsReg);
            addInsn(newInsn, stmt);
        } else
        {
            exprV.setDestinationReg(lhsReg);
            rhs.apply(exprV);
            if(rhs instanceof InvokeExpr)
            {
                Insn moveResultInsn = buildMoveResultInsn(lhsReg);
                int invokeInsnIndex = exprV.getLastInvokeInstructionPosition();
                insns.add(invokeInsnIndex + 1, moveResultInsn);
            }
            newInsn = (Insn)insns.get(insns.size() - 1);
        }
        insnRegisterMap.put(newInsn, LocalRegisterAssignmentInformation.v(lhsReg, lhsLocal));
    }

    private Insn buildGetInsn(ConcreteRef sourceRef, Register destinationReg)
    {
        if(sourceRef instanceof StaticFieldRef)
            return buildStaticFieldGetInsn(destinationReg, (StaticFieldRef)sourceRef);
        if(sourceRef instanceof InstanceFieldRef)
            return buildInstanceFieldGetInsn(destinationReg, (InstanceFieldRef)sourceRef);
        if(sourceRef instanceof ArrayRef)
            return buildArrayGetInsn(destinationReg, (ArrayRef)sourceRef);
        else
            throw new RuntimeException((new StringBuilder()).append("unsupported type of ConcreteRef: ").append(sourceRef.getClass()).toString());
    }

    private Insn buildPutInsn(ConcreteRef destRef, Value source)
    {
        if(destRef instanceof StaticFieldRef)
            return buildStaticFieldPutInsn((StaticFieldRef)destRef, source);
        if(destRef instanceof InstanceFieldRef)
            return buildInstanceFieldPutInsn((InstanceFieldRef)destRef, source);
        if(destRef instanceof ArrayRef)
            return buildArrayPutInsn((ArrayRef)destRef, source);
        else
            throw new RuntimeException((new StringBuilder()).append("unsupported type of ConcreteRef: ").append(destRef.getClass()).toString());
    }

    public static Insn buildMoveInsn(Register destinationReg, Register sourceReg)
    {
        Opcode opc;
        if(!destinationReg.fitsShort())
        {
            if(sourceReg.isObject())
                opc = Opcode.MOVE_OBJECT_16;
            else
            if(sourceReg.isWide())
                opc = Opcode.MOVE_WIDE_16;
            else
                opc = Opcode.MOVE_16;
            return new Insn32x(opc, destinationReg, sourceReg);
        }
        if(!destinationReg.fitsByte() || !sourceReg.fitsByte())
        {
            if(sourceReg.isObject())
                opc = Opcode.MOVE_OBJECT_FROM16;
            else
            if(sourceReg.isWide())
                opc = Opcode.MOVE_WIDE_FROM16;
            else
                opc = Opcode.MOVE_FROM16;
            return new Insn22x(opc, destinationReg, sourceReg);
        }
        if(sourceReg.isObject())
            opc = Opcode.MOVE_OBJECT;
        else
        if(sourceReg.isWide())
            opc = Opcode.MOVE_WIDE;
        else
            opc = Opcode.MOVE;
        return new Insn12x(opc, destinationReg, sourceReg);
    }

    private Insn buildStaticFieldPutInsn(StaticFieldRef destRef, Value source)
    {
        Register sourceReg = regAlloc.asImmediate(source, constantV);
        FieldReference destField = DexPrinter.toFieldReference(destRef.getFieldRef());
        Opcode opc = getPutGetOpcodeWithTypeSuffix(SPUT_OPCODE, destField.getType());
        return new Insn21c(opc, sourceReg, destField);
    }

    private Insn buildInstanceFieldPutInsn(InstanceFieldRef destRef, Value source)
    {
        FieldReference destField = DexPrinter.toFieldReference(destRef.getFieldRef());
        Local instance = (Local)destRef.getBase();
        Register instanceReg = regAlloc.asLocal(instance);
        Register sourceReg = regAlloc.asImmediate(source, constantV);
        Opcode opc = getPutGetOpcodeWithTypeSuffix(IPUT_OPCODE, destField.getType());
        return new Insn22c(opc, sourceReg, instanceReg, destField);
    }

    private Insn buildArrayPutInsn(ArrayRef destRef, Value source)
    {
        Local array = (Local)destRef.getBase();
        Register arrayReg = regAlloc.asLocal(array);
        Value index = destRef.getIndex();
        Register indexReg = regAlloc.asImmediate(index, constantV);
        Register sourceReg = regAlloc.asImmediate(source, constantV);
        String arrayTypeDescriptor = SootToDexUtils.getArrayTypeDescriptor((ArrayType)array.getType());
        Opcode opc = getPutGetOpcodeWithTypeSuffix(APUT_OPCODE, arrayTypeDescriptor);
        return new Insn23x(opc, sourceReg, arrayReg, indexReg);
    }

    private Insn buildArrayFillInsn(ArrayRef destRef, List values)
    {
        Local array = (Local)destRef.getBase();
        Register arrayReg = regAlloc.asLocal(array);
        int elementSize = 0;
        List numbers = new ArrayList(values.size());
        for(Iterator iterator = values.iterator(); iterator.hasNext();)
        {
            Value val = (Value)iterator.next();
            if(val instanceof IntConstant)
            {
                elementSize = Math.max(elementSize, 4);
                numbers.add(Integer.valueOf(((IntConstant)val).value));
            } else
            if(val instanceof LongConstant)
            {
                elementSize = Math.max(elementSize, 8);
                numbers.add(Long.valueOf(((LongConstant)val).value));
            } else
            if(val instanceof FloatConstant)
            {
                elementSize = Math.max(elementSize, 4);
                numbers.add(Float.valueOf(((FloatConstant)val).value));
            } else
            if(val instanceof DoubleConstant)
            {
                elementSize = Math.max(elementSize, 8);
                numbers.add(Double.valueOf(((DoubleConstant)val).value));
            } else
            {
                return null;
            }
        }

        if(destRef.getType() instanceof BooleanType)
            elementSize = 1;
        else
        if(destRef.getType() instanceof ByteType)
            elementSize = 1;
        else
        if(destRef.getType() instanceof CharType)
            elementSize = 2;
        else
        if(destRef.getType() instanceof ShortType)
            elementSize = 2;
        else
        if(destRef.getType() instanceof IntType)
            elementSize = 4;
        else
        if(destRef.getType() instanceof FloatType)
            elementSize = 4;
        else
        if(destRef.getType() instanceof LongType)
            elementSize = 8;
        else
        if(destRef.getType() instanceof DoubleType)
            elementSize = 8;
        ArrayDataPayload payload = new ArrayDataPayload(elementSize, numbers);
        payloads.add(payload);
        Insn31t insn = new Insn31t(Opcode.FILL_ARRAY_DATA, arrayReg);
        insn.setPayload(payload);
        return insn;
    }

    private Insn buildStaticFieldGetInsn(Register destinationReg, StaticFieldRef sourceRef)
    {
        FieldReference sourceField = DexPrinter.toFieldReference(sourceRef.getFieldRef());
        Opcode opc = getPutGetOpcodeWithTypeSuffix(SGET_OPCODE, sourceField.getType());
        return new Insn21c(opc, destinationReg, sourceField);
    }

    private Insn buildInstanceFieldGetInsn(Register destinationReg, InstanceFieldRef sourceRef)
    {
        Local instance = (Local)sourceRef.getBase();
        Register instanceReg = regAlloc.asLocal(instance);
        FieldReference sourceField = DexPrinter.toFieldReference(sourceRef.getFieldRef());
        Opcode opc = getPutGetOpcodeWithTypeSuffix(IGET_OPCODE, sourceField.getType());
        return new Insn22c(opc, destinationReg, instanceReg, sourceField);
    }

    private Insn buildArrayGetInsn(Register destinationReg, ArrayRef sourceRef)
    {
        Value index = sourceRef.getIndex();
        Register indexReg = regAlloc.asImmediate(index, constantV);
        Local array = (Local)sourceRef.getBase();
        Register arrayReg = regAlloc.asLocal(array);
        String arrayTypeDescriptor = SootToDexUtils.getArrayTypeDescriptor((ArrayType)array.getType());
        Opcode opc = getPutGetOpcodeWithTypeSuffix(AGET_OPCODE, arrayTypeDescriptor);
        return new Insn23x(opc, destinationReg, arrayReg, indexReg);
    }

    private Opcode getPutGetOpcodeWithTypeSuffix(int opcodeBase, String fieldType)
    {
        if(fieldType.equals("Z"))
            return OPCODES[opcodeBase + 3];
        if(fieldType.equals("I") || fieldType.equals("F"))
            return OPCODES[opcodeBase];
        if(fieldType.equals("B"))
            return OPCODES[opcodeBase + 4];
        if(fieldType.equals("C"))
            return OPCODES[opcodeBase + 5];
        if(fieldType.equals("S"))
            return OPCODES[opcodeBase + 6];
        if(SootToDexUtils.isWide(fieldType))
            return OPCODES[opcodeBase + 1];
        if(SootToDexUtils.isObject(fieldType))
            return OPCODES[opcodeBase + 2];
        else
            throw new RuntimeException((new StringBuilder()).append("unsupported field type for *put*/*get* opcode: ").append(fieldType).toString());
    }

    private Insn buildMoveResultInsn(Register destinationReg)
    {
        Opcode opc;
        if(SootToDexUtils.isObject(lastReturnTypeDescriptor))
            opc = Opcode.MOVE_RESULT_OBJECT;
        else
        if(SootToDexUtils.isWide(lastReturnTypeDescriptor))
            opc = Opcode.MOVE_RESULT_WIDE;
        else
            opc = Opcode.MOVE_RESULT;
        return new Insn11x(opc, destinationReg);
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        exprV.setOrigStmt(stmt);
        stmt.getInvokeExpr().apply(exprV);
    }

    public void caseReturnVoidStmt(ReturnVoidStmt stmt)
    {
        addInsn(new Insn10x(Opcode.RETURN_VOID), stmt);
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        Value returnValue = stmt.getOp();
        constantV.setOrigStmt(stmt);
        Register returnReg = regAlloc.asImmediate(returnValue, constantV);
        Type retType = returnValue.getType();
        Opcode opc;
        if(SootToDexUtils.isObject(retType))
            opc = Opcode.RETURN_OBJECT;
        else
        if(SootToDexUtils.isWide(retType))
            opc = Opcode.RETURN_WIDE;
        else
            opc = Opcode.RETURN;
        addInsn(new Insn11x(opc, returnReg), stmt);
    }

    public void caseIdentityStmt(IdentityStmt stmt)
    {
        Local lhs = (Local)stmt.getLeftOp();
        Value rhs = stmt.getRightOp();
        if(rhs instanceof CaughtExceptionRef)
        {
            Register localReg = regAlloc.asLocal(lhs);
            addInsn(new Insn11x(Opcode.MOVE_EXCEPTION, localReg), stmt);
            insnRegisterMap.put(insns.get(insns.size() - 1), LocalRegisterAssignmentInformation.v(localReg, lhs));
        } else
        if((rhs instanceof ThisRef) || (rhs instanceof ParameterRef))
        {
            Local localForThis = lhs;
            regAlloc.asParameter(belongingMethod, localForThis);
            parameterInstructionsList.add(LocalRegisterAssignmentInformation.v(regAlloc.asLocal(localForThis).clone(), localForThis));
        } else
        {
            throw new Error((new StringBuilder()).append("unknown Value as right-hand side of IdentityStmt: ").append(rhs).toString());
        }
    }

    public void caseGotoStmt(GotoStmt stmt)
    {
        Stmt target = (Stmt)stmt.getTarget();
        addInsn(buildGotoInsn(target), stmt);
    }

    private Insn buildGotoInsn(Stmt target)
    {
        if(target == null)
        {
            throw new RuntimeException("Cannot jump to a NULL target");
        } else
        {
            Insn10t insn = new Insn10t(Opcode.GOTO);
            insn.setTarget(target);
            return insn;
        }
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        exprV.setOrigStmt(stmt);
        constantV.setOrigStmt(stmt);
        List keyValues = stmt.getLookupValues();
        int keys[] = new int[keyValues.size()];
        for(int i = 0; i < keys.length; i++)
            keys[i] = ((IntConstant)keyValues.get(i)).value;

        List targets = stmt.getTargets();
        SparseSwitchPayload payload = new SparseSwitchPayload(keys, targets);
        payloads.add(payload);
        Value key = stmt.getKey();
        Stmt defaultTarget = (Stmt)stmt.getDefaultTarget();
        if(defaultTarget == stmt)
        {
            throw new RuntimeException("Looping switch block detected");
        } else
        {
            addInsn(buildSwitchInsn(Opcode.SPARSE_SWITCH, key, defaultTarget, payload, stmt), stmt);
            return;
        }
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        exprV.setOrigStmt(stmt);
        constantV.setOrigStmt(stmt);
        int firstKey = stmt.getLowIndex();
        List targets = stmt.getTargets();
        PackedSwitchPayload payload = new PackedSwitchPayload(firstKey, targets);
        payloads.add(payload);
        Value key = stmt.getKey();
        Stmt defaultTarget = (Stmt)stmt.getDefaultTarget();
        addInsn(buildSwitchInsn(Opcode.PACKED_SWITCH, key, defaultTarget, payload, stmt), stmt);
    }

    private Insn buildSwitchInsn(Opcode opc, Value key, Stmt defaultTarget, SwitchPayload payload, Stmt stmt)
    {
        Register keyReg = regAlloc.asImmediate(key, constantV);
        Insn31t switchInsn = new Insn31t(opc, keyReg);
        switchInsn.setPayload(payload);
        payload.setSwitchInsn(switchInsn);
        addInsn(switchInsn, stmt);
        return buildGotoInsn(defaultTarget);
    }

    public void caseIfStmt(IfStmt stmt)
    {
        Stmt target = stmt.getTarget();
        exprV.setOrigStmt(stmt);
        exprV.setTargetForOffset(target);
        stmt.getCondition().apply(exprV);
    }

    public void preAllocateMonitorConsts(Set monitorConsts)
    {
        ClassConstant c;
        Register lhsReg;
        for(Iterator iterator = monitorConsts.iterator(); iterator.hasNext(); monitorRegs.put(c, lhsReg))
        {
            c = (ClassConstant)iterator.next();
            lhsReg = regAlloc.asImmediate(c, constantV);
            regAlloc.lockRegister(lhsReg);
        }

    }

    private final SootMethod belongingMethod;
    private final DexArrayInitDetector arrayInitDetector;
    protected ConstantVisitor constantV;
    protected RegisterAllocator regAlloc;
    protected ExprVisitor exprV;
    private String lastReturnTypeDescriptor;
    private List insns;
    private List payloads;
    private Map insnStmtMap;
    private Map instructionRegisterMap;
    private Map instructionInsnMap;
    private Map insnRegisterMap;
    private Map instructionPayloadMap;
    private List parameterInstructionsList;
    private Map monitorRegs;
    private static final Opcode OPCODES[] = Opcode.values();
    private static final int AGET_OPCODE;
    private static final int APUT_OPCODE;
    private static final int IGET_OPCODE;
    private static final int IPUT_OPCODE;
    private static final int SGET_OPCODE;
    private static final int SPUT_OPCODE;
    private static final int WIDE_OFFSET = 1;
    private static final int OBJECT_OFFSET = 2;
    private static final int BOOLEAN_OFFSET = 3;
    private static final int BYTE_OFFSET = 4;
    private static final int CHAR_OFFSET = 5;
    private static final int SHORT_OFFSET = 6;

    static 
    {
        AGET_OPCODE = Opcode.AGET.ordinal();
        APUT_OPCODE = Opcode.APUT.ordinal();
        IGET_OPCODE = Opcode.IGET.ordinal();
        IPUT_OPCODE = Opcode.IPUT.ordinal();
        SGET_OPCODE = Opcode.SGET.ordinal();
        SPUT_OPCODE = Opcode.SPUT.ordinal();
    }
}
