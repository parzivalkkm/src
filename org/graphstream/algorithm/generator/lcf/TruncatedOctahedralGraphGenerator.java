// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TruncatedOctahedralGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class TruncatedOctahedralGraphGenerator extends LCFGenerator
{

    public TruncatedOctahedralGraphGenerator()
    {
        super(TRUNCATED_OCTAHEDRAL_GRAPH_LCF, 24, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TRUNCATED_OCTAHEDRAL_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(6, new int[] {
        3, -7, 7, -3
    });

}
