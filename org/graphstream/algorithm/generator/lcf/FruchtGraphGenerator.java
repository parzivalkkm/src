// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FruchtGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class FruchtGraphGenerator extends LCFGenerator
{

    public FruchtGraphGenerator()
    {
        super(FRUCHT_GRAPH_LCF, 12, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF FRUCHT_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(1, new int[] {
        -5, -2, -4, 2, 5, -2, 2, 5, -2, -5, 
        4, 2
    });

}
