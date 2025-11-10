// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProtoIdItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, MapItem, TypeListItem, SectionAnnotator, 
//            StringIdItem, TypeIdItem

public class ProtoIdItem
{

    public ProtoIdItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "proto_id_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int shortyIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "shorty_idx = %s", new Object[] {
                    StringIdItem.getReferenceAnnotation(dexFile, shortyIndex)
                });
                int returnTypeIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "return_type_idx = %s", new Object[] {
                    TypeIdItem.getReferenceAnnotation(dexFile, returnTypeIndex)
                });
                int parametersOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "parameters_off = %s", new Object[] {
                    TypeListItem.getReferenceAnnotation(dexFile, parametersOffset)
                });
            }

        }
;
    }

    public static String getReferenceAnnotation(DexBackedDexFile dexFile, int protoIndex)
    {
        try
        {
            String protoString = asString(dexFile, protoIndex);
            return String.format("proto_id_item[%d]: %s", new Object[] {
                Integer.valueOf(protoIndex), protoString
            });
        }
        catch(Exception ex)
        {
            ex.printStackTrace(System.err);
        }
        return String.format("proto_id_item[%d]", new Object[] {
            Integer.valueOf(protoIndex)
        });
    }

    public static String asString(DexBackedDexFile dexFile, int protoIndex)
    {
        int offset = dexFile.getProtoSection().getOffset(protoIndex);
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        int parametersOffset = dexFile.getBuffer().readSmallUint(offset + 8);
        sb.append(TypeListItem.asString(dexFile, parametersOffset));
        sb.append(")");
        int returnTypeIndex = dexFile.getBuffer().readSmallUint(offset + 4);
        String returnType = (String)dexFile.getTypeSection().get(returnTypeIndex);
        sb.append(returnType);
        return sb.toString();
    }

    public static String[] getProtos(DexBackedDexFile dexFile)
    {
        MapItem mapItem = dexFile.getMapItemForSection(3);
        if(mapItem == null)
            return new String[0];
        int protoCount = mapItem.getItemCount();
        String ret[] = new String[protoCount];
        for(int i = 0; i < protoCount; i++)
            ret[i] = asString(dexFile, i);

        return ret;
    }

    public static final int ITEM_SIZE = 12;
    public static final int SHORTY_OFFSET = 0;
    public static final int RETURN_TYPE_OFFSET = 4;
    public static final int PARAMETERS_OFFSET = 8;
}
