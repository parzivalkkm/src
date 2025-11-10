// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Label.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Frame, MethodVisitor, ByteVector, Edge

public class Label
{

    public Label()
    {
    }

    public int getOffset()
    {
        if((flags & 4) == 0)
            throw new IllegalStateException("Label offset position has not been resolved yet");
        else
            return bytecodeOffset;
    }

    final Label getCanonicalInstance()
    {
        return frame != null ? frame.owner : this;
    }

    final void addLineNumber(int lineNumber)
    {
        if(this.lineNumber == 0)
        {
            this.lineNumber = (short)lineNumber;
        } else
        {
            if(otherLineNumbers == null)
                otherLineNumbers = new int[4];
            int otherLineNumberIndex = ++otherLineNumbers[0];
            if(otherLineNumberIndex >= otherLineNumbers.length)
            {
                int newLineNumbers[] = new int[otherLineNumbers.length + 4];
                System.arraycopy(otherLineNumbers, 0, newLineNumbers, 0, otherLineNumbers.length);
                otherLineNumbers = newLineNumbers;
            }
            otherLineNumbers[otherLineNumberIndex] = lineNumber;
        }
    }

    final void accept(MethodVisitor methodVisitor, boolean visitLineNumbers)
    {
        methodVisitor.visitLabel(this);
        if(visitLineNumbers && lineNumber != 0)
        {
            methodVisitor.visitLineNumber(lineNumber & 0xffff, this);
            if(otherLineNumbers != null)
            {
                for(int i = 1; i <= otherLineNumbers[0]; i++)
                    methodVisitor.visitLineNumber(otherLineNumbers[i], this);

            }
        }
    }

    final void put(ByteVector code, int sourceInsnBytecodeOffset, boolean wideReference)
    {
        if((flags & 4) == 0)
        {
            if(wideReference)
            {
                addForwardReference(sourceInsnBytecodeOffset, 0x20000000, code.length);
                code.putInt(-1);
            } else
            {
                addForwardReference(sourceInsnBytecodeOffset, 0x10000000, code.length);
                code.putShort(-1);
            }
        } else
        if(wideReference)
            code.putInt(bytecodeOffset - sourceInsnBytecodeOffset);
        else
            code.putShort(bytecodeOffset - sourceInsnBytecodeOffset);
    }

    private void addForwardReference(int sourceInsnBytecodeOffset, int referenceType, int referenceHandle)
    {
        if(forwardReferences == null)
            forwardReferences = new int[6];
        int lastElementIndex = forwardReferences[0];
        if(lastElementIndex + 2 >= forwardReferences.length)
        {
            int newValues[] = new int[forwardReferences.length + 6];
            System.arraycopy(forwardReferences, 0, newValues, 0, forwardReferences.length);
            forwardReferences = newValues;
        }
        forwardReferences[++lastElementIndex] = sourceInsnBytecodeOffset;
        forwardReferences[++lastElementIndex] = referenceType | referenceHandle;
        forwardReferences[0] = lastElementIndex;
    }

    final boolean resolve(byte code[], int bytecodeOffset)
    {
        flags |= 4;
        this.bytecodeOffset = bytecodeOffset;
        if(forwardReferences == null)
            return false;
        boolean hasAsmInstructions = false;
        for(int i = forwardReferences[0]; i > 0; i -= 2)
        {
            int sourceInsnBytecodeOffset = forwardReferences[i - 1];
            int reference = forwardReferences[i];
            int relativeOffset = bytecodeOffset - sourceInsnBytecodeOffset;
            int handle = reference & 0xfffffff;
            if((reference & 0xf0000000) == 0x10000000)
            {
                if(relativeOffset < -32768 || relativeOffset > 32767)
                {
                    int opcode = code[sourceInsnBytecodeOffset] & 0xff;
                    if(opcode < 198)
                        code[sourceInsnBytecodeOffset] = (byte)(opcode + 49);
                    else
                        code[sourceInsnBytecodeOffset] = (byte)(opcode + 20);
                    hasAsmInstructions = true;
                }
                code[handle++] = (byte)(relativeOffset >>> 8);
                code[handle] = (byte)relativeOffset;
            } else
            {
                code[handle++] = (byte)(relativeOffset >>> 24);
                code[handle++] = (byte)(relativeOffset >>> 16);
                code[handle++] = (byte)(relativeOffset >>> 8);
                code[handle] = (byte)relativeOffset;
            }
        }

        return hasAsmInstructions;
    }

    final void markSubroutine(short subroutineId)
    {
        Label listOfBlocksToProcess = this;
        listOfBlocksToProcess.nextListElement = EMPTY_LIST;
        do
        {
            if(listOfBlocksToProcess == EMPTY_LIST)
                break;
            Label basicBlock = listOfBlocksToProcess;
            listOfBlocksToProcess = listOfBlocksToProcess.nextListElement;
            basicBlock.nextListElement = null;
            if(basicBlock.subroutineId == 0)
            {
                basicBlock.subroutineId = subroutineId;
                listOfBlocksToProcess = basicBlock.pushSuccessors(listOfBlocksToProcess);
            }
        } while(true);
    }

    final void addSubroutineRetSuccessors(Label subroutineCaller)
    {
        Label listOfProcessedBlocks = EMPTY_LIST;
        Label listOfBlocksToProcess = this;
        listOfBlocksToProcess.nextListElement = EMPTY_LIST;
        Label basicBlock;
        for(; listOfBlocksToProcess != EMPTY_LIST; listOfBlocksToProcess = basicBlock.pushSuccessors(listOfBlocksToProcess))
        {
            basicBlock = listOfBlocksToProcess;
            listOfBlocksToProcess = basicBlock.nextListElement;
            basicBlock.nextListElement = listOfProcessedBlocks;
            listOfProcessedBlocks = basicBlock;
            if((basicBlock.flags & 0x40) != 0 && basicBlock.subroutineId != subroutineCaller.subroutineId)
                basicBlock.outgoingEdges = new Edge(basicBlock.outputStackSize, subroutineCaller.outgoingEdges.successor, basicBlock.outgoingEdges);
        }

        Label newListOfProcessedBlocks;
        for(; listOfProcessedBlocks != EMPTY_LIST; listOfProcessedBlocks = newListOfProcessedBlocks)
        {
            newListOfProcessedBlocks = listOfProcessedBlocks.nextListElement;
            listOfProcessedBlocks.nextListElement = null;
        }

    }

    private Label pushSuccessors(Label listOfLabelsToProcess)
    {
        Label newListOfLabelsToProcess = listOfLabelsToProcess;
        for(Edge outgoingEdge = outgoingEdges; outgoingEdge != null; outgoingEdge = outgoingEdge.nextEdge)
        {
            boolean isJsrTarget = (flags & 0x10) != 0 && outgoingEdge == outgoingEdges.nextEdge;
            if(!isJsrTarget && outgoingEdge.successor.nextListElement == null)
            {
                outgoingEdge.successor.nextListElement = newListOfLabelsToProcess;
                newListOfLabelsToProcess = outgoingEdge.successor;
            }
        }

        return newListOfLabelsToProcess;
    }

    public String toString()
    {
        return (new StringBuilder()).append("L").append(System.identityHashCode(this)).toString();
    }

    static final int FLAG_DEBUG_ONLY = 1;
    static final int FLAG_JUMP_TARGET = 2;
    static final int FLAG_RESOLVED = 4;
    static final int FLAG_REACHABLE = 8;
    static final int FLAG_SUBROUTINE_CALLER = 16;
    static final int FLAG_SUBROUTINE_START = 32;
    static final int FLAG_SUBROUTINE_END = 64;
    static final int LINE_NUMBERS_CAPACITY_INCREMENT = 4;
    static final int FORWARD_REFERENCES_CAPACITY_INCREMENT = 6;
    static final int FORWARD_REFERENCE_TYPE_MASK = 0xf0000000;
    static final int FORWARD_REFERENCE_TYPE_SHORT = 0x10000000;
    static final int FORWARD_REFERENCE_TYPE_WIDE = 0x20000000;
    static final int FORWARD_REFERENCE_HANDLE_MASK = 0xfffffff;
    static final Label EMPTY_LIST = new Label();
    public Object info;
    short flags;
    private short lineNumber;
    private int otherLineNumbers[];
    int bytecodeOffset;
    private int forwardReferences[];
    short inputStackSize;
    short outputStackSize;
    short outputStackMax;
    short subroutineId;
    Frame frame;
    Label nextBasicBlock;
    Edge outgoingEdges;
    Label nextListElement;

}
