// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedAnnotationEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import java.util.Set;
import org.jf.dexlib2.base.value.BaseAnnotationEncodedValue;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.util.VariableSizeSet;
import org.jf.dexlib2.iface.value.AnnotationEncodedValue;

// Referenced classes of package org.jf.dexlib2.dexbacked.value:
//            DexBackedEncodedValue

public class DexBackedAnnotationEncodedValue extends BaseAnnotationEncodedValue
    implements AnnotationEncodedValue
{

    public DexBackedAnnotationEncodedValue(DexBackedDexFile dexFile, DexReader reader)
    {
        this.dexFile = dexFile;
        type = (String)dexFile.getTypeSection().get(reader.readSmallUleb128());
        elementCount = reader.readSmallUleb128();
        elementsOffset = reader.getOffset();
        skipElements(reader, elementCount);
    }

    public static void skipFrom(DexReader reader)
    {
        reader.skipUleb128();
        int elementCount = reader.readSmallUleb128();
        skipElements(reader, elementCount);
    }

    private static void skipElements(DexReader reader, int elementCount)
    {
        for(int i = 0; i < elementCount; i++)
        {
            reader.skipUleb128();
            DexBackedEncodedValue.skipFrom(reader);
        }

    }

    public String getType()
    {
        return type;
    }

    public Set getElements()
    {
        return new VariableSizeSet(dexFile.getDataBuffer(), elementsOffset, elementCount) {

            protected DexBackedAnnotationElement readNextItem(DexReader dexReader, int index)
            {
                return new DexBackedAnnotationElement(dexFile, dexReader);
            }

            protected volatile Object readNextItem(DexReader dexreader, int i)
            {
                return readNextItem(dexreader, i);
            }

            final DexBackedAnnotationEncodedValue this$0;

            
            {
                this.this$0 = DexBackedAnnotationEncodedValue.this;
                super(buffer, offset, size);
            }
        }
;
    }

    public final DexBackedDexFile dexFile;
    public final String type;
    private final int elementCount;
    private final int elementsOffset;
}
