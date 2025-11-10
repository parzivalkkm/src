// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldCheckHeuristic.java

package soot.jimple.spark.ondemand;

import soot.jimple.spark.pag.SparkField;

public interface FieldCheckHeuristic
{

    public abstract boolean runNewPass();

    public abstract boolean validateMatchesForField(SparkField sparkfield);

    public abstract boolean validFromBothEnds(SparkField sparkfield);
}
