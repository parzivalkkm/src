// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FillArrayDataInstruction.java

package soot.dexpler.instructions;

import java.util.*;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dexpler.DexBody;
import soot.dexpler.DexType;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.instructions:
//            PseudoInstruction, DexlibAbstractInstruction, NewArrayInstruction

public class FillArrayDataInstruction extends PseudoInstruction
{

    public FillArrayDataInstruction(Instruction instruction, int codeAdress)
    {
        super(instruction, codeAdress);
    }

    public void jimplify(DexBody body)
    {
        if(!(instruction instanceof Instruction31t))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction31t but got: ").append(instruction.getClass()).toString());
        Instruction31t fillArrayInstr = (Instruction31t)instruction;
        int destRegister = fillArrayInstr.getRegisterA();
        int offset = fillArrayInstr.getCodeOffset();
        int targetAddress = codeAddress + offset;
        Instruction referenceTable = body.instructionAtAddress(targetAddress).instruction;
        if(!(referenceTable instanceof ArrayPayload))
            throw new RuntimeException((new StringBuilder()).append("Address ").append(targetAddress).append("refers to an invalid PseudoInstruction.").toString());
        ArrayPayload arrayTable = (ArrayPayload)referenceTable;
        Local arrayReference = body.getRegisterLocal(destRegister);
        List elements = arrayTable.getArrayElements();
        int numElements = elements.size();
        Stmt firstAssign = null;
        for(int i = 0; i < numElements; i++)
        {
            ArrayRef arrayRef = Jimple.v().newArrayRef(arrayReference, IntConstant.v(i));
            NumericConstant element = getArrayElement((Number)elements.get(i), body, destRegister);
            if(element == null)
                break;
            soot.jimple.AssignStmt assign = Jimple.v().newAssignStmt(arrayRef, element);
            addTags(assign);
            body.add(assign);
            if(i == 0)
                firstAssign = assign;
        }

        if(firstAssign == null)
        {
            firstAssign = Jimple.v().newNopStmt();
            body.add(firstAssign);
        }
        setUnit(firstAssign);
    }

    private NumericConstant getArrayElement(Number element, DexBody body, int arrayRegister)
    {
        List instructions = body.instructionsBefore(this);
        Set usedRegisters = new HashSet();
        usedRegisters.add(Integer.valueOf(arrayRegister));
        Type elementType = null;
        NumericConstant value = instructions.iterator();
label0:
        do
        {
            if(!value.hasNext())
                break;
            DexlibAbstractInstruction i = (DexlibAbstractInstruction)value.next();
            if(usedRegisters.isEmpty())
                break;
            int reg;
            for(Iterator iterator = usedRegisters.iterator(); iterator.hasNext();)
            {
                reg = ((Integer)iterator.next()).intValue();
                if(i instanceof NewArrayInstruction)
                {
                    NewArrayInstruction newArrayInstruction = (NewArrayInstruction)i;
                    Instruction22c instruction22c = (Instruction22c)newArrayInstruction.instruction;
                    if(instruction22c.getRegisterA() == reg)
                    {
                        ArrayType arrayType = (ArrayType)DexType.toSoot((TypeReference)instruction22c.getReference());
                        elementType = arrayType.getElementType();
                        break label0;
                    }
                }
            }

            Iterator iterator1 = usedRegisters.iterator();
            int newRegister;
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                reg = ((Integer)iterator1.next()).intValue();
                newRegister = i.movesToRegister(reg);
            } while(newRegister == -1);
            usedRegisters.add(Integer.valueOf(newRegister));
            usedRegisters.remove(Integer.valueOf(reg));
        } while(true);
        if(elementType == null)
        {
            logger.warn("Unable to find array type to type array elements! Array was not defined! (obfuscated bytecode?)");
            return null;
        }
        if(elementType instanceof BooleanType)
        {
            value = IntConstant.v(element.intValue());
            IntConstant ic = (IntConstant)value;
            if(ic.value != 0)
                value = IntConstant.v(1);
        } else
        if(elementType instanceof ByteType)
            value = IntConstant.v(element.byteValue());
        else
        if((elementType instanceof CharType) || (elementType instanceof ShortType))
            value = IntConstant.v(element.shortValue());
        else
        if(elementType instanceof DoubleType)
            value = DoubleConstant.v(Double.longBitsToDouble(element.longValue()));
        else
        if(elementType instanceof FloatType)
            value = FloatConstant.v(Float.intBitsToFloat(element.intValue()));
        else
        if(elementType instanceof IntType)
            value = IntConstant.v(element.intValue());
        else
        if(elementType instanceof LongType)
            value = LongConstant.v(element.longValue());
        else
            throw new RuntimeException((new StringBuilder()).append("Invalid Array Type occured in FillArrayDataInstruction: ").append(elementType).toString());
        return value;
    }

    public void computeDataOffsets(DexBody body)
    {
        if(!(instruction instanceof Instruction31t))
            throw new IllegalArgumentException((new StringBuilder()).append("Expected Instruction31t but got: ").append(instruction.getClass()).toString());
        Instruction31t fillArrayInstr = (Instruction31t)instruction;
        int offset = fillArrayInstr.getCodeOffset();
        int targetAddress = codeAddress + offset;
        Instruction referenceTable = body.instructionAtAddress(targetAddress).instruction;
        if(!(referenceTable instanceof ArrayPayload))
        {
            throw new RuntimeException((new StringBuilder()).append("Address 0x").append(Integer.toHexString(targetAddress)).append(" refers to an invalid PseudoInstruction (").append(referenceTable.getClass()).append(").").toString());
        } else
        {
            ArrayPayload arrayTable = (ArrayPayload)referenceTable;
            int numElements = arrayTable.getArrayElements().size();
            int widthElement = arrayTable.getElementWidth();
            int size = (widthElement * numElements) / 2;
            setDataFirstByte(targetAddress + 3);
            setDataLastByte(targetAddress + 3 + size);
            setDataSize(size);
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/instructions/FillArrayDataInstruction);

}
