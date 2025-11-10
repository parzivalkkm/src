// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HarriesGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class HarriesGraphGenerator extends LCFGenerator
{

    public HarriesGraphGenerator()
    {
        super(HARRIES_GRAPH_LCF, 70, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF HARRIES_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(5, new int[] {
        -29, -19, -13, 13, 21, -27, 27, 33, -13, 13, 
        19, -21, -33, 29
    });

}
