// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.codec;

import com.lowagie.text.pdf.ByteBuffer;

public class CCITTG4Encoder
{

    public CCITTG4Encoder(int i)
    {
        bit = 8;
        outBuf = new ByteBuffer(1024);
        rowpixels = i;
        rowbytes = (rowpixels + 7) / 8;
        refline = new byte[rowbytes];
    }

    public void fax4Encode(byte abyte0[], int i, int j)
    {
        dataBp = abyte0;
        offsetData = i;
        for(sizeData = j; sizeData > 0; sizeData -= rowbytes)
        {
            Fax3Encode2DRow();
            System.arraycopy(dataBp, offsetData, refline, 0, rowbytes);
            offsetData += rowbytes;
        }

    }

    public static byte[] compress(byte abyte0[], int i, int j)
    {
        CCITTG4Encoder ccittg4encoder = new CCITTG4Encoder(i);
        ccittg4encoder.fax4Encode(abyte0, 0, ccittg4encoder.rowbytes * j);
        return ccittg4encoder.close();
    }

    public void fax4Encode(byte abyte0[], int i)
    {
        fax4Encode(abyte0, 0, rowbytes * i);
    }

    private void putcode(int ai[])
    {
        putBits(ai[1], ai[0]);
    }

    private void putspan(int i, int ai[][])
    {
        int ai1[];
        for(; i >= 2624; i -= ai1[2])
        {
            ai1 = ai[103];
            int j = ai1[1];
            int i1 = ai1[0];
            putBits(j, i1);
        }

        if(i >= 64)
        {
            int ai2[] = ai[63 + (i >> 6)];
            int k = ai2[1];
            int j1 = ai2[0];
            putBits(k, j1);
            i -= ai2[2];
        }
        int l = ai[i][1];
        int k1 = ai[i][0];
        putBits(l, k1);
    }

    private void putBits(int i, int j)
    {
        for(; j > bit; bit = 8)
        {
            data |= i >> j - bit;
            j -= bit;
            outBuf.append((byte)data);
            data = 0;
        }

        data |= (i & msbmask[j]) << bit - j;
        bit -= j;
        if(bit == 0)
        {
            outBuf.append((byte)data);
            data = 0;
            bit = 8;
        }
    }

    private void Fax3Encode2DRow()
    {
        int i = 0;
        int j = pixel(dataBp, offsetData, 0) == 0 ? finddiff(dataBp, offsetData, 0, rowpixels, 0) : 0;
        int k = pixel(refline, 0, 0) == 0 ? finddiff(refline, 0, 0, rowpixels, 0) : 0;
        do
        {
            int i1 = finddiff2(refline, 0, k, rowpixels, pixel(refline, 0, k));
            if(i1 >= j)
            {
                int j1 = k - j;
                if(-3 > j1 || j1 > 3)
                {
                    int l = finddiff2(dataBp, offsetData, j, rowpixels, pixel(dataBp, offsetData, j));
                    putcode(horizcode);
                    if(i + j == 0 || pixel(dataBp, offsetData, i) == 0)
                    {
                        putspan(j - i, TIFFFaxWhiteCodes);
                        putspan(l - j, TIFFFaxBlackCodes);
                    } else
                    {
                        putspan(j - i, TIFFFaxBlackCodes);
                        putspan(l - j, TIFFFaxWhiteCodes);
                    }
                    i = l;
                } else
                {
                    putcode(vcodes[j1 + 3]);
                    i = j;
                }
            } else
            {
                putcode(passcode);
                i = i1;
            }
            if(i < rowpixels)
            {
                j = finddiff(dataBp, offsetData, i, rowpixels, pixel(dataBp, offsetData, i));
                k = finddiff(refline, 0, i, rowpixels, pixel(dataBp, offsetData, i) ^ 1);
                k = finddiff(refline, 0, k, rowpixels, pixel(dataBp, offsetData, i));
            } else
            {
                return;
            }
        } while(true);
    }

    private void Fax4PostEncode()
    {
        putBits(1, 12);
        putBits(1, 12);
        if(bit != 8)
        {
            outBuf.append((byte)data);
            data = 0;
            bit = 8;
        }
    }

    public byte[] close()
    {
        Fax4PostEncode();
        return outBuf.toByteArray();
    }

    private int pixel(byte abyte0[], int i, int j)
    {
        if(j >= rowpixels)
            return 0;
        else
            return (abyte0[i + (j >> 3)] & 0xff) >> 7 - (j & 7) & 1;
    }

    private static int find1span(byte abyte0[], int i, int j, int k)
    {
        int l = k - j;
        int k1 = i + (j >> 3);
        int i1;
        int j1;
        if(l > 0 && (i1 = j & 7) != 0)
        {
            j1 = oneruns[abyte0[k1] << i1 & 0xff];
            if(j1 > 8 - i1)
                j1 = 8 - i1;
            if(j1 > l)
                j1 = l;
            if(i1 + j1 < 8)
                return j1;
            l -= j1;
            k1++;
        } else
        {
            j1 = 0;
        }
        while(l >= 8) 
        {
            if(abyte0[k1] != -1)
                return j1 + oneruns[abyte0[k1] & 0xff];
            j1 += 8;
            l -= 8;
            k1++;
        }
        if(l > 0)
        {
            byte byte0 = oneruns[abyte0[k1] & 0xff];
            j1 += byte0 <= l ? ((int) (byte0)) : l;
        }
        return j1;
    }

    private static int find0span(byte abyte0[], int i, int j, int k)
    {
        int l = k - j;
        int k1 = i + (j >> 3);
        int i1;
        int j1;
        if(l > 0 && (i1 = j & 7) != 0)
        {
            j1 = zeroruns[abyte0[k1] << i1 & 0xff];
            if(j1 > 8 - i1)
                j1 = 8 - i1;
            if(j1 > l)
                j1 = l;
            if(i1 + j1 < 8)
                return j1;
            l -= j1;
            k1++;
        } else
        {
            j1 = 0;
        }
        while(l >= 8) 
        {
            if(abyte0[k1] != 0)
                return j1 + zeroruns[abyte0[k1] & 0xff];
            j1 += 8;
            l -= 8;
            k1++;
        }
        if(l > 0)
        {
            byte byte0 = zeroruns[abyte0[k1] & 0xff];
            j1 += byte0 <= l ? ((int) (byte0)) : l;
        }
        return j1;
    }

    private static int finddiff(byte abyte0[], int i, int j, int k, int l)
    {
        return j + (l == 0 ? find0span(abyte0, i, j, k) : find1span(abyte0, i, j, k));
    }

    private static int finddiff2(byte abyte0[], int i, int j, int k, int l)
    {
        return j >= k ? k : finddiff(abyte0, i, j, k, l);
    }

    private int rowbytes;
    private int rowpixels;
    private int bit;
    private int data;
    private byte refline[];
    private ByteBuffer outBuf;
    private byte dataBp[];
    private int offsetData;
    private int sizeData;
    private static byte zeroruns[] = {
        8, 7, 6, 6, 5, 5, 5, 5, 4, 4, 
        4, 4, 4, 4, 4, 4, 3, 3, 3, 3, 
        3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 
        3, 3, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0
    };
    private static byte oneruns[] = {
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 
        1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 
        2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 
        3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 
        4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 
        5, 5, 6, 6, 7, 8
    };
    private static final int LENGTH = 0;
    private static final int CODE = 1;
    private static final int RUNLEN = 2;
    private static final int EOL = 1;
    private static final int G3CODE_EOL = -1;
    private static final int G3CODE_INVALID = -2;
    private static final int G3CODE_EOF = -3;
    private static final int G3CODE_INCOMP = -4;
    private int TIFFFaxWhiteCodes[][] = {
        {
            8, 53, 0
        }, {
            6, 7, 1
        }, {
            4, 7, 2
        }, {
            4, 8, 3
        }, {
            4, 11, 4
        }, {
            4, 12, 5
        }, {
            4, 14, 6
        }, {
            4, 15, 7
        }, {
            5, 19, 8
        }, {
            5, 20, 9
        }, {
            5, 7, 10
        }, {
            5, 8, 11
        }, {
            6, 8, 12
        }, {
            6, 3, 13
        }, {
            6, 52, 14
        }, {
            6, 53, 15
        }, {
            6, 42, 16
        }, {
            6, 43, 17
        }, {
            7, 39, 18
        }, {
            7, 12, 19
        }, {
            7, 8, 20
        }, {
            7, 23, 21
        }, {
            7, 3, 22
        }, {
            7, 4, 23
        }, {
            7, 40, 24
        }, {
            7, 43, 25
        }, {
            7, 19, 26
        }, {
            7, 36, 27
        }, {
            7, 24, 28
        }, {
            8, 2, 29
        }, {
            8, 3, 30
        }, {
            8, 26, 31
        }, {
            8, 27, 32
        }, {
            8, 18, 33
        }, {
            8, 19, 34
        }, {
            8, 20, 35
        }, {
            8, 21, 36
        }, {
            8, 22, 37
        }, {
            8, 23, 38
        }, {
            8, 40, 39
        }, {
            8, 41, 40
        }, {
            8, 42, 41
        }, {
            8, 43, 42
        }, {
            8, 44, 43
        }, {
            8, 45, 44
        }, {
            8, 4, 45
        }, {
            8, 5, 46
        }, {
            8, 10, 47
        }, {
            8, 11, 48
        }, {
            8, 82, 49
        }, {
            8, 83, 50
        }, {
            8, 84, 51
        }, {
            8, 85, 52
        }, {
            8, 36, 53
        }, {
            8, 37, 54
        }, {
            8, 88, 55
        }, {
            8, 89, 56
        }, {
            8, 90, 57
        }, {
            8, 91, 58
        }, {
            8, 74, 59
        }, {
            8, 75, 60
        }, {
            8, 50, 61
        }, {
            8, 51, 62
        }, {
            8, 52, 63
        }, {
            5, 27, 64
        }, {
            5, 18, 128
        }, {
            6, 23, 192
        }, {
            7, 55, 256
        }, {
            8, 54, 320
        }, {
            8, 55, 384
        }, {
            8, 100, 448
        }, {
            8, 101, 512
        }, {
            8, 104, 576
        }, {
            8, 103, 640
        }, {
            9, 204, 704
        }, {
            9, 205, 768
        }, {
            9, 210, 832
        }, {
            9, 211, 896
        }, {
            9, 212, 960
        }, {
            9, 213, 1024
        }, {
            9, 214, 1088
        }, {
            9, 215, 1152
        }, {
            9, 216, 1216
        }, {
            9, 217, 1280
        }, {
            9, 218, 1344
        }, {
            9, 219, 1408
        }, {
            9, 152, 1472
        }, {
            9, 153, 1536
        }, {
            9, 154, 1600
        }, {
            6, 24, 1664
        }, {
            9, 155, 1728
        }, {
            11, 8, 1792
        }, {
            11, 12, 1856
        }, {
            11, 13, 1920
        }, {
            12, 18, 1984
        }, {
            12, 19, 2048
        }, {
            12, 20, 2112
        }, {
            12, 21, 2176
        }, {
            12, 22, 2240
        }, {
            12, 23, 2304
        }, {
            12, 28, 2368
        }, {
            12, 29, 2432
        }, {
            12, 30, 2496
        }, {
            12, 31, 2560
        }, {
            12, 1, -1
        }, {
            9, 1, -2
        }, {
            10, 1, -2
        }, {
            11, 1, -2
        }, {
            12, 0, -2
        }
    };
    private int TIFFFaxBlackCodes[][] = {
        {
            10, 55, 0
        }, {
            3, 2, 1
        }, {
            2, 3, 2
        }, {
            2, 2, 3
        }, {
            3, 3, 4
        }, {
            4, 3, 5
        }, {
            4, 2, 6
        }, {
            5, 3, 7
        }, {
            6, 5, 8
        }, {
            6, 4, 9
        }, {
            7, 4, 10
        }, {
            7, 5, 11
        }, {
            7, 7, 12
        }, {
            8, 4, 13
        }, {
            8, 7, 14
        }, {
            9, 24, 15
        }, {
            10, 23, 16
        }, {
            10, 24, 17
        }, {
            10, 8, 18
        }, {
            11, 103, 19
        }, {
            11, 104, 20
        }, {
            11, 108, 21
        }, {
            11, 55, 22
        }, {
            11, 40, 23
        }, {
            11, 23, 24
        }, {
            11, 24, 25
        }, {
            12, 202, 26
        }, {
            12, 203, 27
        }, {
            12, 204, 28
        }, {
            12, 205, 29
        }, {
            12, 104, 30
        }, {
            12, 105, 31
        }, {
            12, 106, 32
        }, {
            12, 107, 33
        }, {
            12, 210, 34
        }, {
            12, 211, 35
        }, {
            12, 212, 36
        }, {
            12, 213, 37
        }, {
            12, 214, 38
        }, {
            12, 215, 39
        }, {
            12, 108, 40
        }, {
            12, 109, 41
        }, {
            12, 218, 42
        }, {
            12, 219, 43
        }, {
            12, 84, 44
        }, {
            12, 85, 45
        }, {
            12, 86, 46
        }, {
            12, 87, 47
        }, {
            12, 100, 48
        }, {
            12, 101, 49
        }, {
            12, 82, 50
        }, {
            12, 83, 51
        }, {
            12, 36, 52
        }, {
            12, 55, 53
        }, {
            12, 56, 54
        }, {
            12, 39, 55
        }, {
            12, 40, 56
        }, {
            12, 88, 57
        }, {
            12, 89, 58
        }, {
            12, 43, 59
        }, {
            12, 44, 60
        }, {
            12, 90, 61
        }, {
            12, 102, 62
        }, {
            12, 103, 63
        }, {
            10, 15, 64
        }, {
            12, 200, 128
        }, {
            12, 201, 192
        }, {
            12, 91, 256
        }, {
            12, 51, 320
        }, {
            12, 52, 384
        }, {
            12, 53, 448
        }, {
            13, 108, 512
        }, {
            13, 109, 576
        }, {
            13, 74, 640
        }, {
            13, 75, 704
        }, {
            13, 76, 768
        }, {
            13, 77, 832
        }, {
            13, 114, 896
        }, {
            13, 115, 960
        }, {
            13, 116, 1024
        }, {
            13, 117, 1088
        }, {
            13, 118, 1152
        }, {
            13, 119, 1216
        }, {
            13, 82, 1280
        }, {
            13, 83, 1344
        }, {
            13, 84, 1408
        }, {
            13, 85, 1472
        }, {
            13, 90, 1536
        }, {
            13, 91, 1600
        }, {
            13, 100, 1664
        }, {
            13, 101, 1728
        }, {
            11, 8, 1792
        }, {
            11, 12, 1856
        }, {
            11, 13, 1920
        }, {
            12, 18, 1984
        }, {
            12, 19, 2048
        }, {
            12, 20, 2112
        }, {
            12, 21, 2176
        }, {
            12, 22, 2240
        }, {
            12, 23, 2304
        }, {
            12, 28, 2368
        }, {
            12, 29, 2432
        }, {
            12, 30, 2496
        }, {
            12, 31, 2560
        }, {
            12, 1, -1
        }, {
            9, 1, -2
        }, {
            10, 1, -2
        }, {
            11, 1, -2
        }, {
            12, 0, -2
        }
    };
    private int horizcode[] = {
        3, 1, 0
    };
    private int passcode[] = {
        4, 1, 0
    };
    private int vcodes[][] = {
        {
            7, 3, 0
        }, {
            6, 3, 0
        }, {
            3, 3, 0
        }, {
            1, 1, 0
        }, {
            3, 2, 0
        }, {
            6, 2, 0
        }, {
            7, 2, 0
        }
    };
    private int msbmask[] = {
        0, 1, 3, 7, 15, 31, 63, 127, 255
    };

}
