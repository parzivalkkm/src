// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrayGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class GrayGraphGenerator extends LCFGenerator
{

    public GrayGraphGenerator()
    {
        super(GRAY_GRAPH_LCF, 54, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF GRAY_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(9, new int[] {
        -25, 7, -7, 13, -13, 25
    });

}
