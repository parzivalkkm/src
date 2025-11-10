// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalyzedInstruction.java

package org.jf.dexlib2.analysis;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.Instruction22c;
import org.jf.dexlib2.iface.reference.*;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.analysis:
//            RegisterType, MethodAnalyzer, ClassPath

public class AnalyzedInstruction
    implements Comparable
{
    private static class PredecessorOverrideKey
    {

        public boolean equals(Object o)
        {
            if(this == o)
                return true;
            if(o == null || getClass() != o.getClass())
            {
                return false;
            } else
            {
                PredecessorOverrideKey that = (PredecessorOverrideKey)o;
                return Objects.equal(Integer.valueOf(registerNumber), Integer.valueOf(that.registerNumber)) && Objects.equal(analyzedInstruction, that.analyzedInstruction);
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                analyzedInstruction, Integer.valueOf(registerNumber)
            });
        }

        public final AnalyzedInstruction analyzedInstruction;
        public final int registerNumber;

        public PredecessorOverrideKey(AnalyzedInstruction analyzedInstruction, int registerNumber)
        {
            this.analyzedInstruction = analyzedInstruction;
            this.registerNumber = registerNumber;
        }
    }


    public AnalyzedInstruction(MethodAnalyzer methodAnalyzer, Instruction instruction, int instructionIndex, int registerCount)
    {
        predecessorRegisterOverrides = null;
        this.methodAnalyzer = methodAnalyzer;
        this.instruction = instruction;
        originalInstruction = instruction;
        this.instructionIndex = instructionIndex;
        postRegisterMap = new RegisterType[registerCount];
        preRegisterMap = new RegisterType[registerCount];
        RegisterType unknown = RegisterType.getRegisterType((byte)0, null);
        for(int i = 0; i < registerCount; i++)
        {
            preRegisterMap[i] = unknown;
            postRegisterMap[i] = unknown;
        }

    }

    public int getInstructionIndex()
    {
        return instructionIndex;
    }

    public int getPredecessorCount()
    {
        return predecessors.size();
    }

    public SortedSet getPredecessors()
    {
        return Collections.unmodifiableSortedSet(predecessors);
    }

    public RegisterType getPredecessorRegisterType(AnalyzedInstruction predecessor, int registerNumber)
    {
        if(predecessorRegisterOverrides != null)
        {
            RegisterType override = (RegisterType)predecessorRegisterOverrides.get(new PredecessorOverrideKey(predecessor, registerNumber));
            if(override != null)
                return override;
        }
        return predecessor.postRegisterMap[registerNumber];
    }

    protected boolean addPredecessor(AnalyzedInstruction predecessor)
    {
        return predecessors.add(predecessor);
    }

    protected void addSuccessor(AnalyzedInstruction successor)
    {
        successors.add(successor);
    }

    protected void setDeodexedInstruction(Instruction instruction)
    {
        if(!$assertionsDisabled && !originalInstruction.getOpcode().odexOnly())
        {
            throw new AssertionError();
        } else
        {
            this.instruction = instruction;
            return;
        }
    }

    protected void restoreOdexedInstruction()
    {
        if(!$assertionsDisabled && !originalInstruction.getOpcode().odexOnly())
        {
            throw new AssertionError();
        } else
        {
            instruction = originalInstruction;
            return;
        }
    }

    public List getSuccessors()
    {
        return Collections.unmodifiableList(successors);
    }

    public Instruction getInstruction()
    {
        return instruction;
    }

    public Instruction getOriginalInstruction()
    {
        return originalInstruction;
    }

    public boolean isBeginningInstruction()
    {
        if(predecessors.size() == 0)
            return false;
        else
            return ((AnalyzedInstruction)predecessors.first()).instructionIndex == -1;
    }

    protected boolean mergeRegister(int registerNumber, RegisterType registerType, BitSet verifiedInstructions, boolean override)
    {
        if(!$assertionsDisabled && (registerNumber < 0 || registerNumber >= postRegisterMap.length))
            throw new AssertionError();
        if(!$assertionsDisabled && registerType == null)
            throw new AssertionError();
        RegisterType oldRegisterType = preRegisterMap[registerNumber];
        RegisterType mergedRegisterType;
        if(override)
            mergedRegisterType = getMergedPreRegisterTypeFromPredecessors(registerNumber);
        else
            mergedRegisterType = oldRegisterType.merge(registerType);
        if(mergedRegisterType.equals(oldRegisterType))
            return false;
        preRegisterMap[registerNumber] = mergedRegisterType;
        verifiedInstructions.clear(instructionIndex);
        if(!setsRegister(registerNumber))
        {
            postRegisterMap[registerNumber] = mergedRegisterType;
            return true;
        } else
        {
            return false;
        }
    }

    protected RegisterType getMergedPreRegisterTypeFromPredecessors(int registerNumber)
    {
        RegisterType mergedRegisterType = null;
        Iterator iterator = predecessors.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AnalyzedInstruction predecessor = (AnalyzedInstruction)iterator.next();
            RegisterType predecessorRegisterType = getPredecessorRegisterType(predecessor, registerNumber);
            if(predecessorRegisterType != null)
                if(mergedRegisterType == null)
                    mergedRegisterType = predecessorRegisterType;
                else
                    mergedRegisterType = predecessorRegisterType.merge(mergedRegisterType);
        } while(true);
        if(mergedRegisterType == null)
            throw new IllegalStateException();
        else
            return mergedRegisterType;
    }

    protected boolean setPostRegisterType(int registerNumber, RegisterType registerType)
    {
        if(!$assertionsDisabled && (registerNumber < 0 || registerNumber >= postRegisterMap.length))
            throw new AssertionError();
        if(!$assertionsDisabled && registerType == null)
            throw new AssertionError();
        RegisterType oldRegisterType = postRegisterMap[registerNumber];
        if(oldRegisterType.equals(registerType))
        {
            return false;
        } else
        {
            postRegisterMap[registerNumber] = registerType;
            return true;
        }
    }

    protected boolean overridePredecessorRegisterType(AnalyzedInstruction predecessor, int registerNumber, RegisterType registerType, BitSet verifiedInstructions)
    {
        if(predecessorRegisterOverrides == null)
            predecessorRegisterOverrides = Maps.newHashMap();
        predecessorRegisterOverrides.put(new PredecessorOverrideKey(predecessor, registerNumber), registerType);
        RegisterType mergedType = getMergedPreRegisterTypeFromPredecessors(registerNumber);
        if(preRegisterMap[registerNumber].equals(mergedType))
            return false;
        preRegisterMap[registerNumber] = mergedType;
        verifiedInstructions.clear(instructionIndex);
        if(!setsRegister(registerNumber) && !postRegisterMap[registerNumber].equals(mergedType))
        {
            postRegisterMap[registerNumber] = mergedType;
            return true;
        } else
        {
            return false;
        }
    }

    public boolean isInvokeInit()
    {
        if(!this.instruction.getOpcode().canInitializeReference())
            return false;
        ReferenceInstruction instruction = (ReferenceInstruction)this.instruction;
        Reference reference = instruction.getReference();
        if(reference instanceof MethodReference)
            return ((MethodReference)reference).getName().equals("<init>");
        else
            return false;
    }

    public boolean setsRegister(int registerNumber)
    {
        int destinationRegister;
label0:
        {
            int originalSourceRegister;
label1:
            {
                if(isInvokeInit())
                {
                    if(instruction instanceof FiveRegisterInstruction)
                    {
                        if(!$assertionsDisabled && ((FiveRegisterInstruction)instruction).getRegisterCount() <= 0)
                            throw new AssertionError();
                        destinationRegister = ((FiveRegisterInstruction)instruction).getRegisterC();
                    } else
                    {
                        if(!$assertionsDisabled && !(instruction instanceof RegisterRangeInstruction))
                            throw new AssertionError();
                        RegisterRangeInstruction rangeInstruction = (RegisterRangeInstruction)instruction;
                        if(!$assertionsDisabled && rangeInstruction.getRegisterCount() <= 0)
                            throw new AssertionError();
                        destinationRegister = rangeInstruction.getStartRegister();
                    }
                    RegisterType preInstructionDestRegisterType = getPreInstructionRegisterType(destinationRegister);
                    if(preInstructionDestRegisterType.category == 0)
                    {
                        RegisterType preInstructionRegisterType = getPreInstructionRegisterType(registerNumber);
                        if(preInstructionRegisterType.category == 16 || preInstructionRegisterType.category == 17)
                            return true;
                    }
                    if(preInstructionDestRegisterType.category != 16 && preInstructionDestRegisterType.category != 17)
                        return false;
                    if(registerNumber == destinationRegister)
                        return true;
                    else
                        return preInstructionDestRegisterType.equals(getPreInstructionRegisterType(registerNumber));
                }
                if(instructionIndex <= 0 || !methodAnalyzer.getClassPath().isArt() || getPredecessorCount() != 1 || instruction.getOpcode() != Opcode.IF_EQZ && instruction.getOpcode() != Opcode.IF_NEZ)
                    break label0;
                AnalyzedInstruction prevInstruction = (AnalyzedInstruction)predecessors.first();
                if(prevInstruction.instruction.getOpcode() != Opcode.INSTANCE_OF || !MethodAnalyzer.canPropagateTypeAfterInstanceOf(prevInstruction, this, methodAnalyzer.getClassPath()))
                    break label0;
                Instruction22c instanceOfInstruction = (Instruction22c)prevInstruction.instruction;
                if(registerNumber == instanceOfInstruction.getRegisterB())
                    return true;
                if(instructionIndex <= 1)
                    break label0;
                originalSourceRegister = -1;
                RegisterType newType = null;
                Iterator iterator = prevInstruction.predecessors.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    AnalyzedInstruction prevPrevAnalyzedInstruction = (AnalyzedInstruction)iterator.next();
                    Opcode opcode = prevPrevAnalyzedInstruction.instruction.getOpcode();
                    if(opcode != Opcode.MOVE_OBJECT && opcode != Opcode.MOVE_OBJECT_16 && opcode != Opcode.MOVE_OBJECT_FROM16)
                        break;
                    TwoRegisterInstruction moveInstruction = (TwoRegisterInstruction)prevPrevAnalyzedInstruction.instruction;
                    RegisterType originalType = prevPrevAnalyzedInstruction.getPostInstructionRegisterType(moveInstruction.getRegisterB());
                    if(moveInstruction.getRegisterA() != instanceOfInstruction.getRegisterB())
                    {
                        originalSourceRegister = -1;
                        break label1;
                    }
                    if(originalType.type == null)
                    {
                        originalSourceRegister = -1;
                        break label1;
                    }
                    if(newType == null)
                        newType = RegisterType.getRegisterType(methodAnalyzer.getClassPath(), (TypeReference)instanceOfInstruction.getReference());
                    if(MethodAnalyzer.isNotWideningConversion(originalType, newType))
                        if(originalSourceRegister != -1)
                        {
                            if(originalSourceRegister != moveInstruction.getRegisterB())
                            {
                                originalSourceRegister = -1;
                                break label1;
                            }
                        } else
                        {
                            originalSourceRegister = moveInstruction.getRegisterB();
                        }
                } while(true);
                originalSourceRegister = -1;
            }
            if(originalSourceRegister != -1 && registerNumber == originalSourceRegister)
                return true;
        }
        if(!instruction.getOpcode().setsRegister())
            return false;
        prevInstruction = getDestinationRegister();
        if(registerNumber == prevInstruction)
            return true;
        return instruction.getOpcode().setsWideRegister() && registerNumber == prevInstruction + 1;
    }

    public List getSetRegisters()
    {
        List setRegisters;
label0:
        {
            int originalSourceRegister;
label1:
            {
                setRegisters = Lists.newArrayList();
                if(instruction.getOpcode().setsRegister())
                    setRegisters.add(Integer.valueOf(getDestinationRegister()));
                if(instruction.getOpcode().setsWideRegister())
                    setRegisters.add(Integer.valueOf(getDestinationRegister() + 1));
                if(isInvokeInit())
                {
                    int destinationRegister;
                    if(instruction instanceof FiveRegisterInstruction)
                    {
                        destinationRegister = ((FiveRegisterInstruction)instruction).getRegisterC();
                        if(!$assertionsDisabled && ((FiveRegisterInstruction)instruction).getRegisterCount() <= 0)
                            throw new AssertionError();
                    } else
                    {
                        if(!$assertionsDisabled && !(instruction instanceof RegisterRangeInstruction))
                            throw new AssertionError();
                        RegisterRangeInstruction rangeInstruction = (RegisterRangeInstruction)instruction;
                        if(!$assertionsDisabled && rangeInstruction.getRegisterCount() <= 0)
                            throw new AssertionError();
                        destinationRegister = rangeInstruction.getStartRegister();
                    }
                    RegisterType preInstructionDestRegisterType = getPreInstructionRegisterType(destinationRegister);
                    if(preInstructionDestRegisterType.category == 16 || preInstructionDestRegisterType.category == 17)
                    {
                        setRegisters.add(Integer.valueOf(destinationRegister));
                        RegisterType objectRegisterType = preRegisterMap[destinationRegister];
                        for(int i = 0; i < preRegisterMap.length; i++)
                            if(i != destinationRegister)
                            {
                                RegisterType preInstructionRegisterType = preRegisterMap[i];
                                if(preInstructionRegisterType.equals(objectRegisterType))
                                    setRegisters.add(Integer.valueOf(i));
                                else
                                if(preInstructionRegisterType.category == 16 || preInstructionRegisterType.category == 17)
                                {
                                    RegisterType postInstructionRegisterType = postRegisterMap[i];
                                    if(postInstructionRegisterType.category == 0)
                                        setRegisters.add(Integer.valueOf(i));
                                }
                            }

                    } else
                    if(preInstructionDestRegisterType.category == 0)
                    {
                        for(int i = 0; i < preRegisterMap.length; i++)
                        {
                            RegisterType registerType = preRegisterMap[i];
                            if(registerType.category == 16 || registerType.category == 17)
                                setRegisters.add(Integer.valueOf(i));
                        }

                    }
                }
                if(instructionIndex <= 0 || !methodAnalyzer.getClassPath().isArt() || getPredecessorCount() != 1 || instruction.getOpcode() != Opcode.IF_EQZ && instruction.getOpcode() != Opcode.IF_NEZ)
                    break label0;
                AnalyzedInstruction prevInstruction = (AnalyzedInstruction)predecessors.first();
                if(prevInstruction.instruction.getOpcode() != Opcode.INSTANCE_OF || !MethodAnalyzer.canPropagateTypeAfterInstanceOf(prevInstruction, this, methodAnalyzer.getClassPath()))
                    break label0;
                Instruction22c instanceOfInstruction = (Instruction22c)prevInstruction.instruction;
                setRegisters.add(Integer.valueOf(instanceOfInstruction.getRegisterB()));
                if(instructionIndex <= 1)
                    break label0;
                originalSourceRegister = -1;
                RegisterType newType = null;
                Iterator iterator = prevInstruction.predecessors.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    AnalyzedInstruction prevPrevAnalyzedInstruction = (AnalyzedInstruction)iterator.next();
                    Opcode opcode = prevPrevAnalyzedInstruction.instruction.getOpcode();
                    if(opcode != Opcode.MOVE_OBJECT && opcode != Opcode.MOVE_OBJECT_16 && opcode != Opcode.MOVE_OBJECT_FROM16)
                        break;
                    TwoRegisterInstruction moveInstruction = (TwoRegisterInstruction)prevPrevAnalyzedInstruction.instruction;
                    RegisterType originalType = prevPrevAnalyzedInstruction.getPostInstructionRegisterType(moveInstruction.getRegisterB());
                    if(moveInstruction.getRegisterA() != instanceOfInstruction.getRegisterB())
                    {
                        originalSourceRegister = -1;
                        break label1;
                    }
                    if(originalType.type == null)
                    {
                        originalSourceRegister = -1;
                        break label1;
                    }
                    if(newType == null)
                        newType = RegisterType.getRegisterType(methodAnalyzer.getClassPath(), (TypeReference)instanceOfInstruction.getReference());
                    if(MethodAnalyzer.isNotWideningConversion(originalType, newType))
                        if(originalSourceRegister != -1)
                        {
                            if(originalSourceRegister != moveInstruction.getRegisterB())
                            {
                                originalSourceRegister = -1;
                                break label1;
                            }
                        } else
                        {
                            originalSourceRegister = moveInstruction.getRegisterB();
                        }
                } while(true);
                originalSourceRegister = -1;
            }
            if(originalSourceRegister != -1)
                setRegisters.add(Integer.valueOf(originalSourceRegister));
        }
        return setRegisters;
    }

    public int getDestinationRegister()
    {
        if(!instruction.getOpcode().setsRegister())
            throw new ExceptionWithContext("Cannot call getDestinationRegister() for an instruction that doesn't store a value", new Object[0]);
        else
            return ((OneRegisterInstruction)instruction).getRegisterA();
    }

    public int getRegisterCount()
    {
        return postRegisterMap.length;
    }

    public RegisterType getPostInstructionRegisterType(int registerNumber)
    {
        return postRegisterMap[registerNumber];
    }

    public RegisterType getPreInstructionRegisterType(int registerNumber)
    {
        return preRegisterMap[registerNumber];
    }

    public int compareTo(AnalyzedInstruction analyzedInstruction)
    {
        if(instructionIndex < analyzedInstruction.instructionIndex)
            return -1;
        return instructionIndex != analyzedInstruction.instructionIndex ? 1 : 0;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((AnalyzedInstruction)obj);
    }

    protected final MethodAnalyzer methodAnalyzer;
    protected Instruction instruction;
    protected final int instructionIndex;
    protected final TreeSet predecessors = new TreeSet();
    protected final LinkedList successors = new LinkedList();
    protected final RegisterType preRegisterMap[];
    protected final RegisterType postRegisterMap[];
    protected Map predecessorRegisterOverrides;
    protected final Instruction originalInstruction;
    static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/AnalyzedInstruction.desiredAssertionStatus();

}
