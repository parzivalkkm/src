// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class SerpentEngine
    implements BlockCipher
{

    public SerpentEngine()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof KeyParameter)
        {
            encrypting = flag;
            wKey = makeWorkingKey(((KeyParameter)cipherparameters).getKey());
            return;
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to Serpent init - " + cipherparameters.getClass().getName());
        }
    }

    public String getAlgorithmName()
    {
        return "Serpent";
    }

    public int getBlockSize()
    {
        return 16;
    }

    public final int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(wKey == null)
            throw new IllegalStateException("Serpent not initialised");
        if(i + 16 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 16 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(encrypting)
            encryptBlock(abyte0, i, abyte1, j);
        else
            decryptBlock(abyte0, i, abyte1, j);
        return 16;
    }

    public void reset()
    {
    }

    private int[] makeWorkingKey(byte abyte0[])
        throws IllegalArgumentException
    {
        int ai[] = new int[16];
        int i = 0;
        int j = 0;
        for(i = abyte0.length - 4; i > 0; i -= 4)
            ai[j++] = bytesToWord(abyte0, i);

        if(i == 0)
        {
            ai[j++] = bytesToWord(abyte0, 0);
            if(j < 8)
                ai[j] = 1;
        } else
        {
            throw new IllegalArgumentException("key must be a multiple of 4 bytes");
        }
        char c = '\204';
        int ai1[] = new int[c];
        for(int k = 8; k < 16; k++)
            ai[k] = rotateLeft(ai[k - 8] ^ ai[k - 5] ^ ai[k - 3] ^ ai[k - 1] ^ 0x9e3779b9 ^ k - 8, 11);

        System.arraycopy(ai, 8, ai1, 0, 8);
        for(int l = 8; l < c; l++)
            ai1[l] = rotateLeft(ai1[l - 8] ^ ai1[l - 5] ^ ai1[l - 3] ^ ai1[l - 1] ^ 0x9e3779b9 ^ l, 11);

        sb3(ai1[0], ai1[1], ai1[2], ai1[3]);
        ai1[0] = X0;
        ai1[1] = X1;
        ai1[2] = X2;
        ai1[3] = X3;
        sb2(ai1[4], ai1[5], ai1[6], ai1[7]);
        ai1[4] = X0;
        ai1[5] = X1;
        ai1[6] = X2;
        ai1[7] = X3;
        sb1(ai1[8], ai1[9], ai1[10], ai1[11]);
        ai1[8] = X0;
        ai1[9] = X1;
        ai1[10] = X2;
        ai1[11] = X3;
        sb0(ai1[12], ai1[13], ai1[14], ai1[15]);
        ai1[12] = X0;
        ai1[13] = X1;
        ai1[14] = X2;
        ai1[15] = X3;
        sb7(ai1[16], ai1[17], ai1[18], ai1[19]);
        ai1[16] = X0;
        ai1[17] = X1;
        ai1[18] = X2;
        ai1[19] = X3;
        sb6(ai1[20], ai1[21], ai1[22], ai1[23]);
        ai1[20] = X0;
        ai1[21] = X1;
        ai1[22] = X2;
        ai1[23] = X3;
        sb5(ai1[24], ai1[25], ai1[26], ai1[27]);
        ai1[24] = X0;
        ai1[25] = X1;
        ai1[26] = X2;
        ai1[27] = X3;
        sb4(ai1[28], ai1[29], ai1[30], ai1[31]);
        ai1[28] = X0;
        ai1[29] = X1;
        ai1[30] = X2;
        ai1[31] = X3;
        sb3(ai1[32], ai1[33], ai1[34], ai1[35]);
        ai1[32] = X0;
        ai1[33] = X1;
        ai1[34] = X2;
        ai1[35] = X3;
        sb2(ai1[36], ai1[37], ai1[38], ai1[39]);
        ai1[36] = X0;
        ai1[37] = X1;
        ai1[38] = X2;
        ai1[39] = X3;
        sb1(ai1[40], ai1[41], ai1[42], ai1[43]);
        ai1[40] = X0;
        ai1[41] = X1;
        ai1[42] = X2;
        ai1[43] = X3;
        sb0(ai1[44], ai1[45], ai1[46], ai1[47]);
        ai1[44] = X0;
        ai1[45] = X1;
        ai1[46] = X2;
        ai1[47] = X3;
        sb7(ai1[48], ai1[49], ai1[50], ai1[51]);
        ai1[48] = X0;
        ai1[49] = X1;
        ai1[50] = X2;
        ai1[51] = X3;
        sb6(ai1[52], ai1[53], ai1[54], ai1[55]);
        ai1[52] = X0;
        ai1[53] = X1;
        ai1[54] = X2;
        ai1[55] = X3;
        sb5(ai1[56], ai1[57], ai1[58], ai1[59]);
        ai1[56] = X0;
        ai1[57] = X1;
        ai1[58] = X2;
        ai1[59] = X3;
        sb4(ai1[60], ai1[61], ai1[62], ai1[63]);
        ai1[60] = X0;
        ai1[61] = X1;
        ai1[62] = X2;
        ai1[63] = X3;
        sb3(ai1[64], ai1[65], ai1[66], ai1[67]);
        ai1[64] = X0;
        ai1[65] = X1;
        ai1[66] = X2;
        ai1[67] = X3;
        sb2(ai1[68], ai1[69], ai1[70], ai1[71]);
        ai1[68] = X0;
        ai1[69] = X1;
        ai1[70] = X2;
        ai1[71] = X3;
        sb1(ai1[72], ai1[73], ai1[74], ai1[75]);
        ai1[72] = X0;
        ai1[73] = X1;
        ai1[74] = X2;
        ai1[75] = X3;
        sb0(ai1[76], ai1[77], ai1[78], ai1[79]);
        ai1[76] = X0;
        ai1[77] = X1;
        ai1[78] = X2;
        ai1[79] = X3;
        sb7(ai1[80], ai1[81], ai1[82], ai1[83]);
        ai1[80] = X0;
        ai1[81] = X1;
        ai1[82] = X2;
        ai1[83] = X3;
        sb6(ai1[84], ai1[85], ai1[86], ai1[87]);
        ai1[84] = X0;
        ai1[85] = X1;
        ai1[86] = X2;
        ai1[87] = X3;
        sb5(ai1[88], ai1[89], ai1[90], ai1[91]);
        ai1[88] = X0;
        ai1[89] = X1;
        ai1[90] = X2;
        ai1[91] = X3;
        sb4(ai1[92], ai1[93], ai1[94], ai1[95]);
        ai1[92] = X0;
        ai1[93] = X1;
        ai1[94] = X2;
        ai1[95] = X3;
        sb3(ai1[96], ai1[97], ai1[98], ai1[99]);
        ai1[96] = X0;
        ai1[97] = X1;
        ai1[98] = X2;
        ai1[99] = X3;
        sb2(ai1[100], ai1[101], ai1[102], ai1[103]);
        ai1[100] = X0;
        ai1[101] = X1;
        ai1[102] = X2;
        ai1[103] = X3;
        sb1(ai1[104], ai1[105], ai1[106], ai1[107]);
        ai1[104] = X0;
        ai1[105] = X1;
        ai1[106] = X2;
        ai1[107] = X3;
        sb0(ai1[108], ai1[109], ai1[110], ai1[111]);
        ai1[108] = X0;
        ai1[109] = X1;
        ai1[110] = X2;
        ai1[111] = X3;
        sb7(ai1[112], ai1[113], ai1[114], ai1[115]);
        ai1[112] = X0;
        ai1[113] = X1;
        ai1[114] = X2;
        ai1[115] = X3;
        sb6(ai1[116], ai1[117], ai1[118], ai1[119]);
        ai1[116] = X0;
        ai1[117] = X1;
        ai1[118] = X2;
        ai1[119] = X3;
        sb5(ai1[120], ai1[121], ai1[122], ai1[123]);
        ai1[120] = X0;
        ai1[121] = X1;
        ai1[122] = X2;
        ai1[123] = X3;
        sb4(ai1[124], ai1[125], ai1[126], ai1[127]);
        ai1[124] = X0;
        ai1[125] = X1;
        ai1[126] = X2;
        ai1[127] = X3;
        sb3(ai1[128], ai1[129], ai1[130], ai1[131]);
        ai1[128] = X0;
        ai1[129] = X1;
        ai1[130] = X2;
        ai1[131] = X3;
        return ai1;
    }

    private int rotateLeft(int i, int j)
    {
        return i << j | i >>> -j;
    }

    private int rotateRight(int i, int j)
    {
        return i >>> j | i << -j;
    }

    private int bytesToWord(byte abyte0[], int i)
    {
        return (abyte0[i] & 0xff) << 24 | (abyte0[i + 1] & 0xff) << 16 | (abyte0[i + 2] & 0xff) << 8 | abyte0[i + 3] & 0xff;
    }

    private void wordToBytes(int i, byte abyte0[], int j)
    {
        abyte0[j + 3] = (byte)i;
        abyte0[j + 2] = (byte)(i >>> 8);
        abyte0[j + 1] = (byte)(i >>> 16);
        abyte0[j] = (byte)(i >>> 24);
    }

    private void encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        X3 = bytesToWord(abyte0, i);
        X2 = bytesToWord(abyte0, i + 4);
        X1 = bytesToWord(abyte0, i + 8);
        X0 = bytesToWord(abyte0, i + 12);
        sb0(wKey[0] ^ X0, wKey[1] ^ X1, wKey[2] ^ X2, wKey[3] ^ X3);
        LT();
        sb1(wKey[4] ^ X0, wKey[5] ^ X1, wKey[6] ^ X2, wKey[7] ^ X3);
        LT();
        sb2(wKey[8] ^ X0, wKey[9] ^ X1, wKey[10] ^ X2, wKey[11] ^ X3);
        LT();
        sb3(wKey[12] ^ X0, wKey[13] ^ X1, wKey[14] ^ X2, wKey[15] ^ X3);
        LT();
        sb4(wKey[16] ^ X0, wKey[17] ^ X1, wKey[18] ^ X2, wKey[19] ^ X3);
        LT();
        sb5(wKey[20] ^ X0, wKey[21] ^ X1, wKey[22] ^ X2, wKey[23] ^ X3);
        LT();
        sb6(wKey[24] ^ X0, wKey[25] ^ X1, wKey[26] ^ X2, wKey[27] ^ X3);
        LT();
        sb7(wKey[28] ^ X0, wKey[29] ^ X1, wKey[30] ^ X2, wKey[31] ^ X3);
        LT();
        sb0(wKey[32] ^ X0, wKey[33] ^ X1, wKey[34] ^ X2, wKey[35] ^ X3);
        LT();
        sb1(wKey[36] ^ X0, wKey[37] ^ X1, wKey[38] ^ X2, wKey[39] ^ X3);
        LT();
        sb2(wKey[40] ^ X0, wKey[41] ^ X1, wKey[42] ^ X2, wKey[43] ^ X3);
        LT();
        sb3(wKey[44] ^ X0, wKey[45] ^ X1, wKey[46] ^ X2, wKey[47] ^ X3);
        LT();
        sb4(wKey[48] ^ X0, wKey[49] ^ X1, wKey[50] ^ X2, wKey[51] ^ X3);
        LT();
        sb5(wKey[52] ^ X0, wKey[53] ^ X1, wKey[54] ^ X2, wKey[55] ^ X3);
        LT();
        sb6(wKey[56] ^ X0, wKey[57] ^ X1, wKey[58] ^ X2, wKey[59] ^ X3);
        LT();
        sb7(wKey[60] ^ X0, wKey[61] ^ X1, wKey[62] ^ X2, wKey[63] ^ X3);
        LT();
        sb0(wKey[64] ^ X0, wKey[65] ^ X1, wKey[66] ^ X2, wKey[67] ^ X3);
        LT();
        sb1(wKey[68] ^ X0, wKey[69] ^ X1, wKey[70] ^ X2, wKey[71] ^ X3);
        LT();
        sb2(wKey[72] ^ X0, wKey[73] ^ X1, wKey[74] ^ X2, wKey[75] ^ X3);
        LT();
        sb3(wKey[76] ^ X0, wKey[77] ^ X1, wKey[78] ^ X2, wKey[79] ^ X3);
        LT();
        sb4(wKey[80] ^ X0, wKey[81] ^ X1, wKey[82] ^ X2, wKey[83] ^ X3);
        LT();
        sb5(wKey[84] ^ X0, wKey[85] ^ X1, wKey[86] ^ X2, wKey[87] ^ X3);
        LT();
        sb6(wKey[88] ^ X0, wKey[89] ^ X1, wKey[90] ^ X2, wKey[91] ^ X3);
        LT();
        sb7(wKey[92] ^ X0, wKey[93] ^ X1, wKey[94] ^ X2, wKey[95] ^ X3);
        LT();
        sb0(wKey[96] ^ X0, wKey[97] ^ X1, wKey[98] ^ X2, wKey[99] ^ X3);
        LT();
        sb1(wKey[100] ^ X0, wKey[101] ^ X1, wKey[102] ^ X2, wKey[103] ^ X3);
        LT();
        sb2(wKey[104] ^ X0, wKey[105] ^ X1, wKey[106] ^ X2, wKey[107] ^ X3);
        LT();
        sb3(wKey[108] ^ X0, wKey[109] ^ X1, wKey[110] ^ X2, wKey[111] ^ X3);
        LT();
        sb4(wKey[112] ^ X0, wKey[113] ^ X1, wKey[114] ^ X2, wKey[115] ^ X3);
        LT();
        sb5(wKey[116] ^ X0, wKey[117] ^ X1, wKey[118] ^ X2, wKey[119] ^ X3);
        LT();
        sb6(wKey[120] ^ X0, wKey[121] ^ X1, wKey[122] ^ X2, wKey[123] ^ X3);
        LT();
        sb7(wKey[124] ^ X0, wKey[125] ^ X1, wKey[126] ^ X2, wKey[127] ^ X3);
        wordToBytes(wKey[131] ^ X3, abyte1, j);
        wordToBytes(wKey[130] ^ X2, abyte1, j + 4);
        wordToBytes(wKey[129] ^ X1, abyte1, j + 8);
        wordToBytes(wKey[128] ^ X0, abyte1, j + 12);
    }

    private void decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        X3 = wKey[131] ^ bytesToWord(abyte0, i);
        X2 = wKey[130] ^ bytesToWord(abyte0, i + 4);
        X1 = wKey[129] ^ bytesToWord(abyte0, i + 8);
        X0 = wKey[128] ^ bytesToWord(abyte0, i + 12);
        ib7(X0, X1, X2, X3);
        X0 ^= wKey[124];
        X1 ^= wKey[125];
        X2 ^= wKey[126];
        X3 ^= wKey[127];
        inverseLT();
        ib6(X0, X1, X2, X3);
        X0 ^= wKey[120];
        X1 ^= wKey[121];
        X2 ^= wKey[122];
        X3 ^= wKey[123];
        inverseLT();
        ib5(X0, X1, X2, X3);
        X0 ^= wKey[116];
        X1 ^= wKey[117];
        X2 ^= wKey[118];
        X3 ^= wKey[119];
        inverseLT();
        ib4(X0, X1, X2, X3);
        X0 ^= wKey[112];
        X1 ^= wKey[113];
        X2 ^= wKey[114];
        X3 ^= wKey[115];
        inverseLT();
        ib3(X0, X1, X2, X3);
        X0 ^= wKey[108];
        X1 ^= wKey[109];
        X2 ^= wKey[110];
        X3 ^= wKey[111];
        inverseLT();
        ib2(X0, X1, X2, X3);
        X0 ^= wKey[104];
        X1 ^= wKey[105];
        X2 ^= wKey[106];
        X3 ^= wKey[107];
        inverseLT();
        ib1(X0, X1, X2, X3);
        X0 ^= wKey[100];
        X1 ^= wKey[101];
        X2 ^= wKey[102];
        X3 ^= wKey[103];
        inverseLT();
        ib0(X0, X1, X2, X3);
        X0 ^= wKey[96];
        X1 ^= wKey[97];
        X2 ^= wKey[98];
        X3 ^= wKey[99];
        inverseLT();
        ib7(X0, X1, X2, X3);
        X0 ^= wKey[92];
        X1 ^= wKey[93];
        X2 ^= wKey[94];
        X3 ^= wKey[95];
        inverseLT();
        ib6(X0, X1, X2, X3);
        X0 ^= wKey[88];
        X1 ^= wKey[89];
        X2 ^= wKey[90];
        X3 ^= wKey[91];
        inverseLT();
        ib5(X0, X1, X2, X3);
        X0 ^= wKey[84];
        X1 ^= wKey[85];
        X2 ^= wKey[86];
        X3 ^= wKey[87];
        inverseLT();
        ib4(X0, X1, X2, X3);
        X0 ^= wKey[80];
        X1 ^= wKey[81];
        X2 ^= wKey[82];
        X3 ^= wKey[83];
        inverseLT();
        ib3(X0, X1, X2, X3);
        X0 ^= wKey[76];
        X1 ^= wKey[77];
        X2 ^= wKey[78];
        X3 ^= wKey[79];
        inverseLT();
        ib2(X0, X1, X2, X3);
        X0 ^= wKey[72];
        X1 ^= wKey[73];
        X2 ^= wKey[74];
        X3 ^= wKey[75];
        inverseLT();
        ib1(X0, X1, X2, X3);
        X0 ^= wKey[68];
        X1 ^= wKey[69];
        X2 ^= wKey[70];
        X3 ^= wKey[71];
        inverseLT();
        ib0(X0, X1, X2, X3);
        X0 ^= wKey[64];
        X1 ^= wKey[65];
        X2 ^= wKey[66];
        X3 ^= wKey[67];
        inverseLT();
        ib7(X0, X1, X2, X3);
        X0 ^= wKey[60];
        X1 ^= wKey[61];
        X2 ^= wKey[62];
        X3 ^= wKey[63];
        inverseLT();
        ib6(X0, X1, X2, X3);
        X0 ^= wKey[56];
        X1 ^= wKey[57];
        X2 ^= wKey[58];
        X3 ^= wKey[59];
        inverseLT();
        ib5(X0, X1, X2, X3);
        X0 ^= wKey[52];
        X1 ^= wKey[53];
        X2 ^= wKey[54];
        X3 ^= wKey[55];
        inverseLT();
        ib4(X0, X1, X2, X3);
        X0 ^= wKey[48];
        X1 ^= wKey[49];
        X2 ^= wKey[50];
        X3 ^= wKey[51];
        inverseLT();
        ib3(X0, X1, X2, X3);
        X0 ^= wKey[44];
        X1 ^= wKey[45];
        X2 ^= wKey[46];
        X3 ^= wKey[47];
        inverseLT();
        ib2(X0, X1, X2, X3);
        X0 ^= wKey[40];
        X1 ^= wKey[41];
        X2 ^= wKey[42];
        X3 ^= wKey[43];
        inverseLT();
        ib1(X0, X1, X2, X3);
        X0 ^= wKey[36];
        X1 ^= wKey[37];
        X2 ^= wKey[38];
        X3 ^= wKey[39];
        inverseLT();
        ib0(X0, X1, X2, X3);
        X0 ^= wKey[32];
        X1 ^= wKey[33];
        X2 ^= wKey[34];
        X3 ^= wKey[35];
        inverseLT();
        ib7(X0, X1, X2, X3);
        X0 ^= wKey[28];
        X1 ^= wKey[29];
        X2 ^= wKey[30];
        X3 ^= wKey[31];
        inverseLT();
        ib6(X0, X1, X2, X3);
        X0 ^= wKey[24];
        X1 ^= wKey[25];
        X2 ^= wKey[26];
        X3 ^= wKey[27];
        inverseLT();
        ib5(X0, X1, X2, X3);
        X0 ^= wKey[20];
        X1 ^= wKey[21];
        X2 ^= wKey[22];
        X3 ^= wKey[23];
        inverseLT();
        ib4(X0, X1, X2, X3);
        X0 ^= wKey[16];
        X1 ^= wKey[17];
        X2 ^= wKey[18];
        X3 ^= wKey[19];
        inverseLT();
        ib3(X0, X1, X2, X3);
        X0 ^= wKey[12];
        X1 ^= wKey[13];
        X2 ^= wKey[14];
        X3 ^= wKey[15];
        inverseLT();
        ib2(X0, X1, X2, X3);
        X0 ^= wKey[8];
        X1 ^= wKey[9];
        X2 ^= wKey[10];
        X3 ^= wKey[11];
        inverseLT();
        ib1(X0, X1, X2, X3);
        X0 ^= wKey[4];
        X1 ^= wKey[5];
        X2 ^= wKey[6];
        X3 ^= wKey[7];
        inverseLT();
        ib0(X0, X1, X2, X3);
        wordToBytes(X3 ^ wKey[3], abyte1, j);
        wordToBytes(X2 ^ wKey[2], abyte1, j + 4);
        wordToBytes(X1 ^ wKey[1], abyte1, j + 8);
        wordToBytes(X0 ^ wKey[0], abyte1, j + 12);
    }

    private void sb0(int i, int j, int k, int l)
    {
        int i1 = i ^ l;
        int j1 = k ^ i1;
        int k1 = j ^ j1;
        X3 = i & l ^ k1;
        int l1 = i ^ j & i1;
        X2 = k1 ^ (k | l1);
        int i2 = X3 & (j1 ^ l1);
        X1 = ~j1 ^ i2;
        X0 = i2 ^ ~l1;
    }

    private void ib0(int i, int j, int k, int l)
    {
        int i1 = ~i;
        int j1 = i ^ j;
        int k1 = l ^ (i1 | j1);
        int l1 = k ^ k1;
        X2 = j1 ^ l1;
        int i2 = i1 ^ l & j1;
        X1 = k1 ^ X2 & i2;
        X3 = i & k1 ^ (l1 | X1);
        X0 = X3 ^ (l1 ^ i2);
    }

    private void sb1(int i, int j, int k, int l)
    {
        int i1 = j ^ ~i;
        int j1 = k ^ (i | i1);
        X2 = l ^ j1;
        int k1 = j ^ (l | i1);
        int l1 = i1 ^ X2;
        X3 = l1 ^ j1 & k1;
        int i2 = j1 ^ k1;
        X1 = X3 ^ i2;
        X0 = j1 ^ l1 & i2;
    }

    private void ib1(int i, int j, int k, int l)
    {
        int i1 = j ^ l;
        int j1 = i ^ j & i1;
        int k1 = i1 ^ j1;
        X3 = k ^ k1;
        int l1 = j ^ i1 & j1;
        int i2 = X3 | l1;
        X1 = j1 ^ i2;
        int j2 = ~X1;
        int k2 = X3 ^ l1;
        X0 = j2 ^ k2;
        X2 = k1 ^ (j2 | k2);
    }

    private void sb2(int i, int j, int k, int l)
    {
        int i1 = ~i;
        int j1 = j ^ l;
        int k1 = k & i1;
        X0 = j1 ^ k1;
        int l1 = k ^ i1;
        int i2 = k ^ X0;
        int j2 = j & i2;
        X3 = l1 ^ j2;
        X2 = i ^ (l | j2) & (X0 | l1);
        X1 = j1 ^ X3 ^ (X2 ^ (l | i1));
    }

    private void ib2(int i, int j, int k, int l)
    {
        int i1 = j ^ l;
        int j1 = ~i1;
        int k1 = i ^ k;
        int l1 = k ^ i1;
        int i2 = j & l1;
        X0 = k1 ^ i2;
        int j2 = i | j1;
        int k2 = l ^ j2;
        int l2 = k1 | k2;
        X3 = i1 ^ l2;
        int i3 = ~l1;
        int j3 = X0 | X3;
        X1 = i3 ^ j3;
        X2 = l & i3 ^ (k1 ^ j3);
    }

    private void sb3(int i, int j, int k, int l)
    {
        int i1 = i ^ j;
        int j1 = i & k;
        int k1 = i | l;
        int l1 = k ^ l;
        int i2 = i1 & k1;
        int j2 = j1 | i2;
        X2 = l1 ^ j2;
        int k2 = j ^ k1;
        int l2 = j2 ^ k2;
        int i3 = l1 & l2;
        X0 = i1 ^ i3;
        int j3 = X2 & X0;
        X1 = l2 ^ j3;
        X3 = (j | l) ^ (l1 ^ j3);
    }

    private void ib3(int i, int j, int k, int l)
    {
        int i1 = i | j;
        int j1 = j ^ k;
        int k1 = j & j1;
        int l1 = i ^ k1;
        int i2 = k ^ l1;
        int j2 = l | l1;
        X0 = j1 ^ j2;
        int k2 = j1 | j2;
        int l2 = l ^ k2;
        X2 = i2 ^ l2;
        int i3 = i1 ^ l2;
        int j3 = X0 & i3;
        X3 = l1 ^ j3;
        X1 = X3 ^ (X0 ^ i3);
    }

    private void sb4(int i, int j, int k, int l)
    {
        int i1 = i ^ l;
        int j1 = l & i1;
        int k1 = k ^ j1;
        int l1 = j | k1;
        X3 = i1 ^ l1;
        int i2 = ~j;
        int j2 = i1 | i2;
        X0 = k1 ^ j2;
        int k2 = i & X0;
        int l2 = i1 ^ i2;
        int i3 = l1 & l2;
        X2 = k2 ^ i3;
        X1 = i ^ k1 ^ l2 & X2;
    }

    private void ib4(int i, int j, int k, int l)
    {
        int i1 = k | l;
        int j1 = i & i1;
        int k1 = j ^ j1;
        int l1 = i & k1;
        int i2 = k ^ l1;
        X1 = l ^ i2;
        int j2 = ~i;
        int k2 = i2 & X1;
        X3 = k1 ^ k2;
        int l2 = X1 | j2;
        int i3 = l ^ l2;
        X0 = X3 ^ i3;
        X2 = k1 & i3 ^ (X1 ^ j2);
    }

    private void sb5(int i, int j, int k, int l)
    {
        int i1 = ~i;
        int j1 = i ^ j;
        int k1 = i ^ l;
        int l1 = k ^ i1;
        int i2 = j1 | k1;
        X0 = l1 ^ i2;
        int j2 = l & X0;
        int k2 = j1 ^ X0;
        X1 = j2 ^ k2;
        int l2 = i1 | X0;
        int i3 = j1 | j2;
        int j3 = k1 ^ l2;
        X2 = i3 ^ j3;
        X3 = j ^ j2 ^ X1 & j3;
    }

    private void ib5(int i, int j, int k, int l)
    {
        int i1 = ~k;
        int j1 = j & i1;
        int k1 = l ^ j1;
        int l1 = i & k1;
        int i2 = j ^ i1;
        X3 = l1 ^ i2;
        int j2 = j | X3;
        int k2 = i & j2;
        X1 = k1 ^ k2;
        int l2 = i | l;
        int i3 = i1 ^ j2;
        X0 = l2 ^ i3;
        X2 = j & l2 ^ (l1 | i ^ k);
    }

    private void sb6(int i, int j, int k, int l)
    {
        int i1 = ~i;
        int j1 = i ^ l;
        int k1 = j ^ j1;
        int l1 = i1 | j1;
        int i2 = k ^ l1;
        X1 = j ^ i2;
        int j2 = j1 | X1;
        int k2 = l ^ j2;
        int l2 = i2 & k2;
        X2 = k1 ^ l2;
        int i3 = i2 ^ k2;
        X0 = X2 ^ i3;
        X3 = ~i2 ^ k1 & i3;
    }

    private void ib6(int i, int j, int k, int l)
    {
        int i1 = ~i;
        int j1 = i ^ j;
        int k1 = k ^ j1;
        int l1 = k | i1;
        int i2 = l ^ l1;
        X1 = k1 ^ i2;
        int j2 = k1 & i2;
        int k2 = j1 ^ j2;
        int l2 = j | k2;
        X3 = i2 ^ l2;
        int i3 = j | X3;
        X0 = k2 ^ i3;
        X2 = l & i1 ^ (k1 ^ i3);
    }

    private void sb7(int i, int j, int k, int l)
    {
        int i1 = j ^ k;
        int j1 = k & i1;
        int k1 = l ^ j1;
        int l1 = i ^ k1;
        int i2 = l | i1;
        int j2 = l1 & i2;
        X1 = j ^ j2;
        int k2 = k1 | X1;
        int l2 = i & l1;
        X3 = i1 ^ l2;
        int i3 = l1 ^ k2;
        int j3 = X3 & i3;
        X2 = k1 ^ j3;
        X0 = ~i3 ^ X3 & X2;
    }

    private void ib7(int i, int j, int k, int l)
    {
        int i1 = k | i & j;
        int j1 = l & (i | j);
        X3 = i1 ^ j1;
        int k1 = ~l;
        int l1 = j ^ j1;
        int i2 = l1 | X3 ^ k1;
        X1 = i ^ i2;
        X0 = k ^ l1 ^ (l | X1);
        X2 = i1 ^ X1 ^ (X0 ^ i & X3);
    }

    private void LT()
    {
        int i = rotateLeft(X0, 13);
        int j = rotateLeft(X2, 3);
        int k = X1 ^ i ^ j;
        int l = X3 ^ j ^ i << 3;
        X1 = rotateLeft(k, 1);
        X3 = rotateLeft(l, 7);
        X0 = rotateLeft(i ^ X1 ^ X3, 5);
        X2 = rotateLeft(j ^ X3 ^ X1 << 7, 22);
    }

    private void inverseLT()
    {
        int i = rotateRight(X2, 22) ^ X3 ^ X1 << 7;
        int j = rotateRight(X0, 5) ^ X1 ^ X3;
        int k = rotateRight(X3, 7);
        int l = rotateRight(X1, 1);
        X3 = k ^ i ^ j << 3;
        X1 = l ^ j ^ i;
        X2 = rotateRight(i, 3);
        X0 = rotateRight(j, 13);
    }

    private static final int BLOCK_SIZE = 16;
    static final int ROUNDS = 32;
    static final int PHI = 0x9e3779b9;
    private boolean encrypting;
    private int wKey[];
    private int X0;
    private int X1;
    private int X2;
    private int X3;
}
