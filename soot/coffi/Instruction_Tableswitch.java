// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Tableswitch.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            Instruction, ByteCode, cp_info

class Instruction_Tableswitch extends Instruction
{

    public Instruction_Tableswitch()
    {
        super((byte)-86);
        name = "tableswitch";
        branches = true;
    }

    public String toString(cp_info constant_pool[])
    {
        String args = (new StringBuilder()).append(super.toString(constant_pool)).append(" ").append("(").append(Integer.toString(pad)).append(")").toString();
        args = (new StringBuilder()).append(args).append(" ").append("label_").append(Integer.toString(default_inst.label)).toString();
        args = (new StringBuilder()).append(args).append(" ").append(Integer.toString(low)).toString();
        args = (new StringBuilder()).append(args).append(" ").append(Integer.toString(high)).append(": ").toString();
        for(int i = 0; i < (high - low) + 1; i++)
            args = (new StringBuilder()).append(args).append(" ").append("label_").append(Integer.toString(jump_insts[i].label)).toString();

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
        low = getInt(bc, index);
        index += 4;
        high = getInt(bc, index);
        index += 4;
        i = (high - low) + 1;
        if(i > 0)
        {
            jump_offsets = new int[i];
            int j = 0;
            do
            {
                jump_offsets[j] = getInt(bc, index);
                index += 4;
            } while(++j < i);
        }
        return index;
    }

    public int nextOffset(int curr)
    {
        int siz = 0;
        int i = (curr + 1) % 4;
        if(i != 0)
            siz = 4 - i;
        return curr + siz + 13 + ((high - low) + 1) * 4;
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
        index = intToBytes(low, bc, index);
        index = intToBytes(high, bc, index);
        for(int i = 0; i <= high - low; i++)
            if(jump_insts[i] != null)
                index = intToBytes(jump_insts[i].label - label, bc, index);
            else
                index = intToBytes(jump_offsets[i], bc, index);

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
        if((high - low) + 1 > 0)
        {
            jump_insts = new Instruction[(high - low) + 1];
            for(int i = 0; i < (high - low) + 1; i++)
            {
                jump_insts[i] = bc.locateInst(jump_offsets[i] + label);
                if(jump_insts[i] == null)
                {
                    logger.warn("can't locate target of instruction");
                    logger.debug((new StringBuilder()).append(" which should be at byte address ").append(label + jump_offsets[i]).toString());
                } else
                {
                    jump_insts[i].labelled = true;
                }
            }

        }
    }

    public Instruction[] branchpoints(Instruction next)
    {
        Instruction i[] = new Instruction[(high - low) + 2];
        i[0] = default_inst;
        for(int j = 1; j < (high - low) + 2; j++)
            i[j] = jump_insts[j - 1];

        return i;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/Instruction_Tableswitch);
    public byte pad;
    public int default_offset;
    public int low;
    public int high;
    public int jump_offsets[];
    public Instruction default_inst;
    public Instruction jump_insts[];

}
