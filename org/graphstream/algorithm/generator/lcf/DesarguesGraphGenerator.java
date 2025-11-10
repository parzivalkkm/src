// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DesarguesGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class DesarguesGraphGenerator extends LCFGenerator
{

    public DesarguesGraphGenerator()
    {
        super(DESARGUES_GRAPH_LCF, 20, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF DESARGUES_GRAPH_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(5, new int[] {
        5, -5, 9, -9
    });

}
