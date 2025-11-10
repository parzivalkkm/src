// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, StringIdItem

public class TypeIdItem
{

    public TypeIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "type_id_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int stringIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, StringIdItem.getReferenceAnnotation(dexFile, stringIndex), new Object[0]);
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int typeIndex)
    {
        try
        {
            String typeString = (String)dexFile.getTypeSection().get(typeIndex);
            return String.format("type_id_item[%d]: %s", new Object[] {
                Integer.valueOf(typeIndex), typeString
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("type_id_item[%d]", new Object[] {
            Integer.valueOf(typeIndex)
        });
    }

    public static String getOptionalReferenceAnnotation(DexBackedDexFile dexFile, int typeIndex)
    {
        if(typeIndex == -1)
            return "type_id_item[NO_INDEX]";
        else
            return getReferenceAnnotation(dexFile, typeIndex);
    }

    public static final int ITEM_SIZE = 4;
}
