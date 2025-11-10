// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeListItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, TypeIdItem

public class TypeListItem
{

    public TypeListItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "type_list";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int size = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "size: %d", new Object[] {
                    Integer.valueOf(size)
                });
                for(int i = 0; i < size; i++)
                {
                    int typeIndex = dexFile.getBuffer().readUshort(out.getCursor());
                    out.annotate(2, TypeIdItem.getReferenceAnnotation(dexFile, typeIndex), new Object[0]);
                }

            }

            public int getItemAlignment()
            {
                return 4;
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int typeListOffset)
    {
        if(typeListOffset == 0)
            return "type_list_item[NO_OFFSET]";
        try
        {
            String typeList = asString(dexFile, typeListOffset);
            return String.format("type_list_item[0x%x]: %s", new Object[] {
                Integer.valueOf(typeListOffset), typeList
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("type_list_item[0x%x]", new Object[] {
            Integer.valueOf(typeListOffset)
        });
    }

    public static String asString(DexBackedDexFile dexFile, int typeListOffset)
    {
        if(typeListOffset == 0)
            return "";
        StringBuilder sb = new StringBuilder();
        int size = dexFile.getDataBuffer().readSmallUint(typeListOffset);
        for(int i = 0; i < size; i++)
        {
            int typeIndex = dexFile.getDataBuffer().readUshort(typeListOffset + 4 + i * 2);
            String type = (String)dexFile.getTypeSection().get(typeIndex);
            sb.append(type);
        }

        return sb.toString();
    }

    public static final int SIZE_OFFSET = 0;
    public static final int LIST_OFFSET = 4;
}
