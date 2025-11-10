// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, EncodedValue

public class AnnotationItem
{

    public AnnotationItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "annotation_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int visibility = dexFile.getBuffer().readUbyte(out.getCursor());
                out.annotate(1, "visibility = %d: %s", new Object[] {
                    Integer.valueOf(visibility), AnnotationItem.getAnnotationVisibility(visibility)
                });
                DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                EncodedValue.annotateEncodedAnnotation(dexFile, out, reader);
            }

        }
;
    }

    private static String getAnnotationVisibility(int visibility)
    {
        switch(visibility)
        {
        case 0: // '\0'
            return "build";

        case 1: // '\001'
            return "runtime";

        case 2: // '\002'
            return "system";
        }
        return "invalid visibility";
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int annotationItemOffset)
    {
        try
        {
            DexReader reader = dexFile.getDataBuffer().readerAt(annotationItemOffset);
            reader.readUbyte();
            int typeIndex = reader.readSmallUleb128();
            String annotationType = (String)dexFile.getTypeSection().get(typeIndex);
            return String.format("annotation_item[0x%x]: %s", new Object[] {
                Integer.valueOf(annotationItemOffset), annotationType
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("annotation_item[0x%x]", new Object[] {
            Integer.valueOf(annotationItemOffset)
        });
    }

    public static final int VISIBILITY_OFFSET = 0;
    public static final int ANNOTATION_OFFSET = 1;

}
