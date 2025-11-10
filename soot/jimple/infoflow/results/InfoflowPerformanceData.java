// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowPerformanceData.java

package soot.jimple.infoflow.results;

import java.util.Objects;

public class InfoflowPerformanceData
{

    public InfoflowPerformanceData()
    {
        callgraphConstructionSeconds = -1;
        taintPropagationSeconds = -1;
        pathReconstructionSeconds = -1;
        totalRuntimeSeconds = -1;
        maxMemoryConsumption = -1;
        edgePropagationCount = -1L;
        sourceCount = -1;
        sinkCount = -1;
    }

    public int getCallgraphConstructionSeconds()
    {
        return callgraphConstructionSeconds;
    }

    public void setCallgraphConstructionSeconds(int callgraphSeconds)
    {
        callgraphConstructionSeconds = callgraphSeconds;
    }

    public int getTaintPropagationSeconds()
    {
        return taintPropagationSeconds;
    }

    public void setTaintPropagationSeconds(int taintPropagationSeconds)
    {
        this.taintPropagationSeconds = taintPropagationSeconds;
    }

    public int getPathReconstructionSeconds()
    {
        return pathReconstructionSeconds;
    }

    public void setPathReconstructionSeconds(int pathReconstructionSeconds)
    {
        this.pathReconstructionSeconds = pathReconstructionSeconds;
    }

    public int getTotalRuntimeSeconds()
    {
        return totalRuntimeSeconds;
    }

    public void setTotalRuntimeSeconds(int totalRuntimeSeconds)
    {
        this.totalRuntimeSeconds = totalRuntimeSeconds;
    }

    public int getMaxMemoryConsumption()
    {
        return maxMemoryConsumption;
    }

    public void setMaxMemoryConsumption(int maxMemoryConsumption)
    {
        this.maxMemoryConsumption = maxMemoryConsumption;
    }

    public boolean isEmpty()
    {
        return callgraphConstructionSeconds <= 0 && taintPropagationSeconds <= 0 && pathReconstructionSeconds <= 0 && totalRuntimeSeconds <= 0 && maxMemoryConsumption <= 0;
    }

    public void add(InfoflowPerformanceData performanceData)
    {
        if(performanceData.callgraphConstructionSeconds > 0)
            if(callgraphConstructionSeconds < 0)
                callgraphConstructionSeconds = performanceData.callgraphConstructionSeconds;
            else
                callgraphConstructionSeconds += performanceData.callgraphConstructionSeconds;
        if(performanceData.taintPropagationSeconds > 0)
            if(taintPropagationSeconds < 0)
                taintPropagationSeconds = performanceData.taintPropagationSeconds;
            else
                taintPropagationSeconds += performanceData.taintPropagationSeconds;
        if(performanceData.totalRuntimeSeconds > 0)
            if(totalRuntimeSeconds < 0)
                totalRuntimeSeconds = performanceData.totalRuntimeSeconds;
            else
                totalRuntimeSeconds += performanceData.totalRuntimeSeconds;
        if(performanceData.maxMemoryConsumption > 0)
            if(maxMemoryConsumption < 0)
                maxMemoryConsumption = performanceData.maxMemoryConsumption;
            else
                maxMemoryConsumption = Math.max(maxMemoryConsumption, performanceData.maxMemoryConsumption);
        if(performanceData.sourceCount > 0)
            if(sourceCount < 0)
                sourceCount = performanceData.sourceCount;
            else
                sourceCount += performanceData.sourceCount;
        if(performanceData.sinkCount > 0)
            if(sinkCount < 0)
                sinkCount = performanceData.sinkCount;
            else
                sinkCount += performanceData.sinkCount;
    }

    public void updateMaxMemoryConsumption(int usedMemory)
    {
        int mem = maxMemoryConsumption;
        if(mem < 0)
            maxMemoryConsumption = usedMemory;
        else
            maxMemoryConsumption = Math.max(mem, usedMemory);
    }

    public void addTaintPropagationSeconds(int toAdd)
    {
        int time = taintPropagationSeconds;
        if(time < 0)
            taintPropagationSeconds = toAdd;
        else
            taintPropagationSeconds = time + toAdd;
    }

    public void addEdgePropagationCount(long toAdd)
    {
        long edges = edgePropagationCount;
        if(edges < 0L)
            edgePropagationCount = toAdd;
        else
            edgePropagationCount = edges + toAdd;
    }

    public void setSourceCount(int sourceCount)
    {
        this.sourceCount = sourceCount;
    }

    public int getSourceCount()
    {
        return sourceCount;
    }

    public void setSinkCount(int sinkCount)
    {
        this.sinkCount = sinkCount;
    }

    public int getSinkCount()
    {
        return sinkCount;
    }

    public long getEdgePropagationCount()
    {
        return edgePropagationCount;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        if(callgraphConstructionSeconds > 0)
            sb.append(String.format("Callgraph Construction: %d seconds\n", new Object[] {
                Integer.valueOf(callgraphConstructionSeconds)
            }));
        if(taintPropagationSeconds > 0)
            sb.append(String.format("Taint Propagation: %d seconds\n", new Object[] {
                Integer.valueOf(taintPropagationSeconds)
            }));
        if(pathReconstructionSeconds > 0)
            sb.append(String.format("Path Reconstruction: %d seconds\n", new Object[] {
                Integer.valueOf(pathReconstructionSeconds)
            }));
        if(totalRuntimeSeconds > 0)
            sb.append(String.format("Total Runtime: %d seconds\n", new Object[] {
                Integer.valueOf(totalRuntimeSeconds)
            }));
        if(maxMemoryConsumption > 0)
            sb.append(String.format("Max Memory Consumption: %d MB\n", new Object[] {
                Integer.valueOf(maxMemoryConsumption)
            }));
        if(edgePropagationCount > 0L)
            sb.append(String.format("Edge Propagation Count: %d\n", new Object[] {
                Long.valueOf(edgePropagationCount)
            }));
        return sb.toString();
    }

    public int hashCode()
    {
        return Objects.hash(new Object[] {
            Integer.valueOf(callgraphConstructionSeconds), Long.valueOf(edgePropagationCount), Integer.valueOf(maxMemoryConsumption), Integer.valueOf(pathReconstructionSeconds), Integer.valueOf(sinkCount), Integer.valueOf(sourceCount), Integer.valueOf(taintPropagationSeconds), Integer.valueOf(totalRuntimeSeconds)
        });
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            InfoflowPerformanceData other = (InfoflowPerformanceData)obj;
            return callgraphConstructionSeconds == other.callgraphConstructionSeconds && edgePropagationCount == other.edgePropagationCount && maxMemoryConsumption == other.maxMemoryConsumption && pathReconstructionSeconds == other.pathReconstructionSeconds && sinkCount == other.sinkCount && sourceCount == other.sourceCount && taintPropagationSeconds == other.taintPropagationSeconds && totalRuntimeSeconds == other.totalRuntimeSeconds;
        }
    }

    private int callgraphConstructionSeconds;
    private int taintPropagationSeconds;
    private int pathReconstructionSeconds;
    private int totalRuntimeSeconds;
    private int maxMemoryConsumption;
    private long edgePropagationCount;
    private int sourceCount;
    private int sinkCount;
}
