// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JSRInlinerAdapter.java

package org.objectweb.asm.commons;

import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

public class JSRInlinerAdapter extends MethodNode
    implements Opcodes
{
    private class Instantiation extends AbstractMap
    {

        Instantiation findOwner(int insnIndex)
        {
            if(!subroutineInsns.get(insnIndex))
                return null;
            if(!sharedSubroutineInsns.get(insnIndex))
                return this;
            Instantiation owner = this;
            for(Instantiation instantiation = parent; instantiation != null; instantiation = instantiation.parent)
                if(instantiation.subroutineInsns.get(insnIndex))
                    owner = instantiation;

            return owner;
        }

        LabelNode getClonedLabelForJumpInsn(LabelNode labelNode)
        {
            return (LabelNode)findOwner(instructions.indexOf(labelNode)).clonedLabels.get(labelNode);
        }

        LabelNode getClonedLabel(LabelNode labelNode)
        {
            return (LabelNode)clonedLabels.get(labelNode);
        }

        public Set entrySet()
        {
            throw new UnsupportedOperationException();
        }

        public LabelNode get(Object key)
        {
            return getClonedLabelForJumpInsn((LabelNode)key);
        }

        public boolean equals(Object other)
        {
            throw new UnsupportedOperationException();
        }

        public int hashCode()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object get(Object obj)
        {
            return get(obj);
        }

        final Instantiation parent;
        final BitSet subroutineInsns;
        final Map clonedLabels = new HashMap();
        final LabelNode returnLabel;
        final JSRInlinerAdapter this$0;

        Instantiation(Instantiation parent, BitSet subroutineInsns)
        {
            this$0 = JSRInlinerAdapter.this;
            super();
            for(Instantiation instantiation = parent; instantiation != null; instantiation = instantiation.parent)
                if(instantiation.subroutineInsns == subroutineInsns)
                    throw new IllegalArgumentException((new StringBuilder()).append("Recursive invocation of ").append(subroutineInsns).toString());

            this.parent = parent;
            this.subroutineInsns = subroutineInsns;
            returnLabel = parent != null ? new LabelNode() : null;
            LabelNode clonedLabelNode = null;
            for(int insnIndex = 0; insnIndex < instructions.size(); insnIndex++)
            {
                AbstractInsnNode insnNode = instructions.get(insnIndex);
                if(insnNode.getType() == 8)
                {
                    LabelNode labelNode = (LabelNode)insnNode;
                    if(clonedLabelNode == null)
                        clonedLabelNode = new LabelNode();
                    clonedLabels.put(labelNode, clonedLabelNode);
                    continue;
                }
                if(findOwner(insnIndex) == this)
                    clonedLabelNode = null;
            }

        }
    }


    public JSRInlinerAdapter(MethodVisitor methodVisitor, int access, String name, String descriptor, String signature, String exceptions[])
    {
        this(0x90000, methodVisitor, access, name, descriptor, signature, exceptions);
        if(getClass() != org/objectweb/asm/commons/JSRInlinerAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected JSRInlinerAdapter(int api, MethodVisitor methodVisitor, int access, String name, String descriptor, String signature, String exceptions[])
    {
        super(api, access, name, descriptor, signature, exceptions);
        mainSubroutineInsns = new BitSet();
        subroutinesInsns = new HashMap();
        sharedSubroutineInsns = new BitSet();
        mv = methodVisitor;
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        super.visitJumpInsn(opcode, label);
        LabelNode labelNode = ((JumpInsnNode)instructions.getLast()).label;
        if(opcode == 168 && !subroutinesInsns.containsKey(labelNode))
            subroutinesInsns.put(labelNode, new BitSet());
    }

    public void visitEnd()
    {
        if(!subroutinesInsns.isEmpty())
        {
            findSubroutinesInsns();
            emitCode();
        }
        if(mv != null)
            accept(mv);
    }

    private void findSubroutinesInsns()
    {
        BitSet visitedInsns = new BitSet();
        findSubroutineInsns(0, mainSubroutineInsns, visitedInsns);
        LabelNode jsrLabelNode;
        BitSet subroutineInsns;
        for(Iterator iterator = subroutinesInsns.entrySet().iterator(); iterator.hasNext(); findSubroutineInsns(instructions.indexOf(jsrLabelNode), subroutineInsns, visitedInsns))
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            jsrLabelNode = (LabelNode)entry.getKey();
            subroutineInsns = (BitSet)entry.getValue();
        }

    }

    private void findSubroutineInsns(int startInsnIndex, BitSet subroutineInsns, BitSet visitedInsns)
    {
        findReachableInsns(startInsnIndex, subroutineInsns, visitedInsns);
        boolean applicableHandlerFound;
        do
        {
            applicableHandlerFound = false;
            Iterator iterator = tryCatchBlocks.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode)iterator.next();
                int handlerIndex = instructions.indexOf(tryCatchBlockNode.handler);
                if(!subroutineInsns.get(handlerIndex))
                {
                    int startIndex = instructions.indexOf(tryCatchBlockNode.start);
                    int endIndex = instructions.indexOf(tryCatchBlockNode.end);
                    int firstSubroutineInsnAfterTryCatchStart = subroutineInsns.nextSetBit(startIndex);
                    if(firstSubroutineInsnAfterTryCatchStart >= startIndex && firstSubroutineInsnAfterTryCatchStart < endIndex)
                    {
                        findReachableInsns(handlerIndex, subroutineInsns, visitedInsns);
                        applicableHandlerFound = true;
                    }
                }
            } while(true);
        } while(applicableHandlerFound);
    }

    private void findReachableInsns(int insnIndex, BitSet subroutineInsns, BitSet visitedInsns)
    {
        int currentInsnIndex = insnIndex;
        do
        {
            if(currentInsnIndex >= instructions.size())
                break;
            if(subroutineInsns.get(currentInsnIndex))
                return;
            subroutineInsns.set(currentInsnIndex);
            if(visitedInsns.get(currentInsnIndex))
                sharedSubroutineInsns.set(currentInsnIndex);
            visitedInsns.set(currentInsnIndex);
            AbstractInsnNode currentInsnNode = instructions.get(currentInsnIndex);
            if(currentInsnNode.getType() == 7 && currentInsnNode.getOpcode() != 168)
            {
                JumpInsnNode jumpInsnNode = (JumpInsnNode)currentInsnNode;
                findReachableInsns(instructions.indexOf(jumpInsnNode.label), subroutineInsns, visitedInsns);
            } else
            if(currentInsnNode.getType() == 11)
            {
                TableSwitchInsnNode tableSwitchInsnNode = (TableSwitchInsnNode)currentInsnNode;
                findReachableInsns(instructions.indexOf(tableSwitchInsnNode.dflt), subroutineInsns, visitedInsns);
                LabelNode labelNode;
                for(Iterator iterator = tableSwitchInsnNode.labels.iterator(); iterator.hasNext(); findReachableInsns(instructions.indexOf(labelNode), subroutineInsns, visitedInsns))
                    labelNode = (LabelNode)iterator.next();

            } else
            if(currentInsnNode.getType() == 12)
            {
                LookupSwitchInsnNode lookupSwitchInsnNode = (LookupSwitchInsnNode)currentInsnNode;
                findReachableInsns(instructions.indexOf(lookupSwitchInsnNode.dflt), subroutineInsns, visitedInsns);
                LabelNode labelNode;
                for(Iterator iterator1 = lookupSwitchInsnNode.labels.iterator(); iterator1.hasNext(); findReachableInsns(instructions.indexOf(labelNode), subroutineInsns, visitedInsns))
                    labelNode = (LabelNode)iterator1.next();

            }
            switch(instructions.get(currentInsnIndex).getOpcode())
            {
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
                return;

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
                currentInsnIndex++;
                break;
            }
        } while(true);
    }

    private void emitCode()
    {
        LinkedList worklist = new LinkedList();
        worklist.add(new Instantiation(null, mainSubroutineInsns));
        InsnList newInstructions = new InsnList();
        List newTryCatchBlocks = new ArrayList();
        List newLocalVariables = new ArrayList();
        Instantiation instantiation;
        for(; !worklist.isEmpty(); emitInstantiation(instantiation, worklist, newInstructions, newTryCatchBlocks, newLocalVariables))
            instantiation = (Instantiation)worklist.removeFirst();

        instructions = newInstructions;
        tryCatchBlocks = newTryCatchBlocks;
        localVariables = newLocalVariables;
    }

    private void emitInstantiation(Instantiation instantiation, List worklist, InsnList newInstructions, List newTryCatchBlocks, List newLocalVariables)
    {
        LabelNode previousLabelNode = null;
        for(int i = 0; i < instructions.size(); i++)
        {
            AbstractInsnNode insnNode = instructions.get(i);
            if(insnNode.getType() == 8)
            {
                LabelNode labelNode = (LabelNode)insnNode;
                LabelNode clonedLabelNode = instantiation.getClonedLabel(labelNode);
                if(clonedLabelNode != previousLabelNode)
                {
                    newInstructions.add(clonedLabelNode);
                    previousLabelNode = clonedLabelNode;
                }
                continue;
            }
            if(instantiation.findOwner(i) != instantiation)
                continue;
            if(insnNode.getOpcode() == 169)
            {
                LabelNode retLabel = null;
                for(Instantiation retLabelOwner = instantiation; retLabelOwner != null; retLabelOwner = retLabelOwner.parent)
                    if(retLabelOwner.subroutineInsns.get(i))
                        retLabel = retLabelOwner.returnLabel;

                if(retLabel == null)
                    throw new IllegalArgumentException((new StringBuilder()).append("Instruction #").append(i).append(" is a RET not owned by any subroutine").toString());
                newInstructions.add(new JumpInsnNode(167, retLabel));
                continue;
            }
            if(insnNode.getOpcode() == 168)
            {
                LabelNode jsrLabelNode = ((JumpInsnNode)insnNode).label;
                BitSet subroutineInsns = (BitSet)subroutinesInsns.get(jsrLabelNode);
                Instantiation newInstantiation = new Instantiation(instantiation, subroutineInsns);
                LabelNode clonedJsrLabelNode = newInstantiation.getClonedLabelForJumpInsn(jsrLabelNode);
                newInstructions.add(new InsnNode(1));
                newInstructions.add(new JumpInsnNode(167, clonedJsrLabelNode));
                newInstructions.add(newInstantiation.returnLabel);
                worklist.add(newInstantiation);
            } else
            {
                newInstructions.add(insnNode.clone(instantiation));
            }
        }

        Iterator iterator = tryCatchBlocks.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode)iterator.next();
            LabelNode start = instantiation.getClonedLabel(tryCatchBlockNode.start);
            LabelNode end = instantiation.getClonedLabel(tryCatchBlockNode.end);
            if(start != end)
            {
                LabelNode handler = instantiation.getClonedLabelForJumpInsn(tryCatchBlockNode.handler);
                if(start == null || end == null || handler == null)
                    throw new AssertionError("Internal error!");
                newTryCatchBlocks.add(new TryCatchBlockNode(start, end, handler, tryCatchBlockNode.type));
            }
        } while(true);
        iterator = localVariables.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            LocalVariableNode localVariableNode = (LocalVariableNode)iterator.next();
            LabelNode start = instantiation.getClonedLabel(localVariableNode.start);
            LabelNode end = instantiation.getClonedLabel(localVariableNode.end);
            if(start != end)
                newLocalVariables.add(new LocalVariableNode(localVariableNode.name, localVariableNode.desc, localVariableNode.signature, start, end, localVariableNode.index));
        } while(true);
    }

    private final BitSet mainSubroutineInsns;
    private final Map subroutinesInsns;
    final BitSet sharedSubroutineInsns;
}
