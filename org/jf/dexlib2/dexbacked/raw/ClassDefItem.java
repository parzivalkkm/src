// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDefItem.java

package org.jf.dexlib2.dexbacked.raw;

import com.google.common.base.Joiner;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, MapItem, SectionAnnotator, TypeIdItem, 
//            TypeListItem, StringIdItem

public class ClassDefItem
{

    public ClassDefItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public void annotateSection(AnnotatedBytes out)
            {
                classDataAnnotator = annotator.getAnnotator(8192);
                super.annotateSection(out);
            }

            public String getItemName()
            {
                return "class_def_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int classIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "class_idx = %s", new Object[] {
                    TypeIdItem.getReferenceAnnotation(dexFile, classIndex)
                });
                int accessFlags = dexFile.getBuffer().readInt(out.getCursor());
                out.annotate(4, "access_flags = 0x%x: %s", new Object[] {
                    Integer.valueOf(accessFlags), Joiner.on('|').join(AccessFlags.getAccessFlagsForClass(accessFlags))
                });
                int superclassIndex = dexFile.getBuffer().readOptionalUint(out.getCursor());
                out.annotate(4, "superclass_idx = %s", new Object[] {
                    TypeIdItem.getOptionalReferenceAnnotation(dexFile, superclassIndex)
                });
                int interfacesOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "interfaces_off = %s", new Object[] {
                    TypeListItem.getReferenceAnnotation(dexFile, interfacesOffset)
                });
                int sourceFileIdx = dexFile.getBuffer().readOptionalUint(out.getCursor());
                out.annotate(4, "source_file_idx = %s", new Object[] {
                    StringIdItem.getOptionalReferenceAnnotation(dexFile, sourceFileIdx)
                });
                int annotationsOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                if(annotationsOffset == 0)
                    out.annotate(4, "annotations_off = annotations_directory_item[NO_OFFSET]", new Object[0]);
                else
                    out.annotate(4, "annotations_off = annotations_directory_item[0x%x]", new Object[] {
                        Integer.valueOf(annotationsOffset)
                    });
                int classDataOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                if(classDataOffset == 0)
                {
                    out.annotate(4, "class_data_off = class_data_item[NO_OFFSET]", new Object[0]);
                } else
                {
                    out.annotate(4, "class_data_off = class_data_item[0x%x]", new Object[] {
                        Integer.valueOf(classDataOffset)
                    });
                    addClassDataIdentity(classDataOffset, (String)dexFile.getTypeSection().get(classIndex));
                }
                int staticValuesOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                if(staticValuesOffset == 0)
                    out.annotate(4, "static_values_off = encoded_array_item[NO_OFFSET]", new Object[0]);
                else
                    out.annotate(4, "static_values_off = encoded_array_item[0x%x]", new Object[] {
                        Integer.valueOf(staticValuesOffset)
                    });
            }

            private void addClassDataIdentity(int classDataOffset, String classType)
            {
                if(classDataAnnotator != null)
                    classDataAnnotator.setItemIdentity(classDataOffset, classType);
            }

            private SectionAnnotator classDataAnnotator;

            
            {
                classDataAnnotator = null;
            }
        }
;
    }

    public static String asString(DexBackedDexFile dexFile, int classIndex)
    {
        int offset = dexFile.getClassSection().getOffset(classIndex);
        int typeIndex = dexFile.getBuffer().readSmallUint(offset + 0);
        return (String)dexFile.getTypeSection().get(typeIndex);
    }

    public static String[] getClasses(DexBackedDexFile dexFile)
    {
        MapItem mapItem = dexFile.getMapItemForSection(6);
        if(mapItem == null)
            return new String[0];
        int classCount = mapItem.getItemCount();
        String ret[] = new String[classCount];
        for(int i = 0; i < classCount; i++)
            ret[i] = asString(dexFile, i);

        return ret;
    }

    public static final int ITEM_SIZE = 32;
    public static final int CLASS_OFFSET = 0;
    public static final int ACCESS_FLAGS_OFFSET = 4;
    public static final int SUPERCLASS_OFFSET = 8;
    public static final int INTERFACES_OFFSET = 12;
    public static final int SOURCE_FILE_OFFSET = 16;
    public static final int ANNOTATIONS_OFFSET = 20;
    public static final int CLASS_DATA_OFFSET = 24;
    public static final int STATIC_VALUES_OFFSET = 28;
}
