// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Pack.java

package soot;

import java.util.*;
import soot.options.Options;

// Referenced classes of package soot:
//            Transform, HasPhaseOptions, PhaseOptions, PackManager, 
//            Body

public abstract class Pack
    implements HasPhaseOptions, Iterable
{

    public String getPhaseName()
    {
        return name;
    }

    public Pack(String name)
    {
        this.name = name;
    }

    public Iterator iterator()
    {
        return opts.iterator();
    }

    public void add(Transform t)
    {
        if(!t.getPhaseName().startsWith((new StringBuilder()).append(getPhaseName()).append(".").toString()))
            throw new RuntimeException((new StringBuilder()).append("Transforms in pack '").append(getPhaseName()).append("' must have a phase name that starts with '").append(getPhaseName()).append(".'.").toString());
        PhaseOptions.v().getPM().notifyAddPack();
        if(get(t.getPhaseName()) != null)
        {
            throw new RuntimeException((new StringBuilder()).append("Phase ").append(t.getPhaseName()).append(" already in pack").toString());
        } else
        {
            opts.add(t);
            return;
        }
    }

    public void insertAfter(Transform t, String phaseName)
    {
        PhaseOptions.v().getPM().notifyAddPack();
        for(Iterator iterator1 = opts.iterator(); iterator1.hasNext();)
        {
            Transform tr = (Transform)iterator1.next();
            if(tr.getPhaseName().equals(phaseName))
            {
                opts.add(opts.indexOf(tr) + 1, t);
                return;
            }
        }

        throw new RuntimeException((new StringBuilder()).append("phase ").append(phaseName).append(" not found!").toString());
    }

    public void insertBefore(Transform t, String phaseName)
    {
        PhaseOptions.v().getPM().notifyAddPack();
        for(Iterator iterator1 = opts.iterator(); iterator1.hasNext();)
        {
            Transform tr = (Transform)iterator1.next();
            if(tr.getPhaseName().equals(phaseName))
            {
                opts.add(opts.indexOf(tr), t);
                return;
            }
        }

        throw new RuntimeException((new StringBuilder()).append("phase ").append(phaseName).append(" not found!").toString());
    }

    public Transform get(String phaseName)
    {
        for(Iterator iterator1 = opts.iterator(); iterator1.hasNext();)
        {
            Transform tr = (Transform)iterator1.next();
            if(tr.getPhaseName().equals(phaseName))
                return tr;
        }

        return null;
    }

    public boolean remove(String phaseName)
    {
        for(Iterator iterator1 = opts.iterator(); iterator1.hasNext();)
        {
            Transform tr = (Transform)iterator1.next();
            if(tr.getPhaseName().equals(phaseName))
            {
                opts.remove(tr);
                return true;
            }
        }

        return false;
    }

    protected void internalApply()
    {
        throw new RuntimeException("wrong type of pack");
    }

    protected void internalApply(Body b)
    {
        throw new RuntimeException("wrong type of pack");
    }

    public final void apply()
    {
        Map options = PhaseOptions.v().getPhaseOptions(this);
        if(!PhaseOptions.getBoolean(options, "enabled"))
        {
            return;
        } else
        {
            internalApply();
            return;
        }
    }

    public final void apply(Body b)
    {
        Map options = PhaseOptions.v().getPhaseOptions(this);
        if(!PhaseOptions.getBoolean(options, "enabled"))
        {
            return;
        } else
        {
            internalApply(b);
            return;
        }
    }

    public String getDeclaredOptions()
    {
        return Options.getDeclaredOptionsForPhase(getPhaseName());
    }

    public String getDefaultOptions()
    {
        return Options.getDefaultOptionsForPhase(getPhaseName());
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        sb.append(" { ");
        for(int i = 0; i < opts.size(); i++)
        {
            sb.append(((Transform)opts.get(i)).getPhaseName());
            if(i < opts.size() - 1)
                sb.append(",");
            sb.append(" ");
        }

        sb.append(" }");
        return sb.toString();
    }

    private final List opts = new ArrayList();
    private final String name;
}
