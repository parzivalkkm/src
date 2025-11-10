// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedSparseSwitchPayload.java

package org.jf.dexlib2.dexbacked.instruction;

import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.dexlib2.iface.instruction.formats.SparseSwitchPayload;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedSparseSwitchPayload extends DexBackedInstruction
    implements SparseSwitchPayload
{

    public DexBackedSparseSwitchPayload(DexBackedDexFile dexFile, int instructionStart)
    {
        super(dexFile, Opcode.SPARSE_SWITCH_PAYLOAD, instructionStart);
        elementCount = dexFile.getDataBuffer().readUshort(instructionStart + 2);
    }

    public List getSwitchElements()
    {
        return new FixedSizeList() {

            public SwitchElement readItem(final int index)
            {
                return new SwitchElement() {

                    public int getKey()
                    {
                        return dexFile.getDataBuffer().readInt(instructionStart + 4 + index * 4);
                    }

                    public int getOffset()
                    {
                        return dexFile.getDataBuffer().readInt(instructionStart + 4 + elementCount * 4 + index * 4);
                    }

                    final int val$index;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        index = i;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return elementCount;
            }

            public volatile Object readItem(int i)
            {
                return readItem(i);
            }

            final DexBackedSparseSwitchPayload this$0;

            
            {
                this.this$0 = DexBackedSparseSwitchPayload.this;
                super();
            }
        }
;
    }

    public int getCodeUnits()
    {
        return 2 + elementCount * 4;
    }

    public final int elementCount;
    private static final int ELEMENT_COUNT_OFFSET = 2;
    private static final int KEYS_OFFSET = 4;
}
