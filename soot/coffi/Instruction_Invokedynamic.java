// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instruction_Invokedynamic.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            Instruction_intindex, ByteCode

class Instruction_Invokedynamic extends Instruction_intindex
{

    public Instruction_Invokedynamic()
    {
        super((byte)-70);
        name = "invokedynamic";
        calls = true;
    }

    public int parse(byte bc[], int index)
    {
        invoke_dynamic_index = getShort(bc, index);
        index += 2;
        reserved = getShort(bc, index);
        if(reserved > 0)
            logger.debug((new StringBuilder()).append("reserved value in invokedynamic is ").append(reserved).toString());
        return index += 2;
    }

    public int compile(byte bc[], int index)
    {
        bc[index++] = code;
        shortToBytes(invoke_dynamic_index, bc, index);
        index += 2;
        shortToBytes(reserved, bc, index);
        return index += 2;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/Instruction_Invokedynamic);
    public short invoke_dynamic_index;
    public short reserved;

}
