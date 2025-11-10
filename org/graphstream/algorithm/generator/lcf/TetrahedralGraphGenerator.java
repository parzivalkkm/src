// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TetrahedralGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class TetrahedralGraphGenerator extends LCFGenerator
{

    public TetrahedralGraphGenerator()
    {
        super(TETRAHEDRAL_LCF, 4, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF TETRAHEDRAL_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(2, new int[] {
        2, -2
    });

}
