// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationSetRefList.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator

public class AnnotationSetRefList
{

    public AnnotationSetRefList()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "annotation_set_ref_list";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int size = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "size = %d", new Object[] {
                    Integer.valueOf(size)
                });
                for(int i = 0; i < size; i++)
                {
                    int annotationSetOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                    out.annotate(4, "annotation_set_item[0x%x]", new Object[] {
                        Integer.valueOf(annotationSetOffset)
                    });
                }

            }

            public int getItemAlignment()
            {
                return 4;
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int annotationSetRefListOffset)
    {
        if(annotationSetRefListOffset == 0)
            return "annotation_set_ref_list[NO_OFFSET]";
        else
            return String.format("annotation_set_ref_list[0x%x]", new Object[] {
                Integer.valueOf(annotationSetRefListOffset)
            });
    }

    public static final int SIZE_OFFSET = 0;
    public static final int LIST_OFFSET = 4;
}
