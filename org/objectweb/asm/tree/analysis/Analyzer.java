// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Analyzer.java

package org.objectweb.asm.tree.analysis;

import java.util.*;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            AnalyzerException, Frame, Subroutine, Interpreter, 
//            Value

public class Analyzer
    implements Opcodes
{

    public Analyzer(Interpreter interpreter)
    {
        this.interpreter = interpreter;
    }

    public Frame[] analyze(String owner, MethodNode method)
        throws AnalyzerException
    {
        if((method.access & 0x500) != 0)
        {
            frames = new Frame[0];
            return frames;
        }
        insnList = method.instructions;
        insnListSize = insnList.size();
        handlers = new List[insnListSize];
        frames = new Frame[insnListSize];
        subroutines = new Subroutine[insnListSize];
        inInstructionsToProcess = new boolean[insnListSize];
        instructionsToProcess = new int[insnListSize];
        numInstructionsToProcess = 0;
        for(int i = 0; i < method.tryCatchBlocks.size(); i++)
        {
            TryCatchBlockNode tryCatchBlock = (TryCatchBlockNode)method.tryCatchBlocks.get(i);
            int startIndex = insnList.indexOf(tryCatchBlock.start);
            int endIndex = insnList.indexOf(tryCatchBlock.end);
            for(int j = startIndex; j < endIndex; j++)
            {
                List insnHandlers = handlers[j];
                if(insnHandlers == null)
                {
                    insnHandlers = new ArrayList();
                    handlers[j] = insnHandlers;
                }
                insnHandlers.add(tryCatchBlock);
            }

        }

        findSubroutines(method.maxLocals);
        Frame currentFrame = computeInitialFrame(owner, method);
        merge(0, currentFrame, null);
        init(owner, method);
        while(numInstructionsToProcess > 0) 
        {
            int insnIndex = instructionsToProcess[--numInstructionsToProcess];
            Frame oldFrame = frames[insnIndex];
            Subroutine subroutine = subroutines[insnIndex];
            inInstructionsToProcess[insnIndex] = false;
            AbstractInsnNode insnNode = null;
            try
            {
                insnNode = method.instructions.get(insnIndex);
                int insnOpcode = insnNode.getOpcode();
                int insnType = insnNode.getType();
                if(insnType == 8 || insnType == 15 || insnType == 14)
                {
                    merge(insnIndex + 1, oldFrame, subroutine);
                    newControlFlowEdge(insnIndex, insnIndex + 1);
                } else
                {
                    currentFrame.init(oldFrame).execute(insnNode, interpreter);
                    subroutine = subroutine != null ? new Subroutine(subroutine) : null;
                    if(insnNode instanceof JumpInsnNode)
                    {
                        JumpInsnNode jumpInsn = (JumpInsnNode)insnNode;
                        if(insnOpcode != 167 && insnOpcode != 168)
                        {
                            currentFrame.initJumpTarget(insnOpcode, null);
                            merge(insnIndex + 1, currentFrame, subroutine);
                            newControlFlowEdge(insnIndex, insnIndex + 1);
                        }
                        int jumpInsnIndex = insnList.indexOf(jumpInsn.label);
                        currentFrame.initJumpTarget(insnOpcode, jumpInsn.label);
                        if(insnOpcode == 168)
                            merge(jumpInsnIndex, currentFrame, new Subroutine(jumpInsn.label, method.maxLocals, jumpInsn));
                        else
                            merge(jumpInsnIndex, currentFrame, subroutine);
                        newControlFlowEdge(insnIndex, jumpInsnIndex);
                    } else
                    if(insnNode instanceof LookupSwitchInsnNode)
                    {
                        LookupSwitchInsnNode lookupSwitchInsn = (LookupSwitchInsnNode)insnNode;
                        int targetInsnIndex = insnList.indexOf(lookupSwitchInsn.dflt);
                        currentFrame.initJumpTarget(insnOpcode, lookupSwitchInsn.dflt);
                        merge(targetInsnIndex, currentFrame, subroutine);
                        newControlFlowEdge(insnIndex, targetInsnIndex);
                        for(int i = 0; i < lookupSwitchInsn.labels.size(); i++)
                        {
                            LabelNode label = (LabelNode)lookupSwitchInsn.labels.get(i);
                            targetInsnIndex = insnList.indexOf(label);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            merge(targetInsnIndex, currentFrame, subroutine);
                            newControlFlowEdge(insnIndex, targetInsnIndex);
                        }

                    } else
                    if(insnNode instanceof TableSwitchInsnNode)
                    {
                        TableSwitchInsnNode tableSwitchInsn = (TableSwitchInsnNode)insnNode;
                        int targetInsnIndex = insnList.indexOf(tableSwitchInsn.dflt);
                        currentFrame.initJumpTarget(insnOpcode, tableSwitchInsn.dflt);
                        merge(targetInsnIndex, currentFrame, subroutine);
                        newControlFlowEdge(insnIndex, targetInsnIndex);
                        for(int i = 0; i < tableSwitchInsn.labels.size(); i++)
                        {
                            LabelNode label = (LabelNode)tableSwitchInsn.labels.get(i);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            targetInsnIndex = insnList.indexOf(label);
                            merge(targetInsnIndex, currentFrame, subroutine);
                            newControlFlowEdge(insnIndex, targetInsnIndex);
                        }

                    } else
                    if(insnOpcode == 169)
                    {
                        if(subroutine == null)
                            throw new AnalyzerException(insnNode, "RET instruction outside of a subroutine");
                        for(int i = 0; i < subroutine.callers.size(); i++)
                        {
                            JumpInsnNode caller = (JumpInsnNode)subroutine.callers.get(i);
                            int jsrInsnIndex = insnList.indexOf(caller);
                            if(frames[jsrInsnIndex] != null)
                            {
                                merge(jsrInsnIndex + 1, frames[jsrInsnIndex], currentFrame, subroutines[jsrInsnIndex], subroutine.localsUsed);
                                newControlFlowEdge(insnIndex, jsrInsnIndex + 1);
                            }
                        }

                    } else
                    if(insnOpcode != 191 && (insnOpcode < 172 || insnOpcode > 177))
                    {
                        if(subroutine != null)
                            if(insnNode instanceof VarInsnNode)
                            {
                                int varIndex = ((VarInsnNode)insnNode).var;
                                subroutine.localsUsed[varIndex] = true;
                                if(insnOpcode == 22 || insnOpcode == 24 || insnOpcode == 55 || insnOpcode == 57)
                                    subroutine.localsUsed[varIndex + 1] = true;
                            } else
                            if(insnNode instanceof IincInsnNode)
                            {
                                int varIndex = ((IincInsnNode)insnNode).var;
                                subroutine.localsUsed[varIndex] = true;
                            }
                        merge(insnIndex + 1, currentFrame, subroutine);
                        newControlFlowEdge(insnIndex, insnIndex + 1);
                    }
                }
                List insnHandlers = handlers[insnIndex];
                if(insnHandlers != null)
                {
                    Iterator iterator = insnHandlers.iterator();
                    while(iterator.hasNext()) 
                    {
                        TryCatchBlockNode tryCatchBlock = (TryCatchBlockNode)iterator.next();
                        Type catchType;
                        if(tryCatchBlock.type == null)
                            catchType = Type.getObjectType("java/lang/Throwable");
                        else
                            catchType = Type.getObjectType(tryCatchBlock.type);
                        if(newControlFlowExceptionEdge(insnIndex, tryCatchBlock))
                        {
                            Frame handler = newFrame(oldFrame);
                            handler.clearStack();
                            handler.push(interpreter.newExceptionValue(tryCatchBlock, handler, catchType));
                            merge(insnList.indexOf(tryCatchBlock.handler), handler, subroutine);
                        }
                    }
                }
            }
            catch(AnalyzerException e)
            {
                throw new AnalyzerException(e.node, (new StringBuilder()).append("Error at instruction ").append(insnIndex).append(": ").append(e.getMessage()).toString(), e);
            }
            catch(RuntimeException e)
            {
                throw new AnalyzerException(insnNode, (new StringBuilder()).append("Error at instruction ").append(insnIndex).append(": ").append(e.getMessage()).toString(), e);
            }
        }
        return frames;
    }

    public Frame[] analyzeAndComputeMaxs(String owner, MethodNode method)
        throws AnalyzerException
    {
        method.maxLocals = computeMaxLocals(method);
        method.maxStack = -1;
        analyze(owner, method);
        method.maxStack = computeMaxStack(frames);
        return frames;
    }

    private static int computeMaxLocals(MethodNode method)
    {
        int maxLocals = Type.getArgumentsAndReturnSizes(method.desc) >> 2;
        if((method.access & 8) != 0)
            maxLocals--;
        java.util.ListIterator listiterator = method.instructions.iterator();
        do
        {
            if(!listiterator.hasNext())
                break;
            AbstractInsnNode insnNode = (AbstractInsnNode)listiterator.next();
            if(insnNode instanceof VarInsnNode)
            {
                int local = ((VarInsnNode)insnNode).var;
                int size = insnNode.getOpcode() != 22 && insnNode.getOpcode() != 24 && insnNode.getOpcode() != 55 && insnNode.getOpcode() != 57 ? 1 : 2;
                maxLocals = Math.max(maxLocals, local + size);
            } else
            if(insnNode instanceof IincInsnNode)
            {
                int local = ((IincInsnNode)insnNode).var;
                maxLocals = Math.max(maxLocals, local + 1);
            }
        } while(true);
        return maxLocals;
    }

    private static int computeMaxStack(Frame frames[])
    {
        int maxStack = 0;
        Frame aframe[] = frames;
        int j = aframe.length;
        for(int k = 0; k < j; k++)
        {
            Frame frame = aframe[k];
            if(frame == null)
                continue;
            int stackSize = 0;
            for(int i = 0; i < frame.getStackSize(); i++)
                stackSize += frame.getStack(i).getSize();

            maxStack = Math.max(maxStack, stackSize);
        }

        return maxStack;
    }

    private void findSubroutines(int maxLocals)
        throws AnalyzerException
    {
        Subroutine main = new Subroutine(null, maxLocals, null);
        List jsrInsns = new ArrayList();
        findSubroutine(0, main, jsrInsns);
        Map jsrSubroutines = new HashMap();
        while(!jsrInsns.isEmpty()) 
        {
            JumpInsnNode jsrInsn = (JumpInsnNode)jsrInsns.remove(0);
            Subroutine subroutine = (Subroutine)jsrSubroutines.get(jsrInsn.label);
            if(subroutine == null)
            {
                subroutine = new Subroutine(jsrInsn.label, maxLocals, jsrInsn);
                jsrSubroutines.put(jsrInsn.label, subroutine);
                findSubroutine(insnList.indexOf(jsrInsn.label), subroutine, jsrInsns);
            } else
            {
                subroutine.callers.add(jsrInsn);
            }
        }
        for(int i = 0; i < insnListSize; i++)
            if(subroutines[i] != null && subroutines[i].start == null)
                subroutines[i] = null;

    }

    private void findSubroutine(int insnIndex, Subroutine subroutine, List jsrInsns)
        throws AnalyzerException
    {
        ArrayList instructionIndicesToProcess = new ArrayList();
        instructionIndicesToProcess.add(Integer.valueOf(insnIndex));
label0:
        do
        {
            int currentInsnIndex;
            do
            {
                if(instructionIndicesToProcess.isEmpty())
                    break label0;
                currentInsnIndex = ((Integer)instructionIndicesToProcess.remove(instructionIndicesToProcess.size() - 1)).intValue();
                if(currentInsnIndex < 0 || currentInsnIndex >= insnListSize)
                    throw new AnalyzerException(null, "Execution can fall off the end of the code");
            } while(subroutines[currentInsnIndex] != null);
            subroutines[currentInsnIndex] = new Subroutine(subroutine);
            AbstractInsnNode currentInsn = insnList.get(currentInsnIndex);
            if(currentInsn instanceof JumpInsnNode)
            {
                if(currentInsn.getOpcode() == 168)
                {
                    jsrInsns.add(currentInsn);
                } else
                {
                    JumpInsnNode jumpInsn = (JumpInsnNode)currentInsn;
                    instructionIndicesToProcess.add(Integer.valueOf(insnList.indexOf(jumpInsn.label)));
                }
            } else
            if(currentInsn instanceof TableSwitchInsnNode)
            {
                TableSwitchInsnNode tableSwitchInsn = (TableSwitchInsnNode)currentInsn;
                findSubroutine(insnList.indexOf(tableSwitchInsn.dflt), subroutine, jsrInsns);
                for(int i = tableSwitchInsn.labels.size() - 1; i >= 0; i--)
                {
                    LabelNode labelNode = (LabelNode)tableSwitchInsn.labels.get(i);
                    instructionIndicesToProcess.add(Integer.valueOf(insnList.indexOf(labelNode)));
                }

            } else
            if(currentInsn instanceof LookupSwitchInsnNode)
            {
                LookupSwitchInsnNode lookupSwitchInsn = (LookupSwitchInsnNode)currentInsn;
                findSubroutine(insnList.indexOf(lookupSwitchInsn.dflt), subroutine, jsrInsns);
                for(int i = lookupSwitchInsn.labels.size() - 1; i >= 0; i--)
                {
                    LabelNode labelNode = (LabelNode)lookupSwitchInsn.labels.get(i);
                    instructionIndicesToProcess.add(Integer.valueOf(insnList.indexOf(labelNode)));
                }

            }
            List insnHandlers = handlers[currentInsnIndex];
            if(insnHandlers != null)
            {
                TryCatchBlockNode tryCatchBlock;
                for(Iterator iterator = insnHandlers.iterator(); iterator.hasNext(); instructionIndicesToProcess.add(Integer.valueOf(insnList.indexOf(tryCatchBlock.handler))))
                    tryCatchBlock = (TryCatchBlockNode)iterator.next();

            }
            switch(currentInsn.getOpcode())
            {
            case 168: 
            case 178: 
            case 179: 
            case 180: 
            case 181: 
            case 182: 
            case 183: 
            case 184: 
            case 185: 
            case 186: 
            case 187: 
            case 188: 
            case 189: 
            case 190: 
            default:
                instructionIndicesToProcess.add(Integer.valueOf(currentInsnIndex + 1));
                break;

            case 167: 
            case 169: 
            case 170: 
            case 171: 
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            case 177: 
            case 191: 
                break;
            }
        } while(true);
    }

    private Frame computeInitialFrame(String owner, MethodNode method)
    {
        Frame frame = newFrame(method.maxLocals, method.maxStack);
        int currentLocal = 0;
        boolean isInstanceMethod = (method.access & 8) == 0;
        if(isInstanceMethod)
        {
            Type ownerType = Type.getObjectType(owner);
            frame.setLocal(currentLocal, interpreter.newParameterValue(isInstanceMethod, currentLocal, ownerType));
            currentLocal++;
        }
        Type argumentTypes[] = Type.getArgumentTypes(method.desc);
        Type atype[] = argumentTypes;
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            frame.setLocal(currentLocal, interpreter.newParameterValue(isInstanceMethod, currentLocal, argumentType));
            currentLocal++;
            if(argumentType.getSize() == 2)
            {
                frame.setLocal(currentLocal, interpreter.newEmptyValue(currentLocal));
                currentLocal++;
            }
        }

        for(; currentLocal < method.maxLocals; currentLocal++)
            frame.setLocal(currentLocal, interpreter.newEmptyValue(currentLocal));

        frame.setReturn(interpreter.newReturnTypeValue(Type.getReturnType(method.desc)));
        return frame;
    }

    public Frame[] getFrames()
    {
        return frames;
    }

    public List getHandlers(int insnIndex)
    {
        return handlers[insnIndex];
    }

    protected void init(String s, MethodNode methodnode)
        throws AnalyzerException
    {
    }

    protected Frame newFrame(int numLocals, int numStack)
    {
        return new Frame(numLocals, numStack);
    }

    protected Frame newFrame(Frame frame)
    {
        return new Frame(frame);
    }

    protected void newControlFlowEdge(int i, int j)
    {
    }

    protected boolean newControlFlowExceptionEdge(int insnIndex, int successorIndex)
    {
        return true;
    }

    protected boolean newControlFlowExceptionEdge(int insnIndex, TryCatchBlockNode tryCatchBlock)
    {
        return newControlFlowExceptionEdge(insnIndex, insnList.indexOf(tryCatchBlock.handler));
    }

    private void merge(int insnIndex, Frame frame, Subroutine subroutine)
        throws AnalyzerException
    {
        Frame oldFrame = frames[insnIndex];
        boolean changed;
        if(oldFrame == null)
        {
            frames[insnIndex] = newFrame(frame);
            changed = true;
        } else
        {
            changed = oldFrame.merge(frame, interpreter);
        }
        Subroutine oldSubroutine = subroutines[insnIndex];
        if(oldSubroutine == null)
        {
            if(subroutine != null)
            {
                subroutines[insnIndex] = new Subroutine(subroutine);
                changed = true;
            }
        } else
        if(subroutine != null)
            changed |= oldSubroutine.merge(subroutine);
        if(changed && !inInstructionsToProcess[insnIndex])
        {
            inInstructionsToProcess[insnIndex] = true;
            instructionsToProcess[numInstructionsToProcess++] = insnIndex;
        }
    }

    private void merge(int insnIndex, Frame frameBeforeJsr, Frame frameAfterRet, Subroutine subroutineBeforeJsr, boolean localsUsed[])
        throws AnalyzerException
    {
        frameAfterRet.merge(frameBeforeJsr, localsUsed);
        Frame oldFrame = frames[insnIndex];
        boolean changed;
        if(oldFrame == null)
        {
            frames[insnIndex] = newFrame(frameAfterRet);
            changed = true;
        } else
        {
            changed = oldFrame.merge(frameAfterRet, interpreter);
        }
        Subroutine oldSubroutine = subroutines[insnIndex];
        if(oldSubroutine != null && subroutineBeforeJsr != null)
            changed |= oldSubroutine.merge(subroutineBeforeJsr);
        if(changed && !inInstructionsToProcess[insnIndex])
        {
            inInstructionsToProcess[insnIndex] = true;
            instructionsToProcess[numInstructionsToProcess++] = insnIndex;
        }
    }

    private final Interpreter interpreter;
    private InsnList insnList;
    private int insnListSize;
    private List handlers[];
    private Frame frames[];
    private Subroutine subroutines[];
    private boolean inInstructionsToProcess[];
    private int instructionsToProcess[];
    private int numInstructionsToProcess;
}
