// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, SectionAnnotator

public class MapItem
{

    public MapItem(DexBackedDexFile dexFile, int offset)
    {
        this.dexFile = dexFile;
        this.offset = offset;
    }

    public int getType()
    {
        return dexFile.getDataBuffer().readUshort(offset + 0);
    }

    public String getName()
    {
        return ItemType.getItemTypeName(getType());
    }

    public int getItemCount()
    {
        return dexFile.getDataBuffer().readSmallUint(offset + 4);
    }

    public int getOffset()
    {
        return dexFile.getDataBuffer().readSmallUint(offset + 8);
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "map_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int itemType = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "type = 0x%x: %s", new Object[] {
                    Integer.valueOf(itemType), ItemType.getItemTypeName(itemType)
                });
                out.annotate(2, "unused", new Object[0]);
                int size = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "size = %d", new Object[] {
                    Integer.valueOf(size)
                });
                int offset = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "offset = 0x%x", new Object[] {
                    Integer.valueOf(offset)
                });
            }

            public void annotateSection(AnnotatedBytes out)
            {
                out.moveTo(sectionOffset);
                int mapItemCount = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "size = %d", new Object[] {
                    Integer.valueOf(mapItemCount)
                });
                super.annotateSectionInner(out, mapItemCount);
            }

        }
;
    }

    public static final int ITEM_SIZE = 12;
    public static final int TYPE_OFFSET = 0;
    public static final int SIZE_OFFSET = 4;
    public static final int OFFSET_OFFSET = 8;
    private final DexBackedDexFile dexFile;
    private final int offset;
}
