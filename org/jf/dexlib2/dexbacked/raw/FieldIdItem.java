// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, MapItem, SectionAnnotator, TypeIdItem, 
//            StringIdItem

public class FieldIdItem
{

    public FieldIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "field_id_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int classIndex = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "class_idx = %s", new Object[] {
                    TypeIdItem.getReferenceAnnotation(dexFile, classIndex)
                });
                int typeIndex = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "return_type_idx = %s", new Object[] {
                    TypeIdItem.getReferenceAnnotation(dexFile, typeIndex)
                });
                int nameIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "name_idx = %s", new Object[] {
                    StringIdItem.getReferenceAnnotation(dexFile, nameIndex)
                });
            }

        }
;
    }

    public static String asString(DexBackedDexFile dexFile, int fieldIndex)
    {
        int fieldOffset = dexFile.getFieldSection().getOffset(fieldIndex);
        int classIndex = dexFile.getBuffer().readUshort(fieldOffset + 0);
        String classType = (String)dexFile.getTypeSection().get(classIndex);
        int typeIndex = dexFile.getBuffer().readUshort(fieldOffset + 2);
        String fieldType = (String)dexFile.getTypeSection().get(typeIndex);
        int nameIndex = dexFile.getBuffer().readSmallUint(fieldOffset + 4);
        String fieldName = (String)dexFile.getStringSection().get(nameIndex);
        return String.format("%s->%s:%s", new Object[] {
            classType, fieldName, fieldType
        });
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int fieldIndex)
    {
        try
        {
            String fieldString = asString(dexFile, fieldIndex);
            return String.format("field_id_item[%d]: %s", new Object[] {
                Integer.valueOf(fieldIndex), fieldString
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("field_id_item[%d]", new Object[] {
            Integer.valueOf(fieldIndex)
        });
    }

    public static String[] getFields(DexBackedDexFile dexFile)
    {
        MapItem mapItem = dexFile.getMapItemForSection(4);
        if(mapItem == null)
            return new String[0];
        int fieldCount = mapItem.getItemCount();
        String ret[] = new String[fieldCount];
        for(int i = 0; i < fieldCount; i++)
            ret[i] = asString(dexFile, i);

        return ret;
    }

    public static final int ITEM_SIZE = 8;
    public static final int CLASS_OFFSET = 0;
    public static final int TYPE_OFFSET = 2;
    public static final int NAME_OFFSET = 4;
}
