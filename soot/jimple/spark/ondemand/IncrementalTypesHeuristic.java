// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IncrementalTypesHeuristic.java

package soot.jimple.spark.ondemand;

import java.util.*;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.ondemand.pautil.SootUtil;
import soot.jimple.spark.pag.ArrayElement;
import soot.jimple.spark.pag.SparkField;

// Referenced classes of package soot.jimple.spark.ondemand:
//            FieldCheckHeuristic

public class IncrementalTypesHeuristic
    implements FieldCheckHeuristic
{

    public boolean runNewPass()
    {
        if(newTypeOnQuery != null)
        {
            boolean added = typesToCheck.add(newTypeOnQuery);
            if(SootUtil.hasRecursiveField(newTypeOnQuery.getSootClass()))
                notBothEndsTypes.add(newTypeOnQuery);
            newTypeOnQuery = null;
            return added;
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
        for(Iterator iterator = typesToCheck.iterator(); iterator.hasNext();)
        {
            RefType typeToCheck = (RefType)iterator.next();
            if(manager.castNeverFails(declaringType, typeToCheck))
                return true;
        }

        if(newTypeOnQuery == null)
            newTypeOnQuery = declaringType;
        return false;
    }

    public IncrementalTypesHeuristic(TypeManager manager)
    {
        typesToCheck = new HashSet();
        notBothEndsTypes = new HashSet();
        newTypeOnQuery = null;
        this.manager = manager;
    }

    public String toString()
    {
        StringBuffer ret = new StringBuffer();
        ret.append("types ");
        ret.append(typesToCheck.toString());
        if(!notBothEndsTypes.isEmpty())
        {
            ret.append(" not both ");
            ret.append(notBothEndsTypes.toString());
        }
        return ret.toString();
    }

    public boolean validFromBothEnds(SparkField field)
    {
label0:
        {
            if(!(field instanceof SootField))
                break label0;
            SootField sootField = (SootField)field;
            RefType declaringType = sootField.getDeclaringClass().getType();
            Iterator iterator = notBothEndsTypes.iterator();
            RefType type;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                type = (RefType)iterator.next();
            } while(!manager.castNeverFails(declaringType, type));
            return false;
        }
        return true;
    }

    public boolean refineVirtualCall(soot.jimple.spark.ondemand.pautil.SootUtil.CallSiteAndContext callSiteAndContext)
    {
        return true;
    }

    private final TypeManager manager;
    private static final boolean EXCLUDE_TYPES = false;
    private static final String EXCLUDED_NAMES[] = {
        "ca.mcgill.sable.soot.SootMethod"
    };
    private Set typesToCheck;
    private Set notBothEndsTypes;
    private RefType newTypeOnQuery;

}
