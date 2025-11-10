// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegisterAssigner.java

package soot.toDex;

import java.util.*;
import org.jf.dexlib2.Opcode;
import soot.toDex.instructions.AddressInsn;
import soot.toDex.instructions.Insn;
import soot.toDex.instructions.Insn11n;
import soot.toDex.instructions.Insn21s;
import soot.toDex.instructions.Insn23x;
import soot.toDex.instructions.TwoRegInsn;

// Referenced classes of package soot.toDex:
//            Register, LocalRegisterAssignmentInformation, RegisterAllocator, StmtVisitor, 
//            SootToDexUtils

class RegisterAssigner
{
    private class InstructionIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return insnsIterator.hasNext();
        }

        public Insn next()
        {
            return (Insn)insnsIterator.next();
        }

        public Insn previous()
        {
            return (Insn)insnsIterator.previous();
        }

        public void remove()
        {
            insnsIterator.remove();
        }

        public void add(Insn element, Insn forOriginal, Register newRegister)
        {
            LocalRegisterAssignmentInformation originalRegisterLocal = (LocalRegisterAssignmentInformation)insnRegisterMap.get(forOriginal);
            if(originalRegisterLocal != null)
                if(newRegister != null)
                    insnRegisterMap.put(element, LocalRegisterAssignmentInformation.v(newRegister, ((LocalRegisterAssignmentInformation)insnRegisterMap.get(forOriginal)).getLocal()));
                else
                    insnRegisterMap.put(element, originalRegisterLocal);
            if(insnStmtMap.containsKey(forOriginal))
                insnStmtMap.put(element, insnStmtMap.get(forOriginal));
            insnsIterator.add(element);
        }

        public void set(Insn element, Insn forOriginal)
        {
            LocalRegisterAssignmentInformation originalRegisterLocal = (LocalRegisterAssignmentInformation)insnRegisterMap.get(forOriginal);
            if(originalRegisterLocal != null)
            {
                insnRegisterMap.put(element, originalRegisterLocal);
                insnRegisterMap.remove(forOriginal);
            }
            if(insnStmtMap.containsKey(forOriginal))
            {
                insnStmtMap.put(element, insnStmtMap.get(forOriginal));
                insnStmtMap.remove(forOriginal);
            }
            insnsIterator.set(element);
        }

        public volatile Object next()
        {
            return next();
        }

        private final ListIterator insnsIterator;
        private final Map insnStmtMap;
        private final Map insnRegisterMap;
        final RegisterAssigner this$0;

        public InstructionIterator(List insns, Map insnStmtMap, Map insnRegisterMap)
        {
            this$0 = RegisterAssigner.this;
            super();
            this.insnStmtMap = insnStmtMap;
            insnsIterator = insns.listIterator();
            this.insnRegisterMap = insnRegisterMap;
        }
    }


    public RegisterAssigner(RegisterAllocator regAlloc)
    {
        this.regAlloc = regAlloc;
    }

    public List finishRegs(List insns, Map insnsStmtMap, Map instructionRegisterMap, List parameterInstructionsList)
    {
        renumParamRegsToHigh(insns, parameterInstructionsList);
        reserveRegisters(insns, insnsStmtMap, parameterInstructionsList);
        InstructionIterator insnIter = new InstructionIterator(insns, insnsStmtMap, instructionRegisterMap);
        do
        {
            if(!insnIter.hasNext())
                break;
            Insn oldInsn = insnIter.next();
            if(oldInsn.hasIncompatibleRegs())
            {
                Insn fittingInsn = findFittingInsn(oldInsn);
                if(fittingInsn != null)
                    insnIter.set(fittingInsn, oldInsn);
                else
                    fixIncompatRegs(oldInsn, insnIter);
            }
        } while(true);
        return insns;
    }

    private void renumParamRegsToHigh(List insns, List parameterInstructionsList)
    {
        int regCount = regAlloc.getRegCount();
        int paramRegCount = regAlloc.getParamRegCount();
        if(paramRegCount == 0 || paramRegCount == regCount)
            return;
        for(Iterator iterator = insns.iterator(); iterator.hasNext();)
        {
            Insn insn = (Insn)iterator.next();
            Iterator iterator2 = insn.getRegs().iterator();
            while(iterator2.hasNext()) 
            {
                Register r = (Register)iterator2.next();
                renumParamRegToHigh(r, regCount, paramRegCount);
            }
        }

        LocalRegisterAssignmentInformation parameter;
        for(Iterator iterator1 = parameterInstructionsList.iterator(); iterator1.hasNext(); renumParamRegToHigh(parameter.getRegister(), regCount, paramRegCount))
            parameter = (LocalRegisterAssignmentInformation)iterator1.next();

    }

    private void renumParamRegToHigh(Register r, int regCount, int paramRegCount)
    {
        int oldNum = r.getNumber();
        if(oldNum >= paramRegCount)
        {
            int newNormalRegNum = oldNum - paramRegCount;
            r.setNumber(newNormalRegNum);
        } else
        {
            int newParamRegNum = (oldNum + regCount) - paramRegCount;
            r.setNumber(newParamRegNum);
        }
    }

    private void reserveRegisters(List insns, Map insnsStmtMap, List parameterInstructionsList)
    {
        int reservedRegs = 0;
        do
        {
            int regsNeeded = getRegsNeeded(reservedRegs, insns, insnsStmtMap);
            int regsToReserve = regsNeeded - reservedRegs;
            if(regsToReserve > 0)
            {
                regAlloc.increaseRegCount(regsToReserve);
                Insn insn;
                for(Iterator iterator = insns.iterator(); iterator.hasNext(); shiftRegs(insn, regsToReserve))
                    insn = (Insn)iterator.next();

                Register r;
                for(Iterator iterator1 = parameterInstructionsList.iterator(); iterator1.hasNext(); r.setNumber(r.getNumber() + regsToReserve))
                {
                    LocalRegisterAssignmentInformation info = (LocalRegisterAssignmentInformation)iterator1.next();
                    r = info.getRegister();
                }

                reservedRegs += regsToReserve;
            } else
            {
                return;
            }
        } while(true);
    }

    private int getRegsNeeded(int regsAlreadyReserved, List insns, Map insnsStmtMap)
    {
        int regsNeeded = regsAlreadyReserved;
        for(int i = 0; i < insns.size(); i++)
        {
            Insn insn = (Insn)insns.get(i);
            if(insn instanceof AddressInsn)
                continue;
            Insn fittingInsn = findFittingInsn(insn);
            if(fittingInsn != null)
            {
                insns.set(i, fittingInsn);
                insnsStmtMap.put(fittingInsn, insnsStmtMap.get(insn));
                insnsStmtMap.remove(insn);
                continue;
            }
            int newRegsNeeded = insn.getMinimumRegsNeeded();
            if(newRegsNeeded > regsNeeded)
                regsNeeded = newRegsNeeded;
        }

        return regsNeeded;
    }

    private void shiftRegs(Insn insn, int shiftAmount)
    {
        Register r;
        for(Iterator iterator = insn.getRegs().iterator(); iterator.hasNext(); r.setNumber(r.getNumber() + shiftAmount))
            r = (Register)iterator.next();

    }

    private void fixIncompatRegs(Insn insn, InstructionIterator allInsns)
    {
        List regs = insn.getRegs();
        BitSet incompatRegs = insn.getIncompatibleRegs();
        Register resultReg = (Register)regs.get(0);
        boolean hasResultReg = insn.getOpcode().setsRegister() || insn.getOpcode().setsWideRegister();
        boolean isResultRegIncompat = incompatRegs.get(0);
        if(hasResultReg && isResultRegIncompat && !insn.getOpcode().name.endsWith("/2addr") && !insn.getOpcode().name.equals("check-cast"))
            incompatRegs.clear(0);
        if(incompatRegs.cardinality() > 0)
            addMovesForIncompatRegs(insn, allInsns, regs, incompatRegs);
        if(hasResultReg && isResultRegIncompat)
        {
            Register resultRegClone = resultReg.clone();
            addMoveForIncompatResultReg(allInsns, resultRegClone, resultReg, insn);
        }
    }

    private void addMoveForIncompatResultReg(InstructionIterator insns, Register destReg, Register origResultReg, Insn curInsn)
    {
        if(destReg.getNumber() == 0)
        {
            return;
        } else
        {
            origResultReg.setNumber(0);
            Register sourceReg = new Register(destReg.getType(), 0);
            Insn extraMove = StmtVisitor.buildMoveInsn(destReg, sourceReg);
            insns.add(extraMove, curInsn, destReg);
            return;
        }
    }

    private void addMovesForIncompatRegs(Insn curInsn, InstructionIterator insns, List regs, BitSet incompatRegs)
    {
        Register newRegister = null;
        Register resultReg = (Register)regs.get(0);
        boolean hasResultReg = curInsn.getOpcode().setsRegister() || curInsn.getOpcode().setsWideRegister();
        Insn moveResultInsn = null;
        insns.previous();
        int nextNewDestination = 0;
        for(int regIdx = 0; regIdx < regs.size(); regIdx++)
        {
            if(!incompatRegs.get(regIdx))
                continue;
            Register incompatReg = (Register)regs.get(regIdx);
            if(incompatReg.isEmptyReg())
                continue;
            Register source = incompatReg.clone();
            Register destination = new Register(source.getType(), nextNewDestination);
            nextNewDestination += SootToDexUtils.getDexWords(source.getType());
            if(source.getNumber() == destination.getNumber())
                continue;
            Insn extraMove = StmtVisitor.buildMoveInsn(destination, source);
            insns.add(extraMove, curInsn, null);
            incompatReg.setNumber(destination.getNumber());
            if(hasResultReg && regIdx == resultReg.getNumber())
            {
                moveResultInsn = StmtVisitor.buildMoveInsn(source, destination);
                newRegister = destination;
            }
        }

        insns.next();
        if(moveResultInsn != null)
            insns.add(moveResultInsn, curInsn, newRegister);
    }

    private Insn findFittingInsn(Insn insn)
    {
        if(!insn.hasIncompatibleRegs())
            return null;
        Opcode opc = insn.getOpcode();
        if((insn instanceof Insn11n) && opc.equals(Opcode.CONST_4))
        {
            Insn11n unfittingInsn = (Insn11n)insn;
            if(unfittingInsn.getRegA().fitsShort())
                return new Insn21s(Opcode.CONST_16, unfittingInsn.getRegA(), unfittingInsn.getLitB());
        } else
        if((insn instanceof TwoRegInsn) && opc.name.endsWith("_2ADDR"))
        {
            Register regA = ((TwoRegInsn)insn).getRegA();
            Register regB = ((TwoRegInsn)insn).getRegB();
            if(regA.fitsShort() && regB.fitsShort())
            {
                int oldOpcLength = opc.name.length();
                String newOpcName = opc.name.substring(0, oldOpcLength - 6);
                Opcode newOpc = Opcode.valueOf(newOpcName);
                Register regAClone = regA.clone();
                return new Insn23x(newOpc, regA, regAClone, regB);
            }
        } else
        if((insn instanceof TwoRegInsn) && SootToDexUtils.isNormalMove(opc))
        {
            Register regA = ((TwoRegInsn)insn).getRegA();
            Register regB = ((TwoRegInsn)insn).getRegB();
            if(regA.getNumber() != regB.getNumber())
                return StmtVisitor.buildMoveInsn(regA, regB);
        }
        return null;
    }

    private RegisterAllocator regAlloc;
}
