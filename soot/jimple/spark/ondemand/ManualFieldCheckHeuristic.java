// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManualFieldCheckHeuristic.java

package soot.jimple.spark.ondemand;

import soot.*;
import soot.jimple.spark.pag.ArrayElement;
import soot.jimple.spark.pag.SparkField;

// Referenced classes of package soot.jimple.spark.ondemand:
//            FieldCheckHeuristic

public class ManualFieldCheckHeuristic
    implements FieldCheckHeuristic
{

    public ManualFieldCheckHeuristic()
    {
        allNotBothEnds = false;
    }

    public boolean runNewPass()
    {
        if(!allNotBothEnds)
        {
            allNotBothEnds = true;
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
        String fieldTypeStr = sootField.getDeclaringClass().getType().toString();
        String as[] = importantTypes;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String typeName = as[j];
            if(fieldTypeStr.equals(typeName))
                return true;
        }

        return false;
    }

    public boolean validFromBothEnds(SparkField field)
    {
        if(allNotBothEnds)
            return false;
        if(field instanceof SootField)
        {
            SootField sootField = (SootField)field;
            String fieldTypeStr = sootField.getDeclaringClass().getType().toString();
            String as[] = notBothEndsTypes;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String typeName = as[j];
                if(fieldTypeStr.equals(typeName))
                    return false;
            }

        }
        return true;
    }

    public String toString()
    {
        return "Manual annotations";
    }

    private boolean allNotBothEnds;
    private static final String importantTypes[] = {
        "java.util.Vector", "java.util.Hashtable", "java.util.Hashtable$Entry", "java.util.Hashtable$Enumerator", "java.util.LinkedList", "java.util.LinkedList$Entry", "java.util.AbstractList$Itr", "java.util.Vector$1", "java.util.ArrayList"
    };
    private static final String notBothEndsTypes[] = {
        "java.util.Hashtable$Entry", "java.util.LinkedList$Entry"
    };

}
