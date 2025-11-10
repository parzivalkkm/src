// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowAndroidConfiguration.java

package soot.jimple.infoflow.android;

import java.util.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.data.CategoryDefinition;

public class InfoflowAndroidConfiguration extends InfoflowConfiguration
{
    public static final class CallbackAnalyzer extends Enum
    {

        public static CallbackAnalyzer[] values()
        {
            return (CallbackAnalyzer[])$VALUES.clone();
        }

        public static CallbackAnalyzer valueOf(String name)
        {
            return (CallbackAnalyzer)Enum.valueOf(soot/jimple/infoflow/android/InfoflowAndroidConfiguration$CallbackAnalyzer, name);
        }

        public static final CallbackAnalyzer Default;
        public static final CallbackAnalyzer Fast;
        private static final CallbackAnalyzer $VALUES[];

        static 
        {
            Default = new CallbackAnalyzer("Default", 0);
            Fast = new CallbackAnalyzer("Fast", 1);
            $VALUES = (new CallbackAnalyzer[] {
                Default, Fast
            });
        }

        private CallbackAnalyzer(String s, int i)
        {
            super(s, i);
        }
    }

    public static class SourceSinkConfiguration extends soot.jimple.infoflow.InfoflowConfiguration.SourceSinkConfiguration
    {

        public void merge(SourceSinkConfiguration ssConfig)
        {
            super.merge(ssConfig);
            sourceCategories.putAll(ssConfig.sourceCategories);
            sinkCategories.putAll(ssConfig.sinkCategories);
        }

        public Set getSourceCategories()
        {
            return sourceCategories.keySet();
        }

        public Set getSinkCategories()
        {
            return sinkCategories.keySet();
        }

        public Map getSourceCategoriesAndModes()
        {
            return sourceCategories;
        }

        public Map getSinkCategoriesAndModes()
        {
            return sinkCategories;
        }

        public void addSourceCategory(CategoryDefinition category, soot.jimple.infoflow.InfoflowConfiguration.CategoryMode mode)
        {
            sourceCategories.put(category, mode);
        }

        public void addSinkCategory(CategoryDefinition category, soot.jimple.infoflow.InfoflowConfiguration.CategoryMode mode)
        {
            sinkCategories.put(category, mode);
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * super.hashCode();
            result = 31 * result + (sinkCategories != null ? sinkCategories.hashCode() : 0);
            result = 31 * result + (sourceCategories != null ? sourceCategories.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            SourceSinkConfiguration other = (SourceSinkConfiguration)obj;
            if(!super.equals(obj))
                return false;
            if(sinkCategories == null)
            {
                if(other.sinkCategories != null)
                    return false;
            } else
            if(!sinkCategories.equals(other.sinkCategories))
                return false;
            if(sourceCategories == null)
            {
                if(other.sourceCategories != null)
                    return false;
            } else
            if(!sourceCategories.equals(other.sourceCategories))
                return false;
            return true;
        }

        private Map sourceCategories;
        private Map sinkCategories;

        public SourceSinkConfiguration()
        {
            sourceCategories = new HashMap();
            sinkCategories = new HashMap();
        }
    }

    public static class CallbackConfiguration
    {

        public void merge(CallbackConfiguration cbConfig)
        {
            enableCallbacks = cbConfig.enableCallbacks;
            callbackAnalyzer = cbConfig.callbackAnalyzer;
            filterThreadCallbacks = cbConfig.filterThreadCallbacks;
            maxCallbacksPerComponent = cbConfig.maxCallbacksPerComponent;
            callbackAnalysisTimeout = cbConfig.callbackAnalysisTimeout;
            maxCallbackAnalysisDepth = cbConfig.maxCallbackAnalysisDepth;
            serializeCallbacks = cbConfig.serializeCallbacks;
            callbacksFile = cbConfig.callbacksFile;
        }

        public void setEnableCallbacks(boolean enableCallbacks)
        {
            this.enableCallbacks = enableCallbacks;
        }

        public boolean getEnableCallbacks()
        {
            return enableCallbacks;
        }

        public void setCallbackAnalyzer(CallbackAnalyzer callbackAnalyzer)
        {
            this.callbackAnalyzer = callbackAnalyzer;
        }

        public CallbackAnalyzer getCallbackAnalyzer()
        {
            return callbackAnalyzer;
        }

        public void setFilterThreadCallbacks(boolean filterThreadCallbacks)
        {
            this.filterThreadCallbacks = filterThreadCallbacks;
        }

        public boolean getFilterThreadCallbacks()
        {
            return filterThreadCallbacks;
        }

        public int getMaxCallbacksPerComponent()
        {
            return maxCallbacksPerComponent;
        }

        public void setMaxCallbacksPerComponent(int maxCallbacksPerComponent)
        {
            this.maxCallbacksPerComponent = maxCallbacksPerComponent;
        }

        public int getCallbackAnalysisTimeout()
        {
            return callbackAnalysisTimeout;
        }

        public void setCallbackAnalysisTimeout(int callbackAnalysisTimeout)
        {
            this.callbackAnalysisTimeout = callbackAnalysisTimeout;
        }

        public int getMaxAnalysisCallbackDepth()
        {
            return maxCallbackAnalysisDepth;
        }

        public void setMaxAnalysisCallbackDepth(int maxCallbackAnalysisDepth)
        {
            this.maxCallbackAnalysisDepth = maxCallbackAnalysisDepth;
        }

        public boolean isSerializeCallbacks()
        {
            return serializeCallbacks;
        }

        public void setSerializeCallbacks(boolean serializeCallbacks)
        {
            this.serializeCallbacks = serializeCallbacks;
        }

        public String getCallbacksFile()
        {
            return callbacksFile;
        }

        public void setCallbacksFile(String callbacksFile)
        {
            this.callbacksFile = callbacksFile;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + callbackAnalysisTimeout;
            result = 31 * result + (callbackAnalyzer != null ? callbackAnalyzer.hashCode() : 0);
            result = 31 * result + (callbacksFile != null ? callbacksFile.hashCode() : 0);
            result = 31 * result + (enableCallbacks ? 1231 : '\u04D5');
            result = 31 * result + (filterThreadCallbacks ? 1231 : '\u04D5');
            result = 31 * result + maxCallbackAnalysisDepth;
            result = 31 * result + maxCallbacksPerComponent;
            result = 31 * result + (serializeCallbacks ? 1231 : '\u04D5');
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            CallbackConfiguration other = (CallbackConfiguration)obj;
            if(callbackAnalysisTimeout != other.callbackAnalysisTimeout)
                return false;
            if(callbackAnalyzer != other.callbackAnalyzer)
                return false;
            if(callbacksFile == null)
            {
                if(other.callbacksFile != null)
                    return false;
            } else
            if(!callbacksFile.equals(other.callbacksFile))
                return false;
            if(enableCallbacks != other.enableCallbacks)
                return false;
            if(filterThreadCallbacks != other.filterThreadCallbacks)
                return false;
            if(maxCallbackAnalysisDepth != other.maxCallbackAnalysisDepth)
                return false;
            if(maxCallbacksPerComponent != other.maxCallbacksPerComponent)
                return false;
            return serializeCallbacks == other.serializeCallbacks;
        }

        private boolean enableCallbacks;
        private CallbackAnalyzer callbackAnalyzer;
        private boolean filterThreadCallbacks;
        private int maxCallbacksPerComponent;
        private int callbackAnalysisTimeout;
        private int maxCallbackAnalysisDepth;
        private boolean serializeCallbacks;
        private String callbacksFile;

        public CallbackConfiguration()
        {
            enableCallbacks = true;
            callbackAnalyzer = CallbackAnalyzer.Default;
            filterThreadCallbacks = true;
            maxCallbacksPerComponent = 100;
            callbackAnalysisTimeout = 0;
            maxCallbackAnalysisDepth = -1;
            serializeCallbacks = false;
            callbacksFile = "";
        }
    }

    public static class IccConfiguration
    {

        public void merge(IccConfiguration iccConfig)
        {
            iccEnabled = iccConfig.iccEnabled;
            iccModel = iccConfig.iccModel;
            iccResultsPurify = iccConfig.iccResultsPurify;
        }

        public String getIccModel()
        {
            return iccModel;
        }

        public void setIccModel(String iccModel)
        {
            this.iccModel = iccModel;
        }

        public boolean isIccEnabled()
        {
            return iccModel != null && !iccModel.isEmpty();
        }

        public boolean isIccResultsPurifyEnabled()
        {
            return isIccEnabled() && iccResultsPurify;
        }

        public void setIccResultsPurify(boolean iccResultsPurify)
        {
            this.iccResultsPurify = iccResultsPurify;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (iccEnabled ? 1231 : '\u04D5');
            result = 31 * result + (iccModel != null ? iccModel.hashCode() : 0);
            result = 31 * result + (iccResultsPurify ? 1231 : '\u04D5');
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            IccConfiguration other = (IccConfiguration)obj;
            if(iccEnabled != other.iccEnabled)
                return false;
            if(iccModel == null)
            {
                if(other.iccModel != null)
                    return false;
            } else
            if(!iccModel.equals(other.iccModel))
                return false;
            return iccResultsPurify == other.iccResultsPurify;
        }

        private boolean iccEnabled;
        private String iccModel;
        private boolean iccResultsPurify;

        public IccConfiguration()
        {
            iccEnabled = false;
            iccModel = null;
            iccResultsPurify = true;
        }
    }

    public static class AnalysisFileConfiguration
    {

        public void merge(AnalysisFileConfiguration fileConfig)
        {
            targetAPKFile = fileConfig.targetAPKFile;
            sourceSinkFile = fileConfig.sourceSinkFile;
            androidPlatformDir = fileConfig.androidPlatformDir;
            additionalClasspath = fileConfig.additionalClasspath;
            outputFile = fileConfig.outputFile;
        }

        public boolean validate()
        {
            return targetAPKFile != null && !targetAPKFile.isEmpty() && sourceSinkFile != null && !sourceSinkFile.isEmpty() && androidPlatformDir != null && !androidPlatformDir.isEmpty();
        }

        public String getTargetAPKFile()
        {
            return targetAPKFile;
        }

        public void setTargetAPKFile(String targetAPKFile)
        {
            this.targetAPKFile = targetAPKFile;
        }

        public String getAndroidPlatformDir()
        {
            return androidPlatformDir;
        }

        public void setAndroidPlatformDir(String androidPlatformDir)
        {
            this.androidPlatformDir = androidPlatformDir;
        }

        public String getSourceSinkFile()
        {
            return sourceSinkFile;
        }

        public void setSourceSinkFile(String sourceSinkFile)
        {
            this.sourceSinkFile = sourceSinkFile;
        }

        public String getAdditionalClasspath()
        {
            return additionalClasspath;
        }

        public void setAdditionalClasspath(String additionalClasspath)
        {
            this.additionalClasspath = additionalClasspath;
        }

        public String getOutputFile()
        {
            return outputFile;
        }

        public void setOutputFile(String outputFile)
        {
            this.outputFile = outputFile;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (additionalClasspath != null ? additionalClasspath.hashCode() : 0);
            result = 31 * result + (androidPlatformDir != null ? androidPlatformDir.hashCode() : 0);
            result = 31 * result + (outputFile != null ? outputFile.hashCode() : 0);
            result = 31 * result + (sourceSinkFile != null ? sourceSinkFile.hashCode() : 0);
            result = 31 * result + (targetAPKFile != null ? targetAPKFile.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            AnalysisFileConfiguration other = (AnalysisFileConfiguration)obj;
            if(additionalClasspath == null)
            {
                if(other.additionalClasspath != null)
                    return false;
            } else
            if(!additionalClasspath.equals(other.additionalClasspath))
                return false;
            if(androidPlatformDir == null)
            {
                if(other.androidPlatformDir != null)
                    return false;
            } else
            if(!androidPlatformDir.equals(other.androidPlatformDir))
                return false;
            if(outputFile == null)
            {
                if(other.outputFile != null)
                    return false;
            } else
            if(!outputFile.equals(other.outputFile))
                return false;
            if(sourceSinkFile == null)
            {
                if(other.sourceSinkFile != null)
                    return false;
            } else
            if(!sourceSinkFile.equals(other.sourceSinkFile))
                return false;
            if(targetAPKFile == null)
            {
                if(other.targetAPKFile != null)
                    return false;
            } else
            if(!targetAPKFile.equals(other.targetAPKFile))
                return false;
            return true;
        }

        private String targetAPKFile;
        private String sourceSinkFile;
        private String androidPlatformDir;
        private String additionalClasspath;
        private String outputFile;

        public AnalysisFileConfiguration()
        {
            targetAPKFile = "";
            sourceSinkFile = "";
            androidPlatformDir = "";
            additionalClasspath = "";
            outputFile = "";
        }
    }


    public InfoflowAndroidConfiguration()
    {
        oneComponentAtATime = false;
        mergeDexFiles = false;
        setEnableArraySizeTainting(false);
        setInspectSources(false);
        setInspectSinks(false);
        setIgnoreFlowsInSystemPackages(true);
        setExcludeSootLibraryClasses(true);
    }

    public void merge(InfoflowConfiguration config)
    {
        super.merge(config);
        if(config instanceof InfoflowAndroidConfiguration)
        {
            InfoflowAndroidConfiguration androidConfig = (InfoflowAndroidConfiguration)config;
            oneComponentAtATime = androidConfig.oneComponentAtATime;
            callbackConfig.merge(androidConfig.callbackConfig);
            sourceSinkConfig.merge(androidConfig.sourceSinkConfig);
            iccConfig.merge(androidConfig.iccConfig);
            analysisFileConfig.merge(androidConfig.analysisFileConfig);
            mergeDexFiles = androidConfig.mergeDexFiles;
            InfoflowAndroidConfiguration _tmp = this;
            InfoflowAndroidConfiguration _tmp1 = androidConfig;
            createActivityEntryMethods = createActivityEntryMethods;
        }
    }

    public CallbackConfiguration getCallbackConfig()
    {
        return callbackConfig;
    }

    public SourceSinkConfiguration getSourceSinkConfig()
    {
        return sourceSinkConfig;
    }

    public IccConfiguration getIccConfig()
    {
        return iccConfig;
    }

    public AnalysisFileConfiguration getAnalysisFileConfig()
    {
        return analysisFileConfig;
    }

    public void setOneComponentAtATime(boolean oneComponentAtATime)
    {
        this.oneComponentAtATime = oneComponentAtATime;
    }

    public boolean getOneComponentAtATime()
    {
        return oneComponentAtATime;
    }

    public boolean getMergeDexFiles()
    {
        return mergeDexFiles;
    }

    public void setMergeDexFiles(boolean mergeDexFiles)
    {
        this.mergeDexFiles = mergeDexFiles;
    }

    public static boolean getCreateActivityEntryMethods()
    {
        return createActivityEntryMethods;
    }

    public static void setCreateActivityEntryMethods(boolean createActivityEntryMethods)
    {
        createActivityEntryMethods = createActivityEntryMethods;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (analysisFileConfig != null ? analysisFileConfig.hashCode() : 0);
        result = 31 * result + (callbackConfig != null ? callbackConfig.hashCode() : 0);
        result = 31 * result + (iccConfig != null ? iccConfig.hashCode() : 0);
        result = 31 * result + (mergeDexFiles ? 1231 : '\u04D5');
        result = 31 * result + (oneComponentAtATime ? 1231 : '\u04D5');
        result = 31 * result + (sourceSinkConfig != null ? sourceSinkConfig.hashCode() : 0);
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
        InfoflowAndroidConfiguration other = (InfoflowAndroidConfiguration)obj;
        if(analysisFileConfig == null)
        {
            if(other.analysisFileConfig != null)
                return false;
        } else
        if(!analysisFileConfig.equals(other.analysisFileConfig))
            return false;
        if(callbackConfig == null)
        {
            if(other.callbackConfig != null)
                return false;
        } else
        if(!callbackConfig.equals(other.callbackConfig))
            return false;
        if(iccConfig == null)
        {
            if(other.iccConfig != null)
                return false;
        } else
        if(!iccConfig.equals(other.iccConfig))
            return false;
        if(mergeDexFiles != other.mergeDexFiles)
            return false;
        if(oneComponentAtATime != other.oneComponentAtATime)
            return false;
        if(sourceSinkConfig == null)
        {
            if(other.sourceSinkConfig != null)
                return false;
        } else
        if(!sourceSinkConfig.equals(other.sourceSinkConfig))
            return false;
        return true;
    }

    public volatile soot.jimple.infoflow.InfoflowConfiguration.SourceSinkConfiguration getSourceSinkConfig()
    {
        return getSourceSinkConfig();
    }

    private boolean oneComponentAtATime;
    private final CallbackConfiguration callbackConfig = new CallbackConfiguration();
    private final SourceSinkConfiguration sourceSinkConfig = new SourceSinkConfiguration();
    private final IccConfiguration iccConfig = new IccConfiguration();
    private final AnalysisFileConfiguration analysisFileConfig = new AnalysisFileConfiguration();
    private boolean mergeDexFiles;
    private static boolean createActivityEntryMethods = true;

}
