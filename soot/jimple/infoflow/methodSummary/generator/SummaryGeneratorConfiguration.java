// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryGeneratorConfiguration.java

package soot.jimple.infoflow.methodSummary.generator;

import java.util.HashSet;
import java.util.Set;
import soot.jimple.infoflow.InfoflowConfiguration;

public class SummaryGeneratorConfiguration extends InfoflowConfiguration
{

    public SummaryGeneratorConfiguration()
    {
        loadFullJAR = false;
        summarizeFullJAR = false;
        androidPlatformDir = "";
        excludes = null;
        summarizeHashCodeEquals = false;
        validateResults = true;
        applySummariesOnTheFly = true;
        useDefaultSummaries = true;
        classSummaryTimeout = -1L;
        repeatCount = 1;
        setEnableExceptionTracking(false);
        setStaticFieldTrackingMode(soot.jimple.infoflow.InfoflowConfiguration.StaticFieldTrackingMode.None);
        setCodeEliminationMode(soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode.PropagateConstants);
        setIgnoreFlowsInSystemPackages(false);
        setStopAfterFirstFlow(false);
        setEnableArraySizeTainting(false);
        setExcludeSootLibraryClasses(false);
        setWriteOutputFiles(false);
        getPathConfiguration().setPathBuildingAlgorithm(soot.jimple.infoflow.InfoflowConfiguration.PathBuildingAlgorithm.None);
        getPathConfiguration().setPathReconstructionMode(soot.jimple.infoflow.InfoflowConfiguration.PathReconstructionMode.Fast);
    }

    public void merge(InfoflowConfiguration config)
    {
        super.merge(config);
        if(config instanceof SummaryGeneratorConfiguration)
        {
            SummaryGeneratorConfiguration summaryConfig = (SummaryGeneratorConfiguration)config;
            androidPlatformDir = summaryConfig.androidPlatformDir;
            loadFullJAR = summaryConfig.loadFullJAR;
            summarizeFullJAR = summaryConfig.summarizeFullJAR;
            excludes = summaryConfig.excludes != null && !summaryConfig.excludes.isEmpty() ? ((Set) (new HashSet(summaryConfig.excludes))) : null;
            summarizeHashCodeEquals = summaryConfig.summarizeHashCodeEquals;
            validateResults = summaryConfig.validateResults;
            repeatCount = summaryConfig.repeatCount;
            applySummariesOnTheFly = summaryConfig.applySummariesOnTheFly;
            useDefaultSummaries = summaryConfig.useDefaultSummaries;
            Set otherAdditionalDirs = summaryConfig.additionalSummaryDirectories;
            additionalSummaryDirectories = otherAdditionalDirs != null && !otherAdditionalDirs.isEmpty() ? ((Set) (new HashSet(otherAdditionalDirs))) : null;
            classSummaryTimeout = summaryConfig.classSummaryTimeout;
        }
    }

    public void setAndroidPlatformDir(String androidPlatformDir)
    {
        this.androidPlatformDir = androidPlatformDir;
    }

    public String getAndroidPlatformDir()
    {
        return androidPlatformDir;
    }

    public void setLoadFullJAR(boolean loadFullJAR)
    {
        this.loadFullJAR = loadFullJAR;
    }

    public boolean getLoadFullJAR()
    {
        return loadFullJAR;
    }

    public void setSummarizeFullJAR(boolean summarizeFullJAR)
    {
        this.summarizeFullJAR = summarizeFullJAR;
    }

    public boolean getSummarizeFullJAR()
    {
        return summarizeFullJAR;
    }

    public void setExcludes(Set excludes)
    {
        this.excludes = excludes;
    }

    public Set getExcludes()
    {
        return excludes;
    }

    public boolean getSummarizeHashCodeEquals()
    {
        return summarizeHashCodeEquals;
    }

    public void setSummarizeHashCodeEquals(boolean summarizeHashCodeEquals)
    {
        this.summarizeHashCodeEquals = summarizeHashCodeEquals;
    }

    public void setRepeatCount(int repeatCount)
    {
        this.repeatCount = repeatCount;
    }

    public int getRepeatCount()
    {
        return repeatCount;
    }

    public void setValidateResults(boolean validateResults)
    {
        this.validateResults = validateResults;
    }

    public boolean getValidateResults()
    {
        return validateResults;
    }

    public boolean getApplySummariesOnTheFly()
    {
        return applySummariesOnTheFly;
    }

    public void setApplySummariesOnTheFly(boolean applySummariesOnTheFly)
    {
        this.applySummariesOnTheFly = applySummariesOnTheFly;
    }

    public Set getAdditionalSummaryDirectories()
    {
        return additionalSummaryDirectories;
    }

    public void setUseDefaultSummaries(boolean useDefaultSummaries)
    {
        this.useDefaultSummaries = useDefaultSummaries;
    }

    public boolean isUseDefaultSummaries()
    {
        return useDefaultSummaries;
    }

    public void addAdditionalSummaryDirectory(String directory)
    {
        if(additionalSummaryDirectories == null)
            additionalSummaryDirectories = new HashSet();
        additionalSummaryDirectories.add(directory);
    }

    public long getClassSummaryTimeout()
    {
        return classSummaryTimeout;
    }

    public void setClassSummaryTimeout(long classSummaryTimeout)
    {
        this.classSummaryTimeout = classSummaryTimeout;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (additionalSummaryDirectories != null ? additionalSummaryDirectories.hashCode() : 0);
        result = 31 * result + (androidPlatformDir != null ? androidPlatformDir.hashCode() : 0);
        result = 31 * result + (applySummariesOnTheFly ? 1231 : '\u04D5');
        result = 31 * result + (int)(classSummaryTimeout ^ classSummaryTimeout >>> 32);
        result = 31 * result + (excludes != null ? excludes.hashCode() : 0);
        result = 31 * result + (loadFullJAR ? 1231 : '\u04D5');
        result = 31 * result + (summarizeFullJAR ? 1231 : '\u04D5');
        result = 31 * result + repeatCount;
        result = 31 * result + (summarizeHashCodeEquals ? 1231 : '\u04D5');
        result = 31 * result + (useDefaultSummaries ? 1231 : '\u04D5');
        result = 31 * result + (validateResults ? 1231 : '\u04D5');
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        SummaryGeneratorConfiguration other = (SummaryGeneratorConfiguration)obj;
        if(additionalSummaryDirectories == null)
        {
            if(other.additionalSummaryDirectories != null)
                return false;
        } else
        if(!additionalSummaryDirectories.equals(other.additionalSummaryDirectories))
            return false;
        if(androidPlatformDir == null)
        {
            if(other.androidPlatformDir != null)
                return false;
        } else
        if(!androidPlatformDir.equals(other.androidPlatformDir))
            return false;
        if(applySummariesOnTheFly != other.applySummariesOnTheFly)
            return false;
        if(classSummaryTimeout != other.classSummaryTimeout)
            return false;
        if(excludes == null)
        {
            if(other.excludes != null)
                return false;
        } else
        if(!excludes.equals(other.excludes))
            return false;
        if(loadFullJAR != other.loadFullJAR)
            return false;
        if(summarizeFullJAR != other.summarizeFullJAR)
            return false;
        if(repeatCount != other.repeatCount)
            return false;
        if(summarizeHashCodeEquals != other.summarizeHashCodeEquals)
            return false;
        if(useDefaultSummaries != other.useDefaultSummaries)
            return false;
        return validateResults == other.validateResults;
    }

    protected boolean loadFullJAR;
    protected boolean summarizeFullJAR;
    protected String androidPlatformDir;
    protected Set excludes;
    protected boolean summarizeHashCodeEquals;
    protected boolean validateResults;
    protected boolean applySummariesOnTheFly;
    protected Set additionalSummaryDirectories;
    protected boolean useDefaultSummaries;
    protected long classSummaryTimeout;
    private int repeatCount;

    static 
    {
        setMergeNeighbors(true);
    }
}
