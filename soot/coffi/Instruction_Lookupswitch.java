// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Lookupswitch.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            Instruction, ByteCode, cp_info

class Instruction_Lookupswitch extends Instruction
{

    public Instruction_Lookupswitch()
    {
        super((byte)-85);
        name = "lookupswitch";
        branches = true;
    }

    public String toString(cp_info constant_pool[])
    {
        String args = (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("(").append(Integer.toString(pad)).append(")").toString();
        args = (new StringBuilder()).append(args).append(" ").append(Integer.toString(default_inst.label)).toString();
        args = (new StringBuilder()).append(args).append(" ").append(Integer.toString(npairs)).append(": ").toString();
        for(int i = 0; i < npairs; i++)
            args = (new StringBuilder()).append(args).append("case ").append(Integer.toString(match_offsets[i * 2])).append(": label_").append(Integer.toString(match_insts[i].label)).toString();

        return args;
    }

    public int parse(byte bc[], int index)
    {
        int i = index % 4;
        if(i != 0)
            pad = (byte)(4 - i);
        else
            pad = 0;
        index += pad;
        default_offset = getInt(bc, index);
        index += 4;
        npairs = getInt(bc, index);
        index += 4;
        if(npairs > 0)
        {
            match_offsets = new int[npairs * 2];
            int j = 0;
            do
            {
                match_offsets[j] = getInt(bc, index);
                j++;
                index += 4;
                match_offsets[j] = getInt(bc, index);
                index += 4;
            } while(++j < npairs * 2);
        }
        return index;
    }

    public int nextOffset(int curr)
    {
        int siz = 0;
        int i = (curr + 1) % 4;
        if(i != 0)
            siz = 4 - i;
        return curr + siz + 9 + npairs * 8;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        for(int i = 0; i < pad; i++)
            bc[index++] = 0;

        if(default_inst != null)
            index = intToBytes(default_inst.label - label, bc, index);
        else
            index = intToBytes(default_offset, bc, index);
        index = intToBytes(npairs, bc, index);
        for(int i = 0; i < npairs; i++)
        {
            index = intToBytes(match_offsets[i * 2], bc, index);
            if(match_insts[i] != null)
                index = intToBytes(match_insts[i].label - label, bc, index);
            else
                index = intToBytes(match_offsets[i * 2 + 1], bc, index);
        }

        return index;
    }

    public void offsetToPointer(ByteCode bc)
    {
        default_inst = bc.locateInst(default_offset + label);
        if(default_inst == null)
        {
            logger.warn("can't locate target of instruction");
            logger.debug((new StringBuilder()).append(" which should be at byte address ").append(label + default_offset).toString());
        } else
        {
            default_inst.labelled = true;
        }
        if(npairs > 0)
        {
            match_insts = new Instruction[npairs];
            for(int i = 0; i < npairs; i++)
            {
                match_insts[i] = bc.locateInst(match_offsets[i * 2 + 1] + label);
                if(match_insts[i] == null)
                {
                    logger.warn("can't locate target of instruction");
                    logger.debug((new StringBuilder()).append(" which should be at byte address ").append(label + match_offsets[i * 2 + 1]).toString());
                } else
                {
                    match_insts[i].labelled = true;
                }
            }

        }
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[npairs + 1];
        i[0] = default_inst;
        for(int j = 1; j < npairs + 1; j++)
            i[j] = match_insts[j - 1];

        return i;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/Instruction_Lookupswitch);
    public byte pad;
    public int default_offset;
    public int npairs;
    public int match_offsets[];
    public Instruction default_inst;
    public Instruction match_insts[];

}
