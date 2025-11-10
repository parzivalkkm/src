// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionDataDependency.java

package soot.jimple.toolkits.thread.synchronization;

import soot.jimple.toolkits.pointer.RWSet;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection

class CriticalSectionDataDependency
{

    CriticalSectionDataDependency(CriticalSection other, int size, RWSet rw)
    {
        this.other = other;
        this.size = size;
        this.rw = rw;
    }

    public CriticalSection other;
    public int size;
    public RWSet rw;
}
