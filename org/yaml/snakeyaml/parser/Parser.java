// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.events.Event;

public interface Parser
{

    public abstract boolean checkEvent(org.yaml.snakeyaml.events.Event.ID id);

    public abstract Event peekEvent();

    public abstract Event getEvent();
}
