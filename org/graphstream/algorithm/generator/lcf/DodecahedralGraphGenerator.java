// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DodecahedralGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class DodecahedralGraphGenerator extends LCFGenerator
{

    public DodecahedralGraphGenerator()
    {
        super(DODECAHEDRAL_GRAPH_LCF, 20, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF DODECAHEDRAL_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(2, new int[] {
        10, 7, 4, -4, -7, 10, -4, 7, -7, 4
    });

}
