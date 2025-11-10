// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FranklinGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class FranklinGraphGenerator extends LCFGenerator
{

    public FranklinGraphGenerator()
    {
        super(FRANKLIN_GRAPH_LCF, 12, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF FRANKLIN_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(6, new int[] {
        5, -5
    });

}
