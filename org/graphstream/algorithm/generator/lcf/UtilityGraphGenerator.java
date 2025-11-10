// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UtilityGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class UtilityGraphGenerator extends LCFGenerator
{

    public UtilityGraphGenerator()
    {
        super(UTILITY_LCF, 6, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF UTILITY_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(6, new int[] {
        3
    });

}
