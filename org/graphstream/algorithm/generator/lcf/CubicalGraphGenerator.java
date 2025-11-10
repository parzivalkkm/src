// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CubicalGraphGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class CubicalGraphGenerator extends LCFGenerator
{

    public CubicalGraphGenerator()
    {
        super(CUBICAL_LCF, 8, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF CUBICAL_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(4, new int[] {
        3, -3
    });

}
