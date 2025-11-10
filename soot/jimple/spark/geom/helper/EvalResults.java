// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeomEvaluator.java

package soot.jimple.spark.geom.helper;

import soot.jimple.spark.geom.utils.Histogram;

class EvalResults
{

    EvalResults()
    {
        loc = 0;
        total_geom_ins_pts = 0L;
        total_spark_pts = 0L;
        avg_geom_ins_pts = 0.0D;
        avg_spark_pts = 0.0D;
        max_pts_geom = 0;
        max_pts_spark = 0;
        pts_size_bar_geom = null;
        pts_size_bar_spark = null;
        n_callsites = 0;
        n_user_callsites = 0;
        n_geom_call_edges = 0;
        n_geom_user_edges = 0;
        n_geom_solved_all = 0;
        n_geom_solved_app = 0;
        total_call_edges = null;
        n_alias_pairs = 0L;
        n_hs_alias = 0L;
        n_hi_alias = 0L;
        total_casts = 0;
        geom_solved_casts = 0;
        spark_solved_casts = 0;
        n_geom_du_pairs = 0L;
        n_spark_du_pairs = 0L;
    }

    public int loc;
    public long total_geom_ins_pts;
    public long total_spark_pts;
    public double avg_geom_ins_pts;
    public double avg_spark_pts;
    public int max_pts_geom;
    public int max_pts_spark;
    public Histogram pts_size_bar_geom;
    public Histogram pts_size_bar_spark;
    public int n_callsites;
    public int n_user_callsites;
    public int n_geom_call_edges;
    public int n_geom_user_edges;
    public int n_geom_solved_all;
    public int n_geom_solved_app;
    public Histogram total_call_edges;
    public long n_alias_pairs;
    public long n_hs_alias;
    public long n_hi_alias;
    public int total_casts;
    public int geom_solved_casts;
    public int spark_solved_casts;
    public long n_geom_du_pairs;
    public long n_spark_du_pairs;
}
