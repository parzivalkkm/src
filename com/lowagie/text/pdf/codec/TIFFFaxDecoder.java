// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;


public class TIFFFaxDecoder
{

    public TIFFFaxDecoder(int i, int j, int k)
    {
        changingElemSize = 0;
        lastChangingElement = 0;
        compression = 2;
        uncompressedMode = 0;
        fillBits = 0;
        fillOrder = i;
        w = j;
        h = k;
        bitPointer = 0;
        bytePointer = 0;
        prevChangingElems = new int[j];
        currChangingElems = new int[j];
    }

    public static void reverseBits(byte abyte0[])
    {
        for(int i = 0; i < abyte0.length; i++)
            abyte0[i] = flipTable[abyte0[i] & 0xff];

    }

    public void decode1D(byte abyte0[], byte abyte1[], int i, int j)
    {
        data = abyte1;
        int k = 0;
        int l = (w + 7) / 8;
        bitPointer = 0;
        bytePointer = 0;
        for(int i1 = 0; i1 < j; i1++)
        {
            decodeNextScanline(abyte0, k, i);
            k += l;
        }

    }

    public void decodeNextScanline(byte abyte0[], int i, int j)
    {
        boolean flag = false;
        boolean flag1 = false;
        boolean flag2 = false;
        boolean flag3 = true;
        changingElemSize = 0;
        do
        {
            if(j >= w)
                break;
            do
            {
                if(!flag3)
                    break;
                int k2 = nextNBits(10);
                short word0 = white[k2];
                int l1 = word0 & 1;
                int k = word0 >>> 1 & 0xf;
                if(k == 12)
                {
                    int l3 = nextLesserThan8Bits(2);
                    k2 = k2 << 2 & 0xc | l3;
                    word0 = additionalMakeup[k2];
                    k = word0 >>> 1 & 7;
                    int i1 = word0 >>> 4 & 0xfff;
                    j += i1;
                    updatePointer(4 - k);
                } else
                {
                    if(k == 0)
                        throw new RuntimeException("Invalid code encountered.");
                    if(k == 15)
                        throw new RuntimeException("EOL code word encountered in White run.");
                    int j1 = word0 >>> 5 & 0x7ff;
                    j += j1;
                    updatePointer(10 - k);
                    if(l1 == 0)
                    {
                        flag3 = false;
                        currChangingElems[changingElemSize++] = j;
                    }
                }
            } while(true);
            if(j == w)
            {
                if(compression == 2)
                    advancePointer();
                break;
            }
            do
            {
                if(flag3)
                    break;
                int l2 = nextLesserThan8Bits(4);
                short word1 = initBlack[l2];
                int i2 = word1 & 1;
                int l = word1 >>> 1 & 0xf;
                int k1 = word1 >>> 5 & 0x7ff;
                if(k1 == 100)
                {
                    int i3 = nextNBits(9);
                    short word2 = black[i3];
                    int j2 = word2 & 1;
                    l = word2 >>> 1 & 0xf;
                    k1 = word2 >>> 5 & 0x7ff;
                    if(l == 12)
                    {
                        updatePointer(5);
                        int j3 = nextLesserThan8Bits(4);
                        short word3 = additionalMakeup[j3];
                        l = word3 >>> 1 & 7;
                        k1 = word3 >>> 4 & 0xfff;
                        setToBlack(abyte0, i, j, k1);
                        j += k1;
                        updatePointer(4 - l);
                    } else
                    {
                        if(l == 15)
                            throw new RuntimeException("EOL code word encountered in Black run.");
                        setToBlack(abyte0, i, j, k1);
                        j += k1;
                        updatePointer(9 - l);
                        if(j2 == 0)
                        {
                            flag3 = true;
                            currChangingElems[changingElemSize++] = j;
                        }
                    }
                } else
                if(k1 == 200)
                {
                    int k3 = nextLesserThan8Bits(2);
                    short word4 = twoBitBlack[k3];
                    k1 = word4 >>> 5 & 0x7ff;
                    l = word4 >>> 1 & 0xf;
                    setToBlack(abyte0, i, j, k1);
                    j += k1;
                    updatePointer(2 - l);
                    flag3 = true;
                    currChangingElems[changingElemSize++] = j;
                } else
                {
                    setToBlack(abyte0, i, j, k1);
                    j += k1;
                    updatePointer(4 - l);
                    flag3 = true;
                    currChangingElems[changingElemSize++] = j;
                }
            } while(true);
            if(j != w)
                continue;
            if(compression == 2)
                advancePointer();
            break;
        } while(true);
        currChangingElems[changingElemSize++] = j;
    }

    public void decode2D(byte abyte0[], byte abyte1[], int i, int j, long l)
    {
        data = abyte1;
        compression = 3;
        bitPointer = 0;
        bytePointer = 0;
        int k = (w + 7) / 8;
        int ai[] = new int[2];
        boolean flag1 = false;
        oneD = (int)(l & 1L);
        uncompressedMode = (int)((l & 2L) >> 1);
        fillBits = (int)((l & 4L) >> 2);
        if(readEOL(true) != 1)
            throw new RuntimeException("First scanline must be 1D encoded.");
        int i3 = 0;
        decodeNextScanline(abyte0, i3, i);
        i3 += k;
        for(int k3 = 1; k3 < j; k3++)
        {
            if(readEOL(false) == 0)
            {
                int ai1[] = prevChangingElems;
                prevChangingElems = currChangingElems;
                currChangingElems = ai1;
                int l2 = 0;
                int i1 = -1;
                boolean flag = true;
                int j3 = i;
                lastChangingElement = 0;
                while(j3 < w) 
                {
                    getNextChangingElement(i1, flag, ai);
                    int k1 = ai[0];
                    int l1 = ai[1];
                    int i2 = nextLesserThan8Bits(7);
                    i2 = twoDCodes[i2] & 0xff;
                    int j2 = (i2 & 0x78) >>> 3;
                    int k2 = i2 & 7;
                    if(j2 == 0)
                    {
                        if(!flag)
                            setToBlack(abyte0, i3, j3, l1 - j3);
                        j3 = i1 = l1;
                        updatePointer(7 - k2);
                    } else
                    if(j2 == 1)
                    {
                        updatePointer(7 - k2);
                        if(flag)
                        {
                            int l3 = decodeWhiteCodeWord();
                            j3 += l3;
                            currChangingElems[l2++] = j3;
                            l3 = decodeBlackCodeWord();
                            setToBlack(abyte0, i3, j3, l3);
                            j3 += l3;
                            currChangingElems[l2++] = j3;
                        } else
                        {
                            int i4 = decodeBlackCodeWord();
                            setToBlack(abyte0, i3, j3, i4);
                            j3 += i4;
                            currChangingElems[l2++] = j3;
                            i4 = decodeWhiteCodeWord();
                            j3 += i4;
                            currChangingElems[l2++] = j3;
                        }
                        i1 = j3;
                    } else
                    if(j2 <= 8)
                    {
                        int j1 = k1 + (j2 - 5);
                        currChangingElems[l2++] = j1;
                        if(!flag)
                            setToBlack(abyte0, i3, j3, j1 - j3);
                        j3 = i1 = j1;
                        flag = !flag;
                        updatePointer(7 - k2);
                    } else
                    {
                        throw new RuntimeException("Invalid code encountered while decoding 2D group 3 compressed data.");
                    }
                }
                currChangingElems[l2++] = j3;
                changingElemSize = l2;
            } else
            {
                decodeNextScanline(abyte0, i3, i);
            }
            i3 += k;
        }

    }

    public void decodeT6(byte abyte0[], byte abyte1[], int i, int j, long l)
    {
        data = abyte1;
        compression = 4;
        bitPointer = 0;
        bytePointer = 0;
        int k = (w + 7) / 8;
        int ai1[] = new int[2];
        uncompressedMode = (int)((l & 2L) >> 1);
        int ai2[] = currChangingElems;
        changingElemSize = 0;
        ai2[changingElemSize++] = w;
        ai2[changingElemSize++] = w;
        int i3 = 0;
        for(int k3 = 0; k3 < j; k3++)
        {
            int i1 = -1;
            boolean flag = true;
            int ai[] = prevChangingElems;
            prevChangingElems = currChangingElems;
            int ai3[] = currChangingElems = ai;
            int l2 = 0;
            int j3 = i;
            lastChangingElement = 0;
            while(j3 < w) 
            {
                getNextChangingElement(i1, flag, ai1);
                int k1 = ai1[0];
                int l1 = ai1[1];
                int i2 = nextLesserThan8Bits(7);
                i2 = twoDCodes[i2] & 0xff;
                int j2 = (i2 & 0x78) >>> 3;
                int k2 = i2 & 7;
                if(j2 == 0)
                {
                    if(!flag)
                        setToBlack(abyte0, i3, j3, l1 - j3);
                    j3 = i1 = l1;
                    updatePointer(7 - k2);
                } else
                if(j2 == 1)
                {
                    updatePointer(7 - k2);
                    if(flag)
                    {
                        int l3 = decodeWhiteCodeWord();
                        j3 += l3;
                        ai3[l2++] = j3;
                        l3 = decodeBlackCodeWord();
                        setToBlack(abyte0, i3, j3, l3);
                        j3 += l3;
                        ai3[l2++] = j3;
                    } else
                    {
                        int i4 = decodeBlackCodeWord();
                        setToBlack(abyte0, i3, j3, i4);
                        j3 += i4;
                        ai3[l2++] = j3;
                        i4 = decodeWhiteCodeWord();
                        j3 += i4;
                        ai3[l2++] = j3;
                    }
                    i1 = j3;
                } else
                if(j2 <= 8)
                {
                    int j1 = k1 + (j2 - 5);
                    ai3[l2++] = j1;
                    if(!flag)
                        setToBlack(abyte0, i3, j3, j1 - j3);
                    j3 = i1 = j1;
                    flag = !flag;
                    updatePointer(7 - k2);
                } else
                if(j2 == 11)
                {
                    if(nextLesserThan8Bits(3) != 7)
                        throw new RuntimeException("Invalid code encountered while decoding 2D group 4 compressed data.");
                    int j4 = 0;
                    boolean flag1 = false;
                    while(!flag1) 
                    {
                        while(nextLesserThan8Bits(1) != 1) 
                            j4++;
                        if(j4 > 5)
                        {
                            j4 -= 6;
                            if(!flag && j4 > 0)
                                ai3[l2++] = j3;
                            j3 += j4;
                            if(j4 > 0)
                                flag = true;
                            if(nextLesserThan8Bits(1) == 0)
                            {
                                if(!flag)
                                    ai3[l2++] = j3;
                                flag = true;
                            } else
                            {
                                if(flag)
                                    ai3[l2++] = j3;
                                flag = false;
                            }
                            flag1 = true;
                        }
                        if(j4 == 5)
                        {
                            if(!flag)
                                ai3[l2++] = j3;
                            j3 += j4;
                            flag = true;
                        } else
                        {
                            j3 += j4;
                            ai3[l2++] = j3;
                            setToBlack(abyte0, i3, j3, 1);
                            j3++;
                            flag = false;
                        }
                    }
                } else
                {
                    j3 = w;
                    updatePointer(7 - k2);
                }
            }
            if(l2 < ai3.length)
                ai3[l2++] = j3;
            changingElemSize = l2;
            i3 += k;
        }

    }

    private void setToBlack(byte abyte0[], int i, int j, int k)
    {
        int l = 8 * i + j;
        int i1 = l + k;
        int j1 = l >> 3;
        int l1 = l & 7;
        if(l1 > 0)
        {
            int i2 = 1 << 7 - l1;
            byte byte0 = abyte0[j1];
            for(; i2 > 0 && l < i1; l++)
            {
                byte0 |= i2;
                i2 >>= 1;
            }

            abyte0[j1] = byte0;
        }
        j1 = l >> 3;
        for(; l < i1 - 7; l += 8)
            abyte0[j1++] = -1;

        for(; l < i1; l++)
        {
            int k1 = l >> 3;
            abyte0[k1] |= 1 << 7 - (l & 7);
        }

    }

    private int decodeWhiteCodeWord()
    {
        byte byte0 = -1;
        int k1 = 0;
        boolean flag = true;
        do
        {
            if(!flag)
                break;
            int i = nextNBits(10);
            short word0 = white[i];
            int k = word0 & 1;
            int j = word0 >>> 1 & 0xf;
            if(j == 12)
            {
                int l = nextLesserThan8Bits(2);
                i = i << 2 & 0xc | l;
                word0 = additionalMakeup[i];
                j = word0 >>> 1 & 7;
                int i1 = word0 >>> 4 & 0xfff;
                k1 += i1;
                updatePointer(4 - j);
            } else
            {
                if(j == 0)
                    throw new RuntimeException("Invalid code encountered.");
                if(j == 15)
                    throw new RuntimeException("EOL code word encountered in White run.");
                int j1 = word0 >>> 5 & 0x7ff;
                k1 += j1;
                updatePointer(10 - j);
                if(k == 0)
                    flag = false;
            }
        } while(true);
        return k1;
    }

    private int decodeBlackCodeWord()
    {
        byte byte0 = -1;
        int i2 = 0;
        boolean flag = false;
        do
        {
            if(flag)
                break;
            int i = nextLesserThan8Bits(4);
            short word0 = initBlack[i];
            int j1 = word0 & 1;
            int i1 = word0 >>> 1 & 0xf;
            int l1 = word0 >>> 5 & 0x7ff;
            if(l1 == 100)
            {
                int j = nextNBits(9);
                short word1 = black[j];
                int k1 = word1 & 1;
                i1 = word1 >>> 1 & 0xf;
                l1 = word1 >>> 5 & 0x7ff;
                if(i1 == 12)
                {
                    updatePointer(5);
                    int k = nextLesserThan8Bits(4);
                    short word2 = additionalMakeup[k];
                    i1 = word2 >>> 1 & 7;
                    l1 = word2 >>> 4 & 0xfff;
                    i2 += l1;
                    updatePointer(4 - i1);
                } else
                {
                    if(i1 == 15)
                        throw new RuntimeException("EOL code word encountered in Black run.");
                    i2 += l1;
                    updatePointer(9 - i1);
                    if(k1 == 0)
                        flag = true;
                }
            } else
            if(l1 == 200)
            {
                int l = nextLesserThan8Bits(2);
                short word3 = twoBitBlack[l];
                l1 = word3 >>> 5 & 0x7ff;
                i2 += l1;
                i1 = word3 >>> 1 & 0xf;
                updatePointer(2 - i1);
                flag = true;
            } else
            {
                i2 += l1;
                updatePointer(4 - i1);
                flag = true;
            }
        } while(true);
        return i2;
    }

    private int readEOL(boolean flag)
    {
label0:
        {
            if(fillBits == 0)
            {
                int i = nextNBits(12);
                if(flag && i == 0 && nextNBits(4) == 1)
                {
                    fillBits = 1;
                    return 1;
                }
                if(i != 1)
                    throw new RuntimeException("Scanline must begin with EOL code word.");
                break label0;
            }
            if(fillBits != 1)
                break label0;
            int j = 8 - bitPointer;
            if(nextNBits(j) != 0)
                throw new RuntimeException("All fill bits preceding EOL code must be 0.");
            if(j < 4 && nextNBits(8) != 0)
                throw new RuntimeException("All fill bits preceding EOL code must be 0.");
            int k;
            do
                if((k = nextNBits(8)) == 1)
                    break label0;
            while(k == 0);
            throw new RuntimeException("All fill bits preceding EOL code must be 0.");
        }
        if(oneD == 0)
            return 1;
        else
            return nextLesserThan8Bits(1);
    }

    private void getNextChangingElement(int i, boolean flag, int ai[])
    {
        int ai1[] = prevChangingElems;
        int j = changingElemSize;
        int k = lastChangingElement <= 0 ? 0 : lastChangingElement - 1;
        if(flag)
            k &= -2;
        else
            k |= 1;
        int l = k;
        do
        {
            if(l >= j)
                break;
            int i1 = ai1[l];
            if(i1 > i)
            {
                lastChangingElement = l;
                ai[0] = i1;
                break;
            }
            l += 2;
        } while(true);
        if(l + 1 < j)
            ai[1] = ai1[l + 1];
    }

    private int nextNBits(int i)
    {
        int j = data.length - 1;
        int k = bytePointer;
        byte byte0;
        byte byte1;
        byte byte2;
        if(fillOrder == 1)
        {
            byte0 = data[k];
            if(k == j)
            {
                byte1 = 0;
                byte2 = 0;
            } else
            if(k + 1 == j)
            {
                byte1 = data[k + 1];
                byte2 = 0;
            } else
            {
                byte1 = data[k + 1];
                byte2 = data[k + 2];
            }
        } else
        if(fillOrder == 2)
        {
            byte0 = flipTable[data[k] & 0xff];
            if(k == j)
            {
                byte1 = 0;
                byte2 = 0;
            } else
            if(k + 1 == j)
            {
                byte1 = flipTable[data[k + 1] & 0xff];
                byte2 = 0;
            } else
            {
                byte1 = flipTable[data[k + 1] & 0xff];
                byte2 = flipTable[data[k + 2] & 0xff];
            }
        } else
        {
            throw new RuntimeException("TIFF_FILL_ORDER tag must be either 1 or 2.");
        }
        int l = 8 - bitPointer;
        int i1 = i - l;
        int j1 = 0;
        if(i1 > 8)
        {
            j1 = i1 - 8;
            i1 = 8;
        }
        bytePointer++;
        int k1 = (byte0 & table1[l]) << i - l;
        int l1 = (byte1 & table2[i1]) >>> 8 - i1;
        boolean flag = false;
        if(j1 != 0)
        {
            l1 <<= j1;
            int i2 = (byte2 & table2[j1]) >>> 8 - j1;
            l1 |= i2;
            bytePointer++;
            bitPointer = j1;
        } else
        if(i1 == 8)
        {
            bitPointer = 0;
            bytePointer++;
        } else
        {
            bitPointer = i1;
        }
        int j2 = k1 | l1;
        return j2;
    }

    private int nextLesserThan8Bits(int i)
    {
        int j = data.length - 1;
        int k = bytePointer;
        byte byte0;
        byte byte1;
        if(fillOrder == 1)
        {
            byte0 = data[k];
            if(k == j)
                byte1 = 0;
            else
                byte1 = data[k + 1];
        } else
        if(fillOrder == 2)
        {
            byte0 = flipTable[data[k] & 0xff];
            if(k == j)
                byte1 = 0;
            else
                byte1 = flipTable[data[k + 1] & 0xff];
        } else
        {
            throw new RuntimeException("TIFF_FILL_ORDER tag must be either 1 or 2.");
        }
        int l = 8 - bitPointer;
        int i1 = i - l;
        int j1 = l - i;
        int k1;
        if(j1 >= 0)
        {
            k1 = (byte0 & table1[l]) >>> j1;
            bitPointer += i;
            if(bitPointer == 8)
            {
                bitPointer = 0;
                bytePointer++;
            }
        } else
        {
            k1 = (byte0 & table1[l]) << -j1;
            int l1 = (byte1 & table2[i1]) >>> 8 - i1;
            k1 |= l1;
            bytePointer++;
            bitPointer = i1;
        }
        return k1;
    }

    private void updatePointer(int i)
    {
        int j = bitPointer - i;
        if(j < 0)
        {
            bytePointer--;
            bitPointer = 8 + j;
        } else
        {
            bitPointer = j;
        }
    }

    private boolean advancePointer()
    {
        if(bitPointer != 0)
        {
            bytePointer++;
            bitPointer = 0;
        }
        return true;
    }

    private int bitPointer;
    private int bytePointer;
    private byte data[];
    private int w;
    private int h;
    private int fillOrder;
    private int changingElemSize;
    private int prevChangingElems[];
    private int currChangingElems[];
    private int lastChangingElement;
    private int compression;
    private int uncompressedMode;
    private int fillBits;
    private int oneD;
    static int table1[] = {
        0, 1, 3, 7, 15, 31, 63, 127, 255
    };
    static int table2[] = {
        0, 128, 192, 224, 240, 248, 252, 254, 255
    };
    static byte flipTable[] = {
        0, -128, 64, -64, 32, -96, 96, -32, 16, -112, 
        80, -48, 48, -80, 112, -16, 8, -120, 72, -56, 
        40, -88, 104, -24, 24, -104, 88, -40, 56, -72, 
        120, -8, 4, -124, 68, -60, 36, -92, 100, -28, 
        20, -108, 84, -44, 52, -76, 116, -12, 12, -116, 
        76, -52, 44, -84, 108, -20, 28, -100, 92, -36, 
        60, -68, 124, -4, 2, -126, 66, -62, 34, -94, 
        98, -30, 18, -110, 82, -46, 50, -78, 114, -14, 
        10, -118, 74, -54, 42, -86, 106, -22, 26, -102, 
        90, -38, 58, -70, 122, -6, 6, -122, 70, -58, 
        38, -90, 102, -26, 22, -106, 86, -42, 54, -74, 
        118, -10, 14, -114, 78, -50, 46, -82, 110, -18, 
        30, -98, 94, -34, 62, -66, 126, -2, 1, -127, 
        65, -63, 33, -95, 97, -31, 17, -111, 81, -47, 
        49, -79, 113, -15, 9, -119, 73, -55, 41, -87, 
        105, -23, 25, -103, 89, -39, 57, -71, 121, -7, 
        5, -123, 69, -59, 37, -91, 101, -27, 21, -107, 
        85, -43, 53, -75, 117, -11, 13, -115, 77, -51, 
        45, -83, 109, -19, 29, -99, 93, -35, 61, -67, 
        125, -3, 3, -125, 67, -61, 35, -93, 99, -29, 
        19, -109, 83, -45, 51, -77, 115, -13, 11, -117, 
        75, -53, 43, -85, 107, -21, 27, -101, 91, -37, 
        59, -69, 123, -5, 7, -121, 71, -57, 39, -89, 
        103, -25, 23, -105, 87, -41, 55, -73, 119, -9, 
        15, -113, 79, -49, 47, -81, 111, -17, 31, -97, 
        95, -33, 63, -65, 127, -1
    };
    static short white[] = {
        6430, 6400, 6400, 6400, 3225, 3225, 3225, 3225, 944, 944, 
        944, 944, 976, 976, 976, 976, 1456, 1456, 1456, 1456, 
        1488, 1488, 1488, 1488, 718, 718, 718, 718, 718, 718, 
        718, 718, 750, 750, 750, 750, 750, 750, 750, 750, 
        1520, 1520, 1520, 1520, 1552, 1552, 1552, 1552, 428, 428, 
        428, 428, 428, 428, 428, 428, 428, 428, 428, 428, 
        428, 428, 428, 428, 654, 654, 654, 654, 654, 654, 
        654, 654, 1072, 1072, 1072, 1072, 1104, 1104, 1104, 1104, 
        1136, 1136, 1136, 1136, 1168, 1168, 1168, 1168, 1200, 1200, 
        1200, 1200, 1232, 1232, 1232, 1232, 622, 622, 622, 622, 
        622, 622, 622, 622, 1008, 1008, 1008, 1008, 1040, 1040, 
        1040, 1040, 44, 44, 44, 44, 44, 44, 44, 44, 
        44, 44, 44, 44, 44, 44, 44, 44, 396, 396, 
        396, 396, 396, 396, 396, 396, 396, 396, 396, 396, 
        396, 396, 396, 396, 1712, 1712, 1712, 1712, 1744, 1744, 
        1744, 1744, 846, 846, 846, 846, 846, 846, 846, 846, 
        1264, 1264, 1264, 1264, 1296, 1296, 1296, 1296, 1328, 1328, 
        1328, 1328, 1360, 1360, 1360, 1360, 1392, 1392, 1392, 1392, 
        1424, 1424, 1424, 1424, 686, 686, 686, 686, 686, 686, 
        686, 686, 910, 910, 910, 910, 910, 910, 910, 910, 
        1968, 1968, 1968, 1968, 2000, 2000, 2000, 2000, 2032, 2032, 
        2032, 2032, 16, 16, 16, 16, 10257, 10257, 10257, 10257, 
        12305, 12305, 12305, 12305, 330, 330, 330, 330, 330, 330, 
        330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 
        330, 330, 330, 330, 330, 330, 330, 330, 330, 330, 
        330, 330, 330, 330, 330, 330, 362, 362, 362, 362, 
        362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 
        362, 362, 362, 362, 362, 362, 362, 362, 362, 362, 
        362, 362, 362, 362, 362, 362, 362, 362, 878, 878, 
        878, 878, 878, 878, 878, 878, 1904, 1904, 1904, 1904, 
        1936, 1936, 1936, 1936, -18413, -18413, -16365, -16365, -14317, -14317, 
        -10221, -10221, 590, 590, 590, 590, 590, 590, 590, 590, 
        782, 782, 782, 782, 782, 782, 782, 782, 1584, 1584, 
        1584, 1584, 1616, 1616, 1616, 1616, 1648, 1648, 1648, 1648, 
        1680, 1680, 1680, 1680, 814, 814, 814, 814, 814, 814, 
        814, 814, 1776, 1776, 1776, 1776, 1808, 1808, 1808, 1808, 
        1840, 1840, 1840, 1840, 1872, 1872, 1872, 1872, 6157, 6157, 
        6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 6157, 
        6157, 6157, 6157, 6157, -12275, -12275, -12275, -12275, -12275, -12275, 
        -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, -12275, 
        14353, 14353, 14353, 14353, 16401, 16401, 16401, 16401, 22547, 22547, 
        24595, 24595, 20497, 20497, 20497, 20497, 18449, 18449, 18449, 18449, 
        26643, 26643, 28691, 28691, 30739, 30739, -32749, -32749, -30701, -30701, 
        -28653, -28653, -26605, -26605, -24557, -24557, -22509, -22509, -20461, -20461, 
        8207, 8207, 8207, 8207, 8207, 8207, 8207, 8207, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 72, 72, 72, 72, 72, 72, 72, 72, 
        72, 72, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 104, 104, 104, 104, 
        104, 104, 104, 104, 104, 104, 4107, 4107, 4107, 4107, 
        4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 
        4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 
        4107, 4107, 4107, 4107, 4107, 4107, 4107, 4107, 266, 266, 
        266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 
        266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 
        266, 266, 266, 266, 266, 266, 266, 266, 266, 266, 
        298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 
        298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 
        298, 298, 298, 298, 298, 298, 298, 298, 298, 298, 
        298, 298, 524, 524, 524, 524, 524, 524, 524, 524, 
        524, 524, 524, 524, 524, 524, 524, 524, 556, 556, 
        556, 556, 556, 556, 556, 556, 556, 556, 556, 556, 
        556, 556, 556, 556, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 136, 136, 
        136, 136, 136, 136, 136, 136, 136, 136, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 168, 168, 168, 168, 168, 168, 168, 168, 
        168, 168, 460, 460, 460, 460, 460, 460, 460, 460, 
        460, 460, 460, 460, 460, 460, 460, 460, 492, 492, 
        492, 492, 492, 492, 492, 492, 492, 492, 492, 492, 
        492, 492, 492, 492, 2059, 2059, 2059, 2059, 2059, 2059, 
        2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 
        2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 2059, 
        2059, 2059, 2059, 2059, 2059, 2059, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        200, 200, 200, 200, 200, 200, 200, 200, 200, 200, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232, 232, 232, 232, 232, 232, 232, 
        232, 232, 232, 232
    };
    static short additionalMakeup[] = {
        28679, 28679, 31752, -32759, -31735, -30711, -29687, -28663, 29703, 29703, 
        30727, 30727, -27639, -26615, -25591, -24567
    };
    static short initBlack[] = {
        3226, 6412, 200, 168, 38, 38, 134, 134, 100, 100, 
        100, 100, 68, 68, 68, 68
    };
    static short twoBitBlack[] = {
        292, 260, 226, 226
    };
    static short black[] = {
        62, 62, 30, 30, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 
        3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 
        3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 3225, 
        3225, 3225, 3225, 3225, 588, 588, 588, 588, 588, 588, 
        588, 588, 1680, 1680, 20499, 22547, 24595, 26643, 1776, 1776, 
        1808, 1808, -24557, -22509, -20461, -18413, 1904, 1904, 1936, 1936, 
        -16365, -14317, 782, 782, 782, 782, 814, 814, 814, 814, 
        -12269, -10221, 10257, 10257, 12305, 12305, 14353, 14353, 16403, 18451, 
        1712, 1712, 1744, 1744, 28691, 30739, -32749, -30701, -28653, -26605, 
        2061, 2061, 2061, 2061, 2061, 2061, 2061, 2061, 424, 424, 
        424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 
        424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 
        424, 424, 424, 424, 424, 424, 424, 424, 424, 424, 
        750, 750, 750, 750, 1616, 1616, 1648, 1648, 1424, 1424, 
        1456, 1456, 1488, 1488, 1520, 1520, 1840, 1840, 1872, 1872, 
        1968, 1968, 8209, 8209, 524, 524, 524, 524, 524, 524, 
        524, 524, 556, 556, 556, 556, 556, 556, 556, 556, 
        1552, 1552, 1584, 1584, 2000, 2000, 2032, 2032, 976, 976, 
        1008, 1008, 1040, 1040, 1072, 1072, 1296, 1296, 1328, 1328, 
        718, 718, 718, 718, 456, 456, 456, 456, 456, 456, 
        456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 
        456, 456, 456, 456, 456, 456, 456, 456, 456, 456, 
        456, 456, 456, 456, 456, 456, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        326, 326, 326, 326, 326, 326, 326, 326, 326, 326, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 358, 358, 358, 358, 358, 358, 
        358, 358, 358, 358, 490, 490, 490, 490, 490, 490, 
        490, 490, 490, 490, 490, 490, 490, 490, 490, 490, 
        4113, 4113, 6161, 6161, 848, 848, 880, 880, 912, 912, 
        944, 944, 622, 622, 622, 622, 654, 654, 654, 654, 
        1104, 1104, 1136, 1136, 1168, 1168, 1200, 1200, 1232, 1232, 
        1264, 1264, 686, 686, 686, 686, 1360, 1360, 1392, 1392, 
        12, 12, 12, 12, 12, 12, 12, 12, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390, 390, 390, 390, 390, 390, 390, 390, 390, 
        390, 390
    };
    static byte twoDCodes[] = {
        80, 88, 23, 71, 30, 30, 62, 62, 4, 4, 
        4, 4, 4, 4, 4, 4, 11, 11, 11, 11, 
        11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 
        11, 11, 35, 35, 35, 35, 35, 35, 35, 35, 
        35, 35, 35, 35, 35, 35, 35, 35, 51, 51, 
        51, 51, 51, 51, 51, 51, 51, 51, 51, 51, 
        51, 51, 51, 51, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41, 41, 41, 
        41, 41, 41, 41, 41, 41, 41, 41
    };

}
