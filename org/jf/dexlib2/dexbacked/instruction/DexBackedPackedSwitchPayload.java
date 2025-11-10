// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedPackedSwitchPayload.java

package org.jf.dexlib2.dexbacked.instruction;

import java.util.List;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.iface.instruction.SwitchElement;
import org.jf.dexlib2.iface.instruction.formats.PackedSwitchPayload;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedPackedSwitchPayload extends DexBackedInstruction
    implements PackedSwitchPayload
{

    public DexBackedPackedSwitchPayload(DexBackedDexFile dexFile, int instructionStart)
    {
        super(dexFile, Opcode.PACKED_SWITCH_PAYLOAD, instructionStart);
        elementCount = dexFile.getDataBuffer().readUshort(instructionStart + 2);
    }

    public List getSwitchElements()
    {
        final int firstKey = dexFile.getDataBuffer().readInt(instructionStart + 4);
        return new FixedSizeList() {

            public SwitchElement readItem(final int index)
            {
                return new SwitchElement() {

                    public int getKey()
                    {
                        return firstKey + index;
                    }

                    public int getOffset()
                    {
                        return dexFile.getDataBuffer().readInt(instructionStart + 8 + index * 4);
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

            final int val$firstKey;
            final DexBackedPackedSwitchPayload this$0;

            
            {
                this.this$0 = DexBackedPackedSwitchPayload.this;
                firstKey = i;
                super();
            }
        }
;
    }

    public int getCodeUnits()
    {
        return 4 + elementCount * 2;
    }

    public final int elementCount;
    private static final int ELEMENT_COUNT_OFFSET = 2;
    private static final int FIRST_KEY_OFFSET = 4;
    private static final int TARGETS_OFFSET = 8;
}
