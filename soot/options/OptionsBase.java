// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptionsBase.java

package soot.options;

import java.util.*;
import soot.*;
import soot.plugins.internal.PluginLoader;

abstract class OptionsBase
{

    OptionsBase()
    {
        classes = new LinkedList();
    }

    private String pad(int initial, String opts, int tab, String desc)
    {
        StringBuilder b = new StringBuilder();
        int i;
        for(i = 0; i < initial; i++)
            b.append(' ');

        b.append(opts);
        if(tab <= opts.length())
        {
            b.append('\n');
            i = 0;
        } else
        {
            i = opts.length() + initial;
        }
        for(; i <= tab; i++)
            b.append(' ');

        for(StringTokenizer t = new StringTokenizer(desc); t.hasMoreTokens();)
        {
            String s = t.nextToken();
            if(i + s.length() > 78)
            {
                b.append('\n');
                for(i = 0; i <= tab; i++)
                    b.append(' ');

            }
            b.append(s);
            b.append(' ');
            i += s.length() + 1;
        }

        b.append('\n');
        return b.toString();
    }

    protected String padOpt(String opts, String desc)
    {
        return pad(1, opts, 30, desc);
    }

    protected String padVal(String vals, String desc)
    {
        return pad(4, vals, 32, desc);
    }

    protected String getPhaseUsage()
    {
        StringBuilder b = new StringBuilder();
        b.append("\nPhases and phase options:\n");
        for(Iterator iterator = PackManager.v().allPacks().iterator(); iterator.hasNext();)
        {
            Pack p = (Pack)iterator.next();
            b.append(padOpt(p.getPhaseName(), p.getDeclaredOptions()));
            Iterator iterator1 = p.iterator();
            while(iterator1.hasNext()) 
            {
                Transform ph = (Transform)iterator1.next();
                b.append(padVal(ph.getPhaseName(), ph.getDeclaredOptions()));
            }
        }

        return b.toString();
    }

    protected void pushOption(String option)
    {
        options.push(option);
    }

    protected boolean hasMoreOptions()
    {
        return !options.isEmpty();
    }

    protected String nextOption()
    {
        return (String)options.removeFirst();
    }

    public LinkedList classes()
    {
        return classes;
    }

    public boolean setPhaseOption(String phase, String option)
    {
        return PhaseOptions.v().processPhaseOptions(phase, option);
    }

    protected boolean loadPluginConfiguration(String file)
    {
        return PluginLoader.load(file);
    }

    private final Deque options = new LinkedList();
    protected LinkedList classes;
}
