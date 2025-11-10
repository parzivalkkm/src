// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeawoodGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class HeawoodGraphGenerator extends LCFGenerator
{

    public HeawoodGraphGenerator()
    {
        super(HEAWOOD_GRAPH_LCF, 14, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF HEAWOOD_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(7, new int[] {
        5, -5
    });

}
