// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedArrayPayload.java

package org.jf.dexlib2.dexbacked.instruction;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.iface.instruction.formats.ArrayPayload;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedArrayPayload extends DexBackedInstruction
    implements ArrayPayload
{

    public DexBackedArrayPayload(DexBackedDexFile dexFile, int instructionStart)
    {
        super(dexFile, OPCODE, instructionStart);
        int localElementWidth = dexFile.getDataBuffer().readUshort(instructionStart + 2);
        if(localElementWidth == 0)
        {
            elementWidth = 1;
            elementCount = 0;
        } else
        {
            elementWidth = localElementWidth;
            elementCount = dexFile.getDataBuffer().readSmallUint(instructionStart + 4);
            if((long)elementWidth * (long)elementCount > 0x7fffffffL)
                throw new ExceptionWithContext("Invalid array-payload instruction: element width*count overflows", new Object[0]);
        }
    }

    public int getElementWidth()
    {
        return elementWidth;
    }

    public List getArrayElements()
    {
        final int elementsStart = instructionStart + 8;
        if(elementCount == 0)
            return ImmutableList.of();
        switch(elementWidth)
        {
        case 1: // '\001'
            return new _cls1ReturnedList() {

                public Number readItem(int index)
                {
                    return Integer.valueOf(dexFile.getDataBuffer().readByte(elementsStart + index));
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$elementsStart;
                final DexBackedArrayPayload this$0;

            
            {
                this.this$0 = DexBackedArrayPayload.this;
                elementsStart = i;
                super();
            }
            }
;

        case 2: // '\002'
            return new _cls1ReturnedList() {

                public Number readItem(int index)
                {
                    return Integer.valueOf(dexFile.getDataBuffer().readShort(elementsStart + index * 2));
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$elementsStart;
                final DexBackedArrayPayload this$0;

            
            {
                this.this$0 = DexBackedArrayPayload.this;
                elementsStart = i;
                super();
            }
            }
;

        case 4: // '\004'
            return new _cls1ReturnedList() {

                public Number readItem(int index)
                {
                    return Integer.valueOf(dexFile.getDataBuffer().readInt(elementsStart + index * 4));
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$elementsStart;
                final DexBackedArrayPayload this$0;

            
            {
                this.this$0 = DexBackedArrayPayload.this;
                elementsStart = i;
                super();
            }
            }
;

        case 8: // '\b'
            return new _cls1ReturnedList() {

                public Number readItem(int index)
                {
                    return Long.valueOf(dexFile.getDataBuffer().readLong(elementsStart + index * 8));
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$elementsStart;
                final DexBackedArrayPayload this$0;

            
            {
                this.this$0 = DexBackedArrayPayload.this;
                elementsStart = i;
                super();
            }
            }
;

        case 3: // '\003'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        default:
            throw new ExceptionWithContext("Invalid element width: %d", new Object[] {
                Integer.valueOf(elementWidth)
            });
        }
    }

    public int getCodeUnits()
    {
        return 4 + (elementWidth * elementCount + 1) / 2;
    }

    public static final Opcode OPCODE;
    public final int elementWidth;
    public final int elementCount;
    private static final int ELEMENT_WIDTH_OFFSET = 2;
    private static final int ELEMENT_COUNT_OFFSET = 4;
    private static final int ELEMENTS_OFFSET = 8;

    static 
    {
        OPCODE = Opcode.ARRAY_PAYLOAD;
    }

    // Unreferenced inner class org/jf/dexlib2/dexbacked/instruction/DexBackedArrayPayload$1ReturnedList
    abstract class _cls1ReturnedList extends FixedSizeList
    {

        public int size()
        {
            return elementCount;
        }

        final DexBackedArrayPayload this$0;

            _cls1ReturnedList()
            {
                this.this$0 = DexBackedArrayPayload.this;
                super();
            }
    }

}
