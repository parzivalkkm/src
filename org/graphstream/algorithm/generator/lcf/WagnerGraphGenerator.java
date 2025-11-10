// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WagnerGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class WagnerGraphGenerator extends LCFGenerator
{

    public WagnerGraphGenerator()
    {
        super(WAGNER_LCF, 8, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF WAGNER_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(8, new int[] {
        4
    });

}
