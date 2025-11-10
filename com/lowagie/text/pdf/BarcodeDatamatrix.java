// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.BadElementException;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.codec.CCITTG4Encoder;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.image.MemoryImageSource;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Hashtable;

public class BarcodeDatamatrix
{
    static class ReedSolomon
    {

        private static int[] getPoly(int i)
        {
            switch(i)
            {
            case 5: // '\005'
                return poly5;

            case 7: // '\007'
                return poly7;

            case 10: // '\n'
                return poly10;

            case 11: // '\013'
                return poly11;

            case 12: // '\f'
                return poly12;

            case 14: // '\016'
                return poly14;

            case 18: // '\022'
                return poly18;

            case 20: // '\024'
                return poly20;

            case 24: // '\030'
                return poly24;

            case 28: // '\034'
                return poly28;

            case 36: // '$'
                return poly36;

            case 42: // '*'
                return poly42;

            case 48: // '0'
                return poly48;

            case 56: // '8'
                return poly56;

            case 62: // '>'
                return poly62;

            case 68: // 'D'
                return poly68;

            case 6: // '\006'
            case 8: // '\b'
            case 9: // '\t'
            case 13: // '\r'
            case 15: // '\017'
            case 16: // '\020'
            case 17: // '\021'
            case 19: // '\023'
            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 57: // '9'
            case 58: // ':'
            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 63: // '?'
            case 64: // '@'
            case 65: // 'A'
            case 66: // 'B'
            case 67: // 'C'
            default:
                return null;
            }
        }

        private static void reedSolomonBlock(byte abyte0[], int i, byte abyte1[], int j, int ai[])
        {
            for(int k = 0; k <= j; k++)
                abyte1[k] = 0;

            for(int l = 0; l < i; l++)
            {
                int j1 = (abyte1[0] ^ abyte0[l]) & 0xff;
                for(int i1 = 0; i1 < j; i1++)
                    abyte1[i1] = (byte)(abyte1[i1 + 1] ^ (j1 != 0 ? (byte)alog[(log[j1] + log[ai[j - i1 - 1]]) % 255] : 0));

            }

        }

        static void generateECC(byte abyte0[], int i, int j, int k)
        {
            int l = (i + 2) / j;
            byte abyte1[] = new byte[256];
            byte abyte2[] = new byte[256];
            int ai[] = getPoly(k);
            for(int i1 = 0; i1 < l; i1++)
            {
                int l1 = 0;
                for(int j1 = i1; j1 < i; j1 += l)
                    abyte1[l1++] = abyte0[j1];

                reedSolomonBlock(abyte1, l1, abyte2, k, ai);
                l1 = 0;
                for(int k1 = i1; k1 < k * l; k1 += l)
                    abyte0[i + k1] = abyte2[l1++];

            }

        }

        private static final int log[] = {
            0, 255, 1, 240, 2, 225, 241, 53, 3, 38, 
            226, 133, 242, 43, 54, 210, 4, 195, 39, 114, 
            227, 106, 134, 28, 243, 140, 44, 23, 55, 118, 
            211, 234, 5, 219, 196, 96, 40, 222, 115, 103, 
            228, 78, 107, 125, 135, 8, 29, 162, 244, 186, 
            141, 180, 45, 99, 24, 49, 56, 13, 119, 153, 
            212, 199, 235, 91, 6, 76, 220, 217, 197, 11, 
            97, 184, 41, 36, 223, 253, 116, 138, 104, 193, 
            229, 86, 79, 171, 108, 165, 126, 145, 136, 34, 
            9, 74, 30, 32, 163, 84, 245, 173, 187, 204, 
            142, 81, 181, 190, 46, 88, 100, 159, 25, 231, 
            50, 207, 57, 147, 14, 67, 120, 128, 154, 248, 
            213, 167, 200, 63, 236, 110, 92, 176, 7, 161, 
            77, 124, 221, 102, 218, 95, 198, 90, 12, 152, 
            98, 48, 185, 179, 42, 209, 37, 132, 224, 52, 
            254, 239, 117, 233, 139, 22, 105, 27, 194, 113, 
            230, 206, 87, 158, 80, 189, 172, 203, 109, 175, 
            166, 62, 127, 247, 146, 66, 137, 192, 35, 252, 
            10, 183, 75, 216, 31, 83, 33, 73, 164, 144, 
            85, 170, 246, 65, 174, 61, 188, 202, 205, 157, 
            143, 169, 82, 72, 182, 215, 191, 251, 47, 178, 
            89, 151, 101, 94, 160, 123, 26, 112, 232, 21, 
            51, 238, 208, 131, 58, 69, 148, 18, 15, 16, 
            68, 17, 121, 149, 129, 19, 155, 59, 249, 70, 
            214, 250, 168, 71, 201, 156, 64, 60, 237, 130, 
            111, 20, 93, 122, 177, 150
        };
        private static final int alog[] = {
            1, 2, 4, 8, 16, 32, 64, 128, 45, 90, 
            180, 69, 138, 57, 114, 228, 229, 231, 227, 235, 
            251, 219, 155, 27, 54, 108, 216, 157, 23, 46, 
            92, 184, 93, 186, 89, 178, 73, 146, 9, 18, 
            36, 72, 144, 13, 26, 52, 104, 208, 141, 55, 
            110, 220, 149, 7, 14, 28, 56, 112, 224, 237, 
            247, 195, 171, 123, 246, 193, 175, 115, 230, 225, 
            239, 243, 203, 187, 91, 182, 65, 130, 41, 82, 
            164, 101, 202, 185, 95, 190, 81, 162, 105, 210, 
            137, 63, 126, 252, 213, 135, 35, 70, 140, 53, 
            106, 212, 133, 39, 78, 156, 21, 42, 84, 168, 
            125, 250, 217, 159, 19, 38, 76, 152, 29, 58, 
            116, 232, 253, 215, 131, 43, 86, 172, 117, 234, 
            249, 223, 147, 11, 22, 44, 88, 176, 77, 154, 
            25, 50, 100, 200, 189, 87, 174, 113, 226, 233, 
            255, 211, 139, 59, 118, 236, 245, 199, 163, 107, 
            214, 129, 47, 94, 188, 85, 170, 121, 242, 201, 
            191, 83, 166, 97, 194, 169, 127, 254, 209, 143, 
            51, 102, 204, 181, 71, 142, 49, 98, 196, 165, 
            103, 206, 177, 79, 158, 17, 34, 68, 136, 61, 
            122, 244, 197, 167, 99, 198, 161, 111, 222, 145, 
            15, 30, 60, 120, 240, 205, 183, 67, 134, 33, 
            66, 132, 37, 74, 148, 5, 10, 20, 40, 80, 
            160, 109, 218, 153, 31, 62, 124, 248, 221, 151, 
            3, 6, 12, 24, 48, 96, 192, 173, 119, 238, 
            241, 207, 179, 75, 150, 1
        };
        private static final int poly5[] = {
            228, 48, 15, 111, 62
        };
        private static final int poly7[] = {
            23, 68, 144, 134, 240, 92, 254
        };
        private static final int poly10[] = {
            28, 24, 185, 166, 223, 248, 116, 255, 110, 61
        };
        private static final int poly11[] = {
            175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 
            120
        };
        private static final int poly12[] = {
            41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 
            100, 242
        };
        private static final int poly14[] = {
            156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 
            18, 186, 83, 185
        };
        private static final int poly18[] = {
            83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 
            109, 129, 94, 254, 225, 48, 90, 188
        };
        private static final int poly20[] = {
            15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 
            153, 145, 253, 79, 108, 82, 27, 174, 186, 172
        };
        private static final int poly24[] = {
            52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 
            251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 
            184, 96, 50, 193
        };
        private static final int poly28[] = {
            211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 
            170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 
            141, 136, 120, 151, 233, 168, 93, 255
        };
        private static final int poly36[] = {
            245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 
            84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 
            68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 
            59, 25, 225, 98, 81, 112
        };
        private static final int poly42[] = {
            77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 
            122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 
            167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 
            54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 
            9, 5
        };
        private static final int poly48[] = {
            245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 
            238, 231, 205, 188, 237, 87, 191, 106, 16, 147, 
            118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 
            66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 
            160, 175, 69, 213, 92, 253, 225, 19
        };
        private static final int poly56[] = {
            175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 
            175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 
            38, 200, 132, 54, 228, 146, 218, 234, 117, 203, 
            29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 
            164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 
            203, 107, 233, 53, 143, 46
        };
        private static final int poly62[] = {
            242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 
            201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 
            245, 63, 197, 190, 250, 106, 185, 221, 175, 64, 
            114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 
            87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 
            4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 
            11, 204
        };
        private static final int poly68[] = {
            220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 
            147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 
            234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 
            227, 236, 66, 139, 153, 185, 202, 167, 179, 25, 
            220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 
            59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 
            108, 153, 132, 63, 96, 103, 82, 186
        };


        ReedSolomon()
        {
        }
    }

    static class Placement
    {

        static short[] doPlacement(int i, int j)
        {
            Integer integer = new Integer(i * 1000 + j);
            short aword0[] = (short[])cache.get(integer);
            if(aword0 != null)
            {
                return aword0;
            } else
            {
                Placement placement = new Placement();
                placement.nrow = i;
                placement.ncol = j;
                placement.array = new short[i * j];
                placement.ecc200();
                cache.put(integer, placement.array);
                return placement.array;
            }
        }

        private void module(int i, int j, int k, int l)
        {
            if(i < 0)
            {
                i += nrow;
                j += 4 - (nrow + 4) % 8;
            }
            if(j < 0)
            {
                j += ncol;
                i += 4 - (ncol + 4) % 8;
            }
            array[i * ncol + j] = (short)(8 * k + l);
        }

        private void utah(int i, int j, int k)
        {
            module(i - 2, j - 2, k, 0);
            module(i - 2, j - 1, k, 1);
            module(i - 1, j - 2, k, 2);
            module(i - 1, j - 1, k, 3);
            module(i - 1, j, k, 4);
            module(i, j - 2, k, 5);
            module(i, j - 1, k, 6);
            module(i, j, k, 7);
        }

        private void corner1(int i)
        {
            module(nrow - 1, 0, i, 0);
            module(nrow - 1, 1, i, 1);
            module(nrow - 1, 2, i, 2);
            module(0, ncol - 2, i, 3);
            module(0, ncol - 1, i, 4);
            module(1, ncol - 1, i, 5);
            module(2, ncol - 1, i, 6);
            module(3, ncol - 1, i, 7);
        }

        private void corner2(int i)
        {
            module(nrow - 3, 0, i, 0);
            module(nrow - 2, 0, i, 1);
            module(nrow - 1, 0, i, 2);
            module(0, ncol - 4, i, 3);
            module(0, ncol - 3, i, 4);
            module(0, ncol - 2, i, 5);
            module(0, ncol - 1, i, 6);
            module(1, ncol - 1, i, 7);
        }

        private void corner3(int i)
        {
            module(nrow - 3, 0, i, 0);
            module(nrow - 2, 0, i, 1);
            module(nrow - 1, 0, i, 2);
            module(0, ncol - 2, i, 3);
            module(0, ncol - 1, i, 4);
            module(1, ncol - 1, i, 5);
            module(2, ncol - 1, i, 6);
            module(3, ncol - 1, i, 7);
        }

        private void corner4(int i)
        {
            module(nrow - 1, 0, i, 0);
            module(nrow - 1, ncol - 1, i, 1);
            module(0, ncol - 3, i, 2);
            module(0, ncol - 2, i, 3);
            module(0, ncol - 1, i, 4);
            module(1, ncol - 3, i, 5);
            module(1, ncol - 2, i, 6);
            module(1, ncol - 1, i, 7);
        }

        private void ecc200()
        {
            Arrays.fill(array, (short)0);
            int k = 1;
            int i = 4;
            int j = 0;
            do
            {
                if(i == nrow && j == 0)
                    corner1(k++);
                if(i == nrow - 2 && j == 0 && ncol % 4 != 0)
                    corner2(k++);
                if(i == nrow - 2 && j == 0 && ncol % 8 == 4)
                    corner3(k++);
                if(i == nrow + 4 && j == 2 && ncol % 8 == 0)
                    corner4(k++);
                do
                {
                    if(i < nrow && j >= 0 && array[i * ncol + j] == 0)
                        utah(i, j, k++);
                    i -= 2;
                    j += 2;
                } while(i >= 0 && j < ncol);
                i++;
                j += 3;
                do
                {
                    if(i >= 0 && j < ncol && array[i * ncol + j] == 0)
                        utah(i, j, k++);
                    i += 2;
                    j -= 2;
                } while(i < nrow && j >= 0);
                i += 3;
                j++;
            } while(i < nrow || j < ncol);
            if(array[nrow * ncol - 1] == 0)
                array[nrow * ncol - 1] = array[nrow * ncol - ncol - 2] = 1;
        }

        private int nrow;
        private int ncol;
        private short array[];
        private static final Hashtable cache = new Hashtable();


        private Placement()
        {
        }
    }

    private static class DmParams
    {

        int height;
        int width;
        int heightSection;
        int widthSection;
        int dataSize;
        int dataBlock;
        int errorBlock;

        DmParams(int i, int j, int k, int l, int i1, int j1, int k1)
        {
            height = i;
            width = j;
            heightSection = k;
            widthSection = l;
            dataSize = i1;
            dataBlock = j1;
            errorBlock = k1;
        }
    }


    public BarcodeDatamatrix()
    {
    }

    private void setBit(int i, int j, int k)
    {
        image[j * k + i / 8] |= (byte)(128 >> (i & 7));
    }

    private void draw(byte abyte0[], int i, DmParams dmparams)
    {
        int k3 = (dmparams.width + ws * 2 + 7) / 8;
        Arrays.fill(image, (byte)0);
        for(int j = ws; j < dmparams.height + ws; j += dmparams.heightSection)
        {
            for(int j1 = ws; j1 < dmparams.width + ws; j1 += 2)
                setBit(j1, j, k3);

        }

        for(int k = (dmparams.heightSection - 1) + ws; k < dmparams.height + ws; k += dmparams.heightSection)
        {
            for(int k1 = ws; k1 < dmparams.width + ws; k1++)
                setBit(k1, k, k3);

        }

        for(int l = ws; l < dmparams.width + ws; l += dmparams.widthSection)
        {
            for(int l1 = ws; l1 < dmparams.height + ws; l1++)
                setBit(l, l1, k3);

        }

        for(int i1 = (dmparams.widthSection - 1) + ws; i1 < dmparams.width + ws; i1 += dmparams.widthSection)
        {
            for(int i2 = 1 + ws; i2 < dmparams.height + ws; i2 += 2)
                setBit(i1, i2, k3);

        }

        int j2 = 0;
        for(int j3 = 0; j3 < dmparams.height; j3 += dmparams.heightSection)
        {
            for(int l2 = 1; l2 < dmparams.heightSection - 1; l2++)
            {
                for(int i3 = 0; i3 < dmparams.width; i3 += dmparams.widthSection)
                {
                    for(int k2 = 1; k2 < dmparams.widthSection - 1; k2++)
                    {
                        short word0 = place[j2++];
                        if(word0 == 1 || word0 > 1 && (abyte0[word0 / 8 - 1] & 0xff & 128 >> word0 % 8) != 0)
                            setBit(k2 + i3 + ws, l2 + j3 + ws, k3);
                    }

                }

            }

        }

    }

    private static void makePadding(byte abyte0[], int i, int j)
    {
        if(j <= 0)
            return;
        int k;
        for(abyte0[i++] = -127; --j > 0; abyte0[i++] = (byte)k)
        {
            k = 129 + ((i + 1) * 149) % 253 + 1;
            if(k > 254)
                k -= 254;
        }

    }

    private static boolean isDigit(int i)
    {
        return i >= 48 && i <= 57;
    }

    private static int asciiEncodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l)
    {
        int i1 = i;
        int j1 = k;
        j += i;
        l += k;
        while(i1 < j) 
        {
            if(j1 >= l)
                return -1;
            int k1 = abyte0[i1++] & 0xff;
            if(isDigit(k1) && i1 < j && isDigit(abyte0[i1] & 0xff))
                abyte1[j1++] = (byte)((((k1 - 48) * 10 + (abyte0[i1++] & 0xff)) - 48) + 130);
            else
            if(k1 > 127)
            {
                if(j1 + 1 >= l)
                    return -1;
                abyte1[j1++] = -21;
                abyte1[j1++] = (byte)((k1 - 128) + 1);
            } else
            {
                abyte1[j1++] = (byte)(k1 + 1);
            }
        }
        return j1 - k;
    }

    private static int b256Encodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l)
    {
        if(j == 0)
            return 0;
        if(j < 250 && j + 2 > l)
            return -1;
        if(j >= 250 && j + 3 > l)
            return -1;
        abyte1[k] = -25;
        int i1;
        if(j < 250)
        {
            abyte1[k + 1] = (byte)j;
            i1 = 2;
        } else
        {
            abyte1[k + 1] = (byte)(j / 250 + 249);
            abyte1[k + 2] = (byte)(j % 250);
            i1 = 3;
        }
        System.arraycopy(abyte0, i, abyte1, i1 + k, j);
        i1 += j + k;
        for(int j1 = k + 1; j1 < i1; j1++)
        {
            int i2 = abyte1[j1] & 0xff;
            int k1 = (149 * (j1 + 1)) % 255 + 1;
            int l1 = i2 + k1;
            if(l1 > 255)
                l1 -= 256;
            abyte1[j1] = (byte)l1;
        }

        return i1 - k;
    }

    private static int X12Encodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l)
    {
        if(j == 0)
            return 0;
        int i1 = 0;
        int j1 = 0;
        byte abyte2[] = new byte[j];
        int k1 = 0;
        for(; i1 < j; i1++)
        {
            int l2 = "\r*> 0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf((char)abyte0[i1 + i]);
            if(l2 >= 0)
            {
                abyte2[i1] = (byte)l2;
                k1++;
                continue;
            }
            abyte2[i1] = 100;
            if(k1 >= 6)
                k1 -= (k1 / 3) * 3;
            for(int l1 = 0; l1 < k1; l1++)
                abyte2[i1 - l1 - 1] = 100;

            k1 = 0;
        }

        if(k1 >= 6)
            k1 -= (k1 / 3) * 3;
        for(int i2 = 0; i2 < k1; i2++)
            abyte2[i1 - i2 - 1] = 100;

        i1 = 0;
        byte byte0 = 0;
        for(; i1 < j; i1++)
        {
            byte0 = abyte2[i1];
            if(j1 >= l)
                break;
            if(byte0 < 40)
            {
                if(i1 == 0 || i1 > 0 && abyte2[i1 - 1] > 40)
                    abyte1[k + j1++] = -18;
                if(j1 + 2 > l)
                    break;
                int j2 = 1600 * abyte2[i1] + 40 * abyte2[i1 + 1] + abyte2[i1 + 2] + 1;
                abyte1[k + j1++] = (byte)(j2 / 256);
                abyte1[k + j1++] = (byte)j2;
                i1 += 2;
                continue;
            }
            if(i1 > 0 && abyte2[i1 - 1] < 40)
                abyte1[k + j1++] = -2;
            int k2 = abyte0[i1 + i] & 0xff;
            if(k2 > 127)
            {
                abyte1[k + j1++] = -21;
                k2 -= 128;
            }
            if(j1 >= l)
                break;
            abyte1[k + j1++] = (byte)(k2 + 1);
        }

        byte0 = 100;
        if(j > 0)
            byte0 = abyte2[j - 1];
        if(i1 != j || byte0 < 40 && j1 >= l)
            return -1;
        if(byte0 < 40)
            abyte1[k + j1++] = -2;
        return j1;
    }

    private static int EdifactEncodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l)
    {
        if(j == 0)
            return 0;
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        int l1 = 18;
        boolean flag = true;
        for(; i1 < j; i1++)
        {
            int i2 = abyte0[i1 + i] & 0xff;
            if(((i2 & 0xe0) == 64 || (i2 & 0xe0) == 32) && i2 != 95)
            {
                if(flag)
                {
                    if(j1 + 1 > l)
                        break;
                    abyte1[k + j1++] = -16;
                    flag = false;
                }
                i2 &= 0x3f;
                k1 |= i2 << l1;
                if(l1 == 0)
                {
                    if(j1 + 3 > l)
                        break;
                    abyte1[k + j1++] = (byte)(k1 >> 16);
                    abyte1[k + j1++] = (byte)(k1 >> 8);
                    abyte1[k + j1++] = (byte)k1;
                    k1 = 0;
                    l1 = 18;
                } else
                {
                    l1 -= 6;
                }
                continue;
            }
            if(!flag)
            {
                k1 |= 31 << l1;
                if(j1 + (3 - l1 / 8) > l)
                    break;
                abyte1[k + j1++] = (byte)(k1 >> 16);
                if(l1 <= 12)
                    abyte1[k + j1++] = (byte)(k1 >> 8);
                if(l1 <= 6)
                    abyte1[k + j1++] = (byte)k1;
                flag = true;
                l1 = 18;
                k1 = 0;
            }
            if(i2 > 127)
            {
                if(j1 >= l)
                    break;
                abyte1[k + j1++] = -21;
                i2 -= 128;
            }
            if(j1 >= l)
                break;
            abyte1[k + j1++] = (byte)(i2 + 1);
        }

        if(i1 != j)
            return -1;
        if(!flag)
        {
            k1 |= 31 << l1;
            if(j1 + (3 - l1 / 8) > l)
                return -1;
            abyte1[k + j1++] = (byte)(k1 >> 16);
            if(l1 <= 12)
                abyte1[k + j1++] = (byte)(k1 >> 8);
            if(l1 <= 6)
                abyte1[k + j1++] = (byte)k1;
        }
        return j1;
    }

    private static int C40OrTextEncodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l, boolean flag)
    {
        if(j == 0)
            return 0;
        int i1 = 0;
        int j1 = 0;
        if(flag)
            abyte1[k + j1++] = -26;
        else
            abyte1[k + j1++] = -17;
        String s1 = "!\"#$%&'()*+,-./:;<=>?@[\\]^_";
        String s;
        String s2;
        if(flag)
        {
            s = " 0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            s2 = "`abcdefghijklmnopqrstuvwxyz{|}~\177";
        } else
        {
            s = " 0123456789abcdefghijklmnopqrstuvwxyz";
            s2 = "`ABCDEFGHIJKLMNOPQRSTUVWXYZ{|}~\177";
        }
        int ai[] = new int[j * 4 + 10];
        int k1 = 0;
        int l1 = 0;
        int i2 = 0;
        do
        {
            if(i1 >= j)
                break;
            if(k1 % 3 == 0)
            {
                l1 = i1;
                i2 = k1;
            }
            int i3 = abyte0[i + i1++] & 0xff;
            if(i3 > 127)
            {
                i3 -= 128;
                ai[k1++] = 1;
                ai[k1++] = 30;
            }
            int j3 = s.indexOf((char)i3);
            if(j3 >= 0)
                ai[k1++] = j3 + 3;
            else
            if(i3 < 32)
            {
                ai[k1++] = 0;
                ai[k1++] = i3;
            } else
            if((j3 = s1.indexOf((char)i3)) >= 0)
            {
                ai[k1++] = 1;
                ai[k1++] = j3;
            } else
            if((j3 = s2.indexOf((char)i3)) >= 0)
            {
                ai[k1++] = 2;
                ai[k1++] = j3;
            }
        } while(true);
        if(k1 % 3 != 0)
        {
            i1 = l1;
            k1 = i2;
        }
        if((k1 / 3) * 2 > l - 2)
            return -1;
        for(int j2 = 0; j2 < k1; j2 += 3)
        {
            int l2 = 1600 * ai[j2] + 40 * ai[j2 + 1] + ai[j2 + 2] + 1;
            abyte1[k + j1++] = (byte)(l2 / 256);
            abyte1[k + j1++] = (byte)l2;
        }

        abyte1[j1++] = -2;
        int k2 = asciiEncodation(abyte0, i1, j - i1, abyte1, j1, l - j1);
        if(k2 < 0)
            return k2;
        else
            return j1 + k2;
    }

    private static int getEncodation(byte abyte0[], int i, int j, byte abyte1[], int k, int l, int i1, boolean flag)
    {
        int ai[] = new int[6];
        if(l < 0)
            return -1;
        byte byte0 = -1;
        i1 &= 7;
        if(i1 == 0)
        {
            ai[0] = asciiEncodation(abyte0, i, j, abyte1, k, l);
            if(flag && ai[0] >= 0)
                return ai[0];
            ai[1] = C40OrTextEncodation(abyte0, i, j, abyte1, k, l, false);
            if(flag && ai[1] >= 0)
                return ai[1];
            ai[2] = C40OrTextEncodation(abyte0, i, j, abyte1, k, l, true);
            if(flag && ai[2] >= 0)
                return ai[2];
            ai[3] = b256Encodation(abyte0, i, j, abyte1, k, l);
            if(flag && ai[3] >= 0)
                return ai[3];
            ai[4] = X12Encodation(abyte0, i, j, abyte1, k, l);
            if(flag && ai[4] >= 0)
                return ai[4];
            ai[5] = EdifactEncodation(abyte0, i, j, abyte1, k, l);
            if(flag && ai[5] >= 0)
                return ai[5];
            if(ai[0] < 0 && ai[1] < 0 && ai[2] < 0 && ai[3] < 0 && ai[4] < 0 && ai[5] < 0)
                return -1;
            int k1 = 0;
            int j1 = 0x1869f;
            for(int l1 = 0; l1 < 6; l1++)
                if(ai[l1] >= 0 && ai[l1] < j1)
                {
                    j1 = ai[l1];
                    k1 = l1;
                }

            if(k1 == 0)
                j1 = asciiEncodation(abyte0, i, j, abyte1, k, l);
            else
            if(k1 == 1)
                j1 = C40OrTextEncodation(abyte0, i, j, abyte1, k, l, false);
            else
            if(k1 == 2)
                j1 = C40OrTextEncodation(abyte0, i, j, abyte1, k, l, true);
            else
            if(k1 == 3)
                j1 = b256Encodation(abyte0, i, j, abyte1, k, l);
            else
            if(k1 == 4)
                j1 = X12Encodation(abyte0, i, j, abyte1, k, l);
            return j1;
        }
        switch(i1)
        {
        case 1: // '\001'
            return asciiEncodation(abyte0, i, j, abyte1, k, l);

        case 2: // '\002'
            return C40OrTextEncodation(abyte0, i, j, abyte1, k, l, true);

        case 3: // '\003'
            return C40OrTextEncodation(abyte0, i, j, abyte1, k, l, false);

        case 4: // '\004'
            return b256Encodation(abyte0, i, j, abyte1, k, l);

        case 5: // '\005'
            return X12Encodation(abyte0, i, j, abyte1, k, l);

        case 6: // '\006'
            return EdifactEncodation(abyte0, i, j, abyte1, k, l);

        case 7: // '\007'
            if(j > l)
            {
                return -1;
            } else
            {
                System.arraycopy(abyte0, i, abyte1, k, j);
                return j;
            }
        }
        return -1;
    }

    private static int getNumber(byte abyte0[], int i, int j)
    {
        int k = 0;
        for(int l = 0; l < j; l++)
        {
            int i1 = abyte0[i++] & 0xff;
            if(i1 < 48 || i1 > 57)
                return -1;
            k = (k * 10 + i1) - 48;
        }

        return k;
    }

    private int processExtensions(byte abyte0[], int i, int j, byte abyte1[])
    {
        if((options & 0x20) == 0)
            return 0;
        int k = 0;
        int l = 0;
        int i1 = 0;
        do
            if(l < j)
            {
                if(k > 20)
                    return -1;
                int j2 = abyte0[i + l++] & 0xff;
                k++;
                switch(j2)
                {
                case 46: // '.'
                    extOut = l;
                    return i1;

                case 101: // 'e'
                    if(l + 6 > j)
                        return -1;
                    int j1 = getNumber(abyte0, i + l, 6);
                    if(j1 < 0)
                        return -1;
                    l += 6;
                    abyte1[i1++] = -15;
                    if(j1 < 127)
                        abyte1[i1++] = (byte)(j1 + 1);
                    else
                    if(j1 < 16383)
                    {
                        abyte1[i1++] = (byte)((j1 - 127) / 254 + 128);
                        abyte1[i1++] = (byte)((j1 - 127) % 254 + 1);
                    } else
                    {
                        abyte1[i1++] = (byte)((j1 - 16383) / 64516 + 192);
                        abyte1[i1++] = (byte)(((j1 - 16383) / 254) % 254 + 1);
                        abyte1[i1++] = (byte)((j1 - 16383) % 254 + 1);
                    }
                    break;

                case 115: // 's'
                    if(k != 1)
                        return -1;
                    if(l + 9 > j)
                        return -1;
                    int k1 = getNumber(abyte0, i + l, 2);
                    if(k1 <= 0 || k1 > 16)
                        return -1;
                    l += 2;
                    int l1 = getNumber(abyte0, i + l, 2);
                    if(l1 <= 1 || l1 > 16)
                        return -1;
                    l += 2;
                    int i2 = getNumber(abyte0, i + l, 5);
                    if(i2 < 0 || k1 >= 64516)
                        return -1;
                    l += 5;
                    abyte1[i1++] = -23;
                    abyte1[i1++] = (byte)(k1 - 1 << 4 | 17 - l1);
                    abyte1[i1++] = (byte)(i2 / 254 + 1);
                    abyte1[i1++] = (byte)(i2 % 254 + 1);
                    break;

                case 112: // 'p'
                    if(k != 1)
                        return -1;
                    abyte1[i1++] = -22;
                    break;

                case 109: // 'm'
                    if(k != 1)
                        return -1;
                    if(l + 1 > j)
                        return -1;
                    int k2 = abyte0[i + l++] & 0xff;
                    if(k2 != 53 && k2 != 53)
                        return -1;
                    abyte1[i1++] = -22;
                    abyte1[i1++] = (byte)(k2 != 53 ? '\355' : 236);
                    break;

                case 102: // 'f'
                    if(k != 1 && (k != 2 || abyte0[i] != 115 && abyte0[i] != 109))
                        return -1;
                    abyte1[i1++] = -24;
                    break;
                }
            } else
            {
                return -1;
            }
        while(true);
    }

    public int generate(String s)
        throws UnsupportedEncodingException
    {
        byte abyte0[] = s.getBytes("iso-8859-1");
        return generate(abyte0, 0, abyte0.length);
    }

    public int generate(byte abyte0[], int i, int j)
    {
        byte abyte1[] = new byte[2500];
        extOut = 0;
        int k = processExtensions(abyte0, i, j, abyte1);
        if(k < 0)
            return 5;
        int l = -1;
        DmParams dmparams;
        if(height == 0 || width == 0)
        {
            DmParams dmparams1 = dmSizes[dmSizes.length - 1];
            l = getEncodation(abyte0, i + extOut, j - extOut, abyte1, k, dmparams1.dataSize - k, options, false);
            if(l < 0)
                return 1;
            l += k;
            int i1;
            for(i1 = 0; i1 < dmSizes.length && dmSizes[i1].dataSize < l; i1++);
            dmparams = dmSizes[i1];
            height = dmparams.height;
            width = dmparams.width;
        } else
        {
            int j1;
            for(j1 = 0; j1 < dmSizes.length && (height != dmSizes[j1].height || width != dmSizes[j1].width); j1++);
            if(j1 == dmSizes.length)
                return 3;
            dmparams = dmSizes[j1];
            l = getEncodation(abyte0, i + extOut, j - extOut, abyte1, k, dmparams.dataSize - k, options, true);
            if(l < 0)
                return 1;
            l += k;
        }
        if((options & 0x40) != 0)
        {
            return 0;
        } else
        {
            image = new byte[((dmparams.width + 2 * ws + 7) / 8) * (dmparams.height + 2 * ws)];
            makePadding(abyte1, l, dmparams.dataSize - l);
            place = Placement.doPlacement(dmparams.height - (dmparams.height / dmparams.heightSection) * 2, dmparams.width - (dmparams.width / dmparams.widthSection) * 2);
            int k1 = dmparams.dataSize + ((dmparams.dataSize + 2) / dmparams.dataBlock) * dmparams.errorBlock;
            ReedSolomon.generateECC(abyte1, dmparams.dataSize, dmparams.dataBlock, dmparams.errorBlock);
            draw(abyte1, k1, dmparams);
            return 0;
        }
    }

    public Image createImage()
        throws BadElementException
    {
        if(image == null)
        {
            return null;
        } else
        {
            byte abyte0[] = CCITTG4Encoder.compress(image, width + 2 * ws, height + 2 * ws);
            return Image.getInstance(width + 2 * ws, height + 2 * ws, false, 256, 0, abyte0, null);
        }
    }

    public java.awt.Image createAwtImage(Color color, Color color1)
    {
        if(image == null)
            return null;
        int i = color.getRGB();
        int j = color1.getRGB();
        Canvas canvas = new Canvas();
        int k = width + 2 * ws;
        int l = height + 2 * ws;
        int ai[] = new int[k * l];
        int i1 = (k + 7) / 8;
        int j1 = 0;
        for(int k1 = 0; k1 < l; k1++)
        {
            int l1 = k1 * i1;
            for(int i2 = 0; i2 < k; i2++)
            {
                int j2 = image[l1 + i2 / 8] & 0xff;
                j2 <<= i2 % 8;
                ai[j1++] = (j2 & 0x80) != 0 ? i : j;
            }

        }

        java.awt.Image image1 = canvas.createImage(new MemoryImageSource(k, l, ai, 0, k));
        return image1;
    }

    public byte[] getImage()
    {
        return image;
    }

    public int getHeight()
    {
        return height;
    }

    public void setHeight(int i)
    {
        height = i;
    }

    public int getWidth()
    {
        return width;
    }

    public void setWidth(int i)
    {
        width = i;
    }

    public int getWs()
    {
        return ws;
    }

    public void setWs(int i)
    {
        ws = i;
    }

    public int getOptions()
    {
        return options;
    }

    public void setOptions(int i)
    {
        options = i;
    }

    public static final int DM_NO_ERROR = 0;
    public static final int DM_ERROR_TEXT_TOO_BIG = 1;
    public static final int DM_ERROR_INVALID_SQUARE = 3;
    public static final int DM_ERROR_EXTENSION = 5;
    public static final int DM_AUTO = 0;
    public static final int DM_ASCII = 1;
    public static final int DM_C40 = 2;
    public static final int DM_TEXT = 3;
    public static final int DM_B256 = 4;
    public static final int DM_X21 = 5;
    public static final int DM_EDIFACT = 6;
    public static final int DM_RAW = 7;
    public static final int DM_EXTENSION = 32;
    public static final int DM_TEST = 64;
    private static final DmParams dmSizes[] = {
        new DmParams(10, 10, 10, 10, 3, 3, 5), new DmParams(12, 12, 12, 12, 5, 5, 7), new DmParams(8, 18, 8, 18, 5, 5, 7), new DmParams(14, 14, 14, 14, 8, 8, 10), new DmParams(8, 32, 8, 16, 10, 10, 11), new DmParams(16, 16, 16, 16, 12, 12, 12), new DmParams(12, 26, 12, 26, 16, 16, 14), new DmParams(18, 18, 18, 18, 18, 18, 14), new DmParams(20, 20, 20, 20, 22, 22, 18), new DmParams(12, 36, 12, 18, 22, 22, 18), 
        new DmParams(22, 22, 22, 22, 30, 30, 20), new DmParams(16, 36, 16, 18, 32, 32, 24), new DmParams(24, 24, 24, 24, 36, 36, 24), new DmParams(26, 26, 26, 26, 44, 44, 28), new DmParams(16, 48, 16, 24, 49, 49, 28), new DmParams(32, 32, 16, 16, 62, 62, 36), new DmParams(36, 36, 18, 18, 86, 86, 42), new DmParams(40, 40, 20, 20, 114, 114, 48), new DmParams(44, 44, 22, 22, 144, 144, 56), new DmParams(48, 48, 24, 24, 174, 174, 68), 
        new DmParams(52, 52, 26, 26, 204, 102, 42), new DmParams(64, 64, 16, 16, 280, 140, 56), new DmParams(72, 72, 18, 18, 368, 92, 36), new DmParams(80, 80, 20, 20, 456, 114, 48), new DmParams(88, 88, 22, 22, 576, 144, 56), new DmParams(96, 96, 24, 24, 696, 174, 68), new DmParams(104, 104, 26, 26, 816, 136, 56), new DmParams(120, 120, 20, 20, 1050, 175, 68), new DmParams(132, 132, 22, 22, 1304, 163, 62), new DmParams(144, 144, 24, 24, 1558, 156, 62)
    };
    private static final String x12 = "\r*> 0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private int extOut;
    private short place[];
    private byte image[];
    private int height;
    private int width;
    private int ws;
    private int options;

}
