// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmitterState.java

package org.yaml.snakeyaml.emitter;

import java.io.IOException;

interface EmitterState
{

    public abstract void expect()
        throws IOException;
}
