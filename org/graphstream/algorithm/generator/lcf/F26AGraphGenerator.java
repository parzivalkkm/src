// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F26AGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class F26AGraphGenerator extends LCFGenerator
{

    public F26AGraphGenerator()
    {
        super(F26A_GRAPH_LCF, 26, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF F26A_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(13, new int[] {
        -7, 7
    });

}
