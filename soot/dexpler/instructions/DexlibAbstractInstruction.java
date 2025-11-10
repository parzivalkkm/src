// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexlibAbstractInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.*;
import soot.Unit;
import soot.dexpler.DexBody;
import soot.options.Options;
import soot.tagkit.*;

public abstract class DexlibAbstractInstruction
{

    public Instruction getInstruction()
    {
        return instruction;
    }

    public abstract void jimplify(DexBody dexbody);

    int movesRegister(int register)
    {
        return -1;
    }

    int movesToRegister(int register)
    {
        return -1;
    }

    boolean overridesRegister(int register)
    {
        return false;
    }

    boolean isUsedAsFloatingPoint(DexBody body, int register)
    {
        return false;
    }

    public Set introducedTypes()
    {
        return Collections.emptySet();
    }

    public DexlibAbstractInstruction(Instruction instruction, int codeAddress)
    {
        lineNumber = -1;
        this.instruction = instruction;
        this.codeAddress = codeAddress;
    }

    public int getLineNumber()
    {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber)
    {
        this.lineNumber = lineNumber;
    }

    protected void addTags(Host host)
    {
        Options options = Options.v();
        if(options.keep_line_number() && lineNumber != -1)
        {
            host.addTag(new LineNumberTag(lineNumber));
            host.addTag(new SourceLineNumberTag(lineNumber));
        }
        if(options.keep_offset())
            host.addTag(new BytecodeOffsetTag(codeAddress));
    }

    public Unit getUnit()
    {
        return unit;
    }

    protected void setUnit(Unit u)
    {
        unit = u;
    }

    protected List getUsedRegistersNums(RegisterRangeInstruction instruction)
    {
        List regs = new ArrayList();
        int start = instruction.getStartRegister();
        for(int i = start; i < start + instruction.getRegisterCount(); i++)
            regs.add(Integer.valueOf(i));

        return regs;
    }

    protected List getUsedRegistersNums(FiveRegisterInstruction instruction)
    {
        int regCount = instruction.getRegisterCount();
        int regs[] = {
            instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG()
        };
        List l = new ArrayList();
        for(int i = 0; i < Math.min(regCount, regs.length); i++)
            l.add(Integer.valueOf(regs[i]));

        return l;
    }

    protected int lineNumber;
    protected final Instruction instruction;
    protected final int codeAddress;
    protected Unit unit;
}
