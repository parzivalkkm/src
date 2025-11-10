// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NauruGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class NauruGraphGenerator extends LCFGenerator
{

    public NauruGraphGenerator()
    {
        super(NAURU_GRAPH_LCF, 24, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF NAURU_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(4, new int[] {
        5, -9, 7, -7, 9, -5
    });

}
