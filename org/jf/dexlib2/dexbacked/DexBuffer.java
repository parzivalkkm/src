// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBuffer.java

package org.jf.dexlib2.dexbacked;

import java.util.Arrays;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexReader

public class DexBuffer
{

    public DexBuffer(byte buf[])
    {
        this(buf, 0);
    }

    public DexBuffer(byte buf[], int offset)
    {
        this.buf = buf;
        baseOffset = offset;
    }

    public int readSmallUint(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        int result = buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8 | (buf[offset + 2] & 0xff) << 16 | buf[offset + 3] << 24;
        if(result < 0)
            throw new ExceptionWithContext("Encountered small uint that is out of range at offset 0x%x", new Object[] {
                Integer.valueOf(offset)
            });
        else
            return result;
    }

    public int readOptionalUint(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        int result = buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8 | (buf[offset + 2] & 0xff) << 16 | buf[offset + 3] << 24;
        if(result < -1)
            throw new ExceptionWithContext("Encountered optional uint that is out of range at offset 0x%x", new Object[] {
                Integer.valueOf(offset)
            });
        else
            return result;
    }

    public int readUshort(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        return buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8;
    }

    public int readUbyte(int offset)
    {
        return buf[offset + baseOffset] & 0xff;
    }

    public long readLong(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        return (long)(buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8 | (buf[offset + 2] & 0xff) << 16) | ((long)buf[offset + 3] & 255L) << 24 | ((long)buf[offset + 4] & 255L) << 32 | ((long)buf[offset + 5] & 255L) << 40 | ((long)buf[offset + 6] & 255L) << 48 | (long)buf[offset + 7] << 56;
    }

    public int readLongAsSmallUint(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        long result = (long)(buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8 | (buf[offset + 2] & 0xff) << 16) | ((long)buf[offset + 3] & 255L) << 24 | ((long)buf[offset + 4] & 255L) << 32 | ((long)buf[offset + 5] & 255L) << 40 | ((long)buf[offset + 6] & 255L) << 48 | (long)buf[offset + 7] << 56;
        if(result < 0L || result > 0x7fffffffL)
            throw new ExceptionWithContext("Encountered out-of-range ulong at offset 0x%x", new Object[] {
                Integer.valueOf(offset)
            });
        else
            return (int)result;
    }

    public int readInt(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        return buf[offset] & 0xff | (buf[offset + 1] & 0xff) << 8 | (buf[offset + 2] & 0xff) << 16 | buf[offset + 3] << 24;
    }

    public int readShort(int offset)
    {
        byte buf[] = this.buf;
        offset += baseOffset;
        return buf[offset] & 0xff | buf[offset + 1] << 8;
    }

    public int readByte(int offset)
    {
        return buf[baseOffset + offset];
    }

    public byte[] readByteRange(int start, int length)
    {
        return Arrays.copyOfRange(buf, baseOffset + start, baseOffset + start + length);
    }

    public DexReader readerAt(int offset)
    {
        return new DexReader(this, offset);
    }

    public byte[] getBuf()
    {
        return buf;
    }

    public int getBaseOffset()
    {
        return baseOffset;
    }

    final byte buf[];
    final int baseOffset;
}
