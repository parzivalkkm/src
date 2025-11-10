// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TruncatedCubicalGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class TruncatedCubicalGraphGenerator extends LCFGenerator
{

    public TruncatedCubicalGraphGenerator()
    {
        super(TRUNCATED_CUBICAL_GRAPH_LCF, 24, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TRUNCATED_CUBICAL_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(4, new int[] {
        2, 9, -2, 2, -9, -2
    });

}
