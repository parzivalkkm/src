// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerTypesIncrementalHeuristic.java

package soot.jimple.spark.ondemand;

import java.util.*;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.ondemand.genericutil.Util;
import soot.jimple.spark.ondemand.pautil.SootUtil;
import soot.jimple.spark.pag.ArrayElement;
import soot.jimple.spark.pag.SparkField;

// Referenced classes of package soot.jimple.spark.ondemand:
//            FieldCheckHeuristic

public class InnerTypesIncrementalHeuristic
    implements FieldCheckHeuristic
{

    public InnerTypesIncrementalHeuristic(TypeManager manager, int maxPasses)
    {
        newTypeOnQuery = null;
        numPasses = 0;
        allNotBothEnds = false;
        this.manager = manager;
        passesInDirection = maxPasses / 2;
    }

    public boolean runNewPass()
    {
        numPasses++;
        if(numPasses == passesInDirection)
            return switchToNotBothEnds();
        if(newTypeOnQuery != null)
        {
            String topLevelTypeStr = Util.topLevelTypeString(newTypeOnQuery);
            boolean added;
            if(Scene.v().containsType(topLevelTypeStr))
            {
                RefType refType = Scene.v().getRefType(topLevelTypeStr);
                added = typesToCheck.add(refType);
            } else
            {
                added = false;
            }
            newTypeOnQuery = null;
            return added;
        } else
        {
            return switchToNotBothEnds();
        }
    }

    private boolean switchToNotBothEnds()
    {
        if(!allNotBothEnds)
        {
            numPasses = 0;
            allNotBothEnds = true;
            newTypeOnQuery = null;
            typesToCheck.clear();
            return true;
        } else
        {
            return false;
        }
    }

    public boolean validateMatchesForField(SparkField field)
    {
        if(field instanceof ArrayElement)
            return true;
        SootField sootField = (SootField)field;
        RefType declaringType = sootField.getDeclaringClass().getType();
        String declaringTypeStr = declaringType.toString();
        String topLevel = Util.topLevelTypeString(declaringTypeStr);
        RefType refType;
        if(Scene.v().containsType(topLevel))
            refType = Scene.v().getRefType(topLevel);
        else
            refType = null;
        for(Iterator iterator = typesToCheck.iterator(); iterator.hasNext();)
        {
            RefType checkedType = (RefType)iterator.next();
            if(manager.castNeverFails(checkedType, refType))
                return true;
        }

        if(newTypeOnQuery == null)
            newTypeOnQuery = declaringTypeStr;
        return false;
    }

    public boolean validFromBothEnds(SparkField field)
    {
        if(allNotBothEnds)
            return false;
        if(field instanceof ArrayElement)
            return true;
        SootField sootField = (SootField)field;
        RefType declaringType = sootField.getDeclaringClass().getType();
        if(bothEndsTypes.contains(declaringType))
            return true;
        if(notBothEndsTypes.contains(declaringType))
            return false;
        if(SootUtil.hasRecursiveField(declaringType.getSootClass()))
        {
            notBothEndsTypes.add(declaringType);
            return false;
        } else
        {
            bothEndsTypes.add(declaringType);
            return true;
        }
    }

    public String toString()
    {
        return typesToCheck.toString();
    }

    private final TypeManager manager;
    private final Set typesToCheck = new HashSet();
    private String newTypeOnQuery;
    private final Set bothEndsTypes = new HashSet();
    private final Set notBothEndsTypes = new HashSet();
    private int numPasses;
    private final int passesInDirection;
    private boolean allNotBothEnds;
}
