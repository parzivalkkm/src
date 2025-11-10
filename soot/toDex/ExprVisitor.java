// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExprVisitor.java

package soot.toDex;

import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.reference.MethodReference;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.*;
import soot.jimple.*;
import soot.toDex.instructions.Insn;
import soot.toDex.instructions.Insn10x;
import soot.toDex.instructions.Insn11x;
import soot.toDex.instructions.Insn12x;
import soot.toDex.instructions.Insn21c;
import soot.toDex.instructions.Insn21t;
import soot.toDex.instructions.Insn22b;
import soot.toDex.instructions.Insn22c;
import soot.toDex.instructions.Insn22s;
import soot.toDex.instructions.Insn22t;
import soot.toDex.instructions.Insn23x;
import soot.toDex.instructions.Insn35c;
import soot.toDex.instructions.Insn3rc;
import soot.toDex.instructions.InsnWithOffset;

// Referenced classes of package soot.toDex:
//            Register, PrimitiveType, DexPrinter, StmtVisitor, 
//            SootToDexUtils, ConstantVisitor, RegisterAllocator

public class ExprVisitor
    implements ExprSwitch
{

    public ExprVisitor(StmtVisitor stmtV, ConstantVisitor constantV, RegisterAllocator regAlloc)
    {
        this.stmtV = stmtV;
        this.constantV = constantV;
        this.regAlloc = regAlloc;
    }

    public void setDestinationReg(Register destinationReg)
    {
        this.destinationReg = destinationReg;
    }

    public void setOrigStmt(Stmt stmt)
    {
        origStmt = stmt;
    }

    public void setTargetForOffset(Stmt targetForOffset)
    {
        this.targetForOffset = targetForOffset;
    }

    public void defaultCase(Object o)
    {
        throw new Error((new StringBuilder()).append("unknown Object (").append(o.getClass()).append(") as Expression: ").append(o).toString());
    }

    public void caseDynamicInvokeExpr(DynamicInvokeExpr v)
    {
        throw new Error((new StringBuilder()).append("DynamicInvokeExpr not supported: ").append(v).toString());
    }

    public void caseSpecialInvokeExpr(SpecialInvokeExpr sie)
    {
        MethodReference method = DexPrinter.toMethodReference(sie.getMethodRef());
        List arguments = getInstanceInvokeArgumentRegs(sie);
        lastInvokeInstructionPosition = stmtV.getInstructionCount();
        if(isCallToConstructor(sie) || isCallToPrivate(sie))
            stmtV.addInsn(buildInvokeInsn("INVOKE_DIRECT", method, arguments), origStmt);
        else
        if(isCallToSuper(sie))
            stmtV.addInsn(buildInvokeInsn("INVOKE_SUPER", method, arguments), origStmt);
        else
            stmtV.addInsn(buildInvokeInsn("INVOKE_VIRTUAL", method, arguments), origStmt);
    }

    private Insn buildInvokeInsn(String invokeOpcode, MethodReference method, List argumentRegs)
    {
        int regCountForArguments = SootToDexUtils.getRealRegCount(argumentRegs);
        Insn invokeInsn;
        if(regCountForArguments <= 5)
        {
            Register paddedArray[] = pad35cRegs(argumentRegs);
            Opcode opc = Opcode.valueOf(invokeOpcode);
            invokeInsn = new Insn35c(opc, regCountForArguments, paddedArray[0], paddedArray[1], paddedArray[2], paddedArray[3], paddedArray[4], method);
        } else
        if(regCountForArguments <= 255)
        {
            Opcode opc = Opcode.valueOf((new StringBuilder()).append(invokeOpcode).append("_RANGE").toString());
            invokeInsn = new Insn3rc(opc, argumentRegs, (short)regCountForArguments, method);
        } else
        {
            throw new Error((new StringBuilder()).append("too many parameter registers for invoke-* (> 255): ").append(regCountForArguments).append(" or registers too big (> 4 bits)").toString());
        }
        stmtV.setLastReturnTypeDescriptor(method.getReturnType());
        return invokeInsn;
    }

    private boolean isCallToPrivate(SpecialInvokeExpr sie)
    {
        return sie.getMethod().isPrivate();
    }

    private boolean isCallToConstructor(SpecialInvokeExpr sie)
    {
        return sie.getMethodRef().name().equals("<init>");
    }

    private boolean isCallToSuper(SpecialInvokeExpr sie)
    {
        SootClass classWithInvokation = sie.getMethod().getDeclaringClass();
        for(SootClass currentClass = stmtV.getBelongingClass(); currentClass != null;)
        {
            currentClass = currentClass.getSuperclassUnsafe();
            if(currentClass != null && (currentClass == classWithInvokation || currentClass.isPhantom() && !currentClass.getName().equals("java.lang.Object")))
                return true;
        }

        return false;
    }

    public void caseVirtualInvokeExpr(VirtualInvokeExpr vie)
    {
        MethodReference method = DexPrinter.toMethodReference(vie.getMethodRef());
        List argumentRegs = getInstanceInvokeArgumentRegs(vie);
        lastInvokeInstructionPosition = stmtV.getInstructionCount();
        stmtV.addInsn(buildInvokeInsn("INVOKE_VIRTUAL", method, argumentRegs), origStmt);
    }

    private List getInvokeArgumentRegs(InvokeExpr ie)
    {
        constantV.setOrigStmt(origStmt);
        List argumentRegs = new ArrayList();
        Register currentReg;
        for(Iterator iterator = ie.getArgs().iterator(); iterator.hasNext(); argumentRegs.add(currentReg))
        {
            Value arg = (Value)iterator.next();
            currentReg = regAlloc.asImmediate(arg, constantV);
        }

        return argumentRegs;
    }

    private List getInstanceInvokeArgumentRegs(InstanceInvokeExpr iie)
    {
        constantV.setOrigStmt(origStmt);
        List argumentRegs = getInvokeArgumentRegs(iie);
        Local callee = (Local)iie.getBase();
        Register calleeRegister = regAlloc.asLocal(callee);
        argumentRegs.add(0, calleeRegister);
        return argumentRegs;
    }

    private Register[] pad35cRegs(List realRegs)
    {
        Register paddedArray[] = new Register[5];
        int nextReg = 0;
        for(Iterator iterator = realRegs.iterator(); iterator.hasNext();)
        {
            Register realReg = (Register)iterator.next();
            paddedArray[nextReg] = realReg;
            if(realReg.isWide())
            {
                nextReg++;
                paddedArray[nextReg] = Register.EMPTY_REGISTER;
            }
            nextReg++;
        }

        for(; nextReg < 5; nextReg++)
            paddedArray[nextReg] = Register.EMPTY_REGISTER;

        return paddedArray;
    }

    public void caseInterfaceInvokeExpr(InterfaceInvokeExpr iie)
    {
        MethodReference method = DexPrinter.toMethodReference(iie.getMethodRef());
        List arguments = getInstanceInvokeArgumentRegs(iie);
        lastInvokeInstructionPosition = stmtV.getInstructionCount();
        stmtV.addInsn(buildInvokeInsn("INVOKE_INTERFACE", method, arguments), origStmt);
    }

    public void caseStaticInvokeExpr(StaticInvokeExpr sie)
    {
        MethodReference method = DexPrinter.toMethodReference(sie.getMethodRef());
        List arguments = getInvokeArgumentRegs(sie);
        lastInvokeInstructionPosition = stmtV.getInstructionCount();
        stmtV.addInsn(buildInvokeInsn("INVOKE_STATIC", method, arguments), origStmt);
    }

    private void buildCalculatingBinaryInsn(String binaryOperation, Value firstOperand, Value secondOperand, Expr originalExpr)
    {
        constantV.setOrigStmt(origStmt);
        Register firstOpReg = regAlloc.asImmediate(firstOperand, constantV);
        if((destinationReg.getType() instanceof IntType) && (secondOperand instanceof IntConstant) && !binaryOperation.equals("SUB"))
        {
            int secondOpConstant = ((IntConstant)secondOperand).value;
            if(SootToDexUtils.fitsSigned8(secondOpConstant))
            {
                stmtV.addInsn(buildLit8BinaryInsn(binaryOperation, firstOpReg, (byte)secondOpConstant), origStmt);
                return;
            }
            if(SootToDexUtils.fitsSigned16(secondOpConstant) && !binaryOperation.equals("SHL") && !binaryOperation.equals("SHR") && !binaryOperation.equals("USHR"))
            {
                stmtV.addInsn(buildLit16BinaryInsn(binaryOperation, firstOpReg, (short)secondOpConstant), origStmt);
                return;
            }
        }
        if(!(secondOperand.getType() instanceof PrimType))
            throw new RuntimeException("Invalid value type for primitive operation");
        PrimitiveType destRegType = PrimitiveType.getByName(destinationReg.getType().toString());
        Register secondOpReg = regAlloc.asImmediate(secondOperand, constantV);
        Register orgDestReg = destinationReg;
        if(isSmallerThan(destRegType, PrimitiveType.INT))
            destinationReg = regAlloc.asTmpReg(IntType.v());
        else
        if(isBiggerThan(PrimitiveType.getByName(secondOpReg.getType().toString()), destRegType))
            destinationReg = regAlloc.asTmpReg(secondOpReg.getType());
        else
        if(isBiggerThan(PrimitiveType.getByName(firstOpReg.getType().toString()), destRegType))
            destinationReg = regAlloc.asTmpReg(firstOpReg.getType());
        if(destinationReg.getNumber() == firstOpReg.getNumber())
            stmtV.addInsn(build2AddrBinaryInsn(binaryOperation, secondOpReg), origStmt);
        else
            stmtV.addInsn(buildNormalBinaryInsn(binaryOperation, firstOpReg, secondOpReg), origStmt);
        if(orgDestReg != destinationReg)
        {
            Register tempReg = destinationReg.clone();
            destinationReg = orgDestReg.clone();
            castPrimitive(tempReg, originalExpr, destinationReg.getType());
        }
    }

    private String fixIntTypeString(String typeString)
    {
        if(typeString.equals("boolean") || typeString.equals("byte") || typeString.equals("char") || typeString.equals("short"))
            return "int";
        else
            return typeString;
    }

    private Insn build2AddrBinaryInsn(String binaryOperation, Register secondOpReg)
    {
        String localTypeString = destinationReg.getTypeString();
        localTypeString = fixIntTypeString(localTypeString);
        Opcode opc = Opcode.valueOf((new StringBuilder()).append(binaryOperation).append("_").append(localTypeString.toUpperCase()).append("_2ADDR").toString());
        return new Insn12x(opc, destinationReg, secondOpReg);
    }

    private Insn buildNormalBinaryInsn(String binaryOperation, Register firstOpReg, Register secondOpReg)
    {
        String localTypeString = firstOpReg.getTypeString();
        localTypeString = fixIntTypeString(localTypeString);
        Opcode opc = Opcode.valueOf((new StringBuilder()).append(binaryOperation).append("_").append(localTypeString.toUpperCase()).toString());
        return new Insn23x(opc, destinationReg, firstOpReg, secondOpReg);
    }

    private Insn buildLit16BinaryInsn(String binaryOperation, Register firstOpReg, short secondOpLieteral)
    {
        Opcode opc = Opcode.valueOf((new StringBuilder()).append(binaryOperation).append("_INT_LIT16").toString());
        return new Insn22s(opc, destinationReg, firstOpReg, secondOpLieteral);
    }

    private Insn buildLit8BinaryInsn(String binaryOperation, Register firstOpReg, byte secondOpLiteral)
    {
        Opcode opc = Opcode.valueOf((new StringBuilder()).append(binaryOperation).append("_INT_LIT8").toString());
        return new Insn22b(opc, destinationReg, firstOpReg, secondOpLiteral);
    }

    public void caseAddExpr(AddExpr ae)
    {
        buildCalculatingBinaryInsn("ADD", ae.getOp1(), ae.getOp2(), ae);
    }

    public void caseSubExpr(SubExpr se)
    {
        buildCalculatingBinaryInsn("SUB", se.getOp1(), se.getOp2(), se);
    }

    public void caseMulExpr(MulExpr me)
    {
        buildCalculatingBinaryInsn("MUL", me.getOp1(), me.getOp2(), me);
    }

    public void caseDivExpr(DivExpr de)
    {
        buildCalculatingBinaryInsn("DIV", de.getOp1(), de.getOp2(), de);
    }

    public void caseRemExpr(RemExpr re)
    {
        buildCalculatingBinaryInsn("REM", re.getOp1(), re.getOp2(), re);
    }

    public void caseAndExpr(AndExpr ae)
    {
        buildCalculatingBinaryInsn("AND", ae.getOp1(), ae.getOp2(), ae);
    }

    public void caseOrExpr(OrExpr oe)
    {
        buildCalculatingBinaryInsn("OR", oe.getOp1(), oe.getOp2(), oe);
    }

    public void caseXorExpr(XorExpr xe)
    {
        Value firstOperand = xe.getOp1();
        Value secondOperand = xe.getOp2();
        constantV.setOrigStmt(origStmt);
        if(secondOperand.equals(IntConstant.v(-1)) || secondOperand.equals(LongConstant.v(-1L)))
        {
            PrimitiveType destRegType = PrimitiveType.getByName(destinationReg.getType().toString());
            Register orgDestReg = destinationReg;
            if(isBiggerThan(PrimitiveType.getByName(secondOperand.getType().toString()), destRegType))
                destinationReg = regAlloc.asTmpReg(IntType.v());
            if(secondOperand.equals(IntConstant.v(-1)))
            {
                Register sourceReg = regAlloc.asImmediate(firstOperand, constantV);
                stmtV.addInsn(new Insn12x(Opcode.NOT_INT, destinationReg, sourceReg), origStmt);
            } else
            if(secondOperand.equals(LongConstant.v(-1L)))
            {
                Register sourceReg = regAlloc.asImmediate(firstOperand, constantV);
                stmtV.addInsn(new Insn12x(Opcode.NOT_LONG, destinationReg, sourceReg), origStmt);
            }
            if(orgDestReg != destinationReg)
            {
                Register tempReg = destinationReg.clone();
                destinationReg = orgDestReg.clone();
                castPrimitive(tempReg, secondOperand, destinationReg.getType());
            }
        } else
        {
            buildCalculatingBinaryInsn("XOR", firstOperand, secondOperand, xe);
        }
    }

    public void caseShlExpr(ShlExpr sle)
    {
        buildCalculatingBinaryInsn("SHL", sle.getOp1(), sle.getOp2(), sle);
    }

    public void caseShrExpr(ShrExpr sre)
    {
        buildCalculatingBinaryInsn("SHR", sre.getOp1(), sre.getOp2(), sre);
    }

    public void caseUshrExpr(UshrExpr usre)
    {
        buildCalculatingBinaryInsn("USHR", usre.getOp1(), usre.getOp2(), usre);
    }

    private Insn buildComparingBinaryInsn(String binaryOperation, Value firstOperand, Value secondOperand)
    {
        constantV.setOrigStmt(origStmt);
        Value realFirstOperand = fixNullConstant(firstOperand);
        Value realSecondOperand = fixNullConstant(secondOperand);
        Register firstOpReg = regAlloc.asImmediate(realFirstOperand, constantV);
        String opcodeName = (new StringBuilder()).append("IF_").append(binaryOperation).toString();
        boolean secondOpIsInt = realSecondOperand instanceof IntConstant;
        boolean secondOpIsZero = secondOpIsInt && ((IntConstant)realSecondOperand).value == 0;
        InsnWithOffset comparingBinaryInsn;
        if(secondOpIsZero)
        {
            Opcode opc = Opcode.valueOf(opcodeName.concat("Z"));
            comparingBinaryInsn = new Insn21t(opc, firstOpReg);
            comparingBinaryInsn.setTarget(targetForOffset);
        } else
        {
            Opcode opc = Opcode.valueOf(opcodeName);
            Register secondOpReg = regAlloc.asImmediate(realSecondOperand, constantV);
            comparingBinaryInsn = new Insn22t(opc, firstOpReg, secondOpReg);
            comparingBinaryInsn.setTarget(targetForOffset);
        }
        return comparingBinaryInsn;
    }

    private Value fixNullConstant(Value potentialNullConstant)
    {
        if(potentialNullConstant instanceof NullConstant)
            return IntConstant.v(0);
        else
            return potentialNullConstant;
    }

    public void caseEqExpr(EqExpr ee)
    {
        stmtV.addInsn(buildComparingBinaryInsn("EQ", ee.getOp1(), ee.getOp2()), origStmt);
    }

    public void caseGeExpr(GeExpr ge)
    {
        stmtV.addInsn(buildComparingBinaryInsn("GE", ge.getOp1(), ge.getOp2()), origStmt);
    }

    public void caseGtExpr(GtExpr ge)
    {
        stmtV.addInsn(buildComparingBinaryInsn("GT", ge.getOp1(), ge.getOp2()), origStmt);
    }

    public void caseLeExpr(LeExpr le)
    {
        stmtV.addInsn(buildComparingBinaryInsn("LE", le.getOp1(), le.getOp2()), origStmt);
    }

    public void caseLtExpr(LtExpr le)
    {
        stmtV.addInsn(buildComparingBinaryInsn("LT", le.getOp1(), le.getOp2()), origStmt);
    }

    public void caseNeExpr(NeExpr ne)
    {
        stmtV.addInsn(buildComparingBinaryInsn("NE", ne.getOp1(), ne.getOp2()), origStmt);
    }

    public void caseCmpExpr(CmpExpr v)
    {
        stmtV.addInsn(buildCmpInsn("CMP_LONG", v.getOp1(), v.getOp2()), origStmt);
    }

    public void caseCmpgExpr(CmpgExpr v)
    {
        stmtV.addInsn(buildCmpInsn("CMPG", v.getOp1(), v.getOp2()), origStmt);
    }

    public void caseCmplExpr(CmplExpr v)
    {
        stmtV.addInsn(buildCmpInsn("CMPL", v.getOp1(), v.getOp2()), origStmt);
    }

    private Insn buildCmpInsn(String opcodePrefix, Value firstOperand, Value secondOperand)
    {
        constantV.setOrigStmt(origStmt);
        Register firstReg = regAlloc.asImmediate(firstOperand, constantV);
        Register secondReg = regAlloc.asImmediate(secondOperand, constantV);
        Opcode opc = null;
        if(opcodePrefix.equals("CMP_LONG"))
            opc = Opcode.CMP_LONG;
        else
        if(firstReg.isFloat())
            opc = Opcode.valueOf((new StringBuilder()).append(opcodePrefix).append("_FLOAT").toString());
        else
        if(firstReg.isDouble())
            opc = Opcode.valueOf((new StringBuilder()).append(opcodePrefix).append("_DOUBLE").toString());
        else
            throw new RuntimeException((new StringBuilder()).append("unsupported type of operands for cmp* opcode: ").append(firstOperand.getType()).toString());
        return new Insn23x(opc, destinationReg, firstReg, secondReg);
    }

    public void caseLengthExpr(LengthExpr le)
    {
        Value array = le.getOp();
        constantV.setOrigStmt(origStmt);
        Register arrayReg = regAlloc.asImmediate(array, constantV);
        stmtV.addInsn(new Insn12x(Opcode.ARRAY_LENGTH, destinationReg, arrayReg), origStmt);
    }

    public void caseNegExpr(NegExpr ne)
    {
        Value source = ne.getOp();
        constantV.setOrigStmt(origStmt);
        Register sourceReg = regAlloc.asImmediate(source, constantV);
        Type type = source.getType();
        Opcode opc;
        if(type instanceof IntegerType)
            opc = Opcode.NEG_INT;
        else
        if(type instanceof FloatType)
            opc = Opcode.NEG_FLOAT;
        else
        if(type instanceof DoubleType)
            opc = Opcode.NEG_DOUBLE;
        else
        if(type instanceof LongType)
            opc = Opcode.NEG_LONG;
        else
            throw new RuntimeException((new StringBuilder()).append("unsupported value type for neg-* opcode: ").append(type).toString());
        stmtV.addInsn(new Insn12x(opc, destinationReg, sourceReg), origStmt);
    }

    public void caseInstanceOfExpr(InstanceOfExpr ioe)
    {
        Value referenceToCheck = ioe.getOp();
        constantV.setOrigStmt(origStmt);
        Register referenceToCheckReg = regAlloc.asImmediate(referenceToCheck, constantV);
        TypeReference checkType = DexPrinter.toTypeReference(ioe.getCheckType());
        stmtV.addInsn(new Insn22c(Opcode.INSTANCE_OF, destinationReg, referenceToCheckReg, checkType), origStmt);
    }

    public void caseCastExpr(CastExpr ce)
    {
        Type castType = ce.getCastType();
        Value source = ce.getOp();
        constantV.setOrigStmt(origStmt);
        Register sourceReg = regAlloc.asImmediate(source, constantV);
        if(SootToDexUtils.isObject(castType))
            castObject(sourceReg, castType);
        else
            castPrimitive(sourceReg, source, castType);
    }

    protected void castObject(Register sourceReg, Type castType)
    {
        TypeReference castTypeItem = DexPrinter.toTypeReference(castType);
        if(sourceReg.getNumber() == destinationReg.getNumber())
        {
            stmtV.addInsn(new Insn21c(Opcode.CHECK_CAST, destinationReg, castTypeItem), origStmt);
        } else
        {
            Register tmp = regAlloc.asTmpReg(sourceReg.getType());
            stmtV.addInsn(StmtVisitor.buildMoveInsn(tmp, sourceReg), origStmt);
            stmtV.addInsn(new Insn21c(Opcode.CHECK_CAST, tmp.clone(), castTypeItem), origStmt);
            stmtV.addInsn(StmtVisitor.buildMoveInsn(destinationReg, tmp.clone()), origStmt);
        }
    }

    private void castPrimitive(Register sourceReg, Value source, Type castSootType)
    {
        PrimitiveType castType = PrimitiveType.getByName(castSootType.toString());
        if(castType == PrimitiveType.INT && (source.getType() instanceof NullType))
            source = IntConstant.v(0);
        Type srcType = source.getType();
        if(srcType instanceof RefType)
            throw new RuntimeException((new StringBuilder()).append("Trying to cast reference type ").append(srcType).append(" to a primitive").toString());
        PrimitiveType sourceType = PrimitiveType.getByName(srcType.toString());
        if(castType == PrimitiveType.BOOLEAN)
        {
            castType = PrimitiveType.INT;
            sourceType = PrimitiveType.INT;
        }
        if(shouldCastFromInt(sourceType, castType))
        {
            sourceType = PrimitiveType.INT;
            Opcode opc = getCastOpc(sourceType, castType);
            stmtV.addInsn(new Insn12x(opc, destinationReg, sourceReg), origStmt);
        } else
        if(isMoveCompatible(sourceType, castType))
        {
            if(destinationReg.getNumber() != sourceReg.getNumber())
                stmtV.addInsn(StmtVisitor.buildMoveInsn(destinationReg, sourceReg), origStmt);
            else
            if(!origStmt.getBoxesPointingToThis().isEmpty())
                stmtV.addInsn(new Insn10x(Opcode.NOP), origStmt);
        } else
        if(needsCastThroughInt(sourceType, castType))
        {
            Opcode castToIntOpc = getCastOpc(sourceType, PrimitiveType.INT);
            Opcode castFromIntOpc = getCastOpc(PrimitiveType.INT, castType);
            Register tmp = regAlloc.asTmpReg(IntType.v());
            stmtV.addInsn(new Insn12x(castToIntOpc, tmp, sourceReg), origStmt);
            stmtV.addInsn(new Insn12x(castFromIntOpc, destinationReg, tmp.clone()), origStmt);
        } else
        {
            Opcode opc = getCastOpc(sourceType, castType);
            stmtV.addInsn(new Insn12x(opc, destinationReg, sourceReg), origStmt);
        }
    }

    private boolean needsCastThroughInt(PrimitiveType sourceType, PrimitiveType castType)
    {
        return isEqualOrBigger(sourceType, PrimitiveType.LONG) && !isEqualOrBigger(castType, PrimitiveType.INT);
    }

    private boolean isMoveCompatible(PrimitiveType sourceType, PrimitiveType castType)
    {
        return sourceType == castType || castType == PrimitiveType.INT && !isBiggerThan(sourceType, PrimitiveType.INT);
    }

    private boolean shouldCastFromInt(PrimitiveType sourceType, PrimitiveType castType)
    {
        return !isEqualOrBigger(sourceType, PrimitiveType.INT) && castType != PrimitiveType.INT;
    }

    private boolean isEqualOrBigger(PrimitiveType type, PrimitiveType relativeTo)
    {
        return type.compareTo(relativeTo) >= 0;
    }

    private boolean isBiggerThan(PrimitiveType type, PrimitiveType relativeTo)
    {
        return type.compareTo(relativeTo) > 0;
    }

    private boolean isSmallerThan(PrimitiveType type, PrimitiveType relativeTo)
    {
        return type.compareTo(relativeTo) < 0;
    }

    private Opcode getCastOpc(PrimitiveType sourceType, PrimitiveType castType)
    {
        Opcode opc = Opcode.valueOf((new StringBuilder()).append(sourceType.getName().toUpperCase()).append("_TO_").append(castType.getName().toUpperCase()).toString());
        if(opc == null)
            throw new RuntimeException((new StringBuilder()).append("unsupported cast from ").append(sourceType).append(" to ").append(castType).toString());
        else
            return opc;
    }

    public void caseNewArrayExpr(NewArrayExpr nae)
    {
        Value size = nae.getSize();
        constantV.setOrigStmt(origStmt);
        Register sizeReg = regAlloc.asImmediate(size, constantV);
        Type baseType = nae.getBaseType();
        int numDimensions;
        for(numDimensions = 1; baseType instanceof ArrayType; numDimensions++)
        {
            ArrayType at = (ArrayType)baseType;
            baseType = at.getElementType();
        }

        ArrayType arrayType = ArrayType.v(baseType, numDimensions);
        TypeReference arrayTypeItem = DexPrinter.toTypeReference(arrayType);
        stmtV.addInsn(new Insn22c(Opcode.NEW_ARRAY, destinationReg, sizeReg, arrayTypeItem), origStmt);
    }

    public void caseNewMultiArrayExpr(NewMultiArrayExpr nmae)
    {
        constantV.setOrigStmt(origStmt);
        if(nmae.getSizeCount() > 255)
            throw new RuntimeException((new StringBuilder()).append("number of dimensions is too high (> 255) for the filled-new-array* opcodes: ").append(nmae.getSizeCount()).toString());
        short dimensions = (short)nmae.getSizeCount();
        ArrayType arrayType = ArrayType.v(nmae.getBaseType().baseType, dimensions);
        TypeReference arrayTypeItem = DexPrinter.toTypeReference(arrayType);
        List dimensionSizeRegs = new ArrayList();
        for(int i = 0; i < dimensions; i++)
        {
            Value currentDimensionSize = nmae.getSize(i);
            Register currentReg = regAlloc.asImmediate(currentDimensionSize, constantV);
            dimensionSizeRegs.add(currentReg);
        }

        if(dimensions <= 5)
        {
            Register paddedRegs[] = pad35cRegs(dimensionSizeRegs);
            stmtV.addInsn(new Insn35c(Opcode.FILLED_NEW_ARRAY, dimensions, paddedRegs[0], paddedRegs[1], paddedRegs[2], paddedRegs[3], paddedRegs[4], arrayTypeItem), null);
        } else
        {
            stmtV.addInsn(new Insn3rc(Opcode.FILLED_NEW_ARRAY_RANGE, dimensionSizeRegs, dimensions, arrayTypeItem), null);
        }
        stmtV.addInsn(new Insn11x(Opcode.MOVE_RESULT_OBJECT, destinationReg), origStmt);
    }

    public void caseNewExpr(NewExpr ne)
    {
        TypeReference baseType = DexPrinter.toTypeReference(ne.getBaseType());
        stmtV.addInsn(new Insn21c(Opcode.NEW_INSTANCE, destinationReg, baseType), origStmt);
    }

    public int getLastInvokeInstructionPosition()
    {
        return lastInvokeInstructionPosition;
    }

    protected StmtVisitor stmtV;
    protected ConstantVisitor constantV;
    protected RegisterAllocator regAlloc;
    protected Register destinationReg;
    protected Stmt targetForOffset;
    protected Stmt origStmt;
    private int lastInvokeInstructionPosition;
}
