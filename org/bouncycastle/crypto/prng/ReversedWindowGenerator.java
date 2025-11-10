// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.prng;


// Referenced classes of package org.bouncycastle.crypto.prng:
//            RandomGenerator

public class ReversedWindowGenerator
    implements RandomGenerator
{

    public ReversedWindowGenerator(RandomGenerator randomgenerator, int i)
    {
        if(randomgenerator == null)
            throw new IllegalArgumentException("generator cannot be null");
        if(i < 2)
        {
            throw new IllegalArgumentException("windowSize must be at least 2");
        } else
        {
            generator = randomgenerator;
            window = new byte[i];
            return;
        }
    }

    public void addSeedMaterial(byte abyte0[])
    {
        synchronized(this)
        {
            windowCount = 0;
            generator.addSeedMaterial(abyte0);
        }
    }

    public void addSeedMaterial(long l)
    {
        synchronized(this)
        {
            windowCount = 0;
            generator.addSeedMaterial(l);
        }
    }

    public void nextBytes(byte abyte0[])
    {
        doNextBytes(abyte0, 0, abyte0.length);
    }

    public void nextBytes(byte abyte0[], int i, int j)
    {
        doNextBytes(abyte0, i, j);
    }

    private void doNextBytes(byte abyte0[], int i, int j)
    {
        synchronized(this)
        {
            for(int k = 0; k < j;)
            {
                if(windowCount < 1)
                {
                    generator.nextBytes(window, 0, window.length);
                    windowCount = window.length;
                }
                abyte0[i + k++] = window[--windowCount];
            }

        }
    }

    private final RandomGenerator generator;
    private byte window[];
    private int windowCount;
}
