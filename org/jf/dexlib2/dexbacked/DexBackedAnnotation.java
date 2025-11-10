// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedAnnotation.java

package org.jf.dexlib2.dexbacked;

import java.util.Set;
import org.jf.dexlib2.base.BaseAnnotation;
import org.jf.dexlib2.dexbacked.util.VariableSizeSet;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedDexFile, DexBuffer, DexReader, DexBackedAnnotationElement

public class DexBackedAnnotation extends BaseAnnotation
{

    public DexBackedAnnotation(DexBackedDexFile dexFile, int annotationOffset)
    {
        this.dexFile = dexFile;
        DexReader reader = dexFile.getDataBuffer().readerAt(annotationOffset);
        visibility = reader.readUbyte();
        typeIndex = reader.readSmallUleb128();
        elementsOffset = reader.getOffset();
    }

    public int getVisibility()
    {
        return visibility;
    }

    public String getType()
    {
        return (String)dexFile.getTypeSection().get(typeIndex);
    }

    public Set getElements()
    {
        DexReader reader = dexFile.getDataBuffer().readerAt(elementsOffset);
        int size = reader.readSmallUleb128();
        return new VariableSizeSet(dexFile.getDataBuffer(), reader.getOffset(), size) {

            protected DexBackedAnnotationElement readNextItem(DexReader reader, int index)
            {
                return new DexBackedAnnotationElement(dexFile, reader);
            }

            protected volatile Object readNextItem(DexReader dexreader, int i)
            {
                return readNextItem(dexreader, i);
            }

            final DexBackedAnnotation this$0;

            
            {
                this.this$0 = DexBackedAnnotation.this;
                super(buffer, offset, size);
            }
        }
;
    }

    public final DexBackedDexFile dexFile;
    public final int visibility;
    public final int typeIndex;
    private final int elementsOffset;
}
