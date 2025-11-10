// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.prng;


public class ThreadedSeedGenerator
{
    private class SeedGenerator
        implements Runnable
    {

        public void run()
        {
            while(!stop) 
                counter++;
        }

        public byte[] generateSeed(int i, boolean flag)
        {
            Thread thread = new Thread(this);
            byte abyte0[] = new byte[i];
            counter = 0;
            stop = false;
            int j = 0;
            thread.start();
            int k;
            if(flag)
                k = i;
            else
                k = i * 8;
            for(int l = 0; l < k; l++)
            {
                while(counter == j) 
                    try
                    {
                        Thread.sleep(1L);
                    }
                    catch(InterruptedException interruptedexception) { }
                j = counter;
                if(flag)
                {
                    abyte0[l] = (byte)(j & 0xff);
                } else
                {
                    int i1 = l / 8;
                    abyte0[i1] = (byte)(abyte0[i1] << 1 | j & 1);
                }
            }

            stop = true;
            return abyte0;
        }

        private volatile int counter;
        private volatile boolean stop;

        private SeedGenerator()
        {
            counter = 0;
            stop = false;
        }

    }


    public ThreadedSeedGenerator()
    {
    }

    public byte[] generateSeed(int i, boolean flag)
    {
        SeedGenerator seedgenerator = new SeedGenerator();
        return seedgenerator.generateSeed(i, flag);
    }
}
