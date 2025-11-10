// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionWriter.java

package org.jf.dexlib2.writer;

import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.*;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.Opcodes;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer:
//            DexDataWriter, FieldSection, MethodSection, StringSection, 
//            TypeSection, ProtoSection, MethodHandleSection, CallSiteSection

public class InstructionWriter
{

    static InstructionWriter makeInstructionWriter(Opcodes opcodes, DexDataWriter writer, StringSection stringSection, TypeSection typeSection, FieldSection fieldSection, MethodSection methodSection, ProtoSection protoSection, MethodHandleSection methodHandleSection, 
            CallSiteSection callSiteSection)
    {
        return new InstructionWriter(opcodes, writer, stringSection, typeSection, fieldSection, methodSection, protoSection, methodHandleSection, callSiteSection);
    }

    InstructionWriter(Opcodes opcodes, DexDataWriter writer, StringSection stringSection, TypeSection typeSection, FieldSection fieldSection, MethodSection methodSection, ProtoSection protoSection, 
            MethodHandleSection methodHandleSection, CallSiteSection callSiteSection)
    {
        this.opcodes = opcodes;
        this.writer = writer;
        this.stringSection = stringSection;
        this.typeSection = typeSection;
        this.fieldSection = fieldSection;
        this.methodSection = methodSection;
        this.protoSection = protoSection;
        this.methodHandleSection = methodHandleSection;
        this.callSiteSection = callSiteSection;
    }

    private short getOpcodeValue(Opcode opcode)
    {
        Short value = opcodes.getOpcodeValue(opcode);
        if(value == null)
            throw new ExceptionWithContext("Instruction %s is invalid for api %d", new Object[] {
                opcode.name, Integer.valueOf(opcodes.api)
            });
        else
            return value.shortValue();
    }

    public void write(Instruction10t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction10x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(0);
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction11n instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getNarrowLiteral()));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction11x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction12x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getRegisterB()));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction20bc instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getVerificationError());
            writer.writeUshort(getReferenceIndex(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction20t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(0);
            writer.writeShort(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction21c instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeUshort(getReferenceIndex(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction21ih instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeShort(instruction.getHatLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction21lh instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeShort(instruction.getHatLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction21s instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeShort(instruction.getNarrowLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction21t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeShort(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22b instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.write(instruction.getRegisterB());
            writer.write(instruction.getNarrowLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22c instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getRegisterB()));
            writer.writeUshort(getReferenceIndex(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22cs instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getRegisterB()));
            writer.writeUshort(instruction.getFieldOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22s instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getRegisterB()));
            writer.writeShort(instruction.getNarrowLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterA(), instruction.getRegisterB()));
            writer.writeShort(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction22x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeUshort(instruction.getRegisterB());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction23x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.write(instruction.getRegisterB());
            writer.write(instruction.getRegisterC());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction30t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(0);
            writer.writeInt(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction31c instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeInt(getReferenceIndex(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction31i instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeInt(instruction.getNarrowLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction31t instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeInt(instruction.getCodeOffset());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction32x instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(0);
            writer.writeUshort(instruction.getRegisterA());
            writer.writeUshort(instruction.getRegisterB());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction35c instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterG(), instruction.getRegisterCount()));
            writer.writeUshort(getReferenceIndex(instruction));
            writer.write(packNibbles(instruction.getRegisterC(), instruction.getRegisterD()));
            writer.write(packNibbles(instruction.getRegisterE(), instruction.getRegisterF()));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction35mi instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterG(), instruction.getRegisterCount()));
            writer.writeUshort(instruction.getInlineIndex());
            writer.write(packNibbles(instruction.getRegisterC(), instruction.getRegisterD()));
            writer.write(packNibbles(instruction.getRegisterE(), instruction.getRegisterF()));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction35ms instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterG(), instruction.getRegisterCount()));
            writer.writeUshort(instruction.getVtableIndex());
            writer.write(packNibbles(instruction.getRegisterC(), instruction.getRegisterD()));
            writer.write(packNibbles(instruction.getRegisterE(), instruction.getRegisterF()));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction3rc instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterCount());
            writer.writeUshort(getReferenceIndex(instruction));
            writer.writeUshort(instruction.getStartRegister());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction3rmi instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterCount());
            writer.writeUshort(instruction.getInlineIndex());
            writer.writeUshort(instruction.getStartRegister());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction3rms instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterCount());
            writer.writeUshort(instruction.getVtableIndex());
            writer.writeUshort(instruction.getStartRegister());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction45cc instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(packNibbles(instruction.getRegisterG(), instruction.getRegisterCount()));
            writer.writeUshort(getReferenceIndex(instruction));
            writer.write(packNibbles(instruction.getRegisterC(), instruction.getRegisterD()));
            writer.write(packNibbles(instruction.getRegisterE(), instruction.getRegisterF()));
            writer.writeUshort(getReference2Index(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction4rcc instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterCount());
            writer.writeUshort(getReferenceIndex(instruction));
            writer.writeUshort(instruction.getStartRegister());
            writer.writeUshort(getReference2Index(instruction));
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(Instruction51l instruction)
    {
        try
        {
            writer.write(getOpcodeValue(instruction.getOpcode()));
            writer.write(instruction.getRegisterA());
            writer.writeLong(instruction.getWideLiteral());
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(ArrayPayload instruction)
    {
        try
        {
            writer.writeUshort(getOpcodeValue(instruction.getOpcode()));
            writer.writeUshort(instruction.getElementWidth());
            List elements = instruction.getArrayElements();
            writer.writeInt(elements.size());
            switch(instruction.getElementWidth())
            {
            case 1: // '\001'
            {
                Number element;
                for(Iterator iterator = elements.iterator(); iterator.hasNext(); writer.write(element.byteValue()))
                    element = (Number)iterator.next();

                break;
            }

            case 2: // '\002'
            {
                Number element;
                for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); writer.writeShort(element.shortValue()))
                    element = (Number)iterator1.next();

                break;
            }

            case 4: // '\004'
            {
                Number element;
                for(Iterator iterator2 = elements.iterator(); iterator2.hasNext(); writer.writeInt(element.intValue()))
                    element = (Number)iterator2.next();

                break;
            }

            case 8: // '\b'
            {
                Number element;
                for(Iterator iterator3 = elements.iterator(); iterator3.hasNext(); writer.writeLong(element.longValue()))
                    element = (Number)iterator3.next();

                break;
            }
            }
            if((writer.getPosition() & 1) != 0)
                writer.write(0);
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(SparseSwitchPayload instruction)
    {
        try
        {
            writer.writeUbyte(0);
            writer.writeUbyte(getOpcodeValue(instruction.getOpcode()) >> 8);
            List elements = Ordering.from(switchElementComparator).immutableSortedCopy(instruction.getSwitchElements());
            writer.writeUshort(elements.size());
            SwitchElement element;
            for(Iterator iterator = elements.iterator(); iterator.hasNext(); writer.writeInt(element.getKey()))
                element = (SwitchElement)iterator.next();

            SwitchElement element;
            for(Iterator iterator1 = elements.iterator(); iterator1.hasNext(); writer.writeInt(element.getOffset()))
                element = (SwitchElement)iterator1.next();

        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public void write(PackedSwitchPayload instruction)
    {
        try
        {
            writer.writeUbyte(0);
            writer.writeUbyte(getOpcodeValue(instruction.getOpcode()) >> 8);
            List elements = instruction.getSwitchElements();
            writer.writeUshort(elements.size());
            if(elements.size() == 0)
            {
                writer.writeInt(0);
            } else
            {
                writer.writeInt(((SwitchElement)elements.get(0)).getKey());
                SwitchElement element;
                for(Iterator iterator = elements.iterator(); iterator.hasNext(); writer.writeInt(element.getOffset()))
                    element = (SwitchElement)iterator.next();

            }
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
    }

    private static int packNibbles(int a, int b)
    {
        return b << 4 | a;
    }

    private int getReferenceIndex(ReferenceInstruction referenceInstruction)
    {
        return getReferenceIndex(referenceInstruction.getReferenceType(), referenceInstruction.getReference());
    }

    private int getReference2Index(DualReferenceInstruction referenceInstruction)
    {
        return getReferenceIndex(referenceInstruction.getReferenceType2(), referenceInstruction.getReference2());
    }

    private int getReferenceIndex(int referenceType, Reference reference)
    {
        switch(referenceType)
        {
        case 2: // '\002'
            return fieldSection.getItemIndex((FieldReference)reference);

        case 3: // '\003'
            return methodSection.getItemIndex((MethodReference)reference);

        case 0: // '\0'
            return stringSection.getItemIndex((StringReference)reference);

        case 1: // '\001'
            return typeSection.getItemIndex((TypeReference)reference);

        case 4: // '\004'
            return protoSection.getItemIndex((MethodProtoReference)reference);

        case 6: // '\006'
            return methodHandleSection.getItemIndex((MethodHandleReference)reference);

        case 5: // '\005'
            return callSiteSection.getItemIndex((CallSiteReference)reference);
        }
        throw new ExceptionWithContext("Unknown reference type: %d", new Object[] {
            Integer.valueOf(referenceType)
        });
    }

    private final Opcodes opcodes;
    private final DexDataWriter writer;
    private final StringSection stringSection;
    private final TypeSection typeSection;
    private final FieldSection fieldSection;
    private final MethodSection methodSection;
    private final ProtoSection protoSection;
    private final MethodHandleSection methodHandleSection;
    private final CallSiteSection callSiteSection;
    private final Comparator switchElementComparator = new Comparator() {

        public int compare(SwitchElement element1, SwitchElement element2)
        {
            return Ints.compare(element1.getKey(), element2.getKey());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((SwitchElement)obj, (SwitchElement)obj1);
        }

        final InstructionWriter this$0;

            
            {
                this.this$0 = InstructionWriter.this;
                super();
            }
    }
;
}
