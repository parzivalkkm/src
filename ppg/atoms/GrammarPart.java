// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrammarPart.java

package ppg.atoms;

import ppg.parse.Unparse;

public abstract class GrammarPart
    implements Unparse
{

    public GrammarPart()
    {
    }

    public abstract Object clone();
}
