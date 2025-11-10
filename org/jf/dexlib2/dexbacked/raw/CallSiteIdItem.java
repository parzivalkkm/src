// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallSiteIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.dexbacked.value.DexBackedArrayEncodedValue;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator

public class CallSiteIdItem
{

    public CallSiteIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "call_site_id_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int callSiteOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                DexBackedArrayEncodedValue arrayEncodedValue = new DexBackedArrayEncodedValue(dexFile, dexFile.getDataBuffer().readerAt(callSiteOffset));
                out.annotate(4, "call_site_id_item[0x%x] = %s", new Object[] {
                    Integer.valueOf(callSiteOffset), arrayEncodedValue
                });
            }

        }
;
    }

    public static final int ITEM_SIZE = 4;
}
