// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_branch.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            Instruction, ByteCode, cp_info

abstract class Instruction_branch extends Instruction
{

    public Instruction_branch(byte c)
    {
        super(c);
        branches = true;
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("[label_").append(Integer.toString(target.label)).append("]").toString();
    }

    public void offsetToPointer(ByteCode bc)
    {
        target = bc.locateInst(arg_i + label);
        if(target == null)
        {
            logger.warn("can't locate target of instruction");
            logger.debug((new StringBuilder()).append(" which should be at byte address ").append(label + arg_i).toString());
        } else
        {
            target.labelled = true;
        }
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[2];
        i[0] = target;
        i[1] = next;
        return i;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("\t").append(target.label).toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/Instruction_branch);
    public int arg_i;
    public Instruction target;

}
