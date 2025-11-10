// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Well19937c.java

package org.apache.commons.math3.random;


// Referenced classes of package org.apache.commons.math3.random:
//            AbstractWell

public class Well19937c extends AbstractWell
{

    public Well19937c()
    {
        super(19937, 70, 179, 449);
    }

    public Well19937c(int seed)
    {
        super(19937, 70, 179, 449, seed);
    }

    public Well19937c(int seed[])
    {
        super(19937, 70, 179, 449, seed);
    }

    public Well19937c(long seed)
    {
        super(19937, 70, 179, 449, seed);
    }

    protected int next(int bits)
    {
        int indexRm1 = iRm1[index];
        int indexRm2 = iRm2[index];
        int v0 = v[index];
        int vM1 = v[i1[index]];
        int vM2 = v[i2[index]];
        int vM3 = v[i3[index]];
        int z0 = 0x80000000 & v[indexRm1] ^ 0x7fffffff & v[indexRm2];
        int z1 = v0 ^ v0 << 25 ^ (vM1 ^ vM1 >>> 27);
        int z2 = vM2 >>> 9 ^ (vM3 ^ vM3 >>> 1);
        int z3 = z1 ^ z2;
        int z4 = z0 ^ (z1 ^ z1 << 9) ^ (z2 ^ z2 << 21) ^ (z3 ^ z3 >>> 21);
        v[index] = z3;
        v[indexRm1] = z4;
        v[indexRm2] &= 0x80000000;
        index = indexRm1;
        z4 ^= z4 << 7 & 0xe46e1700;
        z4 ^= z4 << 15 & 0x9b868000;
        return z4 >>> 32 - bits;
    }

    private static final long serialVersionUID = 0x9c08089203ee19bcL;
    private static final int K = 19937;
    private static final int M1 = 70;
    private static final int M2 = 179;
    private static final int M3 = 449;
}
