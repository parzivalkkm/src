// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ManualAndInnerHeuristic.java

package soot.jimple.spark.ondemand;

import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.SparkField;

// Referenced classes of package soot.jimple.spark.ondemand:
//            ManualFieldCheckHeuristic, InnerTypesIncrementalHeuristic, FieldCheckHeuristic

public class ManualAndInnerHeuristic
    implements FieldCheckHeuristic
{

    public ManualAndInnerHeuristic(TypeManager tm, int maxPasses)
    {
        inner = new InnerTypesIncrementalHeuristic(tm, maxPasses);
    }

    public boolean runNewPass()
    {
        return inner.runNewPass();
    }

    public boolean validateMatchesForField(SparkField field)
    {
        return manual.validateMatchesForField(field) || inner.validateMatchesForField(field);
    }

    public boolean validFromBothEnds(SparkField field)
    {
        return inner.validFromBothEnds(field);
    }

    final ManualFieldCheckHeuristic manual = new ManualFieldCheckHeuristic();
    final InnerTypesIncrementalHeuristic inner;
}
