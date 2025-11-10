// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableSizeListIterator.java

package org.jf.dexlib2.dexbacked.util;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

public abstract class VariableSizeListIterator
    implements ListIterator
{

    protected VariableSizeListIterator(DexBuffer buffer, int offset, int size)
    {
        reader = buffer.readerAt(offset);
        startOffset = offset;
        this.size = size;
    }

    protected abstract Object readNextItem(DexReader dexreader, int i);

    public int getReaderOffset()
    {
        return reader.getOffset();
    }

    public boolean hasNext()
    {
        return index < size;
    }

    public Object next()
    {
        if(index >= size)
            throw new NoSuchElementException();
        else
            return readNextItem(reader, index++);
    }

    public boolean hasPrevious()
    {
        return index > 0;
    }

    public Object previous()
    {
        int targetIndex = index - 1;
        reader.setOffset(startOffset);
        for(index = 0; index < targetIndex;)
            readNextItem(reader, index++);

        return readNextItem(reader, index++);
    }

    public int nextIndex()
    {
        return index;
    }

    public int previousIndex()
    {
        return index - 1;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void set(Object t)
    {
        throw new UnsupportedOperationException();
    }

    public void add(Object t)
    {
        throw new UnsupportedOperationException();
    }

    private DexReader reader;
    protected final int size;
    private final int startOffset;
    private int index;
}
