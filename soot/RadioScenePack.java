// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RadioScenePack.java

package soot;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot:
//            ScenePack, Transform, CompilationDeathException, PhaseOptions

public class RadioScenePack extends ScenePack
{

    public RadioScenePack(String name)
    {
        super(name);
    }

    protected void internalApply()
    {
        LinkedList enabled = new LinkedList();
        Iterator iterator = iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Transform t = (Transform)iterator.next();
            Map opts = PhaseOptions.v().getPhaseOptions(t);
            if(PhaseOptions.getBoolean(opts, "enabled"))
                enabled.add(t);
        } while(true);
        if(enabled.isEmpty())
        {
            logger.debug((new StringBuilder()).append("Exactly one phase in the pack ").append(getPhaseName()).append(" must be enabled. Currently, none of them are.").toString());
            throw new CompilationDeathException(0);
        }
        if(enabled.size() > 1)
        {
            logger.debug((new StringBuilder()).append("Only one phase in the pack ").append(getPhaseName()).append(" may be enabled. The following are enabled currently: ").toString());
            Transform t;
            for(Iterator iterator1 = enabled.iterator(); iterator1.hasNext(); logger.debug((new StringBuilder()).append("  ").append(t.getPhaseName()).toString()))
                t = (Transform)iterator1.next();

            throw new CompilationDeathException(0);
        }
        Transform t;
        for(Iterator iterator2 = enabled.iterator(); iterator2.hasNext(); t.apply())
            t = (Transform)iterator2.next();

    }

    public void add(Transform t)
    {
        super.add(t);
        checkEnabled(t);
    }

    public void insertAfter(Transform t, String phaseName)
    {
        super.insertAfter(t, phaseName);
        checkEnabled(t);
    }

    public void insertBefore(Transform t, String phaseName)
    {
        super.insertBefore(t, phaseName);
        checkEnabled(t);
    }

    private void checkEnabled(Transform t)
    {
        Map options = PhaseOptions.v().getPhaseOptions(t);
        if(PhaseOptions.getBoolean(options, "enabled"))
            PhaseOptions.v().setPhaseOption(t, "enabled:true");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/RadioScenePack);

}
