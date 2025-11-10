// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Production.java

package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.events.Event;

interface Production
{

    public abstract Event produce();
}
