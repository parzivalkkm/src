// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import java.io.PrintStream;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;
import org.jf.util.StringUtils;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator

public class StringIdItem
{

    public StringIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "string_id_item";
            }

            public void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int stringDataOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                try
                {
                    String stringValue = (String)dexFile.getStringSection().get(itemIndex);
                    out.annotate(4, "string_data_item[0x%x]: \"%s\"", new Object[] {
                        Integer.valueOf(stringDataOffset), StringUtils.escapeString(stringValue)
                    });
                    return;
                }
                catch(Exception ex)
                {
                    System.err.print("Error while resolving string value at index: ");
                    System.err.print(itemIndex);
                    ex.printStackTrace(System.err);
                    out.annotate(4, "string_id_item[0x%x]", new Object[] {
                        Integer.valueOf(stringDataOffset)
                    });
                    return;
                }
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int stringIndex)
    {
        return getReferenceAnnotation(dexFile, stringIndex, false);
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int stringIndex, boolean quote)
    {
        try
        {
            String string = (String)dexFile.getStringSection().get(stringIndex);
            if(quote)
                string = String.format("\"%s\"", new Object[] {
                    StringUtils.escapeString(string)
                });
            return String.format("string_id_item[%d]: %s", new Object[] {
                Integer.valueOf(stringIndex), string
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("string_id_item[%d]", new Object[] {
            Integer.valueOf(stringIndex)
        });
    }

    public static String getOptionalReferenceAnnotation(DexBackedDexFile dexFile, int stringIndex)
    {
        return getOptionalReferenceAnnotation(dexFile, stringIndex, false);
    }

    public static String getOptionalReferenceAnnotation(DexBackedDexFile dexFile, int stringIndex, boolean quote)
    {
        if(stringIndex == -1)
            return "string_id_item[NO_INDEX]";
        else
            return getReferenceAnnotation(dexFile, stringIndex, quote);
    }

    public static final int ITEM_SIZE = 4;
}
