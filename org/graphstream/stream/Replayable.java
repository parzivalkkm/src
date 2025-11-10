// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Replayable.java

package org.graphstream.stream;


// Referenced classes of package org.graphstream.stream:
//            Source

public interface Replayable
{
    public static interface Controller
        extends Source
    {

        public abstract void replay();

        public abstract void replay(String s);
    }


    public abstract Controller getReplayController();
}
