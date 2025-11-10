// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexReader.java

package org.jf.dexlib2.dexbacked;

import org.jf.util.ExceptionWithContext;
import org.jf.util.Utf8Utils;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBuffer

public class DexReader
{

    public DexReader(DexBuffer dexBuf, int offset)
    {
        this.dexBuf = dexBuf;
        this.offset = offset;
    }

    public int getOffset()
    {
        return offset;
    }

    public void setOffset(int offset)
    {
        this.offset = offset;
    }

    public int readSleb128()
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result <= 127)
        {
            result = (result << 25) >> 25;
        } else
        {
            int currentByteValue = buf[end++] & 0xff;
            result = result & 0x7f | (currentByteValue & 0x7f) << 7;
            if(currentByteValue <= 127)
            {
                result = (result << 18) >> 18;
            } else
            {
                currentByteValue = buf[end++] & 0xff;
                result |= (currentByteValue & 0x7f) << 14;
                if(currentByteValue <= 127)
                {
                    result = (result << 11) >> 11;
                } else
                {
                    currentByteValue = buf[end++] & 0xff;
                    result |= (currentByteValue & 0x7f) << 21;
                    if(currentByteValue <= 127)
                    {
                        result = (result << 4) >> 4;
                    } else
                    {
                        currentByteValue = buf[end++] & 0xff;
                        if(currentByteValue > 127)
                            throw new ExceptionWithContext("Invalid sleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                        result |= currentByteValue << 28;
                    }
                }
            }
        }
        offset = end - dexBuf.baseOffset;
        return result;
    }

    public int peekSleb128Size()
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result > 127)
        {
            int currentByteValue = buf[end++] & 0xff;
            if(currentByteValue > 127)
            {
                currentByteValue = buf[end++] & 0xff;
                if(currentByteValue > 127)
                {
                    currentByteValue = buf[end++] & 0xff;
                    if(currentByteValue > 127)
                    {
                        currentByteValue = buf[end++] & 0xff;
                        if(currentByteValue > 127)
                            throw new ExceptionWithContext("Invalid sleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                    }
                }
            }
        }
        return end - (dexBuf.baseOffset + offset);
    }

    public int readSmallUleb128()
    {
        return readUleb128(false);
    }

    public int peekSmallUleb128Size()
    {
        return peekUleb128Size(false);
    }

    private int readUleb128(boolean allowLarge)
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result > 127)
        {
            int currentByteValue = buf[end++] & 0xff;
            result = result & 0x7f | (currentByteValue & 0x7f) << 7;
            if(currentByteValue > 127)
            {
                currentByteValue = buf[end++] & 0xff;
                result |= (currentByteValue & 0x7f) << 14;
                if(currentByteValue > 127)
                {
                    currentByteValue = buf[end++] & 0xff;
                    result |= (currentByteValue & 0x7f) << 21;
                    if(currentByteValue > 127)
                    {
                        currentByteValue = buf[end++];
                        if(currentByteValue < 0)
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                        if((currentByteValue & 0xf) > 7 && !allowLarge)
                            throw new ExceptionWithContext("Encountered valid uleb128 that is out of range at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                        result |= currentByteValue << 28;
                    }
                }
            }
        }
        offset = end - dexBuf.baseOffset;
        return result;
    }

    private int peekUleb128Size(boolean allowLarge)
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result > 127)
        {
            int currentByteValue = buf[end++] & 0xff;
            if(currentByteValue > 127)
            {
                currentByteValue = buf[end++] & 0xff;
                if(currentByteValue > 127)
                {
                    currentByteValue = buf[end++] & 0xff;
                    if(currentByteValue > 127)
                    {
                        currentByteValue = buf[end++];
                        if(currentByteValue < 0)
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                        if((currentByteValue & 0xf) > 7 && !allowLarge)
                            throw new ExceptionWithContext("Encountered valid uleb128 that is out of range at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                    }
                }
            }
        }
        return end - (dexBuf.baseOffset + offset);
    }

    public int readLargeUleb128()
    {
        return readUleb128(true);
    }

    public int readBigUleb128()
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result > 127)
        {
            int currentByteValue = buf[end++] & 0xff;
            result = result & 0x7f | (currentByteValue & 0x7f) << 7;
            if(currentByteValue > 127)
            {
                currentByteValue = buf[end++] & 0xff;
                result |= (currentByteValue & 0x7f) << 14;
                if(currentByteValue > 127)
                {
                    currentByteValue = buf[end++] & 0xff;
                    result |= (currentByteValue & 0x7f) << 21;
                    if(currentByteValue > 127)
                    {
                        currentByteValue = buf[end++];
                        if(currentByteValue < 0)
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                        result |= currentByteValue << 28;
                    }
                }
            }
        }
        offset = end - dexBuf.baseOffset;
        return result;
    }

    public int peekBigUleb128Size()
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = buf[end++] & 0xff;
        if(result > 127)
        {
            int currentByteValue = buf[end++] & 0xff;
            if(currentByteValue > 127)
            {
                currentByteValue = buf[end++] & 0xff;
                if(currentByteValue > 127)
                {
                    currentByteValue = buf[end++] & 0xff;
                    if(currentByteValue > 127)
                    {
                        currentByteValue = buf[end++];
                        if(currentByteValue < 0)
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                    }
                }
            }
        }
        return end - (dexBuf.baseOffset + offset);
    }

    public void skipUleb128()
    {
        int end = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        byte currentByteValue = buf[end++];
        if(currentByteValue < 0)
        {
            currentByteValue = buf[end++];
            if(currentByteValue < 0)
            {
                currentByteValue = buf[end++];
                if(currentByteValue < 0)
                {
                    currentByteValue = buf[end++];
                    if(currentByteValue < 0)
                    {
                        currentByteValue = buf[end++];
                        if(currentByteValue < 0)
                            throw new ExceptionWithContext("Invalid uleb128 integer encountered at offset 0x%x", new Object[] {
                                Integer.valueOf(offset)
                            });
                    }
                }
            }
        }
        offset = end - dexBuf.baseOffset;
    }

    public int readSmallUint()
    {
        int o = offset;
        int result = dexBuf.readSmallUint(o);
        offset = o + 4;
        return result;
    }

    public int readOptionalUint()
    {
        int o = offset;
        int result = dexBuf.readOptionalUint(o);
        offset = o + 4;
        return result;
    }

    public int peekUshort()
    {
        return dexBuf.readUshort(offset);
    }

    public int readUshort()
    {
        int o = offset;
        int result = dexBuf.readUshort(offset);
        offset = o + 2;
        return result;
    }

    public int peekUbyte()
    {
        return dexBuf.readUbyte(offset);
    }

    public int readUbyte()
    {
        int o = offset;
        int result = dexBuf.readUbyte(offset);
        offset = o + 1;
        return result;
    }

    public long readLong()
    {
        int o = offset;
        long result = dexBuf.readLong(offset);
        offset = o + 8;
        return result;
    }

    public int readInt()
    {
        int o = offset;
        int result = dexBuf.readInt(offset);
        offset = o + 4;
        return result;
    }

    public int readShort()
    {
        int o = offset;
        int result = dexBuf.readShort(offset);
        offset = o + 2;
        return result;
    }

    public int readByte()
    {
        int o = offset;
        int result = dexBuf.readByte(offset);
        offset = o + 1;
        return result;
    }

    public void skipByte()
    {
        offset++;
    }

    public void moveRelative(int i)
    {
        offset += i;
    }

    public int readSmallUint(int offset)
    {
        return dexBuf.readSmallUint(offset);
    }

    public int readUshort(int offset)
    {
        return dexBuf.readUshort(offset);
    }

    public int readUbyte(int offset)
    {
        return dexBuf.readUbyte(offset);
    }

    public long readLong(int offset)
    {
        return dexBuf.readLong(offset);
    }

    public int readInt(int offset)
    {
        return dexBuf.readInt(offset);
    }

    public int readShort(int offset)
    {
        return dexBuf.readShort(offset);
    }

    public int readByte(int offset)
    {
        return dexBuf.readByte(offset);
    }

    public int readSizedInt(int bytes)
    {
        int o = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result;
        switch(bytes)
        {
        case 4: // '\004'
            result = buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16 | buf[o + 3] << 24;
            break;

        case 3: // '\003'
            result = buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | buf[o + 2] << 16;
            break;

        case 2: // '\002'
            result = buf[o] & 0xff | buf[o + 1] << 8;
            break;

        case 1: // '\001'
            result = buf[o];
            break;

        default:
            throw new ExceptionWithContext("Invalid size %d for sized int at offset 0x%x", new Object[] {
                Integer.valueOf(bytes), Integer.valueOf(offset)
            });
        }
        offset = (o + bytes) - dexBuf.baseOffset;
        return result;
    }

    public int readSizedSmallUint(int bytes)
    {
        int o = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result = 0;
        switch(bytes)
        {
        case 4: // '\004'
            int b = buf[o + 3];
            if(b < 0)
                throw new ExceptionWithContext("Encountered valid sized uint that is out of range at offset 0x%x", new Object[] {
                    Integer.valueOf(offset)
                });
            result = b << 24;
            // fall through

        case 3: // '\003'
            result |= (buf[o + 2] & 0xff) << 16;
            // fall through

        case 2: // '\002'
            result |= (buf[o + 1] & 0xff) << 8;
            // fall through

        case 1: // '\001'
            result |= buf[o] & 0xff;
            break;

        default:
            throw new ExceptionWithContext("Invalid size %d for sized uint at offset 0x%x", new Object[] {
                Integer.valueOf(bytes), Integer.valueOf(offset)
            });
        }
        offset = (o + bytes) - dexBuf.baseOffset;
        return result;
    }

    public int readSizedRightExtendedInt(int bytes)
    {
        int o = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        int result;
        switch(bytes)
        {
        case 4: // '\004'
            result = buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16 | buf[o + 3] << 24;
            break;

        case 3: // '\003'
            result = (buf[o] & 0xff) << 8 | (buf[o + 1] & 0xff) << 16 | buf[o + 2] << 24;
            break;

        case 2: // '\002'
            result = (buf[o] & 0xff) << 16 | buf[o + 1] << 24;
            break;

        case 1: // '\001'
            result = buf[o] << 24;
            break;

        default:
            throw new ExceptionWithContext("Invalid size %d for sized, right extended int at offset 0x%x", new Object[] {
                Integer.valueOf(bytes), Integer.valueOf(offset)
            });
        }
        offset = (o + bytes) - dexBuf.baseOffset;
        return result;
    }

    public long readSizedRightExtendedLong(int bytes)
    {
        int o = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        long result;
        switch(bytes)
        {
        case 8: // '\b'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | ((long)buf[o + 3] & 255L) << 24 | ((long)buf[o + 4] & 255L) << 32 | ((long)buf[o + 5] & 255L) << 40 | ((long)buf[o + 6] & 255L) << 48 | (long)buf[o + 7] << 56;
            break;

        case 7: // '\007'
            result = (long)((buf[o] & 0xff) << 8 | (buf[o + 1] & 0xff) << 16) | ((long)buf[o + 2] & 255L) << 24 | ((long)buf[o + 3] & 255L) << 32 | ((long)buf[o + 4] & 255L) << 40 | ((long)buf[o + 5] & 255L) << 48 | (long)buf[o + 6] << 56;
            break;

        case 6: // '\006'
            result = (long)((buf[o] & 0xff) << 16) | ((long)buf[o + 1] & 255L) << 24 | ((long)buf[o + 2] & 255L) << 32 | ((long)buf[o + 3] & 255L) << 40 | ((long)buf[o + 4] & 255L) << 48 | (long)buf[o + 5] << 56;
            break;

        case 5: // '\005'
            result = ((long)buf[o] & 255L) << 24 | ((long)buf[o + 1] & 255L) << 32 | ((long)buf[o + 2] & 255L) << 40 | ((long)buf[o + 3] & 255L) << 48 | (long)buf[o + 4] << 56;
            break;

        case 4: // '\004'
            result = ((long)buf[o] & 255L) << 32 | ((long)buf[o + 1] & 255L) << 40 | ((long)buf[o + 2] & 255L) << 48 | (long)buf[o + 3] << 56;
            break;

        case 3: // '\003'
            result = ((long)buf[o] & 255L) << 40 | ((long)buf[o + 1] & 255L) << 48 | (long)buf[o + 2] << 56;
            break;

        case 2: // '\002'
            result = ((long)buf[o] & 255L) << 48 | (long)buf[o + 1] << 56;
            break;

        case 1: // '\001'
            result = (long)buf[o] << 56;
            break;

        default:
            throw new ExceptionWithContext("Invalid size %d for sized, right extended long at offset 0x%x", new Object[] {
                Integer.valueOf(bytes), Integer.valueOf(offset)
            });
        }
        offset = (o + bytes) - dexBuf.baseOffset;
        return result;
    }

    public long readSizedLong(int bytes)
    {
        int o = dexBuf.baseOffset + offset;
        byte buf[] = dexBuf.buf;
        long result;
        switch(bytes)
        {
        case 8: // '\b'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | ((long)buf[o + 3] & 255L) << 24 | ((long)buf[o + 4] & 255L) << 32 | ((long)buf[o + 5] & 255L) << 40 | ((long)buf[o + 6] & 255L) << 48 | (long)buf[o + 7] << 56;
            break;

        case 7: // '\007'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | ((long)buf[o + 3] & 255L) << 24 | ((long)buf[o + 4] & 255L) << 32 | ((long)buf[o + 5] & 255L) << 40 | (long)buf[o + 6] << 48;
            break;

        case 6: // '\006'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | ((long)buf[o + 3] & 255L) << 24 | ((long)buf[o + 4] & 255L) << 32 | (long)buf[o + 5] << 40;
            break;

        case 5: // '\005'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | ((long)buf[o + 3] & 255L) << 24 | (long)buf[o + 4] << 32;
            break;

        case 4: // '\004'
            result = (long)(buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | (buf[o + 2] & 0xff) << 16) | (long)buf[o + 3] << 24;
            break;

        case 3: // '\003'
            result = buf[o] & 0xff | (buf[o + 1] & 0xff) << 8 | buf[o + 2] << 16;
            break;

        case 2: // '\002'
            result = buf[o] & 0xff | buf[o + 1] << 8;
            break;

        case 1: // '\001'
            result = buf[o];
            break;

        default:
            throw new ExceptionWithContext("Invalid size %d for sized long at offset 0x%x", new Object[] {
                Integer.valueOf(bytes), Integer.valueOf(offset)
            });
        }
        offset = (o + bytes) - dexBuf.baseOffset;
        return result;
    }

    public String readString(int utf16Length)
    {
        int ret[] = new int[1];
        String value = Utf8Utils.utf8BytesWithUtf16LengthToString(dexBuf.buf, dexBuf.baseOffset + offset, utf16Length, ret);
        offset += ret[0];
        return value;
    }

    public int peekStringLength(int utf16Length)
    {
        int ret[] = new int[1];
        Utf8Utils.utf8BytesWithUtf16LengthToString(dexBuf.buf, dexBuf.baseOffset + offset, utf16Length, ret);
        return ret[0];
    }

    public final DexBuffer dexBuf;
    private int offset;
}
