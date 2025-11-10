// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableSizeIterator.java

package org.jf.dexlib2.dexbacked.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

public abstract class VariableSizeIterator
    implements Iterator
{

    protected VariableSizeIterator(DexBuffer buffer, int offset, int size)
    {
        reader = buffer.readerAt(offset);
        this.size = size;
    }

    protected VariableSizeIterator(DexReader reader, int size)
    {
        this.reader = reader;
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

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    private final DexReader reader;
    protected final int size;
    private int index;
}
