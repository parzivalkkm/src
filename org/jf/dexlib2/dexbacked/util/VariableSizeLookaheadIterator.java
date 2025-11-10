// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VariableSizeLookaheadIterator.java

package org.jf.dexlib2.dexbacked.util;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.DexReader;

public abstract class VariableSizeLookaheadIterator extends AbstractIterator
    implements Iterator
{

    protected VariableSizeLookaheadIterator(DexBuffer buffer, int offset)
    {
        reader = buffer.readerAt(offset);
    }

    protected abstract Object readNextItem(DexReader dexreader);

    protected Object computeNext()
    {
        return readNextItem(reader);
    }

    public final int getReaderOffset()
    {
        return reader.getOffset();
    }

    private final DexReader reader;
}
