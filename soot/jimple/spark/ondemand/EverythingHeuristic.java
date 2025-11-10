// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EverythingHeuristic.java

package soot.jimple.spark.ondemand;

import soot.jimple.spark.pag.SparkField;

// Referenced classes of package soot.jimple.spark.ondemand:
//            FieldCheckHeuristic

public class EverythingHeuristic
    implements FieldCheckHeuristic
{

    public EverythingHeuristic()
    {
    }

    public boolean runNewPass()
    {
        return false;
    }

    public boolean validateMatchesForField(SparkField field)
    {
        return true;
    }

    public boolean validFromBothEnds(SparkField field)
    {
        return false;
    }
}
