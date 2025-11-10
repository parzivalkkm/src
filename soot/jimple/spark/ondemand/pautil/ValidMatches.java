// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidMatches.java

package soot.jimple.spark.ondemand.pautil;

import java.util.Iterator;
import java.util.Set;
import soot.jimple.spark.ondemand.genericutil.*;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.jimple.spark.ondemand.pautil:
//            SootUtil

public class ValidMatches
{

    public ValidMatches(PAG pag, SootUtil.FieldToEdgesMap fieldToStores)
    {
        for(Iterator iter = pag.loadSources().iterator(); iter.hasNext();)
        {
            FieldRefNode loadSource = (FieldRefNode)iter.next();
            SparkField field = loadSource.getField();
            VarNode loadBase = loadSource.getBase();
            ArraySet storesOnField = fieldToStores.get(field);
            Iterator iterator = storesOnField.iterator();
            while(iterator.hasNext()) 
            {
                Pair store = (Pair)iterator.next();
                VarNode storeBase = (VarNode)store.getO2();
                if(loadBase.getP2Set().hasNonEmptyIntersection(storeBase.getP2Set()))
                {
                    VarNode matchSrc = (VarNode)store.getO1();
                    soot.jimple.spark.pag.Node loadTargets[] = pag.loadLookup(loadSource);
                    int i = 0;
                    while(i < loadTargets.length) 
                    {
                        VarNode matchTgt = (VarNode)loadTargets[i];
                        vMatchEdges.put(matchSrc, matchTgt);
                        vMatchBarEdges.put(matchTgt, matchSrc);
                        i++;
                    }
                }
            }
        }

    }

    public Set vMatchLookup(VarNode src)
    {
        return vMatchEdges.get(src);
    }

    public Set vMatchInvLookup(VarNode src)
    {
        return vMatchBarEdges.get(src);
    }

    private final MultiMap vMatchEdges = new HashSetMultiMap();
    private final MultiMap vMatchBarEdges = new HashSetMultiMap();
}
