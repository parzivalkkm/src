// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.json.simple.parser;

import java.util.List;
import java.util.Map;

public interface ContainerFactory
{

    public abstract Map createObjectContainer();

    public abstract List creatArrayContainer();
}
