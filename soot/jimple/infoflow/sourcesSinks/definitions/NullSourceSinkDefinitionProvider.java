// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullSourceSinkDefinitionProvider.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ISourceSinkDefinitionProvider

public class NullSourceSinkDefinitionProvider
    implements ISourceSinkDefinitionProvider
{

    public NullSourceSinkDefinitionProvider()
    {
    }

    public Set getSources()
    {
        return Collections.emptySet();
    }

    public Set getSinks()
    {
        return Collections.emptySet();
    }

    public Set getAllMethods()
    {
        return Collections.emptySet();
    }

    public volatile Collection getAllMethods()
    {
        return getAllMethods();
    }

    public volatile Collection getSinks()
    {
        return getSinks();
    }

    public volatile Collection getSources()
    {
        return getSources();
    }
}
