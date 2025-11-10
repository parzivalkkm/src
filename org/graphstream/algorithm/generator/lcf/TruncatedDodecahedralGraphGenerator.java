// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TruncatedDodecahedralGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class TruncatedDodecahedralGraphGenerator extends LCFGenerator
{

    public TruncatedDodecahedralGraphGenerator()
    {
        super(TRUNCATED_DODECAHEDRAL_GRAPH_LCF, 60, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TRUNCATED_DODECAHEDRAL_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(2, new int[] {
        30, -2, 2, 21, -2, 2, 12, -2, 2, -12, 
        -2, 2, -21, -2, 2, 30, -2, 2, -12, -2, 
        2, 21, -2, 2, -21, -2, 2, 12, -2, 2
    });

}
