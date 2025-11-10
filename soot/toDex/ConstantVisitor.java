// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantVisitor.java

package soot.toDex;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.immutable.reference.ImmutableStringReference;
import org.jf.dexlib2.immutable.reference.ImmutableTypeReference;
import soot.jimple.*;
import soot.toDex.instructions.Insn;
import soot.toDex.instructions.Insn11n;
import soot.toDex.instructions.Insn21c;
import soot.toDex.instructions.Insn21s;
import soot.toDex.instructions.Insn31i;
import soot.toDex.instructions.Insn51l;

// Referenced classes of package soot.toDex:
//            StmtVisitor, SootToDexUtils, Register

public class ConstantVisitor extends AbstractConstantSwitch
{

    public ConstantVisitor(StmtVisitor stmtV)
    {
        this.stmtV = stmtV;
    }

    public void setDestination(Register destinationReg)
    {
        this.destinationReg = destinationReg;
    }

    public void setOrigStmt(Stmt stmt)
    {
        origStmt = stmt;
    }

    public void defaultCase(Object o)
    {
        throw new Error((new StringBuilder()).append("unknown Object (").append(o.getClass()).append(") as Constant: ").append(o).toString());
    }

    public void caseStringConstant(StringConstant s)
    {
        org.jf.dexlib2.iface.reference.StringReference ref = new ImmutableStringReference(s.value);
        stmtV.addInsn(new Insn21c(Opcode.CONST_STRING, destinationReg, ref), origStmt);
    }

    public void caseClassConstant(ClassConstant c)
    {
        org.jf.dexlib2.iface.reference.TypeReference referencedClass = new ImmutableTypeReference(c.getValue());
        stmtV.addInsn(new Insn21c(Opcode.CONST_CLASS, destinationReg, referencedClass), origStmt);
    }

    public void caseLongConstant(LongConstant l)
    {
        long constant = l.value;
        stmtV.addInsn(buildConstWideInsn(constant), origStmt);
    }

    private Insn buildConstWideInsn(long literal)
    {
        if(SootToDexUtils.fitsSigned16(literal))
            return new Insn21s(Opcode.CONST_WIDE_16, destinationReg, (short)(int)literal);
        if(SootToDexUtils.fitsSigned32(literal))
            return new Insn31i(Opcode.CONST_WIDE_32, destinationReg, (int)literal);
        else
            return new Insn51l(Opcode.CONST_WIDE, destinationReg, literal);
    }

    public void caseDoubleConstant(DoubleConstant d)
    {
        long longBits = Double.doubleToLongBits(d.value);
        stmtV.addInsn(buildConstWideInsn(longBits), origStmt);
    }

    public void caseFloatConstant(FloatConstant f)
    {
        int intBits = Float.floatToIntBits(f.value);
        stmtV.addInsn(buildConstInsn(intBits), origStmt);
    }

    private Insn buildConstInsn(int literal)
    {
        if(SootToDexUtils.fitsSigned4(literal))
            return new Insn11n(Opcode.CONST_4, destinationReg, (byte)literal);
        if(SootToDexUtils.fitsSigned16(literal))
            return new Insn21s(Opcode.CONST_16, destinationReg, (short)literal);
        else
            return new Insn31i(Opcode.CONST, destinationReg, literal);
    }

    public void caseIntConstant(IntConstant i)
    {
        stmtV.addInsn(buildConstInsn(i.value), origStmt);
    }

    public void caseNullConstant(NullConstant v)
    {
        stmtV.addInsn(buildConstInsn(0), origStmt);
    }

    private StmtVisitor stmtV;
    private Register destinationReg;
    private Stmt origStmt;
}
