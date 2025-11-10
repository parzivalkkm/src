// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThreadUtils.java

package soot.jimple.infoflow.util;


public class ThreadUtils
{
    public static interface IThreadFactory
    {

        public abstract Thread createGenericThread(Runnable runnable, String s, boolean flag);
    }


    public ThreadUtils()
    {
    }

    public static Thread createGenericThread(Runnable r, String name, boolean daemon)
    {
        return threadFactory.createGenericThread(r, name, daemon);
    }

    public static IThreadFactory threadFactory = new IThreadFactory() {

        public Thread createGenericThread(Runnable r, String name, boolean daemon)
        {
            Thread thr = new Thread(r, name);
            thr.setDaemon(daemon);
            return thr;
        }

    }
;

}
