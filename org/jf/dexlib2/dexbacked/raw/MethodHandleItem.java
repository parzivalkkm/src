// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodHandleItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.MethodHandleType;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, FieldIdItem, MethodIdItem

public class MethodHandleItem
{

    public MethodHandleItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "method_handle_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int methodHandleType = dexFile.getBuffer().readUshort(out.getCursor());
                out.annotate(2, "type = %s", new Object[] {
                    MethodHandleType.toString(methodHandleType)
                });
                out.annotate(2, "unused", new Object[0]);
                int fieldOrMethodId = dexFile.getBuffer().readUshort(out.getCursor());
                String fieldOrMethodDescriptor;
                switch(methodHandleType)
                {
                case 0: // '\0'
                case 1: // '\001'
                case 2: // '\002'
                case 3: // '\003'
                    fieldOrMethodDescriptor = FieldIdItem.getReferenceAnnotation(dexFile, fieldOrMethodId);
                    break;

                case 4: // '\004'
                case 5: // '\005'
                case 6: // '\006'
                case 7: // '\007'
                case 8: // '\b'
                    fieldOrMethodDescriptor = MethodIdItem.getReferenceAnnotation(dexFile, fieldOrMethodId);
                    break;

                default:
                    throw new ExceptionWithContext("Invalid method handle type: %d", new Object[] {
                        Integer.valueOf(methodHandleType)
                    });
                }
                out.annotate(2, "field_or_method_id = %s", new Object[] {
                    fieldOrMethodDescriptor
                });
                out.annotate(2, "unused", new Object[0]);
            }

        }
;
    }

    public static final int ITEM_SIZE = 8;
    public static final int METHOD_HANDLE_TYPE_OFFSET = 0;
    public static final int MEMBER_ID_OFFSET = 4;
}
