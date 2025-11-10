// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   McGeeGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class McGeeGraphGenerator extends LCFGenerator
{

    public McGeeGraphGenerator()
    {
        super(MCGEE_GRAPH_LCF, 24, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF MCGEE_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(8, new int[] {
        12, 7, -7
    });

}
