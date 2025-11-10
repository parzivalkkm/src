// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionOffsetMap.java

package org.jf.dexlib2.util;

import java.util.Arrays;
import java.util.List;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.util.ExceptionWithContext;

public class InstructionOffsetMap
{
    public static class InvalidInstructionIndex extends ExceptionWithContext
    {

        public int getInstructionIndex()
        {
            return instructionIndex;
        }

        private final int instructionIndex;

        public InvalidInstructionIndex(int instructionIndex)
        {
            super("Instruction index out of bounds: %d", new Object[] {
                Integer.valueOf(instructionIndex)
            });
            this.instructionIndex = instructionIndex;
        }
    }

    public static class InvalidInstructionOffset extends ExceptionWithContext
    {

        public int getInstructionOffset()
        {
            return instructionOffset;
        }

        private final int instructionOffset;

        public InvalidInstructionOffset(int instructionOffset)
        {
            super("No instruction at offset %d", new Object[] {
                Integer.valueOf(instructionOffset)
            });
            this.instructionOffset = instructionOffset;
        }
    }


    public InstructionOffsetMap(List instructions)
    {
        instructionCodeOffsets = new int[instructions.size()];
        int codeOffset = 0;
        for(int i = 0; i < instructions.size(); i++)
        {
            instructionCodeOffsets[i] = codeOffset;
            codeOffset += ((Instruction)instructions.get(i)).getCodeUnits();
        }

    }

    public int getInstructionIndexAtCodeOffset(int codeOffset)
    {
        return getInstructionIndexAtCodeOffset(codeOffset, true);
    }

    public int getInstructionIndexAtCodeOffset(int codeOffset, boolean exact)
    {
        int index = Arrays.binarySearch(instructionCodeOffsets, codeOffset);
        if(index < 0)
        {
            if(exact)
                throw new InvalidInstructionOffset(codeOffset);
            else
                return ~index - 1;
        } else
        {
            return index;
        }
    }

    public int getInstructionCodeOffset(int index)
    {
        if(index < 0 || index >= instructionCodeOffsets.length)
            throw new InvalidInstructionIndex(index);
        else
            return instructionCodeOffsets[index];
    }

    private final int instructionCodeOffsets[];
}
