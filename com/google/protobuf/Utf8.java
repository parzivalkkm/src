// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Utf8.java

package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.Arrays;

// Referenced classes of package com.google.protobuf:
//            InvalidProtocolBufferException, Android, UnsafeUtil, Internal

final class Utf8
{
    private static class DecodeUtil
    {

        private static boolean isOneByte(byte b)
        {
            return b >= 0;
        }

        private static boolean isTwoBytes(byte b)
        {
            return b < -32;
        }

        private static boolean isThreeBytes(byte b)
        {
            return b < -16;
        }

        private static void handleOneByte(byte byte1, char resultArr[], int resultPos)
        {
            resultArr[resultPos] = (char)byte1;
        }

        private static void handleTwoBytes(byte byte1, byte byte2, char resultArr[], int resultPos)
            throws InvalidProtocolBufferException
        {
            if(byte1 < -62 || isNotTrailingByte(byte2))
            {
                throw InvalidProtocolBufferException.invalidUtf8();
            } else
            {
                resultArr[resultPos] = (char)((byte1 & 0x1f) << 6 | trailingByteValue(byte2));
                return;
            }
        }

        private static void handleThreeBytes(byte byte1, byte byte2, byte byte3, char resultArr[], int resultPos)
            throws InvalidProtocolBufferException
        {
            if(isNotTrailingByte(byte2) || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || isNotTrailingByte(byte3))
            {
                throw InvalidProtocolBufferException.invalidUtf8();
            } else
            {
                resultArr[resultPos] = (char)((byte1 & 0xf) << 12 | trailingByteValue(byte2) << 6 | trailingByteValue(byte3));
                return;
            }
        }

        private static void handleFourBytes(byte byte1, byte byte2, byte byte3, byte byte4, char resultArr[], int resultPos)
            throws InvalidProtocolBufferException
        {
            if(isNotTrailingByte(byte2) || (byte1 << 28) + (byte2 - -112) >> 30 != 0 || isNotTrailingByte(byte3) || isNotTrailingByte(byte4))
            {
                throw InvalidProtocolBufferException.invalidUtf8();
            } else
            {
                int codepoint = (byte1 & 7) << 18 | trailingByteValue(byte2) << 12 | trailingByteValue(byte3) << 6 | trailingByteValue(byte4);
                resultArr[resultPos] = highSurrogate(codepoint);
                resultArr[resultPos + 1] = lowSurrogate(codepoint);
                return;
            }
        }

        private static boolean isNotTrailingByte(byte b)
        {
            return b > -65;
        }

        private static int trailingByteValue(byte b)
        {
            return b & 0x3f;
        }

        private static char highSurrogate(int codePoint)
        {
            return (char)(55232 + (codePoint >>> 10));
        }

        private static char lowSurrogate(int codePoint)
        {
            return (char)(56320 + (codePoint & 0x3ff));
        }








        private DecodeUtil()
        {
        }
    }

    static final class UnsafeProcessor extends Processor
    {

        static boolean isAvailable()
        {
            return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        int partialIsValidUtf8(int state, byte bytes[], int index, int limit)
        {
            if((index | limit | bytes.length - limit) < 0)
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[] {
                    Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(limit)
                }));
            long offset = index;
            long offsetLimit = limit;
            if(state != 0)
            {
                if(offset >= offsetLimit)
                    return state;
                int byte1 = (byte)state;
                if(byte1 < -32)
                {
                    if(byte1 < -62 || UnsafeUtil.getByte(bytes, offset++) > -65)
                        return -1;
                } else
                if(byte1 < -16)
                {
                    int byte2 = (byte)(~(state >> 8));
                    if(byte2 == 0)
                    {
                        byte2 = UnsafeUtil.getByte(bytes, offset++);
                        if(offset >= offsetLimit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    }
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || UnsafeUtil.getByte(bytes, offset++) > -65)
                        return -1;
                } else
                {
                    int byte2 = (byte)(~(state >> 8));
                    int byte3 = 0;
                    if(byte2 == 0)
                    {
                        byte2 = UnsafeUtil.getByte(bytes, offset++);
                        if(offset >= offsetLimit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    } else
                    {
                        byte3 = (byte)(state >> 16);
                    }
                    if(byte3 == 0)
                    {
                        byte3 = UnsafeUtil.getByte(bytes, offset++);
                        if(offset >= offsetLimit)
                            return Utf8.incompleteStateFor(byte1, byte2, byte3);
                    }
                    if(byte2 > -65 || (byte1 << 28) + (byte2 - -112) >> 30 != 0 || byte3 > -65 || UnsafeUtil.getByte(bytes, offset++) > -65)
                        return -1;
                }
            }
            return partialIsValidUtf8(bytes, offset, (int)(offsetLimit - offset));
        }

        int partialIsValidUtf8Direct(int state, ByteBuffer buffer, int index, int limit)
        {
            if((index | limit | buffer.limit() - limit) < 0)
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[] {
                    Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(limit)
                }));
            long address = UnsafeUtil.addressOffset(buffer) + (long)index;
            long addressLimit = address + (long)(limit - index);
            if(state != 0)
            {
                if(address >= addressLimit)
                    return state;
                int byte1 = (byte)state;
                if(byte1 < -32)
                {
                    if(byte1 < -62 || UnsafeUtil.getByte(address++) > -65)
                        return -1;
                } else
                if(byte1 < -16)
                {
                    int byte2 = (byte)(~(state >> 8));
                    if(byte2 == 0)
                    {
                        byte2 = UnsafeUtil.getByte(address++);
                        if(address >= addressLimit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    }
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || UnsafeUtil.getByte(address++) > -65)
                        return -1;
                } else
                {
                    int byte2 = (byte)(~(state >> 8));
                    int byte3 = 0;
                    if(byte2 == 0)
                    {
                        byte2 = UnsafeUtil.getByte(address++);
                        if(address >= addressLimit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    } else
                    {
                        byte3 = (byte)(state >> 16);
                    }
                    if(byte3 == 0)
                    {
                        byte3 = UnsafeUtil.getByte(address++);
                        if(address >= addressLimit)
                            return Utf8.incompleteStateFor(byte1, byte2, byte3);
                    }
                    if(byte2 > -65 || (byte1 << 28) + (byte2 - -112) >> 30 != 0 || byte3 > -65 || UnsafeUtil.getByte(address++) > -65)
                        return -1;
                }
            }
            return partialIsValidUtf8(address, (int)(addressLimit - address));
        }

        String decodeUtf8(byte bytes[], int index, int size)
            throws InvalidProtocolBufferException
        {
            String s = new String(bytes, index, size, Internal.UTF_8);
            if(!s.contains("\uFFFD"))
                return s;
            if(Arrays.equals(s.getBytes(Internal.UTF_8), Arrays.copyOfRange(bytes, index, index + size)))
                return s;
            else
                throw InvalidProtocolBufferException.invalidUtf8();
        }

        String decodeUtf8Direct(ByteBuffer buffer, int index, int size)
            throws InvalidProtocolBufferException
        {
            if((index | size | buffer.limit() - index - size) < 0)
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[] {
                    Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(size)
                }));
            long address = UnsafeUtil.addressOffset(buffer) + (long)index;
            long addressLimit = address + (long)size;
            char resultArr[] = new char[size];
            int resultPos = 0;
            do
            {
                if(address >= addressLimit)
                    break;
                byte b = UnsafeUtil.getByte(address);
                if(!DecodeUtil.isOneByte(b))
                    break;
                address++;
                DecodeUtil.handleOneByte(b, resultArr, resultPos++);
            } while(true);
label0:
            do
            {
                if(address >= addressLimit)
                    break;
                byte byte1 = UnsafeUtil.getByte(address++);
                if(DecodeUtil.isOneByte(byte1))
                {
                    DecodeUtil.handleOneByte(byte1, resultArr, resultPos++);
                    do
                    {
                        if(address >= addressLimit)
                            continue label0;
                        byte b = UnsafeUtil.getByte(address);
                        if(!DecodeUtil.isOneByte(b))
                            continue label0;
                        address++;
                        DecodeUtil.handleOneByte(b, resultArr, resultPos++);
                    } while(true);
                }
                if(DecodeUtil.isTwoBytes(byte1))
                {
                    if(address >= addressLimit)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleTwoBytes(byte1, UnsafeUtil.getByte(address++), resultArr, resultPos++);
                } else
                if(DecodeUtil.isThreeBytes(byte1))
                {
                    if(address >= addressLimit - 1L)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleThreeBytes(byte1, UnsafeUtil.getByte(address++), UnsafeUtil.getByte(address++), resultArr, resultPos++);
                } else
                {
                    if(address >= addressLimit - 2L)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleFourBytes(byte1, UnsafeUtil.getByte(address++), UnsafeUtil.getByte(address++), UnsafeUtil.getByte(address++), resultArr, resultPos++);
                    resultPos++;
                }
            } while(true);
            return new String(resultArr, 0, resultPos);
        }

        int encodeUtf8(CharSequence in, byte out[], int offset, int length)
        {
            long outIx = offset;
            long outLimit = outIx + (long)length;
            int inLimit = in.length();
            if(inLimit > length || out.length - length < offset)
                throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(in.charAt(inLimit - 1)).append(" at index ").append(offset + length).toString());
            int inIx;
            char c;
            for(inIx = 0; inIx < inLimit && (c = in.charAt(inIx)) < '\200'; inIx++)
                UnsafeUtil.putByte(out, outIx++, (byte)c);

            if(inIx == inLimit)
                return (int)outIx;
            for(; inIx < inLimit; inIx++)
            {
                char c = in.charAt(inIx);
                if(c < '\200' && outIx < outLimit)
                {
                    UnsafeUtil.putByte(out, outIx++, (byte)c);
                    continue;
                }
                if(c < '\u0800' && outIx <= outLimit - 2L)
                {
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x3c0 | c >>> 6));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & c));
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && outIx <= outLimit - 3L)
                {
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x1e0 | c >>> 12));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & c >>> 6));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & c));
                    continue;
                }
                if(outIx <= outLimit - 4L)
                {
                    char low;
                    if(inIx + 1 == inLimit || !Character.isSurrogatePair(c, low = in.charAt(++inIx)))
                        throw new UnpairedSurrogateException(inIx - 1, inLimit);
                    int codePoint = Character.toCodePoint(c, low);
                    UnsafeUtil.putByte(out, outIx++, (byte)(0xf0 | codePoint >>> 18));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    UnsafeUtil.putByte(out, outIx++, (byte)(0x80 | 0x3f & codePoint));
                    continue;
                }
                if('\uD800' <= c && c <= '\uDFFF' && (inIx + 1 == inLimit || !Character.isSurrogatePair(c, in.charAt(inIx + 1))))
                    throw new UnpairedSurrogateException(inIx, inLimit);
                else
                    throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(c).append(" at index ").append(outIx).toString());
            }

            return (int)outIx;
        }

        void encodeUtf8Direct(CharSequence in, ByteBuffer out)
        {
            long address = UnsafeUtil.addressOffset(out);
            long outIx = address + (long)out.position();
            long outLimit = address + (long)out.limit();
            int inLimit = in.length();
            if((long)inLimit > outLimit - outIx)
                throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(in.charAt(inLimit - 1)).append(" at index ").append(out.limit()).toString());
            int inIx;
            char c;
            for(inIx = 0; inIx < inLimit && (c = in.charAt(inIx)) < '\200'; inIx++)
                UnsafeUtil.putByte(outIx++, (byte)c);

            if(inIx == inLimit)
            {
                out.position((int)(outIx - address));
                return;
            }
            for(; inIx < inLimit; inIx++)
            {
                char c = in.charAt(inIx);
                if(c < '\200' && outIx < outLimit)
                {
                    UnsafeUtil.putByte(outIx++, (byte)c);
                    continue;
                }
                if(c < '\u0800' && outIx <= outLimit - 2L)
                {
                    UnsafeUtil.putByte(outIx++, (byte)(0x3c0 | c >>> 6));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & c));
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && outIx <= outLimit - 3L)
                {
                    UnsafeUtil.putByte(outIx++, (byte)(0x1e0 | c >>> 12));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & c >>> 6));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & c));
                    continue;
                }
                if(outIx <= outLimit - 4L)
                {
                    char low;
                    if(inIx + 1 == inLimit || !Character.isSurrogatePair(c, low = in.charAt(++inIx)))
                        throw new UnpairedSurrogateException(inIx - 1, inLimit);
                    int codePoint = Character.toCodePoint(c, low);
                    UnsafeUtil.putByte(outIx++, (byte)(0xf0 | codePoint >>> 18));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    UnsafeUtil.putByte(outIx++, (byte)(0x80 | 0x3f & codePoint));
                    continue;
                }
                if('\uD800' <= c && c <= '\uDFFF' && (inIx + 1 == inLimit || !Character.isSurrogatePair(c, in.charAt(inIx + 1))))
                    throw new UnpairedSurrogateException(inIx, inLimit);
                else
                    throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(c).append(" at index ").append(outIx).toString());
            }

            out.position((int)(outIx - address));
        }

        private static int unsafeEstimateConsecutiveAscii(byte bytes[], long offset, int maxChars)
        {
            if(maxChars < 16)
                return 0;
            int unaligned = 8 - ((int)offset & 7);
            int i;
            for(i = 0; i < unaligned; i++)
                if(UnsafeUtil.getByte(bytes, offset++) < 0)
                    return i;

            for(; i + 8 <= maxChars && (UnsafeUtil.getLong(bytes, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + offset) & 0x8080808080808080L) == 0L; i += 8)
                offset += 8L;

            for(; i < maxChars; i++)
                if(UnsafeUtil.getByte(bytes, offset++) < 0)
                    return i;

            return maxChars;
        }

        private static int unsafeEstimateConsecutiveAscii(long address, int maxChars)
        {
            int remaining = maxChars;
            if(remaining < 16)
                return 0;
            int unaligned = (int)(-address & 7L);
            for(int j = unaligned; j > 0; j--)
                if(UnsafeUtil.getByte(address++) < 0)
                    return unaligned - j;

            for(remaining -= unaligned; remaining >= 8 && (UnsafeUtil.getLong(address) & 0x8080808080808080L) == 0L; remaining -= 8)
                address += 8L;

            return maxChars - remaining;
        }

        private static int partialIsValidUtf8(byte bytes[], long offset, int remaining)
        {
            int skipped = unsafeEstimateConsecutiveAscii(bytes, offset, remaining);
            remaining -= skipped;
            offset += skipped;
            int byte1;
            int byte2;
            do
            {
                do
                {
                    do
                    {
                        for(byte1 = 0; remaining > 0 && (byte1 = UnsafeUtil.getByte(bytes, offset++)) >= 0; remaining--);
                        if(remaining == 0)
                            return 0;
                        remaining--;
                        if(byte1 >= -32)
                            break;
                        if(remaining == 0)
                            return byte1;
                        remaining--;
                        if(byte1 < -62 || UnsafeUtil.getByte(bytes, offset++) > -65)
                            return -1;
                    } while(true);
                    if(byte1 >= -16)
                        break;
                    if(remaining < 2)
                        return unsafeIncompleteStateFor(bytes, byte1, offset, remaining);
                    remaining -= 2;
                    if((byte2 = UnsafeUtil.getByte(bytes, offset++)) > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || UnsafeUtil.getByte(bytes, offset++) > -65)
                        return -1;
                } while(true);
                if(remaining < 3)
                    return unsafeIncompleteStateFor(bytes, byte1, offset, remaining);
                remaining -= 3;
            } while((byte2 = UnsafeUtil.getByte(bytes, offset++)) <= -65 && (byte1 << 28) + (byte2 - -112) >> 30 == 0 && UnsafeUtil.getByte(bytes, offset++) <= -65 && UnsafeUtil.getByte(bytes, offset++) <= -65);
            return -1;
        }

        private static int partialIsValidUtf8(long address, int remaining)
        {
            int skipped = unsafeEstimateConsecutiveAscii(address, remaining);
            address += skipped;
            remaining -= skipped;
            int byte1;
            byte byte2;
            do
            {
                do
                {
                    do
                    {
                        for(byte1 = 0; remaining > 0 && (byte1 = UnsafeUtil.getByte(address++)) >= 0; remaining--);
                        if(remaining == 0)
                            return 0;
                        remaining--;
                        if(byte1 >= -32)
                            break;
                        if(remaining == 0)
                            return byte1;
                        remaining--;
                        if(byte1 < -62 || UnsafeUtil.getByte(address++) > -65)
                            return -1;
                    } while(true);
                    if(byte1 >= -16)
                        break;
                    if(remaining < 2)
                        return unsafeIncompleteStateFor(address, byte1, remaining);
                    remaining -= 2;
                    byte2 = UnsafeUtil.getByte(address++);
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || UnsafeUtil.getByte(address++) > -65)
                        return -1;
                } while(true);
                if(remaining < 3)
                    return unsafeIncompleteStateFor(address, byte1, remaining);
                remaining -= 3;
                byte2 = UnsafeUtil.getByte(address++);
            } while(byte2 <= -65 && (byte1 << 28) + (byte2 - -112) >> 30 == 0 && UnsafeUtil.getByte(address++) <= -65 && UnsafeUtil.getByte(address++) <= -65);
            return -1;
        }

        private static int unsafeIncompleteStateFor(byte bytes[], int byte1, long offset, int remaining)
        {
            switch(remaining)
            {
            case 0: // '\0'
                return Utf8.incompleteStateFor(byte1);

            case 1: // '\001'
                return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(bytes, offset));

            case 2: // '\002'
                return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(bytes, offset), UnsafeUtil.getByte(bytes, offset + 1L));
            }
            throw new AssertionError();
        }

        private static int unsafeIncompleteStateFor(long address, int byte1, int remaining)
        {
            switch(remaining)
            {
            case 0: // '\0'
                return Utf8.incompleteStateFor(byte1);

            case 1: // '\001'
                return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(address));

            case 2: // '\002'
                return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(address), UnsafeUtil.getByte(address + 1L));
            }
            throw new AssertionError();
        }

        UnsafeProcessor()
        {
        }
    }

    static final class SafeProcessor extends Processor
    {

        int partialIsValidUtf8(int state, byte bytes[], int index, int limit)
        {
            if(state != 0)
            {
                if(index >= limit)
                    return state;
                int byte1 = (byte)state;
                if(byte1 < -32)
                {
                    if(byte1 < -62 || bytes[index++] > -65)
                        return -1;
                } else
                if(byte1 < -16)
                {
                    int byte2 = (byte)(~(state >> 8));
                    if(byte2 == 0)
                    {
                        byte2 = bytes[index++];
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    }
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || bytes[index++] > -65)
                        return -1;
                } else
                {
                    int byte2 = (byte)(~(state >> 8));
                    int byte3 = 0;
                    if(byte2 == 0)
                    {
                        byte2 = bytes[index++];
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    } else
                    {
                        byte3 = (byte)(state >> 16);
                    }
                    if(byte3 == 0)
                    {
                        byte3 = bytes[index++];
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2, byte3);
                    }
                    if(byte2 > -65 || (byte1 << 28) + (byte2 - -112) >> 30 != 0 || byte3 > -65 || bytes[index++] > -65)
                        return -1;
                }
            }
            return partialIsValidUtf8(bytes, index, limit);
        }

        int partialIsValidUtf8Direct(int state, ByteBuffer buffer, int index, int limit)
        {
            return partialIsValidUtf8Default(state, buffer, index, limit);
        }

        String decodeUtf8(byte bytes[], int index, int size)
            throws InvalidProtocolBufferException
        {
            if((index | size | bytes.length - index - size) < 0)
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[] {
                    Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(size)
                }));
            int offset = index;
            int limit = offset + size;
            char resultArr[] = new char[size];
            int resultPos = 0;
            do
            {
                if(offset >= limit)
                    break;
                byte b = bytes[offset];
                if(!DecodeUtil.isOneByte(b))
                    break;
                offset++;
                DecodeUtil.handleOneByte(b, resultArr, resultPos++);
            } while(true);
label0:
            do
            {
                if(offset >= limit)
                    break;
                byte byte1 = bytes[offset++];
                if(DecodeUtil.isOneByte(byte1))
                {
                    DecodeUtil.handleOneByte(byte1, resultArr, resultPos++);
                    do
                    {
                        if(offset >= limit)
                            continue label0;
                        byte b = bytes[offset];
                        if(!DecodeUtil.isOneByte(b))
                            continue label0;
                        offset++;
                        DecodeUtil.handleOneByte(b, resultArr, resultPos++);
                    } while(true);
                }
                if(DecodeUtil.isTwoBytes(byte1))
                {
                    if(offset >= limit)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleTwoBytes(byte1, bytes[offset++], resultArr, resultPos++);
                } else
                if(DecodeUtil.isThreeBytes(byte1))
                {
                    if(offset >= limit - 1)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleThreeBytes(byte1, bytes[offset++], bytes[offset++], resultArr, resultPos++);
                } else
                {
                    if(offset >= limit - 2)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleFourBytes(byte1, bytes[offset++], bytes[offset++], bytes[offset++], resultArr, resultPos++);
                    resultPos++;
                }
            } while(true);
            return new String(resultArr, 0, resultPos);
        }

        String decodeUtf8Direct(ByteBuffer buffer, int index, int size)
            throws InvalidProtocolBufferException
        {
            return decodeUtf8Default(buffer, index, size);
        }

        int encodeUtf8(CharSequence in, byte out[], int offset, int length)
        {
            int utf16Length = in.length();
            int j = offset;
            int i = 0;
            int limit;
            char c;
            for(limit = offset + length; i < utf16Length && i + j < limit && (c = in.charAt(i)) < '\200'; i++)
                out[j + i] = (byte)c;

            if(i == utf16Length)
                return j + utf16Length;
            j += i;
            for(; i < utf16Length; i++)
            {
                char c = in.charAt(i);
                if(c < '\200' && j < limit)
                {
                    out[j++] = (byte)c;
                    continue;
                }
                if(c < '\u0800' && j <= limit - 2)
                {
                    out[j++] = (byte)(0x3c0 | c >>> 6);
                    out[j++] = (byte)(0x80 | 0x3f & c);
                    continue;
                }
                if((c < '\uD800' || '\uDFFF' < c) && j <= limit - 3)
                {
                    out[j++] = (byte)(0x1e0 | c >>> 12);
                    out[j++] = (byte)(0x80 | 0x3f & c >>> 6);
                    out[j++] = (byte)(0x80 | 0x3f & c);
                    continue;
                }
                if(j <= limit - 4)
                {
                    char low;
                    if(i + 1 == in.length() || !Character.isSurrogatePair(c, low = in.charAt(++i)))
                        throw new UnpairedSurrogateException(i - 1, utf16Length);
                    int codePoint = Character.toCodePoint(c, low);
                    out[j++] = (byte)(0xf0 | codePoint >>> 18);
                    out[j++] = (byte)(0x80 | 0x3f & codePoint >>> 12);
                    out[j++] = (byte)(0x80 | 0x3f & codePoint >>> 6);
                    out[j++] = (byte)(0x80 | 0x3f & codePoint);
                    continue;
                }
                if('\uD800' <= c && c <= '\uDFFF' && (i + 1 == in.length() || !Character.isSurrogatePair(c, in.charAt(i + 1))))
                    throw new UnpairedSurrogateException(i, utf16Length);
                else
                    throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(c).append(" at index ").append(j).toString());
            }

            return j;
        }

        void encodeUtf8Direct(CharSequence in, ByteBuffer out)
        {
            encodeUtf8Default(in, out);
        }

        private static int partialIsValidUtf8(byte bytes[], int index, int limit)
        {
            for(; index < limit && bytes[index] >= 0; index++);
            return index < limit ? partialIsValidUtf8NonAscii(bytes, index, limit) : 0;
        }

        private static int partialIsValidUtf8NonAscii(byte bytes[], int index, int limit)
        {
            int byte1;
            int byte2;
            do
            {
                do
                {
                    do
                    {
                        do
                            if(index >= limit)
                                return 0;
                        while((byte1 = bytes[index++]) >= 0);
                        if(byte1 >= -32)
                            break;
                        if(index >= limit)
                            return byte1;
                        if(byte1 < -62 || bytes[index++] > -65)
                            return -1;
                    } while(true);
                    if(byte1 >= -16)
                        break;
                    if(index >= limit - 1)
                        return Utf8.incompleteStateFor(bytes, index, limit);
                    if((byte2 = bytes[index++]) > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || bytes[index++] > -65)
                        return -1;
                } while(true);
                if(index >= limit - 2)
                    return Utf8.incompleteStateFor(bytes, index, limit);
            } while((byte2 = bytes[index++]) <= -65 && (byte1 << 28) + (byte2 - -112) >> 30 == 0 && bytes[index++] <= -65 && bytes[index++] <= -65);
            return -1;
        }

        SafeProcessor()
        {
        }
    }

    static abstract class Processor
    {

        final boolean isValidUtf8(byte bytes[], int index, int limit)
        {
            return partialIsValidUtf8(0, bytes, index, limit) == 0;
        }

        abstract int partialIsValidUtf8(int i, byte abyte0[], int j, int k);

        final boolean isValidUtf8(ByteBuffer buffer, int index, int limit)
        {
            return partialIsValidUtf8(0, buffer, index, limit) == 0;
        }

        final int partialIsValidUtf8(int state, ByteBuffer buffer, int index, int limit)
        {
            if(buffer.hasArray())
            {
                int offset = buffer.arrayOffset();
                return partialIsValidUtf8(state, buffer.array(), offset + index, offset + limit);
            }
            if(buffer.isDirect())
                return partialIsValidUtf8Direct(state, buffer, index, limit);
            else
                return partialIsValidUtf8Default(state, buffer, index, limit);
        }

        abstract int partialIsValidUtf8Direct(int i, ByteBuffer bytebuffer, int j, int k);

        final int partialIsValidUtf8Default(int state, ByteBuffer buffer, int index, int limit)
        {
            if(state != 0)
            {
                if(index >= limit)
                    return state;
                byte byte1 = (byte)state;
                if(byte1 < -32)
                {
                    if(byte1 < -62 || buffer.get(index++) > -65)
                        return -1;
                } else
                if(byte1 < -16)
                {
                    byte byte2 = (byte)(~(state >> 8));
                    if(byte2 == 0)
                    {
                        byte2 = buffer.get(index++);
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    }
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || buffer.get(index++) > -65)
                        return -1;
                } else
                {
                    byte byte2 = (byte)(~(state >> 8));
                    byte byte3 = 0;
                    if(byte2 == 0)
                    {
                        byte2 = buffer.get(index++);
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2);
                    } else
                    {
                        byte3 = (byte)(state >> 16);
                    }
                    if(byte3 == 0)
                    {
                        byte3 = buffer.get(index++);
                        if(index >= limit)
                            return Utf8.incompleteStateFor(byte1, byte2, byte3);
                    }
                    if(byte2 > -65 || (byte1 << 28) + (byte2 - -112) >> 30 != 0 || byte3 > -65 || buffer.get(index++) > -65)
                        return -1;
                }
            }
            return partialIsValidUtf8(buffer, index, limit);
        }

        private static int partialIsValidUtf8(ByteBuffer buffer, int index, int limit)
        {
            index += Utf8.estimateConsecutiveAscii(buffer, index, limit);
            int byte1;
            int byte2;
            do
            {
                do
                {
                    do
                        if(index >= limit)
                            return 0;
                    while((byte1 = buffer.get(index++)) >= 0);
                    if(byte1 < -32)
                    {
                        if(index >= limit)
                            return byte1;
                        if(byte1 < -62 || buffer.get(index) > -65)
                            return -1;
                        index++;
                        continue;
                    }
                    if(byte1 >= -16)
                        break;
                    if(index >= limit - 1)
                        return Utf8.incompleteStateFor(buffer, byte1, index, limit - index);
                    byte2 = buffer.get(index++);
                    if(byte2 > -65 || byte1 == -32 && byte2 < -96 || byte1 == -19 && byte2 >= -96 || buffer.get(index) > -65)
                        return -1;
                    index++;
                } while(true);
                if(index >= limit - 2)
                    return Utf8.incompleteStateFor(buffer, byte1, index, limit - index);
                byte2 = buffer.get(index++);
            } while(byte2 <= -65 && (byte1 << 28) + (byte2 - -112) >> 30 == 0 && buffer.get(index++) <= -65 && buffer.get(index++) <= -65);
            return -1;
        }

        abstract String decodeUtf8(byte abyte0[], int i, int j)
            throws InvalidProtocolBufferException;

        final String decodeUtf8(ByteBuffer buffer, int index, int size)
            throws InvalidProtocolBufferException
        {
            if(buffer.hasArray())
            {
                int offset = buffer.arrayOffset();
                return decodeUtf8(buffer.array(), offset + index, size);
            }
            if(buffer.isDirect())
                return decodeUtf8Direct(buffer, index, size);
            else
                return decodeUtf8Default(buffer, index, size);
        }

        abstract String decodeUtf8Direct(ByteBuffer bytebuffer, int i, int j)
            throws InvalidProtocolBufferException;

        final String decodeUtf8Default(ByteBuffer buffer, int index, int size)
            throws InvalidProtocolBufferException
        {
            if((index | size | buffer.limit() - index - size) < 0)
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", new Object[] {
                    Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(size)
                }));
            int offset = index;
            int limit = offset + size;
            char resultArr[] = new char[size];
            int resultPos = 0;
            do
            {
                if(offset >= limit)
                    break;
                byte b = buffer.get(offset);
                if(!DecodeUtil.isOneByte(b))
                    break;
                offset++;
                DecodeUtil.handleOneByte(b, resultArr, resultPos++);
            } while(true);
label0:
            do
            {
                if(offset >= limit)
                    break;
                byte byte1 = buffer.get(offset++);
                if(DecodeUtil.isOneByte(byte1))
                {
                    DecodeUtil.handleOneByte(byte1, resultArr, resultPos++);
                    do
                    {
                        if(offset >= limit)
                            continue label0;
                        byte b = buffer.get(offset);
                        if(!DecodeUtil.isOneByte(b))
                            continue label0;
                        offset++;
                        DecodeUtil.handleOneByte(b, resultArr, resultPos++);
                    } while(true);
                }
                if(DecodeUtil.isTwoBytes(byte1))
                {
                    if(offset >= limit)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleTwoBytes(byte1, buffer.get(offset++), resultArr, resultPos++);
                } else
                if(DecodeUtil.isThreeBytes(byte1))
                {
                    if(offset >= limit - 1)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleThreeBytes(byte1, buffer.get(offset++), buffer.get(offset++), resultArr, resultPos++);
                } else
                {
                    if(offset >= limit - 2)
                        throw InvalidProtocolBufferException.invalidUtf8();
                    DecodeUtil.handleFourBytes(byte1, buffer.get(offset++), buffer.get(offset++), buffer.get(offset++), resultArr, resultPos++);
                    resultPos++;
                }
            } while(true);
            return new String(resultArr, 0, resultPos);
        }

        abstract int encodeUtf8(CharSequence charsequence, byte abyte0[], int i, int j);

        final void encodeUtf8(CharSequence in, ByteBuffer out)
        {
            if(out.hasArray())
            {
                int offset = out.arrayOffset();
                int endIndex = Utf8.encode(in, out.array(), offset + out.position(), out.remaining());
                out.position(endIndex - offset);
            } else
            if(out.isDirect())
                encodeUtf8Direct(in, out);
            else
                encodeUtf8Default(in, out);
        }

        abstract void encodeUtf8Direct(CharSequence charsequence, ByteBuffer bytebuffer);

        final void encodeUtf8Default(CharSequence in, ByteBuffer out)
        {
            int inLength = in.length();
            int outIx = out.position();
            int inIx = 0;
            char c;
            char low;
            int codePoint;
            try
            {
                while(inIx < inLength && (c = in.charAt(inIx)) < '\200') 
                {
                    out.put(outIx + inIx, (byte)c);
                    inIx++;
                }
                if(inIx == inLength)
                {
                    out.position(outIx + inIx);
                    return;
                }
            }
            catch(IndexOutOfBoundsException e)
            {
                int badWriteIndex = out.position() + Math.max(inIx, (outIx - out.position()) + 1);
                throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("Failed writing ").append(in.charAt(inIx)).append(" at index ").append(badWriteIndex).toString());
            }
            for(outIx += inIx; inIx < inLength; outIx++)
            {
                c = in.charAt(inIx);
                if(c < '\200')
                    out.put(outIx, (byte)c);
                else
                if(c < '\u0800')
                {
                    out.put(outIx++, (byte)(0xc0 | c >>> 6));
                    out.put(outIx, (byte)(0x80 | 0x3f & c));
                } else
                if(c < '\uD800' || '\uDFFF' < c)
                {
                    out.put(outIx++, (byte)(0xe0 | c >>> 12));
                    out.put(outIx++, (byte)(0x80 | 0x3f & c >>> 6));
                    out.put(outIx, (byte)(0x80 | 0x3f & c));
                } else
                {
                    if(inIx + 1 == inLength || !Character.isSurrogatePair(c, low = in.charAt(++inIx)))
                        throw new UnpairedSurrogateException(inIx, inLength);
                    codePoint = Character.toCodePoint(c, low);
                    out.put(outIx++, (byte)(0xf0 | codePoint >>> 18));
                    out.put(outIx++, (byte)(0x80 | 0x3f & codePoint >>> 12));
                    out.put(outIx++, (byte)(0x80 | 0x3f & codePoint >>> 6));
                    out.put(outIx, (byte)(0x80 | 0x3f & codePoint));
                }
                inIx++;
            }

            out.position(outIx);
        }

        Processor()
        {
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException
    {

        UnpairedSurrogateException(int index, int length)
        {
            super((new StringBuilder()).append("Unpaired surrogate at index ").append(index).append(" of ").append(length).toString());
        }
    }


    static boolean isValidUtf8(byte bytes[])
    {
        return processor.isValidUtf8(bytes, 0, bytes.length);
    }

    static boolean isValidUtf8(byte bytes[], int index, int limit)
    {
        return processor.isValidUtf8(bytes, index, limit);
    }

    static int partialIsValidUtf8(int state, byte bytes[], int index, int limit)
    {
        return processor.partialIsValidUtf8(state, bytes, index, limit);
    }

    private static int incompleteStateFor(int byte1)
    {
        return byte1 <= -12 ? byte1 : -1;
    }

    private static int incompleteStateFor(int byte1, int byte2)
    {
        return byte1 <= -12 && byte2 <= -65 ? byte1 ^ byte2 << 8 : -1;
    }

    private static int incompleteStateFor(int byte1, int byte2, int byte3)
    {
        return byte1 <= -12 && byte2 <= -65 && byte3 <= -65 ? byte1 ^ byte2 << 8 ^ byte3 << 16 : -1;
    }

    private static int incompleteStateFor(byte bytes[], int index, int limit)
    {
        int byte1 = bytes[index - 1];
        switch(limit - index)
        {
        case 0: // '\0'
            return incompleteStateFor(byte1);

        case 1: // '\001'
            return incompleteStateFor(byte1, bytes[index]);

        case 2: // '\002'
            return incompleteStateFor(byte1, bytes[index], bytes[index + 1]);
        }
        throw new AssertionError();
    }

    private static int incompleteStateFor(ByteBuffer buffer, int byte1, int index, int remaining)
    {
        switch(remaining)
        {
        case 0: // '\0'
            return incompleteStateFor(byte1);

        case 1: // '\001'
            return incompleteStateFor(byte1, buffer.get(index));

        case 2: // '\002'
            return incompleteStateFor(byte1, buffer.get(index), buffer.get(index + 1));
        }
        throw new AssertionError();
    }

    static int encodedLength(CharSequence sequence)
    {
        int utf16Length = sequence.length();
        int utf8Length = utf16Length;
        int i;
        for(i = 0; i < utf16Length && sequence.charAt(i) < '\200'; i++);
        do
        {
            if(i >= utf16Length)
                break;
            char c = sequence.charAt(i);
            if(c < '\u0800')
            {
                utf8Length += 127 - c >>> 31;
            } else
            {
                utf8Length += encodedLengthGeneral(sequence, i);
                break;
            }
            i++;
        } while(true);
        if(utf8Length < utf16Length)
            throw new IllegalArgumentException((new StringBuilder()).append("UTF-8 length does not fit in int: ").append((long)utf8Length + 0x100000000L).toString());
        else
            return utf8Length;
    }

    private static int encodedLengthGeneral(CharSequence sequence, int start)
    {
        int utf16Length = sequence.length();
        int utf8Length = 0;
        for(int i = start; i < utf16Length; i++)
        {
            char c = sequence.charAt(i);
            if(c < '\u0800')
            {
                utf8Length += 127 - c >>> 31;
                continue;
            }
            utf8Length += 2;
            if('\uD800' > c || c > '\uDFFF')
                continue;
            int cp = Character.codePointAt(sequence, i);
            if(cp < 0x10000)
                throw new UnpairedSurrogateException(i, utf16Length);
            i++;
        }

        return utf8Length;
    }

    static int encode(CharSequence in, byte out[], int offset, int length)
    {
        return processor.encodeUtf8(in, out, offset, length);
    }

    static boolean isValidUtf8(ByteBuffer buffer)
    {
        return processor.isValidUtf8(buffer, buffer.position(), buffer.remaining());
    }

    static int partialIsValidUtf8(int state, ByteBuffer buffer, int index, int limit)
    {
        return processor.partialIsValidUtf8(state, buffer, index, limit);
    }

    static String decodeUtf8(ByteBuffer buffer, int index, int size)
        throws InvalidProtocolBufferException
    {
        return processor.decodeUtf8(buffer, index, size);
    }

    static String decodeUtf8(byte bytes[], int index, int size)
        throws InvalidProtocolBufferException
    {
        return processor.decodeUtf8(bytes, index, size);
    }

    static void encodeUtf8(CharSequence in, ByteBuffer out)
    {
        processor.encodeUtf8(in, out);
    }

    private static int estimateConsecutiveAscii(ByteBuffer buffer, int index, int limit)
    {
        int i = index;
        for(int lim = limit - 7; i < lim && (buffer.getLong(i) & 0x8080808080808080L) == 0L; i += 8);
        return i - index;
    }

    private Utf8()
    {
    }

    private static final Processor processor = !UnsafeProcessor.isAvailable() || Android.isOnAndroidDevice() ? new SafeProcessor() : new UnsafeProcessor();
    private static final long ASCII_MASK_LONG = 0x8080808080808080L;
    static final int MAX_BYTES_PER_CHAR = 3;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;







}
