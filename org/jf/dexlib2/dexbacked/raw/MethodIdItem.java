// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, MapItem, ProtoIdItem, SectionAnnotator, 
//            TypeIdItem, StringIdItem

public class MethodIdItem
{

    public MethodIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "method_id_item";
            }

            public void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int classIndex = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "class_idx = %s", new Object[] {
                    TypeIdItem.getReferenceAnnotation(dexFile, classIndex)
                });
                int protoIndex = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "proto_idx = %s", new Object[] {
                    ProtoIdItem.getReferenceAnnotation(dexFile, protoIndex)
                });
                int nameIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "name_idx = %s", new Object[] {
                    StringIdItem.getReferenceAnnotation(dexFile, nameIndex)
                });
            }

        }
;
    }

    public static String asString(DexBackedDexFile dexFile, int methodIndex)
    {
        int methodOffset = dexFile.getMethodSection().getOffset(methodIndex);
        int classIndex = dexFile.getBuffer().readUshort(methodOffset + 0);
        String classType = (String)dexFile.getTypeSection().get(classIndex);
        int protoIndex = dexFile.getBuffer().readUshort(methodOffset + 2);
        String protoString = ProtoIdItem.asString(dexFile, protoIndex);
        int nameIndex = dexFile.getBuffer().readSmallUint(methodOffset + 4);
        String methodName = (String)dexFile.getStringSection().get(nameIndex);
        return String.format("%s->%s%s", new Object[] {
            classType, methodName, protoString
        });
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int methodIndex)
    {
        try
        {
            String methodString = asString(dexFile, methodIndex);
            return String.format("method_id_item[%d]: %s", new Object[] {
                Integer.valueOf(methodIndex), methodString
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("method_id_item[%d]", new Object[] {
            Integer.valueOf(methodIndex)
        });
    }

    public static String[] getMethods(DexBackedDexFile dexFile)
    {
        MapItem mapItem = dexFile.getMapItemForSection(5);
        if(mapItem == null)
            return new String[0];
        int methodCount = mapItem.getItemCount();
        String ret[] = new String[methodCount];
        for(int i = 0; i < methodCount; i++)
            ret[i] = asString(dexFile, i);

        return ret;
    }

    public static final int ITEM_SIZE = 8;
    public static final int CLASS_OFFSET = 0;
    public static final int PROTO_OFFSET = 2;
    public static final int NAME_OFFSET = 4;
}
