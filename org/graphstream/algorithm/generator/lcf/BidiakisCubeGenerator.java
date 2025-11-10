// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BidiakisCubeGenerator.java

package org.graphstream.algorithm.generator.lcf;

import org.graphstream.algorithm.generator.LCFGenerator;

public class BidiakisCubeGenerator extends LCFGenerator
{

    public BidiakisCubeGenerator()
    {
        super(BIDIAKIS_CUBE_LCF, 12, false);
    }

    public static final org.graphstream.algorithm.generator.LCFGenerator.LCF BIDIAKIS_CUBE_LCF = new org.graphstream.algorithm.generator.LCFGenerator.LCF(4, new int[] {
        6, 4, -4
    });

}
