// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Balaban10CageGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class Balaban10CageGraphGenerator extends LCFGenerator
{

    public Balaban10CageGraphGenerator()
    {
        super(BALABAN_10CAGE_GRAPH_LCF, 70, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF BALABAN_10CAGE_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(1, new int[] {
        -9, -25, -19, 29, 13, 35, -13, -29, 19, 25, 
        9, -29, 29, 17, 33, 21, 9, -13, -31, -9, 
        25, 17, 9, -31, 27, -9, 17, -19, -29, 27, 
        -17, -9, -29, 33, -25, 25, -21, 17, -17, 29, 
        35, -29, 17, -17, 21, -25, 25, -33, 29, 9, 
        17, -27, 29, 19, -17, 9, -27, 31, -9, -17, 
        -25, 9, 31, 13, -9, -21, -33, -17, -29, 29
    });

}
