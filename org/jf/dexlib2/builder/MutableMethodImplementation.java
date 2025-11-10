// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableMethodImplementation.java

package org.jf.dexlib2.builder;

import com.google.common.base.Function;
import com.google.common.collect.*;
import java.util.*;
import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.builder.debug.BuilderEndLocal;
import org.jf.dexlib2.builder.debug.BuilderEpilogueBegin;
import org.jf.dexlib2.builder.debug.BuilderLineNumber;
import org.jf.dexlib2.builder.debug.BuilderPrologueEnd;
import org.jf.dexlib2.builder.debug.BuilderRestartLocal;
import org.jf.dexlib2.builder.debug.BuilderSetSourceFile;
import org.jf.dexlib2.builder.debug.BuilderStartLocal;
import org.jf.dexlib2.builder.instruction.BuilderArrayPayload;
import org.jf.dexlib2.builder.instruction.BuilderInstruction10t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction10x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction11n;
import org.jf.dexlib2.builder.instruction.BuilderInstruction11x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction12x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction20bc;
import org.jf.dexlib2.builder.instruction.BuilderInstruction20t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21c;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21ih;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21lh;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21s;
import org.jf.dexlib2.builder.instruction.BuilderInstruction21t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22b;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22c;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22cs;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22s;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction22x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction23x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction30t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction31c;
import org.jf.dexlib2.builder.instruction.BuilderInstruction31i;
import org.jf.dexlib2.builder.instruction.BuilderInstruction31t;
import org.jf.dexlib2.builder.instruction.BuilderInstruction32x;
import org.jf.dexlib2.builder.instruction.BuilderInstruction35c;
import org.jf.dexlib2.builder.instruction.BuilderInstruction35mi;
import org.jf.dexlib2.builder.instruction.BuilderInstruction35ms;
import org.jf.dexlib2.builder.instruction.BuilderInstruction3rc;
import org.jf.dexlib2.builder.instruction.BuilderInstruction3rmi;
import org.jf.dexlib2.builder.instruction.BuilderInstruction3rms;
import org.jf.dexlib2.builder.instruction.BuilderInstruction51l;
import org.jf.dexlib2.builder.instruction.BuilderPackedSwitchPayload;
import org.jf.dexlib2.builder.instruction.BuilderSparseSwitchPayload;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.debug.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.builder:
//            MethodLocation, BuilderTryBlock, BuilderOffsetInstruction, BuilderSwitchPayload, 
//            Label, SwitchLabelElement, BuilderInstruction, BuilderDebugItem

public class MutableMethodImplementation
    implements MethodImplementation
{
    private static class SwitchPayloadReferenceLabel extends Label
    {

        public MethodLocation switchLocation;

        private SwitchPayloadReferenceLabel()
        {
        }

    }

    private static interface Task
    {

        public abstract void perform();
    }


    public MutableMethodImplementation(MethodImplementation methodImplementation)
    {
        instructionList = Lists.newArrayList(new MethodLocation[] {
            new MethodLocation(null, 0, 0)
        });
        tryBlocks = Lists.newArrayList();
        fixInstructions = true;
        registerCount = methodImplementation.getRegisterCount();
        int codeAddress = 0;
        int index = 0;
        for(Iterator iterator = methodImplementation.getInstructions().iterator(); iterator.hasNext(); instructionList.add(new MethodLocation(null, codeAddress, index)))
        {
            Instruction instruction = (Instruction)iterator.next();
            codeAddress += instruction.getCodeUnits();
            index++;
        }

        final int codeAddressToIndex[] = new int[codeAddress + 1];
        Arrays.fill(codeAddressToIndex, -1);
        for(int i = 0; i < instructionList.size(); i++)
            codeAddressToIndex[((MethodLocation)instructionList.get(i)).codeAddress] = i;

        List switchPayloadTasks = Lists.newArrayList();
        index = 0;
        for(Iterator iterator1 = methodImplementation.getInstructions().iterator(); iterator1.hasNext();)
        {
            final Instruction instruction = (Instruction)iterator1.next();
            final MethodLocation location = (MethodLocation)instructionList.get(index);
            Opcode opcode = instruction.getOpcode();
            if(opcode == Opcode.PACKED_SWITCH_PAYLOAD || opcode == Opcode.SPARSE_SWITCH_PAYLOAD)
                switchPayloadTasks.add(new Task() {

                    public void perform()
                    {
                        convertAndSetInstruction(location, codeAddressToIndex, instruction);
                    }

                    final MethodLocation val$location;
                    final int val$codeAddressToIndex[];
                    final Instruction val$instruction;
                    final MutableMethodImplementation this$0;

            
            {
                this.this$0 = MutableMethodImplementation.this;
                location = methodlocation;
                codeAddressToIndex = ai;
                instruction = instruction1;
                super();
            }
                }
);
            else
                convertAndSetInstruction(location, codeAddressToIndex, instruction);
            index++;
        }

        Task switchPayloadTask;
        for(Iterator iterator2 = switchPayloadTasks.iterator(); iterator2.hasNext(); switchPayloadTask.perform())
            switchPayloadTask = (Task)iterator2.next();

        for(Iterator iterator3 = methodImplementation.getDebugItems().iterator(); iterator3.hasNext();)
        {
            DebugItem debugItem = (DebugItem)iterator3.next();
            int debugCodeAddress = debugItem.getCodeAddress();
            int locationIndex = mapCodeAddressToIndex(codeAddressToIndex, debugCodeAddress);
            MethodLocation debugLocation = (MethodLocation)instructionList.get(locationIndex);
            BuilderDebugItem builderDebugItem = convertDebugItem(debugItem);
            debugLocation.getDebugItems().add(builderDebugItem);
            builderDebugItem.location = debugLocation;
        }

        for(Iterator iterator4 = methodImplementation.getTryBlocks().iterator(); iterator4.hasNext();)
        {
            TryBlock tryBlock = (TryBlock)iterator4.next();
            Label startLabel = newLabel(codeAddressToIndex, tryBlock.getStartCodeAddress());
            Label endLabel = newLabel(codeAddressToIndex, tryBlock.getStartCodeAddress() + tryBlock.getCodeUnitCount());
            Iterator iterator5 = tryBlock.getExceptionHandlers().iterator();
            while(iterator5.hasNext()) 
            {
                ExceptionHandler exceptionHandler = (ExceptionHandler)iterator5.next();
                tryBlocks.add(new BuilderTryBlock(startLabel, endLabel, exceptionHandler.getExceptionTypeReference(), newLabel(codeAddressToIndex, exceptionHandler.getHandlerCodeAddress())));
            }
        }

    }

    public MutableMethodImplementation(int registerCount)
    {
        instructionList = Lists.newArrayList(new MethodLocation[] {
            new MethodLocation(null, 0, 0)
        });
        tryBlocks = Lists.newArrayList();
        fixInstructions = true;
        this.registerCount = registerCount;
    }

    public int getRegisterCount()
    {
        return registerCount;
    }

    public List getInstructions()
    {
        if(fixInstructions)
            fixInstructions();
        return new AbstractList() {

            public BuilderInstruction get(int i)
            {
                if(i >= size())
                    throw new IndexOutOfBoundsException();
                if(fixInstructions)
                    fixInstructions();
                return ((MethodLocation)instructionList.get(i)).instruction;
            }

            public int size()
            {
                if(fixInstructions)
                    fixInstructions();
                return instructionList.size() - 1;
            }

            public volatile Object get(int i)
            {
                return get(i);
            }

            final MutableMethodImplementation this$0;

            
            {
                this.this$0 = MutableMethodImplementation.this;
                super();
            }
        }
;
    }

    public List getTryBlocks()
    {
        if(fixInstructions)
            fixInstructions();
        return Collections.unmodifiableList(tryBlocks);
    }

    public Iterable getDebugItems()
    {
        if(fixInstructions)
            fixInstructions();
        return Iterables.concat(Iterables.transform(instructionList, new Function() {

            public Iterable apply(MethodLocation input)
            {
                if(!$assertionsDisabled && input == null)
                    throw new AssertionError();
                if(fixInstructions)
                    throw new IllegalStateException("This iterator was invalidated by a change to this MutableMethodImplementation.");
                else
                    return input.getDebugItems();
            }

            public volatile Object apply(Object obj)
            {
                return apply((MethodLocation)obj);
            }

            static final boolean $assertionsDisabled = !org/jf/dexlib2/builder/MutableMethodImplementation.desiredAssertionStatus();
            final MutableMethodImplementation this$0;


            
            {
                this.this$0 = MutableMethodImplementation.this;
                super();
            }
        }
));
    }

    public void addCatch(TypeReference type, Label from, Label to, Label handler)
    {
        tryBlocks.add(new BuilderTryBlock(from, to, type, handler));
    }

    public void addCatch(String type, Label from, Label to, Label handler)
    {
        tryBlocks.add(new BuilderTryBlock(from, to, type, handler));
    }

    public void addCatch(Label from, Label to, Label handler)
    {
        tryBlocks.add(new BuilderTryBlock(from, to, handler));
    }

    public void addInstruction(int index, BuilderInstruction instruction)
    {
        if(index >= instructionList.size())
            throw new IndexOutOfBoundsException();
        if(index == instructionList.size() - 1)
        {
            addInstruction(instruction);
            return;
        }
        int codeAddress = ((MethodLocation)instructionList.get(index)).getCodeAddress();
        MethodLocation newLoc = new MethodLocation(instruction, codeAddress, index);
        instructionList.add(index, newLoc);
        instruction.location = newLoc;
        codeAddress += instruction.getCodeUnits();
        for(int i = index + 1; i < instructionList.size(); i++)
        {
            MethodLocation location = (MethodLocation)instructionList.get(i);
            location.index++;
            location.codeAddress = codeAddress;
            if(location.instruction != null)
            {
                codeAddress += location.instruction.getCodeUnits();
                continue;
            }
            if(!$assertionsDisabled && i != instructionList.size() - 1)
                throw new AssertionError();
        }

        fixInstructions = true;
    }

    public void addInstruction(BuilderInstruction instruction)
    {
        MethodLocation last = (MethodLocation)instructionList.get(instructionList.size() - 1);
        last.instruction = instruction;
        instruction.location = last;
        int nextCodeAddress = last.codeAddress + instruction.getCodeUnits();
        instructionList.add(new MethodLocation(null, nextCodeAddress, instructionList.size()));
        fixInstructions = true;
    }

    public void replaceInstruction(int index, BuilderInstruction replacementInstruction)
    {
        if(index >= instructionList.size() - 1)
            throw new IndexOutOfBoundsException();
        MethodLocation replaceLocation = (MethodLocation)instructionList.get(index);
        replacementInstruction.location = replaceLocation;
        BuilderInstruction old = replaceLocation.instruction;
        if(!$assertionsDisabled && old == null)
            throw new AssertionError();
        old.location = null;
        replaceLocation.instruction = replacementInstruction;
        int codeAddress = replaceLocation.codeAddress + replaceLocation.instruction.getCodeUnits();
        for(int i = index + 1; i < instructionList.size(); i++)
        {
            MethodLocation location = (MethodLocation)instructionList.get(i);
            location.codeAddress = codeAddress;
            Instruction instruction = location.getInstruction();
            if(instruction != null)
            {
                codeAddress += instruction.getCodeUnits();
                continue;
            }
            if(!$assertionsDisabled && i != instructionList.size() - 1)
                throw new AssertionError();
        }

        fixInstructions = true;
    }

    public void removeInstruction(int index)
    {
        if(index >= instructionList.size() - 1)
            throw new IndexOutOfBoundsException();
        MethodLocation toRemove = (MethodLocation)instructionList.get(index);
        toRemove.instruction = null;
        MethodLocation next = (MethodLocation)instructionList.get(index + 1);
        toRemove.mergeInto(next);
        instructionList.remove(index);
        int codeAddress = toRemove.codeAddress;
        for(int i = index; i < instructionList.size(); i++)
        {
            MethodLocation location = (MethodLocation)instructionList.get(i);
            location.index = i;
            location.codeAddress = codeAddress;
            Instruction instruction = location.getInstruction();
            if(instruction != null)
            {
                codeAddress += instruction.getCodeUnits();
                continue;
            }
            if(!$assertionsDisabled && i != instructionList.size() - 1)
                throw new AssertionError();
        }

        fixInstructions = true;
    }

    public void swapInstructions(int index1, int index2)
    {
        if(index1 >= instructionList.size() - 1 || index2 >= instructionList.size() - 1)
            throw new IndexOutOfBoundsException();
        MethodLocation first = (MethodLocation)instructionList.get(index1);
        MethodLocation second = (MethodLocation)instructionList.get(index2);
        if(!$assertionsDisabled && first.instruction == null)
            throw new AssertionError();
        if(!$assertionsDisabled && second.instruction == null)
            throw new AssertionError();
        first.instruction.location = second;
        second.instruction.location = first;
        BuilderInstruction tmp = second.instruction;
        second.instruction = first.instruction;
        first.instruction = tmp;
        if(index2 < index1)
        {
            int tmp = index2;
            index2 = index1;
            index1 = tmp;
        }
        int codeAddress = first.codeAddress + first.instruction.getCodeUnits();
        for(int i = index1 + 1; i <= index2; i++)
        {
            MethodLocation location = (MethodLocation)instructionList.get(i);
            location.codeAddress = codeAddress;
            Instruction instruction = location.instruction;
            if(!$assertionsDisabled && instruction == null)
                throw new AssertionError();
            codeAddress += location.instruction.getCodeUnits();
        }

        fixInstructions = true;
    }

    private BuilderInstruction getFirstNonNop(int startIndex)
    {
        for(int i = startIndex; i < instructionList.size() - 1; i++)
        {
            BuilderInstruction instruction = ((MethodLocation)instructionList.get(i)).instruction;
            if(!$assertionsDisabled && instruction == null)
                throw new AssertionError();
            if(instruction.getOpcode() != Opcode.NOP)
                return instruction;
        }

        return null;
    }

    private void fixInstructions()
    {
        HashSet payloadLocations = Sets.newHashSet();
        Iterator iterator = instructionList.iterator();
        do
        {
            static class _cls4
            {

                static final int $SwitchMap$org$jf$dexlib2$Opcode[];
                static final int $SwitchMap$org$jf$dexlib2$Format[];

                static 
                {
                    $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format10t.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format10x.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format11n.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format11x.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format12x.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format20bc.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format20t.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror6) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21c.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError nosuchfielderror7) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21ih.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError nosuchfielderror8) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21lh.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError nosuchfielderror9) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21s.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError nosuchfielderror10) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21t.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError nosuchfielderror11) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22b.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError nosuchfielderror12) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22c.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError nosuchfielderror13) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22cs.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError nosuchfielderror14) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22s.ordinal()] = 16;
                    }
                    catch(NoSuchFieldError nosuchfielderror15) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22t.ordinal()] = 17;
                    }
                    catch(NoSuchFieldError nosuchfielderror16) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22x.ordinal()] = 18;
                    }
                    catch(NoSuchFieldError nosuchfielderror17) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format23x.ordinal()] = 19;
                    }
                    catch(NoSuchFieldError nosuchfielderror18) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format30t.ordinal()] = 20;
                    }
                    catch(NoSuchFieldError nosuchfielderror19) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format31c.ordinal()] = 21;
                    }
                    catch(NoSuchFieldError nosuchfielderror20) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format31i.ordinal()] = 22;
                    }
                    catch(NoSuchFieldError nosuchfielderror21) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format31t.ordinal()] = 23;
                    }
                    catch(NoSuchFieldError nosuchfielderror22) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format32x.ordinal()] = 24;
                    }
                    catch(NoSuchFieldError nosuchfielderror23) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 25;
                    }
                    catch(NoSuchFieldError nosuchfielderror24) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format35mi.ordinal()] = 26;
                    }
                    catch(NoSuchFieldError nosuchfielderror25) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format35ms.ordinal()] = 27;
                    }
                    catch(NoSuchFieldError nosuchfielderror26) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 28;
                    }
                    catch(NoSuchFieldError nosuchfielderror27) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format3rmi.ordinal()] = 29;
                    }
                    catch(NoSuchFieldError nosuchfielderror28) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format3rms.ordinal()] = 30;
                    }
                    catch(NoSuchFieldError nosuchfielderror29) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format51l.ordinal()] = 31;
                    }
                    catch(NoSuchFieldError nosuchfielderror30) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.PackedSwitchPayload.ordinal()] = 32;
                    }
                    catch(NoSuchFieldError nosuchfielderror31) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.SparseSwitchPayload.ordinal()] = 33;
                    }
                    catch(NoSuchFieldError nosuchfielderror32) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.ArrayPayload.ordinal()] = 34;
                    }
                    catch(NoSuchFieldError nosuchfielderror33) { }
                    $SwitchMap$org$jf$dexlib2$Opcode = new int[Opcode.values().length];
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPARSE_SWITCH.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror34) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.PACKED_SWITCH.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror35) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror36) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.GOTO_16.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror37) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.SPARSE_SWITCH_PAYLOAD.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror38) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.PACKED_SWITCH_PAYLOAD.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror39) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Opcode[Opcode.ARRAY_PAYLOAD.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError nosuchfielderror40) { }
                }
            }

            if(iterator.hasNext())
            {
                MethodLocation location = (MethodLocation)iterator.next();
                BuilderInstruction instruction = location.instruction;
                if(instruction != null)
                    switch(_cls4..SwitchMap.org.jf.dexlib2.Opcode[instruction.getOpcode().ordinal()])
                    {
                    case 1: // '\001'
                    case 2: // '\002'
                        MethodLocation targetLocation = ((BuilderOffsetInstruction)instruction).getTarget().getLocation();
                        BuilderInstruction targetInstruction = targetLocation.instruction;
                        if(targetInstruction == null)
                            throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d points to the end of the method.", new Object[] {
                                Integer.valueOf(location.codeAddress), Integer.valueOf(location.index)
                            }));
                        if(targetInstruction.getOpcode() == Opcode.NOP)
                            targetInstruction = getFirstNonNop(targetLocation.index + 1);
                        if(targetInstruction == null || !(targetInstruction instanceof BuilderSwitchPayload))
                            throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d does not refer to a payload instruction.", new Object[] {
                                Integer.valueOf(location.codeAddress), Integer.valueOf(location.index)
                            }));
                        if(instruction.opcode == Opcode.PACKED_SWITCH && targetInstruction.getOpcode() != Opcode.PACKED_SWITCH_PAYLOAD || instruction.opcode == Opcode.SPARSE_SWITCH && targetInstruction.getOpcode() != Opcode.SPARSE_SWITCH_PAYLOAD)
                            throw new IllegalStateException(String.format("Switch instruction at address/index 0x%x/%d refers to the wrong type of payload instruction.", new Object[] {
                                Integer.valueOf(location.codeAddress), Integer.valueOf(location.index)
                            }));
                        if(!payloadLocations.add(targetLocation))
                            throw new IllegalStateException("Multiple switch instructions refer to the same payload. This is not currently supported. Please file a bug :)");
                        ((BuilderSwitchPayload)targetInstruction).referrer = location;
                        break;
                    }
                continue;
            }
            boolean madeChanges;
            do
            {
                madeChanges = false;
                for(int index = 0; index < instructionList.size(); index++)
                {
                    MethodLocation location = (MethodLocation)instructionList.get(index);
                    BuilderInstruction instruction = location.instruction;
                    if(instruction != null)
                        switch(_cls4..SwitchMap.org.jf.dexlib2.Opcode[instruction.getOpcode().ordinal()])
                        {
                        default:
                            break;

                        case 3: // '\003'
                        {
                            int offset = ((BuilderOffsetInstruction)instruction).internalGetCodeOffset();
                            if(offset < -128 || offset > 127)
                            {
                                BuilderOffsetInstruction replacement;
                                if(offset < -32768 || offset > 32767)
                                    replacement = new BuilderInstruction30t(Opcode.GOTO_32, ((BuilderOffsetInstruction)instruction).getTarget());
                                else
                                    replacement = new BuilderInstruction20t(Opcode.GOTO_16, ((BuilderOffsetInstruction)instruction).getTarget());
                                replaceInstruction(location.index, replacement);
                                madeChanges = true;
                            }
                            break;
                        }

                        case 4: // '\004'
                        {
                            int offset = ((BuilderOffsetInstruction)instruction).internalGetCodeOffset();
                            if(offset < -32768 || offset > 32767)
                            {
                                BuilderOffsetInstruction replacement = new BuilderInstruction30t(Opcode.GOTO_32, ((BuilderOffsetInstruction)instruction).getTarget());
                                replaceInstruction(location.index, replacement);
                                madeChanges = true;
                            }
                            break;
                        }

                        case 5: // '\005'
                        case 6: // '\006'
                        {
                            if(((BuilderSwitchPayload)instruction).referrer == null)
                            {
                                removeInstruction(index);
                                index--;
                                madeChanges = true;
                                break;
                            }
                            // fall through
                        }

                        case 7: // '\007'
                        {
                            if((location.codeAddress & 1) == 0)
                                break;
                            int previousIndex = location.index - 1;
                            MethodLocation previousLocation = (MethodLocation)instructionList.get(previousIndex);
                            Instruction previousInstruction = previousLocation.instruction;
                            if(!$assertionsDisabled && previousInstruction == null)
                                throw new AssertionError();
                            if(previousInstruction.getOpcode() == Opcode.NOP)
                            {
                                removeInstruction(previousIndex);
                                index--;
                            } else
                            {
                                addInstruction(location.index, new BuilderInstruction10x(Opcode.NOP));
                                index++;
                            }
                            madeChanges = true;
                            break;
                        }
                        }
                }

            } while(madeChanges);
            fixInstructions = false;
            break;
        } while(true);
    }

    private int mapCodeAddressToIndex(int codeAddressToIndex[], int codeAddress)
    {
        do
        {
            if(codeAddress >= codeAddressToIndex.length)
                codeAddress = codeAddressToIndex.length - 1;
            int index = codeAddressToIndex[codeAddress];
            if(index < 0)
                codeAddress--;
            else
                return index;
        } while(true);
    }

    private int mapCodeAddressToIndex(int codeAddress)
    {
        float avgCodeUnitsPerInstruction = 1.9F;
        int index = (int)((float)codeAddress / avgCodeUnitsPerInstruction);
        if(index >= instructionList.size())
            index = instructionList.size() - 1;
        MethodLocation guessedLocation = (MethodLocation)instructionList.get(index);
        if(guessedLocation.codeAddress == codeAddress)
            return index;
        if(guessedLocation.codeAddress > codeAddress)
        {
            do
                index--;
            while(((MethodLocation)instructionList.get(index)).codeAddress > codeAddress);
            return index;
        }
        while(++index < instructionList.size() && ((MethodLocation)instructionList.get(index)).codeAddress <= codeAddress) ;
        return index - 1;
    }

    public Label newLabelForAddress(int codeAddress)
    {
        if(codeAddress < 0 || codeAddress > ((MethodLocation)instructionList.get(instructionList.size() - 1)).codeAddress)
        {
            throw new IndexOutOfBoundsException(String.format("codeAddress %d out of bounds", new Object[] {
                Integer.valueOf(codeAddress)
            }));
        } else
        {
            MethodLocation referent = (MethodLocation)instructionList.get(mapCodeAddressToIndex(codeAddress));
            return referent.addNewLabel();
        }
    }

    public Label newLabelForIndex(int instructionIndex)
    {
        if(instructionIndex < 0 || instructionIndex >= instructionList.size())
        {
            throw new IndexOutOfBoundsException(String.format("instruction index %d out of bounds", new Object[] {
                Integer.valueOf(instructionIndex)
            }));
        } else
        {
            MethodLocation referent = (MethodLocation)instructionList.get(instructionIndex);
            return referent.addNewLabel();
        }
    }

    private Label newLabel(int codeAddressToIndex[], int codeAddress)
    {
        MethodLocation referent = (MethodLocation)instructionList.get(mapCodeAddressToIndex(codeAddressToIndex, codeAddress));
        return referent.addNewLabel();
    }

    public Label newSwitchPayloadReferenceLabel(MethodLocation switchLocation, int codeAddressToIndex[], int codeAddress)
    {
        MethodLocation referent = (MethodLocation)instructionList.get(mapCodeAddressToIndex(codeAddressToIndex, codeAddress));
        SwitchPayloadReferenceLabel label = new SwitchPayloadReferenceLabel();
        label.switchLocation = switchLocation;
        referent.getLabels().add(label);
        return label;
    }

    private void setInstruction(MethodLocation location, BuilderInstruction instruction)
    {
        location.instruction = instruction;
        instruction.location = location;
    }

    private void convertAndSetInstruction(MethodLocation location, int codeAddressToIndex[], Instruction instruction)
    {
        switch(_cls4..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
        {
        case 1: // '\001'
            setInstruction(location, newBuilderInstruction10t(location.codeAddress, codeAddressToIndex, (Instruction10t)instruction));
            return;

        case 2: // '\002'
            setInstruction(location, newBuilderInstruction10x((Instruction10x)instruction));
            return;

        case 3: // '\003'
            setInstruction(location, newBuilderInstruction11n((Instruction11n)instruction));
            return;

        case 4: // '\004'
            setInstruction(location, newBuilderInstruction11x((Instruction11x)instruction));
            return;

        case 5: // '\005'
            setInstruction(location, newBuilderInstruction12x((Instruction12x)instruction));
            return;

        case 6: // '\006'
            setInstruction(location, newBuilderInstruction20bc((Instruction20bc)instruction));
            return;

        case 7: // '\007'
            setInstruction(location, newBuilderInstruction20t(location.codeAddress, codeAddressToIndex, (Instruction20t)instruction));
            return;

        case 8: // '\b'
            setInstruction(location, newBuilderInstruction21c((Instruction21c)instruction));
            return;

        case 9: // '\t'
            setInstruction(location, newBuilderInstruction21ih((Instruction21ih)instruction));
            return;

        case 10: // '\n'
            setInstruction(location, newBuilderInstruction21lh((Instruction21lh)instruction));
            return;

        case 11: // '\013'
            setInstruction(location, newBuilderInstruction21s((Instruction21s)instruction));
            return;

        case 12: // '\f'
            setInstruction(location, newBuilderInstruction21t(location.codeAddress, codeAddressToIndex, (Instruction21t)instruction));
            return;

        case 13: // '\r'
            setInstruction(location, newBuilderInstruction22b((Instruction22b)instruction));
            return;

        case 14: // '\016'
            setInstruction(location, newBuilderInstruction22c((Instruction22c)instruction));
            return;

        case 15: // '\017'
            setInstruction(location, newBuilderInstruction22cs((Instruction22cs)instruction));
            return;

        case 16: // '\020'
            setInstruction(location, newBuilderInstruction22s((Instruction22s)instruction));
            return;

        case 17: // '\021'
            setInstruction(location, newBuilderInstruction22t(location.codeAddress, codeAddressToIndex, (Instruction22t)instruction));
            return;

        case 18: // '\022'
            setInstruction(location, newBuilderInstruction22x((Instruction22x)instruction));
            return;

        case 19: // '\023'
            setInstruction(location, newBuilderInstruction23x((Instruction23x)instruction));
            return;

        case 20: // '\024'
            setInstruction(location, newBuilderInstruction30t(location.codeAddress, codeAddressToIndex, (Instruction30t)instruction));
            return;

        case 21: // '\025'
            setInstruction(location, newBuilderInstruction31c((Instruction31c)instruction));
            return;

        case 22: // '\026'
            setInstruction(location, newBuilderInstruction31i((Instruction31i)instruction));
            return;

        case 23: // '\027'
            setInstruction(location, newBuilderInstruction31t(location, codeAddressToIndex, (Instruction31t)instruction));
            return;

        case 24: // '\030'
            setInstruction(location, newBuilderInstruction32x((Instruction32x)instruction));
            return;

        case 25: // '\031'
            setInstruction(location, newBuilderInstruction35c((Instruction35c)instruction));
            return;

        case 26: // '\032'
            setInstruction(location, newBuilderInstruction35mi((Instruction35mi)instruction));
            return;

        case 27: // '\033'
            setInstruction(location, newBuilderInstruction35ms((Instruction35ms)instruction));
            return;

        case 28: // '\034'
            setInstruction(location, newBuilderInstruction3rc((Instruction3rc)instruction));
            return;

        case 29: // '\035'
            setInstruction(location, newBuilderInstruction3rmi((Instruction3rmi)instruction));
            return;

        case 30: // '\036'
            setInstruction(location, newBuilderInstruction3rms((Instruction3rms)instruction));
            return;

        case 31: // '\037'
            setInstruction(location, newBuilderInstruction51l((Instruction51l)instruction));
            return;

        case 32: // ' '
            setInstruction(location, newBuilderPackedSwitchPayload(location, codeAddressToIndex, (PackedSwitchPayload)instruction));
            return;

        case 33: // '!'
            setInstruction(location, newBuilderSparseSwitchPayload(location, codeAddressToIndex, (SparseSwitchPayload)instruction));
            return;

        case 34: // '"'
            setInstruction(location, newBuilderArrayPayload((ArrayPayload)instruction));
            return;
        }
        throw new ExceptionWithContext("Instruction format %s not supported", new Object[] {
            instruction.getOpcode().format
        });
    }

    private BuilderInstruction10t newBuilderInstruction10t(int codeAddress, int codeAddressToIndex[], Instruction10t instruction)
    {
        return new BuilderInstruction10t(instruction.getOpcode(), newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset()));
    }

    private BuilderInstruction10x newBuilderInstruction10x(Instruction10x instruction)
    {
        return new BuilderInstruction10x(instruction.getOpcode());
    }

    private BuilderInstruction11n newBuilderInstruction11n(Instruction11n instruction)
    {
        return new BuilderInstruction11n(instruction.getOpcode(), instruction.getRegisterA(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction11x newBuilderInstruction11x(Instruction11x instruction)
    {
        return new BuilderInstruction11x(instruction.getOpcode(), instruction.getRegisterA());
    }

    private BuilderInstruction12x newBuilderInstruction12x(Instruction12x instruction)
    {
        return new BuilderInstruction12x(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB());
    }

    private BuilderInstruction20bc newBuilderInstruction20bc(Instruction20bc instruction)
    {
        return new BuilderInstruction20bc(instruction.getOpcode(), instruction.getVerificationError(), instruction.getReference());
    }

    private BuilderInstruction20t newBuilderInstruction20t(int codeAddress, int codeAddressToIndex[], Instruction20t instruction)
    {
        return new BuilderInstruction20t(instruction.getOpcode(), newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset()));
    }

    private BuilderInstruction21c newBuilderInstruction21c(Instruction21c instruction)
    {
        return new BuilderInstruction21c(instruction.getOpcode(), instruction.getRegisterA(), instruction.getReference());
    }

    private BuilderInstruction21ih newBuilderInstruction21ih(Instruction21ih instruction)
    {
        return new BuilderInstruction21ih(instruction.getOpcode(), instruction.getRegisterA(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction21lh newBuilderInstruction21lh(Instruction21lh instruction)
    {
        return new BuilderInstruction21lh(instruction.getOpcode(), instruction.getRegisterA(), instruction.getWideLiteral());
    }

    private BuilderInstruction21s newBuilderInstruction21s(Instruction21s instruction)
    {
        return new BuilderInstruction21s(instruction.getOpcode(), instruction.getRegisterA(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction21t newBuilderInstruction21t(int codeAddress, int codeAddressToIndex[], Instruction21t instruction)
    {
        return new BuilderInstruction21t(instruction.getOpcode(), instruction.getRegisterA(), newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset()));
    }

    private BuilderInstruction22b newBuilderInstruction22b(Instruction22b instruction)
    {
        return new BuilderInstruction22b(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction22c newBuilderInstruction22c(Instruction22c instruction)
    {
        return new BuilderInstruction22c(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getReference());
    }

    private BuilderInstruction22cs newBuilderInstruction22cs(Instruction22cs instruction)
    {
        return new BuilderInstruction22cs(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getFieldOffset());
    }

    private BuilderInstruction22s newBuilderInstruction22s(Instruction22s instruction)
    {
        return new BuilderInstruction22s(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction22t newBuilderInstruction22t(int codeAddress, int codeAddressToIndex[], Instruction22t instruction)
    {
        return new BuilderInstruction22t(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset()));
    }

    private BuilderInstruction22x newBuilderInstruction22x(Instruction22x instruction)
    {
        return new BuilderInstruction22x(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB());
    }

    private BuilderInstruction23x newBuilderInstruction23x(Instruction23x instruction)
    {
        return new BuilderInstruction23x(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB(), instruction.getRegisterC());
    }

    private BuilderInstruction30t newBuilderInstruction30t(int codeAddress, int codeAddressToIndex[], Instruction30t instruction)
    {
        return new BuilderInstruction30t(instruction.getOpcode(), newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset()));
    }

    private BuilderInstruction31c newBuilderInstruction31c(Instruction31c instruction)
    {
        return new BuilderInstruction31c(instruction.getOpcode(), instruction.getRegisterA(), instruction.getReference());
    }

    private BuilderInstruction31i newBuilderInstruction31i(Instruction31i instruction)
    {
        return new BuilderInstruction31i(instruction.getOpcode(), instruction.getRegisterA(), instruction.getNarrowLiteral());
    }

    private BuilderInstruction31t newBuilderInstruction31t(MethodLocation location, int codeAddressToIndex[], Instruction31t instruction)
    {
        int codeAddress = location.getCodeAddress();
        Label newLabel;
        if(instruction.getOpcode() != Opcode.FILL_ARRAY_DATA)
            newLabel = newSwitchPayloadReferenceLabel(location, codeAddressToIndex, codeAddress + instruction.getCodeOffset());
        else
            newLabel = newLabel(codeAddressToIndex, codeAddress + instruction.getCodeOffset());
        return new BuilderInstruction31t(instruction.getOpcode(), instruction.getRegisterA(), newLabel);
    }

    private BuilderInstruction32x newBuilderInstruction32x(Instruction32x instruction)
    {
        return new BuilderInstruction32x(instruction.getOpcode(), instruction.getRegisterA(), instruction.getRegisterB());
    }

    private BuilderInstruction35c newBuilderInstruction35c(Instruction35c instruction)
    {
        return new BuilderInstruction35c(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getReference());
    }

    private BuilderInstruction35mi newBuilderInstruction35mi(Instruction35mi instruction)
    {
        return new BuilderInstruction35mi(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getInlineIndex());
    }

    private BuilderInstruction35ms newBuilderInstruction35ms(Instruction35ms instruction)
    {
        return new BuilderInstruction35ms(instruction.getOpcode(), instruction.getRegisterCount(), instruction.getRegisterC(), instruction.getRegisterD(), instruction.getRegisterE(), instruction.getRegisterF(), instruction.getRegisterG(), instruction.getVtableIndex());
    }

    private BuilderInstruction3rc newBuilderInstruction3rc(Instruction3rc instruction)
    {
        return new BuilderInstruction3rc(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getReference());
    }

    private BuilderInstruction3rmi newBuilderInstruction3rmi(Instruction3rmi instruction)
    {
        return new BuilderInstruction3rmi(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getInlineIndex());
    }

    private BuilderInstruction3rms newBuilderInstruction3rms(Instruction3rms instruction)
    {
        return new BuilderInstruction3rms(instruction.getOpcode(), instruction.getStartRegister(), instruction.getRegisterCount(), instruction.getVtableIndex());
    }

    private BuilderInstruction51l newBuilderInstruction51l(Instruction51l instruction)
    {
        return new BuilderInstruction51l(instruction.getOpcode(), instruction.getRegisterA(), instruction.getWideLiteral());
    }

    private MethodLocation findSwitchForPayload(MethodLocation payloadLocation)
    {
        MethodLocation location = payloadLocation;
        MethodLocation switchLocation = null;
        do
        {
            Iterator iterator = location.getLabels().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Label label = (Label)iterator.next();
                if(label instanceof SwitchPayloadReferenceLabel)
                {
                    if(switchLocation != null)
                        throw new IllegalStateException("Multiple switch instructions refer to the same payload. This is not currently supported. Please file a bug :)");
                    switchLocation = ((SwitchPayloadReferenceLabel)label).switchLocation;
                }
            } while(true);
            if(location.index == 0)
                return switchLocation;
            location = (MethodLocation)instructionList.get(location.index - 1);
        } while(location.instruction != null && location.instruction.getOpcode() == Opcode.NOP);
        return switchLocation;
    }

    private BuilderPackedSwitchPayload newBuilderPackedSwitchPayload(MethodLocation location, int codeAddressToIndex[], PackedSwitchPayload instruction)
    {
        List switchElements = instruction.getSwitchElements();
        if(switchElements.size() == 0)
            return new BuilderPackedSwitchPayload(0, null);
        MethodLocation switchLocation = findSwitchForPayload(location);
        int baseAddress;
        if(switchLocation == null)
            baseAddress = 0;
        else
            baseAddress = switchLocation.codeAddress;
        List labels = Lists.newArrayList();
        SwitchElement element;
        for(Iterator iterator = switchElements.iterator(); iterator.hasNext(); labels.add(newLabel(codeAddressToIndex, element.getOffset() + baseAddress)))
            element = (SwitchElement)iterator.next();

        return new BuilderPackedSwitchPayload(((SwitchElement)switchElements.get(0)).getKey(), labels);
    }

    private BuilderSparseSwitchPayload newBuilderSparseSwitchPayload(MethodLocation location, int codeAddressToIndex[], SparseSwitchPayload instruction)
    {
        List switchElements = instruction.getSwitchElements();
        if(switchElements.size() == 0)
            return new BuilderSparseSwitchPayload(null);
        MethodLocation switchLocation = findSwitchForPayload(location);
        int baseAddress;
        if(switchLocation == null)
            baseAddress = 0;
        else
            baseAddress = switchLocation.codeAddress;
        List labelElements = Lists.newArrayList();
        SwitchElement element;
        for(Iterator iterator = switchElements.iterator(); iterator.hasNext(); labelElements.add(new SwitchLabelElement(element.getKey(), newLabel(codeAddressToIndex, element.getOffset() + baseAddress))))
            element = (SwitchElement)iterator.next();

        return new BuilderSparseSwitchPayload(labelElements);
    }

    private BuilderArrayPayload newBuilderArrayPayload(ArrayPayload instruction)
    {
        return new BuilderArrayPayload(instruction.getElementWidth(), instruction.getArrayElements());
    }

    private BuilderDebugItem convertDebugItem(DebugItem debugItem)
    {
        switch(debugItem.getDebugItemType())
        {
        case 3: // '\003'
            StartLocal startLocal = (StartLocal)debugItem;
            return new BuilderStartLocal(startLocal.getRegister(), startLocal.getNameReference(), startLocal.getTypeReference(), startLocal.getSignatureReference());

        case 5: // '\005'
            EndLocal endLocal = (EndLocal)debugItem;
            return new BuilderEndLocal(endLocal.getRegister());

        case 6: // '\006'
            RestartLocal restartLocal = (RestartLocal)debugItem;
            return new BuilderRestartLocal(restartLocal.getRegister());

        case 7: // '\007'
            return new BuilderPrologueEnd();

        case 8: // '\b'
            return new BuilderEpilogueBegin();

        case 10: // '\n'
            LineNumber lineNumber = (LineNumber)debugItem;
            return new BuilderLineNumber(lineNumber.getLineNumber());

        case 9: // '\t'
            SetSourceFile setSourceFile = (SetSourceFile)debugItem;
            return new BuilderSetSourceFile(setSourceFile.getSourceFileReference());

        case 4: // '\004'
        default:
            throw new ExceptionWithContext((new StringBuilder()).append("Invalid debug item type: ").append(debugItem.getDebugItemType()).toString(), new Object[0]);
        }
    }

    public volatile Iterable getInstructions()
    {
        return getInstructions();
    }

    private final int registerCount;
    final ArrayList instructionList;
    private final ArrayList tryBlocks;
    private boolean fixInstructions;
    static final boolean $assertionsDisabled = !org/jf/dexlib2/builder/MutableMethodImplementation.desiredAssertionStatus();




}
