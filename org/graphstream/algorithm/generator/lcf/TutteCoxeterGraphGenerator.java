// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TutteCoxeterGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class TutteCoxeterGraphGenerator extends LCFGenerator
{

    public TutteCoxeterGraphGenerator()
    {
        super(TUTTE_COXETER_GRAPH_LCF, 30, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TUTTE_COXETER_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(5, new int[] {
        -13, -9, 7, -7, 9, 13
    });

}
