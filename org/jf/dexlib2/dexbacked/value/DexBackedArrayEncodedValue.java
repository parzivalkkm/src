// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedArrayEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import java.util.List;
import org.jf.dexlib2.base.value.BaseArrayEncodedValue;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.util.VariableSizeList;
import org.jf.dexlib2.iface.value.ArrayEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.dexbacked.value:
//            DexBackedEncodedValue

public class DexBackedArrayEncodedValue extends BaseArrayEncodedValue
    implements ArrayEncodedValue
{

    public DexBackedArrayEncodedValue(DexBackedDexFile dexFile, DexReader reader)
    {
        this.dexFile = dexFile;
        elementCount = reader.readSmallUleb128();
        encodedArrayOffset = reader.getOffset();
        skipElementsFrom(reader, elementCount);
    }

    public static void skipFrom(DexReader reader)
    {
        int elementCount = reader.readSmallUleb128();
        skipElementsFrom(reader, elementCount);
    }

    private static void skipElementsFrom(DexReader reader, int elementCount)
    {
        for(int i = 0; i < elementCount; i++)
            DexBackedEncodedValue.skipFrom(reader);

    }

    public List getValue()
    {
        return new VariableSizeList(dexFile.getDataBuffer(), encodedArrayOffset, elementCount) {

            protected EncodedValue readNextItem(DexReader dexReader, int index)
            {
                return DexBackedEncodedValue.readFrom(dexFile, dexReader);
            }

            protected volatile Object readNextItem(DexReader dexreader, int i)
            {
                return readNextItem(dexreader, i);
            }

            final DexBackedArrayEncodedValue this$0;

            
            {
                this.this$0 = DexBackedArrayEncodedValue.this;
                super(buffer, offset, size);
            }
        }
;
    }

    public final DexBackedDexFile dexFile;
    private final int elementCount;
    private final int encodedArrayOffset;
}
