// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableSizeCollection.java

package org.jf.dexlib2.dexbacked.util;

import java.util.AbstractCollection;
import java.util.Iterator;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

// Referenced classes of package org.jf.dexlib2.dexbacked.util:
//            VariableSizeIterator

public abstract class VariableSizeCollection extends AbstractCollection
{

    public VariableSizeCollection(DexBuffer buffer, int offset, int size)
    {
        this.buffer = buffer;
        this.offset = offset;
        this.size = size;
    }

    protected abstract Object readNextItem(DexReader dexreader, int i);

    public VariableSizeIterator iterator()
    {
        return new VariableSizeIterator(buffer, offset, size) {

            protected Object readNextItem(DexReader reader, int index)
            {
                return VariableSizeCollection.this.readNextItem(reader, index);
            }

            final VariableSizeCollection this$0;

            
            {
                this.this$0 = VariableSizeCollection.this;
                super(buffer, offset, size);
            }
        }
;
    }

    public int size()
    {
        return size;
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private final DexBuffer buffer;
    private final int offset;
    private final int size;
}
