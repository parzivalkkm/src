// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MappingModel.java

package org.jfree.xml.generator.model;

import java.util.ArrayList;
import java.util.HashMap;
import org.jfree.util.Log;

// Referenced classes of package org.jfree.xml.generator.model:
//            MultiplexMappingInfo, ManualMappingInfo

public class MappingModel
{

    public MappingModel()
    {
        mappingInfos = new HashMap();
        manualMappings = new ArrayList();
        multiplexMappings = new ArrayList();
    }

    public MultiplexMappingInfo[] getMultiplexMapping()
    {
        return (MultiplexMappingInfo[])(MultiplexMappingInfo[])multiplexMappings.toArray(new MultiplexMappingInfo[multiplexMappings.size()]);
    }

    public ManualMappingInfo[] getManualMapping()
    {
        return (ManualMappingInfo[])(ManualMappingInfo[])manualMappings.toArray(new ManualMappingInfo[manualMappings.size()]);
    }

    public void addManualMapping(ManualMappingInfo mappingInfo)
    {
        if(!mappingInfos.containsKey(mappingInfo.getBaseClass()))
        {
            manualMappings.add(mappingInfo);
            mappingInfos.put(mappingInfo.getBaseClass(), mappingInfo);
        } else
        {
            Object o = mappingInfos.get(mappingInfo.getBaseClass());
            if(o instanceof ManualMappingInfo)
                Log.info("Duplicate manual mapping: " + mappingInfo.getBaseClass());
            else
                throw new IllegalArgumentException("This mapping is already a multiplex mapping.");
        }
    }

    public void addMultiplexMapping(MultiplexMappingInfo mappingInfo)
    {
        if(!mappingInfos.containsKey(mappingInfo.getBaseClass()))
        {
            multiplexMappings.add(mappingInfo);
            mappingInfos.put(mappingInfo.getBaseClass(), mappingInfo);
        } else
        {
            Object o = mappingInfos.get(mappingInfo.getBaseClass());
            if(o instanceof ManualMappingInfo)
                throw new IllegalArgumentException("This mapping is already a manual mapping.");
            Log.info("Duplicate Multiplex mapping: " + mappingInfo.getBaseClass(), new Exception());
        }
    }

    public MultiplexMappingInfo lookupMultiplexMapping(Class baseClass)
    {
        Object o = mappingInfos.get(baseClass);
        if(o instanceof MultiplexMappingInfo)
            return (MultiplexMappingInfo)o;
        else
            return null;
    }

    private HashMap mappingInfos;
    private ArrayList manualMappings;
    private ArrayList multiplexMappings;
}
