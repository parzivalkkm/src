// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CellData.java

package org.miv.pherd.ntree;


// Referenced classes of package org.miv.pherd.ntree:
//            Cell

public interface CellData
{

    public abstract void recompute();

    public abstract void setCell(Cell cell);

    public abstract CellData newCellData();
}
