// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CellLevelData.java

package org.miv.pherd.ntree.util;

import org.miv.pherd.ntree.Cell;
import org.miv.pherd.ntree.CellData;

// Referenced classes of package org.miv.pherd.ntree.util:
//            NTreeLevels

public class CellLevelData
    implements CellData
{

    public CellLevelData(NTreeLevels levels)
    {
        this.levels = levels;
        depth = -1;
    }

    protected int getDepth()
    {
        return depth;
    }

    protected void setDepth(int depth)
    {
        this.depth = depth;
    }

    public CellData newCellData()
    {
        return new CellLevelData(levels);
    }

    public void recompute()
    {
        levels.check(myCell);
    }

    public void setCell(Cell cell)
    {
        myCell = cell;
    }

    protected int depth;
    protected NTreeLevels levels;
    protected Cell myCell;
}
