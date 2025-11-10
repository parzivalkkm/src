// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SectionAnnotator.java

package org.jf.dexlib2.dexbacked.raw;

import com.google.common.collect.Maps;
import java.util.Map;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AlignmentUtils;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, MapItem

public abstract class SectionAnnotator
{

    public SectionAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        itemIdentities = Maps.newHashMap();
        this.annotator = annotator;
        dexFile = annotator.dexFile;
        itemType = mapItem.getType();
        if(mapItem.getType() >= 4096)
            sectionOffset = mapItem.getOffset() + dexFile.getBaseDataOffset();
        else
            sectionOffset = mapItem.getOffset();
        itemCount = mapItem.getItemCount();
    }

    public abstract String getItemName();

    protected abstract void annotateItem(AnnotatedBytes annotatedbytes, int i, String s);

    public void annotateSection(AnnotatedBytes out)
    {
        out.moveTo(sectionOffset);
        annotateSectionInner(out, itemCount);
    }

    protected int getItemOffset(int itemIndex, int currentOffset)
    {
        return AlignmentUtils.alignOffset(currentOffset, getItemAlignment());
    }

    protected void annotateSectionInner(AnnotatedBytes out, int itemCount)
    {
        String itemName = getItemName();
        if(itemCount > 0)
        {
            out.annotate(0, "", new Object[0]);
            out.annotate(0, "-----------------------------", new Object[0]);
            out.annotate(0, "%s section", new Object[] {
                itemName
            });
            out.annotate(0, "-----------------------------", new Object[0]);
            out.annotate(0, "", new Object[0]);
            for(int i = 0; i < itemCount; i++)
            {
                out.moveTo(getItemOffset(i, out.getCursor()));
                String itemIdentity = getItemIdentity(out.getCursor());
                if(itemIdentity != null)
                    out.annotate(0, "[%d] %s: %s", new Object[] {
                        Integer.valueOf(i), itemName, itemIdentity
                    });
                else
                    out.annotate(0, "[%d] %s", new Object[] {
                        Integer.valueOf(i), itemName
                    });
                out.indent();
                annotateItem(out, i, itemIdentity);
                out.deindent();
            }

        }
    }

    private String getItemIdentity(int itemOffset)
    {
        return (String)itemIdentities.get(Integer.valueOf(itemOffset));
    }

    public void setItemIdentity(int itemOffset, String identity)
    {
        itemIdentities.put(Integer.valueOf(itemOffset + dexFile.getBaseDataOffset()), identity);
    }

    public int getItemAlignment()
    {
        return 1;
    }

    public final DexAnnotator annotator;
    public final DexBackedDexFile dexFile;
    public final int itemType;
    public final int sectionOffset;
    public final int itemCount;
    protected Map itemIdentities;
}
