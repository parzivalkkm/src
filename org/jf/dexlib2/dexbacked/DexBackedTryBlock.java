// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedTryBlock.java

package org.jf.dexlib2.dexbacked;

import java.util.List;
import org.jf.dexlib2.base.BaseTryBlock;
import org.jf.dexlib2.dexbacked.raw.CodeItem;
import org.jf.dexlib2.dexbacked.util.VariableSizeList;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexReader, DexBackedDexFile, DexBuffer, DexBackedCatchAllExceptionHandler, 
//            DexBackedTypedExceptionHandler, DexBackedExceptionHandler

public class DexBackedTryBlock extends BaseTryBlock
{

    public DexBackedTryBlock(DexBackedDexFile dexFile, int tryItemOffset, int handlersStartOffset)
    {
        this.dexFile = dexFile;
        this.tryItemOffset = tryItemOffset;
        this.handlersStartOffset = handlersStartOffset;
    }

    public int getStartCodeAddress()
    {
        return dexFile.getDataBuffer().readSmallUint(tryItemOffset + 0);
    }

    public int getCodeUnitCount()
    {
        return dexFile.getDataBuffer().readUshort(tryItemOffset + 4);
    }

    public List getExceptionHandlers()
    {
        DexReader reader = dexFile.getDataBuffer().readerAt(handlersStartOffset + dexFile.getDataBuffer().readUshort(tryItemOffset + 6));
        int encodedSize = reader.readSleb128();
        if(encodedSize > 0)
        {
            return new VariableSizeList(dexFile.getDataBuffer(), reader.getOffset(), encodedSize) {

                protected DexBackedTypedExceptionHandler readNextItem(DexReader reader, int index)
                {
                    return new DexBackedTypedExceptionHandler(dexFile, reader);
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final DexBackedTryBlock this$0;

            
            {
                this.this$0 = DexBackedTryBlock.this;
                super(buffer, offset, size);
            }
            }
;
        } else
        {
            int sizeWithCatchAll = -1 * encodedSize + 1;
            return new VariableSizeList(reader.getOffset(), sizeWithCatchAll, sizeWithCatchAll) {

                protected DexBackedExceptionHandler readNextItem(DexReader dexReader, int index)
                {
                    if(index == sizeWithCatchAll - 1)
                        return new DexBackedCatchAllExceptionHandler(dexReader);
                    else
                        return new DexBackedTypedExceptionHandler(dexFile, dexReader);
                }

                protected volatile Object readNextItem(DexReader dexreader, int i)
                {
                    return readNextItem(dexreader, i);
                }

                final int val$sizeWithCatchAll;
                final DexBackedTryBlock this$0;

            
            {
                this.this$0 = DexBackedTryBlock.this;
                sizeWithCatchAll = i;
                super(buffer, offset, size);
            }
            }
;
        }
    }

    public final DexBackedDexFile dexFile;
    private final int tryItemOffset;
    private final int handlersStartOffset;
}
