// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FosterGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class FosterGraphGenerator extends LCFGenerator
{

    public FosterGraphGenerator()
    {
        super(FOSTER_GRAPH_LCF, 90, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF FOSTER_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(15, new int[] {
        17, -9, 37, -37, 9, -17
    });

}
