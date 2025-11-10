// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PhaseOptions.java

package soot;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot:
//            Pack, RadioScenePack, Transform, HasPhaseOptions, 
//            PackManager, G, Singletons

public class PhaseOptions
{

    public void setPackManager(PackManager m)
    {
        pm = m;
    }

    PackManager getPM()
    {
        if(pm == null)
            PackManager.v();
        return pm;
    }

    public PhaseOptions(Singletons.Global g)
    {
    }

    public static PhaseOptions v()
    {
        return G.v().soot_PhaseOptions();
    }

    public Map getPhaseOptions(String phaseName)
    {
        return getPhaseOptions(getPM().getPhase(phaseName));
    }

    public Map getPhaseOptions(HasPhaseOptions phase)
    {
        Map ret = (Map)phaseToOptionMap.get(phase);
        if(ret == null)
            ret = new HashMap();
        else
            ret = new HashMap(ret);
        String key;
        String value;
        for(StringTokenizer st = new StringTokenizer(phase.getDefaultOptions()); st.hasMoreTokens(); ret.putIfAbsent(key, value))
        {
            String opt = st.nextToken();
            key = getKey(opt);
            value = getValue(opt);
        }

        return Collections.unmodifiableMap(ret);
    }

    public boolean processPhaseOptions(String phaseName, String option)
    {
        for(StringTokenizer st = new StringTokenizer(option, ","); st.hasMoreTokens();)
            if(!setPhaseOption(phaseName, st.nextToken()))
                return false;

        return true;
    }

    public static boolean getBoolean(Map options, String name)
    {
        String val = (String)options.get(name);
        return val != null && "true".equals(val);
    }

    public static boolean getBoolean(Map options, String name, boolean defaultValue)
    {
        String val = (String)options.get(name);
        return val == null ? defaultValue : "true".equals(val);
    }

    public static String getString(Map options, String name)
    {
        String val = (String)options.get(name);
        return val == null ? "" : val;
    }

    public static float getFloat(Map options, String name)
    {
        String val = (String)options.get(name);
        return val == null ? 1.0F : Float.parseFloat(val);
    }

    public static int getInt(Map options, String name)
    {
        String val = (String)options.get(name);
        return val == null ? 0 : Integer.parseInt(val);
    }

    private Map mapForPhase(String phaseName)
    {
        HasPhaseOptions phase = getPM().getPhase(phaseName);
        return phase == null ? null : mapForPhase(phase);
    }

    private Map mapForPhase(HasPhaseOptions phase)
    {
        Map optionMap = (Map)phaseToOptionMap.get(phase);
        if(optionMap == null)
            phaseToOptionMap.put(phase, optionMap = new HashMap());
        return optionMap;
    }

    private String getKey(String option)
    {
        int delimLoc = option.indexOf(':');
        if(delimLoc < 0)
        {
            if("on".equals(option) || "off".equals(option))
                return "enabled";
            else
                return option;
        } else
        {
            return option.substring(0, delimLoc);
        }
    }

    private String getValue(String option)
    {
        int delimLoc = option.indexOf(':');
        if(delimLoc < 0)
        {
            if("off".equals(option))
                return "false";
            else
                return "true";
        } else
        {
            return option.substring(delimLoc + 1);
        }
    }

    private void resetRadioPack(String phaseName)
    {
        Iterator iterator = getPM().allPacks().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Pack p = (Pack)iterator.next();
            if((p instanceof RadioScenePack) && p.get(phaseName) != null)
            {
                Iterator iterator1 = p.iterator();
                while(iterator1.hasNext()) 
                {
                    Transform t = (Transform)iterator1.next();
                    setPhaseOption(t.getPhaseName(), "enabled:false");
                }
            }
        } while(true);
    }

    private boolean checkParentEnabled(String phaseName)
    {
        return true;
    }

    public boolean setPhaseOption(String phaseName, String option)
    {
        HasPhaseOptions phase = getPM().getPhase(phaseName);
        if(phase == null)
        {
            logger.debug((new StringBuilder()).append("Option ").append(option).append(" given for nonexistent phase ").append(phaseName).toString());
            return false;
        } else
        {
            return setPhaseOption(phase, option);
        }
    }

    public boolean setPhaseOption(HasPhaseOptions phase, String option)
    {
        Map optionMap = mapForPhase(phase);
        if(!checkParentEnabled(phase.getPhaseName()))
            return false;
        if(optionMap == null)
        {
            logger.debug((new StringBuilder()).append("Option ").append(option).append(" given for nonexistent phase ").append(phase.getPhaseName()).toString());
            return false;
        }
        String key = getKey(option);
        if("enabled".equals(key) && "true".equals(getValue(option)))
            resetRadioPack(phase.getPhaseName());
        if(declaresOption(phase, key))
        {
            optionMap.put(key, getValue(option));
            return true;
        } else
        {
            logger.debug((new StringBuilder()).append("Invalid option ").append(option).append(" for phase ").append(phase.getPhaseName()).toString());
            return false;
        }
    }

    private boolean declaresOption(String phaseName, String option)
    {
        HasPhaseOptions phase = getPM().getPhase(phaseName);
        return declaresOption(phase, option);
    }

    private boolean declaresOption(HasPhaseOptions phase, String option)
    {
        String declareds = phase.getDeclaredOptions();
        for(StringTokenizer st = new StringTokenizer(declareds); st.hasMoreTokens();)
            if(st.nextToken().equals(option))
                return true;

        return false;
    }

    public void setPhaseOptionIfUnset(String phaseName, String option)
    {
        Map optionMap = mapForPhase(phaseName);
        if(optionMap == null)
            throw new RuntimeException((new StringBuilder()).append("No such phase ").append(phaseName).toString());
        if(optionMap.containsKey(getKey(option)))
            return;
        if(!declaresOption(phaseName, getKey(option)))
        {
            throw new RuntimeException((new StringBuilder()).append("No option ").append(option).append(" for phase ").append(phaseName).toString());
        } else
        {
            optionMap.put(getKey(option), getValue(option));
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/PhaseOptions);
    private PackManager pm;
    private final Map phaseToOptionMap = new HashMap();

}
