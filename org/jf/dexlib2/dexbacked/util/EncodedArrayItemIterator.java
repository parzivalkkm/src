// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedArrayItemIterator.java

package org.jf.dexlib2.dexbacked.util;

import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.value.DexBackedEncodedValue;
import org.jf.dexlib2.iface.value.EncodedValue;

public abstract class EncodedArrayItemIterator
{
    private static class EncodedArrayItemIteratorImpl extends EncodedArrayItemIterator
    {

        public EncodedValue getNextOrNull()
        {
            if(index < size)
            {
                index++;
                return DexBackedEncodedValue.readFrom(dexFile, reader);
            } else
            {
                return null;
            }
        }

        public void skipNext()
        {
            if(index < size)
            {
                index++;
                DexBackedEncodedValue.skipFrom(reader);
            }
        }

        public int getReaderOffset()
        {
            return reader.getOffset();
        }

        public int getItemCount()
        {
            return size;
        }

        private final DexReader reader;
        private final DexBackedDexFile dexFile;
        private final int size;
        private int index;

        public EncodedArrayItemIteratorImpl(DexBackedDexFile dexFile, int offset)
        {
            index = 0;
            this.dexFile = dexFile;
            reader = dexFile.getDataBuffer().readerAt(offset);
            size = reader.readSmallUleb128();
        }
    }


    public EncodedArrayItemIterator()
    {
    }

    public abstract EncodedValue getNextOrNull();

    public abstract void skipNext();

    public abstract int getReaderOffset();

    public abstract int getItemCount();

    public static EncodedArrayItemIterator newOrEmpty(DexBackedDexFile dexFile, int offset)
    {
        if(offset == 0)
            return EMPTY;
        else
            return new EncodedArrayItemIteratorImpl(dexFile, offset);
    }

    public static final EncodedArrayItemIterator EMPTY = new EncodedArrayItemIterator() {

        public EncodedValue getNextOrNull()
        {
            return null;
        }

        public void skipNext()
        {
        }

        public int getReaderOffset()
        {
            return 0;
        }

        public int getItemCount()
        {
            return 0;
        }

    }
;

}
