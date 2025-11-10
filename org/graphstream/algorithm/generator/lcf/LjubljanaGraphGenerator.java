// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LjubljanaGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class LjubljanaGraphGenerator extends LCFGenerator
{

    public LjubljanaGraphGenerator()
    {
        super(LJUBLJANA_GRAPH_LCF, 112, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF LJUBLJANA_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(2, new int[] {
        47, -23, -31, 39, 25, -21, -31, -41, 25, 15, 
        29, -41, -19, 15, -49, 33, 39, -35, -21, 17, 
        -33, 49, 41, 31, -15, -29, 41, 31, -15, -25, 
        21, 31, -51, -25, 23, 9, -17, 51, 35, -29, 
        21, -51, -39, 33, -9, -51, 51, -47, -33, 19, 
        51, -21, 29, 21, -31, -39
    });

}
