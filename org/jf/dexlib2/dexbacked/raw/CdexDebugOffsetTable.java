// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CdexDebugOffsetTable.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.dexbacked.reference.DexBackedMethodReference;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            ItemType, SectionAnnotator

public class CdexDebugOffsetTable
{

    public CdexDebugOffsetTable()
    {
    }

    public static void annotate(DexAnnotator annotator, DexBuffer buffer)
    {
        DexReader reader = buffer.readerAt(annotator.getCursor());
        SectionAnnotator debugInfoAnnotator = annotator.getAnnotator(8195);
        int methodCount = annotator.dexFile.getMethodSection().size();
        for(int methodIndex = 0; methodIndex < methodCount; methodIndex += 16)
        {
            annotator.annotate(0, "Offset chuck for methods %d-%d", new Object[] {
                Integer.valueOf(methodIndex), Integer.valueOf(Math.min(methodIndex + 16, methodCount))
            });
            annotator.indent();
            int bitmask = reader.readUbyte() << 8;
            bitmask |= reader.readUbyte();
            StringBuilder sb = new StringBuilder();
            for(int i = 0; i < 16; i++)
                sb.append(bitmask >> i & 1);

            annotator.annotate(2, "bitmask: 0b%s", new Object[] {
                sb.reverse()
            });
            int debugOffset = ((CDexBackedDexFile)annotator.dexFile).getDebugInfoBase();
            for(int i = 0; i < 16; i++)
            {
                if((bitmask & 1) != 0)
                {
                    int offsetDelta = reader.readBigUleb128();
                    debugOffset += offsetDelta;
                    annotator.annotateTo(reader.getOffset(), "[method_id: %d]: offset_delta: %d  (offset=0x%x)", new Object[] {
                        Integer.valueOf(methodIndex + i), Integer.valueOf(offsetDelta), Integer.valueOf(debugOffset)
                    });
                    debugInfoAnnotator.setItemIdentity(debugOffset, ((DexBackedMethodReference)annotator.dexFile.getMethodSection().get(methodIndex + i)).toString());
                }
                bitmask >>= 1;
            }

            annotator.deindent();
        }

    }
}
