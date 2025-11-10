// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;


// Referenced classes of package org.bouncycastle.crypto.engines:
//            CAST5Engine

public final class CAST6Engine extends CAST5Engine
{

    public CAST6Engine()
    {
        _Kr = new int[48];
        _Km = new int[48];
        _Tr = new int[192];
        _Tm = new int[192];
        _workingKey = new int[8];
    }

    public String getAlgorithmName()
    {
        return "CAST6";
    }

    public void reset()
    {
    }

    public int getBlockSize()
    {
        return 16;
    }

    protected void setKey(byte abyte0[])
    {
        int i = 0x5a827999;
        int j = 0x6ed9eba1;
        int k = 19;
        byte byte0 = 17;
        for(int l = 0; l < 24; l++)
        {
            for(int i1 = 0; i1 < 8; i1++)
            {
                _Tm[l * 8 + i1] = i;
                i += j;
                _Tr[l * 8 + i1] = k;
                k = k + byte0 & 0x1f;
            }

        }

        byte abyte1[] = new byte[64];
        int j1 = abyte0.length;
        System.arraycopy(abyte0, 0, abyte1, 0, j1);
        for(int k1 = 0; k1 < 8; k1++)
            _workingKey[k1] = BytesTo32bits(abyte1, k1 * 4);

        for(int l1 = 0; l1 < 12; l1++)
        {
            int i2 = l1 * 2 * 8;
            _workingKey[6] ^= F1(_workingKey[7], _Tm[i2], _Tr[i2]);
            _workingKey[5] ^= F2(_workingKey[6], _Tm[i2 + 1], _Tr[i2 + 1]);
            _workingKey[4] ^= F3(_workingKey[5], _Tm[i2 + 2], _Tr[i2 + 2]);
            _workingKey[3] ^= F1(_workingKey[4], _Tm[i2 + 3], _Tr[i2 + 3]);
            _workingKey[2] ^= F2(_workingKey[3], _Tm[i2 + 4], _Tr[i2 + 4]);
            _workingKey[1] ^= F3(_workingKey[2], _Tm[i2 + 5], _Tr[i2 + 5]);
            _workingKey[0] ^= F1(_workingKey[1], _Tm[i2 + 6], _Tr[i2 + 6]);
            _workingKey[7] ^= F2(_workingKey[0], _Tm[i2 + 7], _Tr[i2 + 7]);
            i2 = (l1 * 2 + 1) * 8;
            _workingKey[6] ^= F1(_workingKey[7], _Tm[i2], _Tr[i2]);
            _workingKey[5] ^= F2(_workingKey[6], _Tm[i2 + 1], _Tr[i2 + 1]);
            _workingKey[4] ^= F3(_workingKey[5], _Tm[i2 + 2], _Tr[i2 + 2]);
            _workingKey[3] ^= F1(_workingKey[4], _Tm[i2 + 3], _Tr[i2 + 3]);
            _workingKey[2] ^= F2(_workingKey[3], _Tm[i2 + 4], _Tr[i2 + 4]);
            _workingKey[1] ^= F3(_workingKey[2], _Tm[i2 + 5], _Tr[i2 + 5]);
            _workingKey[0] ^= F1(_workingKey[1], _Tm[i2 + 6], _Tr[i2 + 6]);
            _workingKey[7] ^= F2(_workingKey[0], _Tm[i2 + 7], _Tr[i2 + 7]);
            _Kr[l1 * 4] = _workingKey[0] & 0x1f;
            _Kr[l1 * 4 + 1] = _workingKey[2] & 0x1f;
            _Kr[l1 * 4 + 2] = _workingKey[4] & 0x1f;
            _Kr[l1 * 4 + 3] = _workingKey[6] & 0x1f;
            _Km[l1 * 4] = _workingKey[7];
            _Km[l1 * 4 + 1] = _workingKey[5];
            _Km[l1 * 4 + 2] = _workingKey[3];
            _Km[l1 * 4 + 3] = _workingKey[1];
        }

    }

    protected int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int ai[] = new int[4];
        int k = BytesTo32bits(abyte0, i);
        int l = BytesTo32bits(abyte0, i + 4);
        int i1 = BytesTo32bits(abyte0, i + 8);
        int j1 = BytesTo32bits(abyte0, i + 12);
        CAST_Encipher(k, l, i1, j1, ai);
        Bits32ToBytes(ai[0], abyte1, j);
        Bits32ToBytes(ai[1], abyte1, j + 4);
        Bits32ToBytes(ai[2], abyte1, j + 8);
        Bits32ToBytes(ai[3], abyte1, j + 12);
        return 16;
    }

    protected int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int ai[] = new int[4];
        int k = BytesTo32bits(abyte0, i);
        int l = BytesTo32bits(abyte0, i + 4);
        int i1 = BytesTo32bits(abyte0, i + 8);
        int j1 = BytesTo32bits(abyte0, i + 12);
        CAST_Decipher(k, l, i1, j1, ai);
        Bits32ToBytes(ai[0], abyte1, j);
        Bits32ToBytes(ai[1], abyte1, j + 4);
        Bits32ToBytes(ai[2], abyte1, j + 8);
        Bits32ToBytes(ai[3], abyte1, j + 12);
        return 16;
    }

    protected final void CAST_Encipher(int i, int j, int k, int l, int ai[])
    {
        for(int k1 = 0; k1 < 6; k1++)
        {
            int i1 = k1 * 4;
            k ^= F1(l, _Km[i1], _Kr[i1]);
            j ^= F2(k, _Km[i1 + 1], _Kr[i1 + 1]);
            i ^= F3(j, _Km[i1 + 2], _Kr[i1 + 2]);
            l ^= F1(i, _Km[i1 + 3], _Kr[i1 + 3]);
        }

        for(int l1 = 6; l1 < 12; l1++)
        {
            int j1 = l1 * 4;
            l ^= F1(i, _Km[j1 + 3], _Kr[j1 + 3]);
            i ^= F3(j, _Km[j1 + 2], _Kr[j1 + 2]);
            j ^= F2(k, _Km[j1 + 1], _Kr[j1 + 1]);
            k ^= F1(l, _Km[j1], _Kr[j1]);
        }

        ai[0] = i;
        ai[1] = j;
        ai[2] = k;
        ai[3] = l;
    }

    protected final void CAST_Decipher(int i, int j, int k, int l, int ai[])
    {
        for(int k1 = 0; k1 < 6; k1++)
        {
            int i1 = (11 - k1) * 4;
            k ^= F1(l, _Km[i1], _Kr[i1]);
            j ^= F2(k, _Km[i1 + 1], _Kr[i1 + 1]);
            i ^= F3(j, _Km[i1 + 2], _Kr[i1 + 2]);
            l ^= F1(i, _Km[i1 + 3], _Kr[i1 + 3]);
        }

        for(int l1 = 6; l1 < 12; l1++)
        {
            int j1 = (11 - l1) * 4;
            l ^= F1(i, _Km[j1 + 3], _Kr[j1 + 3]);
            i ^= F3(j, _Km[j1 + 2], _Kr[j1 + 2]);
            j ^= F2(k, _Km[j1 + 1], _Kr[j1 + 1]);
            k ^= F1(l, _Km[j1], _Kr[j1]);
        }

        ai[0] = i;
        ai[1] = j;
        ai[2] = k;
        ai[3] = l;
    }

    protected static final int ROUNDS = 12;
    protected static final int BLOCK_SIZE = 16;
    protected int _Kr[];
    protected int _Km[];
    protected int _Tr[];
    protected int _Tm[];
    private int _workingKey[];
}
