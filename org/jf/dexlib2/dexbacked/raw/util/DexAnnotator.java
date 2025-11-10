// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexAnnotator.java

package org.jf.dexlib2.dexbacked.raw.util;

import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.io.*;
import java.util.*;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.*;
import org.jf.dexlib2.util.AnnotatedBytes;

public class DexAnnotator extends AnnotatedBytes
{

    public DexAnnotator(DexBackedDexFile dexFile, int width)
    {
        super(width);
        this.dexFile = dexFile;
        Iterator iterator = dexFile.getMapItems().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            MapItem mapItem = (MapItem)iterator.next();
            switch(mapItem.getType())
            {
            case 0: // '\0'
                annotators.put(Integer.valueOf(mapItem.getType()), HeaderItem.makeAnnotator(this, mapItem));
                break;

            case 1: // '\001'
                annotators.put(Integer.valueOf(mapItem.getType()), StringIdItem.makeAnnotator(this, mapItem));
                break;

            case 2: // '\002'
                annotators.put(Integer.valueOf(mapItem.getType()), TypeIdItem.makeAnnotator(this, mapItem));
                break;

            case 3: // '\003'
                annotators.put(Integer.valueOf(mapItem.getType()), ProtoIdItem.makeAnnotator(this, mapItem));
                break;

            case 4: // '\004'
                annotators.put(Integer.valueOf(mapItem.getType()), FieldIdItem.makeAnnotator(this, mapItem));
                break;

            case 5: // '\005'
                annotators.put(Integer.valueOf(mapItem.getType()), MethodIdItem.makeAnnotator(this, mapItem));
                break;

            case 6: // '\006'
                annotators.put(Integer.valueOf(mapItem.getType()), ClassDefItem.makeAnnotator(this, mapItem));
                break;

            case 4096: 
                annotators.put(Integer.valueOf(mapItem.getType()), MapItem.makeAnnotator(this, mapItem));
                break;

            case 4097: 
                annotators.put(Integer.valueOf(mapItem.getType()), TypeListItem.makeAnnotator(this, mapItem));
                break;

            case 4098: 
                annotators.put(Integer.valueOf(mapItem.getType()), AnnotationSetRefList.makeAnnotator(this, mapItem));
                break;

            case 4099: 
                annotators.put(Integer.valueOf(mapItem.getType()), AnnotationSetItem.makeAnnotator(this, mapItem));
                break;

            case 8192: 
                annotators.put(Integer.valueOf(mapItem.getType()), ClassDataItem.makeAnnotator(this, mapItem));
                break;

            case 8193: 
                annotators.put(Integer.valueOf(mapItem.getType()), CodeItem.makeAnnotator(this, mapItem));
                break;

            case 8194: 
                annotators.put(Integer.valueOf(mapItem.getType()), StringDataItem.makeAnnotator(this, mapItem));
                break;

            case 8195: 
                annotators.put(Integer.valueOf(mapItem.getType()), DebugInfoItem.makeAnnotator(this, mapItem));
                break;

            case 8196: 
                annotators.put(Integer.valueOf(mapItem.getType()), AnnotationItem.makeAnnotator(this, mapItem));
                break;

            case 8197: 
                annotators.put(Integer.valueOf(mapItem.getType()), EncodedArrayItem.makeAnnotator(this, mapItem));
                break;

            case 8198: 
                annotators.put(Integer.valueOf(mapItem.getType()), AnnotationDirectoryItem.makeAnnotator(this, mapItem));
                break;

            case 7: // '\007'
                annotators.put(Integer.valueOf(mapItem.getType()), CallSiteIdItem.makeAnnotator(this, mapItem));
                break;

            case 8: // '\b'
                annotators.put(Integer.valueOf(mapItem.getType()), MethodHandleItem.makeAnnotator(this, mapItem));
                break;

            case 61440: 
                annotators.put(Integer.valueOf(mapItem.getType()), HiddenApiClassDataItem.makeAnnotator(this, mapItem));
                break;

            default:
                throw new RuntimeException(String.format("Unrecognized item type: 0x%x", new Object[] {
                    Integer.valueOf(mapItem.getType())
                }));
            }
        } while(true);
    }

    public void writeAnnotations(Writer out)
        throws IOException
    {
        List mapItems;
        mapItems = dexFile.getMapItems();
        Ordering ordering = Ordering.from(new Comparator() {

            public int compare(MapItem o1, MapItem o2)
            {
                return Ints.compare(((Integer)DexAnnotator.sectionAnnotationOrder.get(Integer.valueOf(o1.getType()))).intValue(), ((Integer)DexAnnotator.sectionAnnotationOrder.get(Integer.valueOf(o2.getType()))).intValue());
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((MapItem)obj, (MapItem)obj1);
            }

            final DexAnnotator this$0;

            
            {
                this.this$0 = DexAnnotator.this;
                super();
            }
        }
);
        mapItems = ordering.immutableSortedCopy(mapItems);
        if(dexFile instanceof CDexBackedDexFile)
        {
            moveTo(dexFile.getBaseDataOffset() + ((CDexBackedDexFile)dexFile).getDebugInfoOffsetsPos());
            CdexDebugOffsetTable.annotate(this, dexFile.getBuffer());
        }
        for(Iterator iterator = mapItems.iterator(); iterator.hasNext();)
        {
            MapItem mapItem = (MapItem)iterator.next();
            try
            {
                SectionAnnotator annotator = (SectionAnnotator)annotators.get(Integer.valueOf(mapItem.getType()));
                annotator.annotateSection(this);
            }
            catch(Exception ex)
            {
                System.err.println(String.format("There was an error while dumping the %s section", new Object[] {
                    ItemType.getItemTypeName(mapItem.getType())
                }));
                ex.printStackTrace(System.err);
            }
        }

        writeAnnotations(out, dexFile.getBuffer().getBuf(), dexFile.getBuffer().getBaseOffset());
        break MISSING_BLOCK_LABEL_227;
        Exception exception;
        exception;
        writeAnnotations(out, dexFile.getBuffer().getBuf(), dexFile.getBuffer().getBaseOffset());
        throw exception;
    }

    public SectionAnnotator getAnnotator(int itemType)
    {
        return (SectionAnnotator)annotators.get(Integer.valueOf(itemType));
    }

    public final DexBackedDexFile dexFile;
    private final Map annotators = Maps.newHashMap();
    private static final Map sectionAnnotationOrder;

    static 
    {
        sectionAnnotationOrder = Maps.newHashMap();
        int sectionOrder[] = {
            4096, 0, 1, 2, 3, 4, 5, 7, 8, 6, 
            8192, 8193, 8195, 4097, 4098, 4099, 8194, 8196, 8197, 8198, 
            61440
        };
        for(int i = 0; i < sectionOrder.length; i++)
            sectionAnnotationOrder.put(Integer.valueOf(sectionOrder[i]), Integer.valueOf(i));

    }

}
