// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tutte12CageGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class Tutte12CageGraphGenerator extends LCFGenerator
{

    public Tutte12CageGraphGenerator()
    {
        super(TUTTE_12CAGE_GRAPH_LCF, 126, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TUTTE_12CAGE_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(7, new int[] {
        17, 27, -13, -59, -35, 35, -11, 13, -53, 53, 
        -27, 21, 57, 11, -21, -57, 59, -17
    });

}
