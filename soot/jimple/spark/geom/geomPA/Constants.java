// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Constants.java

package soot.jimple.spark.geom.geomPA;

import soot.RefType;
import soot.Scene;

public class Constants
{

    public Constants()
    {
    }

    public static final String geomE = "Geom";
    public static final String heapinsE = "HeapIns";
    public static final String ptinsE = "PtIns";
    public static final int eval_nothing = 0;
    public static final int eval_basicInfo = 1;
    public static final int eval_simpleClients = 2;
    public static final int NEW_CONS = 0;
    public static final int ASSIGN_CONS = 1;
    public static final int LOAD_CONS = 2;
    public static final int STORE_CONS = 3;
    public static final int FIELD_ADDRESS = 4;
    public static final int SUPER_MAIN = 0;
    public static final int UNKNOWN_FUNCTION = -1;
    public static final long MAX_CONTEXTS = 0x7ffffffffffffffeL;
    public static final RefType exeception_type = Scene.v().getBaseExceptionType();
    public static final int seedPts_allUser = 15;
    public static final int seedPts_all = 0x7fffffff;

}
