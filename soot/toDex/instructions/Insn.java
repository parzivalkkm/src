// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Insn.java

package soot.toDex.instructions;

import java.util.BitSet;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.BuilderInstruction;
import soot.toDex.LabelAssigner;

public interface Insn
    extends Cloneable
{

    public abstract Opcode getOpcode();

    public abstract List getRegs();

    public abstract BitSet getIncompatibleRegs();

    public abstract boolean hasIncompatibleRegs();

    public abstract int getMinimumRegsNeeded();

    public abstract BuilderInstruction getRealInsn(LabelAssigner labelassigner);

    public abstract int getSize();
}
