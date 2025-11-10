// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.Digest;

// Referenced classes of package org.bouncycastle.crypto.prng:
//            RandomGenerator

public class DigestRandomGenerator
    implements RandomGenerator
{

    public DigestRandomGenerator(Digest digest1)
    {
        digest = digest1;
        state = new byte[digest1.getDigestSize()];
        counter = 1L;
    }

    public void addSeedMaterial(byte abyte0[])
    {
        synchronized(this)
        {
            digestUpdate(abyte0);
        }
    }

    public void addSeedMaterial(long l)
    {
        synchronized(this)
        {
            for(int i = 0; i != 8; i++)
            {
                digestUpdate((byte)(int)l);
                l >>>= 8;
            }

        }
    }

    public void nextBytes(byte abyte0[])
    {
        nextBytes(abyte0, 0, abyte0.length);
    }

    public void nextBytes(byte abyte0[], int i, int j)
    {
        synchronized(this)
        {
            int k = 0;
            digestDoFinal(state);
            int l = i + j;
            for(int i1 = i; i1 != l; i1++)
            {
                if(k == state.length)
                {
                    digestUpdate(counter++);
                    digestUpdate(state);
                    digestDoFinal(state);
                    k = 0;
                }
                abyte0[i1] = state[k++];
            }

            digestUpdate(counter++);
            digestUpdate(state);
        }
    }

    private void digestUpdate(long l)
    {
        for(int i = 0; i != 8; i++)
        {
            digest.update((byte)(int)l);
            l >>>= 8;
        }

    }

    private void digestUpdate(byte abyte0[])
    {
        digest.update(abyte0, 0, abyte0.length);
    }

    private void digestDoFinal(byte abyte0[])
    {
        digest.doFinal(abyte0, 0);
    }

    private long counter;
    private Digest digest;
    private byte state[];
}
