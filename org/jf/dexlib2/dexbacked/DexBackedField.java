// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedField.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.ImmutableSet;
import java.util.EnumSet;
import java.util.Set;
import org.jf.dexlib2.HiddenApiRestriction;
import org.jf.dexlib2.base.reference.BaseFieldReference;
import org.jf.dexlib2.dexbacked.raw.FieldIdItem;
import org.jf.dexlib2.dexbacked.reference.DexBackedFieldReference;
import org.jf.dexlib2.dexbacked.util.AnnotationsDirectory;
import org.jf.dexlib2.dexbacked.util.EncodedArrayItemIterator;
import org.jf.dexlib2.dexbacked.value.DexBackedEncodedValue;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.Field;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedClassDef, DexReader, DexBackedDexFile, DexBuffer

public class DexBackedField extends BaseFieldReference
    implements Field
{

    public DexBackedField(DexBackedDexFile dexFile, DexReader reader, DexBackedClassDef classDef, int previousFieldIndex, EncodedArrayItemIterator staticInitialValueIterator, org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator annotationIterator, int hiddenApiRestrictions)
    {
        this.dexFile = dexFile;
        this.classDef = classDef;
        startOffset = reader.getOffset();
        int fieldIndexDiff = reader.readLargeUleb128();
        fieldIndex = fieldIndexDiff + previousFieldIndex;
        accessFlags = reader.readSmallUleb128();
        annotationSetOffset = annotationIterator.seekTo(fieldIndex);
        initialValueOffset = staticInitialValueIterator.getReaderOffset();
        initialValue = staticInitialValueIterator.getNextOrNull();
        this.hiddenApiRestrictions = hiddenApiRestrictions;
    }

    public DexBackedField(DexBackedDexFile dexFile, DexReader reader, DexBackedClassDef classDef, int previousFieldIndex, org.jf.dexlib2.dexbacked.util.AnnotationsDirectory.AnnotationIterator annotationIterator, int hiddenApiRestrictions)
    {
        this.dexFile = dexFile;
        this.classDef = classDef;
        startOffset = reader.getOffset();
        int fieldIndexDiff = reader.readLargeUleb128();
        fieldIndex = fieldIndexDiff + previousFieldIndex;
        accessFlags = reader.readSmallUleb128();
        annotationSetOffset = annotationIterator.seekTo(fieldIndex);
        initialValueOffset = 0;
        initialValue = null;
        this.hiddenApiRestrictions = hiddenApiRestrictions;
    }

    public String getName()
    {
        return (String)dexFile.getStringSection().get(dexFile.getBuffer().readSmallUint(getFieldIdItemOffset() + 4));
    }

    public String getType()
    {
        return (String)dexFile.getTypeSection().get(dexFile.getBuffer().readUshort(getFieldIdItemOffset() + 2));
    }

    public String getDefiningClass()
    {
        return classDef.getType();
    }

    public int getAccessFlags()
    {
        return accessFlags;
    }

    public EncodedValue getInitialValue()
    {
        return initialValue;
    }

    public Set getAnnotations()
    {
        return AnnotationsDirectory.getAnnotations(dexFile, annotationSetOffset);
    }

    public Set getHiddenApiRestrictions()
    {
        if(hiddenApiRestrictions == 7)
            return ImmutableSet.of();
        else
            return EnumSet.copyOf(HiddenApiRestriction.getAllFlags(hiddenApiRestrictions));
    }

    public static void skipFields(DexReader reader, int count)
    {
        for(int i = 0; i < count; i++)
        {
            reader.skipUleb128();
            reader.skipUleb128();
        }

    }

    private int getFieldIdItemOffset()
    {
        if(fieldIdItemOffset == 0)
            fieldIdItemOffset = dexFile.getFieldSection().getOffset(fieldIndex);
        return fieldIdItemOffset;
    }

    public int getSize()
    {
        int size = 0;
        DexReader reader = dexFile.getBuffer().readerAt(startOffset);
        reader.readLargeUleb128();
        reader.readSmallUleb128();
        size += reader.getOffset() - startOffset;
        Set annotations = getAnnotations();
        if(!annotations.isEmpty())
            size += 8;
        if(initialValueOffset > 0)
        {
            reader.setOffset(initialValueOffset);
            if(initialValue != null)
            {
                DexBackedEncodedValue.skipFrom(reader);
                size += reader.getOffset() - initialValueOffset;
            }
        }
        DexBackedFieldReference fieldRef = new DexBackedFieldReference(dexFile, fieldIndex);
        size += fieldRef.getSize();
        return size;
    }

    public final DexBackedDexFile dexFile;
    public final ClassDef classDef;
    public final int accessFlags;
    public final EncodedValue initialValue;
    public final int annotationSetOffset;
    public final int fieldIndex;
    private final int startOffset;
    private final int initialValueOffset;
    private final int hiddenApiRestrictions;
    private int fieldIdItemOffset;
}
