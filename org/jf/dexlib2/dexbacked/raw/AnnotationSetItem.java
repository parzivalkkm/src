// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSetItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, AnnotationItem

public class AnnotationSetItem
{

    public AnnotationSetItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "annotation_set_item";
            }

            public void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int size = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "size = %d", new Object[] {
                    Integer.valueOf(size)
                });
                for(int i = 0; i < size; i++)
                {
                    int annotationOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                    out.annotate(4, AnnotationItem.getReferenceAnnotation(dexFile, annotationOffset), new Object[0]);
                }

            }

            public int getItemAlignment()
            {
                return 4;
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int annotationSetOffset)
    {
        if(annotationSetOffset == 0)
            return "annotation_set_item[NO_OFFSET]";
        else
            return String.format("annotation_set_item[0x%x]", new Object[] {
                Integer.valueOf(annotationSetOffset)
            });
    }

    public static final int SIZE_OFFSET = 0;
    public static final int LIST_OFFSET = 4;
}
