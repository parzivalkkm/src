// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NTreeLevels.java

package org.miv.pherd.ntree.util;

import java.util.*;
import org.miv.pherd.ntree.Cell;

// Referenced classes of package org.miv.pherd.ntree.util:
//            CellLevelData

public class NTreeLevels
{

    public NTreeLevels()
    {
    }

    public int getLevelCount()
    {
        trim();
        return levels.size();
    }

    public Set getLevel(int i)
    {
        return (Set)levels.get(i);
    }

    protected void trim()
    {
        for(int i = levels.size() - 1; ((HashSet)levels.get(i)).isEmpty(); i--)
            levels.remove(i);

    }

    protected void check(Cell cell)
    {
        if(cell.getData() instanceof CellLevelData)
        {
            CellLevelData cdata = (CellLevelData)cell.getData();
            if(cdata.getDepth() != cell.getDepth())
            {
                ((HashSet)levels.get(cdata.getDepth())).remove(cell);
                cdata.setDepth(cell.getDepth());
                for(; levels.size() <= cdata.getDepth(); levels.add(new HashSet()));
                ((HashSet)levels.get(cdata.getDepth())).add(cell);
            }
        }
    }

    protected ArrayList levels;
}
