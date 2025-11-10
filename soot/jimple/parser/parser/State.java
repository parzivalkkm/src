// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   State.java

package soot.jimple.parser.parser;

import java.util.ArrayList;

final class State
{

    State(int state, ArrayList nodes)
    {
        this.state = state;
        this.nodes = nodes;
    }

    int state;
    ArrayList nodes;
}
