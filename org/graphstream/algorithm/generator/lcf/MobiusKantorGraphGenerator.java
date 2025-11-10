// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MobiusKantorGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class MobiusKantorGraphGenerator extends LCFGenerator
{

    public MobiusKantorGraphGenerator()
    {
        super(MOBIUS_KANTOR_GRAPH_LCF, 16, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF MOBIUS_KANTOR_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(8, new int[] {
        5, -5
    });

}
