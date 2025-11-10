// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilteringSourceSinkDefinitionProvider.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ISourceSinkDefinition, ISourceSinkDefinitionProvider

public class FilteringSourceSinkDefinitionProvider
    implements ISourceSinkDefinitionProvider
{
    public static interface ISourceSinkFilter
    {

        public abstract boolean accepts(ISourceSinkDefinition isourcesinkdefinition);
    }


    public FilteringSourceSinkDefinitionProvider(ISourceSinkDefinitionProvider innerProvider, ISourceSinkFilter filter)
    {
        this.innerProvider = innerProvider;
        this.filter = filter;
    }

    private Set filter(Collection input)
    {
        Set filtered = new HashSet(input.size());
        Iterator iterator = input.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ISourceSinkDefinition def = (ISourceSinkDefinition)iterator.next();
            if(filter.accepts(def))
                filtered.add(def);
        } while(true);
        return filtered;
    }

    public Set getSources()
    {
        return filter(innerProvider.getSources());
    }

    public Set getSinks()
    {
        return filter(innerProvider.getSinks());
    }

    public Set getAllMethods()
    {
        return filter(innerProvider.getAllMethods());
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

    private final ISourceSinkDefinitionProvider innerProvider;
    private final ISourceSinkFilter filter;
}
