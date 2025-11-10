// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedArrayItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, EncodedValue

public class EncodedArrayItem
{

    public EncodedArrayItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "encoded_array_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                org.jf.dexlib2.dexbacked.DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                EncodedValue.annotateEncodedArray(dexFile, out, reader);
            }

        }
;
    }
}
