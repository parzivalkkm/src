// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parameters.java

package soot.jimple.spark.geom.geomPA;


// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            Constants

public class Parameters
{

    public Parameters()
    {
    }

    public static int max_cons_budget = 40;
    public static int max_pts_budget;
    public static int cg_refine_times = 1;
    public static int seedPts = 15;
    public static int qryBudgetSize;

    static 
    {
        max_pts_budget = 80;
        qryBudgetSize = max_pts_budget / 2;
    }
}
