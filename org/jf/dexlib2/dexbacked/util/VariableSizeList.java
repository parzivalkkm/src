// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableSizeList.java

package org.jf.dexlib2.dexbacked.util;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

// Referenced classes of package org.jf.dexlib2.dexbacked.util:
//            VariableSizeListIterator

public abstract class VariableSizeList extends AbstractSequentialList
{

    public VariableSizeList(DexBuffer buffer, int offset, int size)
    {
        this.buffer = buffer;
        this.offset = offset;
        this.size = size;
    }

    protected abstract Object readNextItem(DexReader dexreader, int i);

    public VariableSizeListIterator listIterator()
    {
        return listIterator(0);
    }

    public int size()
    {
        return size;
    }

    public VariableSizeListIterator listIterator(int index)
    {
        VariableSizeListIterator iterator = new VariableSizeListIterator(buffer, offset, size) {

            protected Object readNextItem(DexReader reader, int index)
            {
                return VariableSizeList.this.readNextItem(reader, index);
            }

            final VariableSizeList this$0;

            
            {
                this.this$0 = VariableSizeList.this;
                super(buffer, offset, size);
            }
        }
;
        for(int i = 0; i < index; i++)
            iterator.next();

        return iterator;
    }

    public volatile ListIterator listIterator(int i)
    {
        return listIterator(i);
    }

    public volatile ListIterator listIterator()
    {
        return listIterator();
    }

    private final DexBuffer buffer;
    private final int offset;
    private final int size;
}
