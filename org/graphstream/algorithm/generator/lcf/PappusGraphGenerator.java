// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PappusGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class PappusGraphGenerator extends LCFGenerator
{

    public PappusGraphGenerator()
    {
        super(PAPPUS_GRAPH_LCF, 18, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF PAPPUS_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(3, new int[] {
        5, 7, -7, 7, -7, -5
    });

}
