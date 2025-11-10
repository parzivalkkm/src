// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAbstractionPathBuilder.java

package soot.jimple.infoflow.data.pathBuilders;

import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;

// Referenced classes of package soot.jimple.infoflow.data.pathBuilders:
//            IAbstractionPathBuilder

public abstract class AbstractAbstractionPathBuilder
    implements IAbstractionPathBuilder
{

    public AbstractAbstractionPathBuilder(InfoflowManager manager)
    {
        resultAvailableHandlers = null;
        this.manager = manager;
        pathConfig = manager.getConfig().getPathConfiguration();
    }

    public void addResultAvailableHandler(IAbstractionPathBuilder.OnPathBuilderResultAvailable handler)
    {
        if(resultAvailableHandlers == null)
            resultAvailableHandlers = new HashSet();
        resultAvailableHandlers.add(handler);
    }

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final InfoflowManager manager;
    protected final soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfig;
    protected Set resultAvailableHandlers;
}
