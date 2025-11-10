// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckFrameAnalyzer.java

package org.objectweb.asm.util;

import java.util.*;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

class CheckFrameAnalyzer extends Analyzer
{

    CheckFrameAnalyzer(Interpreter interpreter)
    {
        super(interpreter);
        this.interpreter = interpreter;
    }

    protected void init(String owner, MethodNode method)
        throws AnalyzerException
    {
        insnList = method.instructions;
        currentLocals = Type.getArgumentsAndReturnSizes(method.desc) >> 2;
        Frame frames[] = getFrames();
        Frame currentFrame = frames[0];
        expandFrames(owner, method, currentFrame);
        int insnIndex = 0;
        do
        {
            if(insnIndex >= insnList.size())
                break;
            Frame oldFrame = frames[insnIndex];
            AbstractInsnNode insnNode = null;
            try
            {
                insnNode = method.instructions.get(insnIndex);
                int insnOpcode = insnNode.getOpcode();
                int insnType = insnNode.getType();
                if(insnType == 8 || insnType == 15 || insnType == 14)
                {
                    checkFrame(insnIndex + 1, oldFrame, false);
                } else
                {
                    currentFrame.init(oldFrame).execute(insnNode, interpreter);
                    if(insnNode instanceof JumpInsnNode)
                    {
                        if(insnOpcode == 168)
                            throw new AnalyzerException(insnNode, "JSR instructions are unsupported");
                        JumpInsnNode jumpInsn = (JumpInsnNode)insnNode;
                        int targetInsnIndex = insnList.indexOf(jumpInsn.label);
                        checkFrame(targetInsnIndex, currentFrame, true);
                        if(insnOpcode == 167)
                            endControlFlow(insnIndex);
                        else
                            checkFrame(insnIndex + 1, currentFrame, false);
                    } else
                    if(insnNode instanceof LookupSwitchInsnNode)
                    {
                        LookupSwitchInsnNode lookupSwitchInsn = (LookupSwitchInsnNode)insnNode;
                        int targetInsnIndex = insnList.indexOf(lookupSwitchInsn.dflt);
                        checkFrame(targetInsnIndex, currentFrame, true);
                        for(int i = 0; i < lookupSwitchInsn.labels.size(); i++)
                        {
                            LabelNode label = (LabelNode)lookupSwitchInsn.labels.get(i);
                            targetInsnIndex = insnList.indexOf(label);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            checkFrame(targetInsnIndex, currentFrame, true);
                        }

                        endControlFlow(insnIndex);
                    } else
                    if(insnNode instanceof TableSwitchInsnNode)
                    {
                        TableSwitchInsnNode tableSwitchInsn = (TableSwitchInsnNode)insnNode;
                        int targetInsnIndex = insnList.indexOf(tableSwitchInsn.dflt);
                        currentFrame.initJumpTarget(insnOpcode, tableSwitchInsn.dflt);
                        checkFrame(targetInsnIndex, currentFrame, true);
                        newControlFlowEdge(insnIndex, targetInsnIndex);
                        for(int i = 0; i < tableSwitchInsn.labels.size(); i++)
                        {
                            LabelNode label = (LabelNode)tableSwitchInsn.labels.get(i);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            targetInsnIndex = insnList.indexOf(label);
                            checkFrame(targetInsnIndex, currentFrame, true);
                        }

                        endControlFlow(insnIndex);
                    } else
                    {
                        if(insnOpcode == 169)
                            throw new AnalyzerException(insnNode, "RET instructions are unsupported");
                        if(insnOpcode != 191 && (insnOpcode < 172 || insnOpcode > 177))
                            checkFrame(insnIndex + 1, currentFrame, false);
                        else
                            endControlFlow(insnIndex);
                    }
                }
                List insnHandlers = getHandlers(insnIndex);
                if(insnHandlers != null)
                {
                    TryCatchBlockNode tryCatchBlock;
                    Frame handler;
                    for(Iterator iterator = insnHandlers.iterator(); iterator.hasNext(); checkFrame(insnList.indexOf(tryCatchBlock.handler), handler, true))
                    {
                        tryCatchBlock = (TryCatchBlockNode)iterator.next();
                        Type catchType;
                        if(tryCatchBlock.type == null)
                            catchType = Type.getObjectType("java/lang/Throwable");
                        else
                            catchType = Type.getObjectType(tryCatchBlock.type);
                        handler = newFrame(oldFrame);
                        handler.clearStack();
                        handler.push(interpreter.newExceptionValue(tryCatchBlock, handler, catchType));
                    }

                }
                if(!hasNextJvmInsnOrFrame(insnIndex))
                    break;
            }
            catch(AnalyzerException e)
            {
                throw new AnalyzerException(e.node, (new StringBuilder()).append("Error at instruction ").append(insnIndex).append(": ").append(e.getMessage()).toString(), e);
            }
            catch(RuntimeException e)
            {
                throw new AnalyzerException(insnNode, (new StringBuilder()).append("Error at instruction ").append(insnIndex).append(": ").append(e.getMessage()).toString(), e);
            }
            insnIndex++;
        } while(true);
    }

    private void expandFrames(String owner, MethodNode method, Frame initialFrame)
        throws AnalyzerException
    {
        int lastJvmOrFrameInsnIndex = -1;
        Frame currentFrame = initialFrame;
        int currentInsnIndex = 0;
        for(java.util.ListIterator listiterator = method.instructions.iterator(); listiterator.hasNext();)
        {
            AbstractInsnNode insnNode = (AbstractInsnNode)listiterator.next();
            if(insnNode instanceof FrameNode)
            {
                try
                {
                    currentFrame = expandFrame(owner, currentFrame, (FrameNode)insnNode);
                }
                catch(AnalyzerException e)
                {
                    throw new AnalyzerException(e.node, (new StringBuilder()).append("Error at instruction ").append(currentInsnIndex).append(": ").append(e.getMessage()).toString(), e);
                }
                for(int index = lastJvmOrFrameInsnIndex + 1; index <= currentInsnIndex; index++)
                    getFrames()[index] = currentFrame;

            }
            if(isJvmInsnNode(insnNode) || (insnNode instanceof FrameNode))
                lastJvmOrFrameInsnIndex = currentInsnIndex;
            currentInsnIndex++;
        }

    }

    private Frame expandFrame(String owner, Frame previousFrame, FrameNode frameNode)
        throws AnalyzerException
    {
        Frame frame = newFrame(previousFrame);
        List locals = frameNode.local != null ? frameNode.local : Collections.emptyList();
        int currentLocal = currentLocals;
label0:
        switch(frameNode.type)
        {
        case 3: // '\003'
        case 4: // '\004'
            break;

        case -1: 
        case 0: // '\0'
            currentLocal = 0;
            // fall through

        case 1: // '\001'
            Iterator iterator = locals.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object type = iterator.next();
                Value value = newFrameValue(owner, frameNode, type);
                if(currentLocal + value.getSize() > frame.getLocals())
                    throw new AnalyzerException(frameNode, "Cannot append more locals than maxLocals");
                frame.setLocal(currentLocal++, value);
                if(value.getSize() == 2)
                    frame.setLocal(currentLocal++, interpreter.newValue(null));
            } while(true);
            break;

        case 2: // '\002'
            Iterator iterator1 = locals.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                Object unusedType = iterator1.next();
                if(currentLocal <= 0)
                    throw new AnalyzerException(frameNode, "Cannot chop more locals than defined");
                if(currentLocal > 1 && frame.getLocal(currentLocal - 2).getSize() == 2)
                    currentLocal -= 2;
                else
                    currentLocal--;
            } while(true);

        default:
            throw new AnalyzerException(frameNode, (new StringBuilder()).append("Illegal frame type ").append(frameNode.type).toString());
        }
        currentLocals = currentLocal;
        for(; currentLocal < frame.getLocals(); frame.setLocal(currentLocal++, interpreter.newValue(null)));
        List stack = frameNode.stack != null ? frameNode.stack : Collections.emptyList();
        frame.clearStack();
        Object type;
        for(Iterator iterator2 = stack.iterator(); iterator2.hasNext(); frame.push(newFrameValue(owner, frameNode, type)))
            type = iterator2.next();

        return frame;
    }

    private Value newFrameValue(String owner, FrameNode frameNode, Object type)
        throws AnalyzerException
    {
        if(type == Opcodes.TOP)
            return interpreter.newValue(null);
        if(type == Opcodes.INTEGER)
            return interpreter.newValue(Type.INT_TYPE);
        if(type == Opcodes.FLOAT)
            return interpreter.newValue(Type.FLOAT_TYPE);
        if(type == Opcodes.LONG)
            return interpreter.newValue(Type.LONG_TYPE);
        if(type == Opcodes.DOUBLE)
            return interpreter.newValue(Type.DOUBLE_TYPE);
        if(type == Opcodes.NULL)
            return interpreter.newOperation(new InsnNode(1));
        if(type == Opcodes.UNINITIALIZED_THIS)
            return interpreter.newValue(Type.getObjectType(owner));
        if(type instanceof String)
            return interpreter.newValue(Type.getObjectType((String)type));
        if(type instanceof LabelNode)
        {
            AbstractInsnNode referencedNode;
            for(referencedNode = (LabelNode)type; referencedNode != null && !isJvmInsnNode(referencedNode); referencedNode = referencedNode.getNext());
            if(referencedNode == null || referencedNode.getOpcode() != 187)
                throw new AnalyzerException(frameNode, "LabelNode does not designate a NEW instruction");
            else
                return interpreter.newValue(Type.getObjectType(((TypeInsnNode)referencedNode).desc));
        } else
        {
            throw new AnalyzerException(frameNode, (new StringBuilder()).append("Illegal stack map frame value ").append(type).toString());
        }
    }

    private void checkFrame(int insnIndex, Frame frame, boolean requireFrame)
        throws AnalyzerException
    {
        Frame oldFrame = getFrames()[insnIndex];
        if(oldFrame == null)
        {
            if(requireFrame)
                throw new AnalyzerException(null, (new StringBuilder()).append("Expected stack map frame at instruction ").append(insnIndex).toString());
            getFrames()[insnIndex] = newFrame(frame);
        } else
        {
            String error = checkMerge(frame, oldFrame);
            if(error != null)
                throw new AnalyzerException(null, (new StringBuilder()).append("Stack map frame incompatible with frame at instruction ").append(insnIndex).append(" (").append(error).append(")").toString());
        }
    }

    private String checkMerge(Frame srcFrame, Frame dstFrame)
    {
        int numLocals = srcFrame.getLocals();
        if(numLocals != dstFrame.getLocals())
            throw new AssertionError();
        for(int i = 0; i < numLocals; i++)
        {
            Value v = interpreter.merge(srcFrame.getLocal(i), dstFrame.getLocal(i));
            if(!v.equals(dstFrame.getLocal(i)))
                return (new StringBuilder()).append("incompatible types at local ").append(i).append(": ").append(srcFrame.getLocal(i)).append(" and ").append(dstFrame.getLocal(i)).toString();
        }

        int numStack = srcFrame.getStackSize();
        if(numStack != dstFrame.getStackSize())
            return "incompatible stack heights";
        for(int i = 0; i < numStack; i++)
        {
            Value v = interpreter.merge(srcFrame.getStack(i), dstFrame.getStack(i));
            if(!v.equals(dstFrame.getStack(i)))
                return (new StringBuilder()).append("incompatible types at stack item ").append(i).append(": ").append(srcFrame.getStack(i)).append(" and ").append(dstFrame.getStack(i)).toString();
        }

        return null;
    }

    private void endControlFlow(int insnIndex)
        throws AnalyzerException
    {
        if(hasNextJvmInsnOrFrame(insnIndex) && getFrames()[insnIndex + 1] == null)
            throw new AnalyzerException(null, (new StringBuilder()).append("Expected stack map frame at instruction ").append(insnIndex + 1).toString());
        else
            return;
    }

    private boolean hasNextJvmInsnOrFrame(int insnIndex)
    {
        for(AbstractInsnNode insn = insnList.get(insnIndex).getNext(); insn != null; insn = insn.getNext())
            if(isJvmInsnNode(insn) || (insn instanceof FrameNode))
                return true;

        return false;
    }

    private static boolean isJvmInsnNode(AbstractInsnNode insnNode)
    {
        return insnNode.getOpcode() >= 0;
    }

    private final Interpreter interpreter;
    private InsnList insnList;
    private int currentLocals;
}
