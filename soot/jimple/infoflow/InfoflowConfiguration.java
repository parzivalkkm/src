// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowConfiguration.java

package soot.jimple.infoflow;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InfoflowConfiguration
{
    public static class AccessPathConfiguration
    {

        public void merge(AccessPathConfiguration config)
        {
            accessPathLength = config.accessPathLength;
            useRecursiveAccessPaths = config.useRecursiveAccessPaths;
            useThisChainReduction = config.useThisChainReduction;
            useSameFieldReduction = config.useSameFieldReduction;
        }

        public int getAccessPathLength()
        {
            return accessPathLength;
        }

        public void setAccessPathLength(int accessPathLength)
        {
            this.accessPathLength = accessPathLength;
        }

        public boolean getUseRecursiveAccessPaths()
        {
            return useRecursiveAccessPaths;
        }

        public void setUseRecursiveAccessPaths(boolean useRecursiveAccessPaths)
        {
            this.useRecursiveAccessPaths = useRecursiveAccessPaths;
        }

        public boolean getUseThisChainReduction()
        {
            return useThisChainReduction;
        }

        public void setUseThisChainReduction(boolean useThisChainReduction)
        {
            this.useThisChainReduction = useThisChainReduction;
        }

        public boolean getUseSameFieldReduction()
        {
            return useSameFieldReduction;
        }

        public void setUseSameFieldReduction(boolean useSameFieldReduction)
        {
            this.useSameFieldReduction = useSameFieldReduction;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + accessPathLength;
            result = 31 * result + (useRecursiveAccessPaths ? 1231 : '\u04D5');
            result = 31 * result + (useSameFieldReduction ? 1231 : '\u04D5');
            result = 31 * result + (useThisChainReduction ? 1231 : '\u04D5');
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
            AccessPathConfiguration other = (AccessPathConfiguration)obj;
            if(accessPathLength != other.accessPathLength)
                return false;
            if(useRecursiveAccessPaths != other.useRecursiveAccessPaths)
                return false;
            if(useSameFieldReduction != other.useSameFieldReduction)
                return false;
            return useThisChainReduction == other.useThisChainReduction;
        }

        private int accessPathLength;
        private boolean useRecursiveAccessPaths;
        private boolean useThisChainReduction;
        private boolean useSameFieldReduction;


        public AccessPathConfiguration()
        {
            accessPathLength = 5;
            useRecursiveAccessPaths = true;
            useThisChainReduction = true;
            useSameFieldReduction = true;
        }
    }

    public static class SolverConfiguration
    {

        public void merge(SolverConfiguration solverConfig)
        {
            dataFlowSolver = solverConfig.dataFlowSolver;
            maxJoinPointAbstractions = solverConfig.maxJoinPointAbstractions;
            maxCalleesPerCallSite = solverConfig.maxCalleesPerCallSite;
            maxAbstractionPathLength = solverConfig.maxAbstractionPathLength;
        }

        public DataFlowSolver getDataFlowSolver()
        {
            return dataFlowSolver;
        }

        public void setDataFlowSolver(DataFlowSolver solver)
        {
            dataFlowSolver = solver;
        }

        public int getMaxJoinPointAbstractions()
        {
            return maxJoinPointAbstractions;
        }

        public void setMaxJoinPointAbstractions(int maxJoinPointAbstractions)
        {
            this.maxJoinPointAbstractions = maxJoinPointAbstractions;
        }

        public int getMaxCalleesPerCallSite()
        {
            return maxCalleesPerCallSite;
        }

        public void setMaxCalleesPerCallSite(int maxCalleesPerCallSite)
        {
            this.maxCalleesPerCallSite = maxCalleesPerCallSite;
        }

        public void setSingleJoinPointAbstraction(boolean singleJointAbstraction)
        {
            maxJoinPointAbstractions = singleJointAbstraction ? 1 : 10;
        }

        public int getMaxAbstractionPathLength()
        {
            return maxAbstractionPathLength;
        }

        public void setMaxAbstractionPathLength(int maxAbstractionPathLength)
        {
            this.maxAbstractionPathLength = maxAbstractionPathLength;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (dataFlowSolver != null ? dataFlowSolver.hashCode() : 0);
            result = 31 * result + maxCalleesPerCallSite;
            result = 31 * result + maxJoinPointAbstractions;
            result = 31 * result + maxAbstractionPathLength;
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
            SolverConfiguration other = (SolverConfiguration)obj;
            if(dataFlowSolver != other.dataFlowSolver)
                return false;
            if(maxCalleesPerCallSite != other.maxCalleesPerCallSite)
                return false;
            if(maxJoinPointAbstractions != other.maxJoinPointAbstractions)
                return false;
            return maxAbstractionPathLength == other.maxAbstractionPathLength;
        }

        private DataFlowSolver dataFlowSolver;
        private int maxJoinPointAbstractions;
        private int maxCalleesPerCallSite;
        private int maxAbstractionPathLength;

        public SolverConfiguration()
        {
            dataFlowSolver = DataFlowSolver.ContextFlowSensitive;
            maxJoinPointAbstractions = 10;
            maxCalleesPerCallSite = 75;
            maxAbstractionPathLength = 100;
        }
    }

    public static class OutputConfiguration
    {

        public void merge(OutputConfiguration outputConfig)
        {
            noPassedValues = outputConfig.noPassedValues;
            noCallGraphFraction = outputConfig.noCallGraphFraction;
            maxCallersInOutputFile = outputConfig.maxCallersInOutputFile;
            resultSerializationTimeout = outputConfig.resultSerializationTimeout;
        }

        public boolean getNoPassedValues()
        {
            return noPassedValues;
        }

        public void setNoCallGraphFraction(boolean noCallGraphFraction)
        {
            this.noCallGraphFraction = noCallGraphFraction;
        }

        public boolean getNoCallGraphFraction()
        {
            return noCallGraphFraction;
        }

        public void setMaxCallersInOutputFile(int maxCallers)
        {
            maxCallersInOutputFile = maxCallers;
        }

        public int getMaxCallersInOutputFile()
        {
            return maxCallersInOutputFile;
        }

        public void setResultSerializationTimeout(long timeout)
        {
            resultSerializationTimeout = timeout;
        }

        public long getResultSerializationTimeout()
        {
            return resultSerializationTimeout;
        }

        public void setNoPassedValues(boolean noPassedValues)
        {
            this.noPassedValues = noPassedValues;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + maxCallersInOutputFile;
            result = 31 * result + (noCallGraphFraction ? 1231 : '\u04D5');
            result = 31 * result + (noPassedValues ? 1231 : '\u04D5');
            result = 31 * result + (int)(resultSerializationTimeout ^ resultSerializationTimeout >>> 32);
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
            OutputConfiguration other = (OutputConfiguration)obj;
            if(maxCallersInOutputFile != other.maxCallersInOutputFile)
                return false;
            if(noCallGraphFraction != other.noCallGraphFraction)
                return false;
            if(noPassedValues != other.noPassedValues)
                return false;
            return resultSerializationTimeout == other.resultSerializationTimeout;
        }

        private boolean noPassedValues;
        private boolean noCallGraphFraction;
        private int maxCallersInOutputFile;
        private long resultSerializationTimeout;

        public OutputConfiguration()
        {
            noPassedValues = false;
            noCallGraphFraction = false;
            maxCallersInOutputFile = 5;
            resultSerializationTimeout = 0L;
        }
    }

    public static class PathConfiguration
    {

        public void merge(PathConfiguration pathConfig)
        {
            sequentialPathProcessing = pathConfig.sequentialPathProcessing;
            pathReconstructionMode = pathConfig.pathReconstructionMode;
            pathBuildingAlgorithm = pathConfig.pathBuildingAlgorithm;
            maxCallStackSize = pathConfig.maxCallStackSize;
            maxPathLength = pathConfig.maxPathLength;
            maxPathsPerAbstraction = pathConfig.maxPathsPerAbstraction;
            pathReconstructionTimeout = pathConfig.pathReconstructionTimeout;
            pathReconstructionBatchSize = pathConfig.pathReconstructionBatchSize;
        }

        public boolean getSequentialPathProcessing()
        {
            return sequentialPathProcessing;
        }

        public void setSequentialPathProcessing(boolean sequentialPathProcessing)
        {
            this.sequentialPathProcessing = sequentialPathProcessing;
        }

        public PathReconstructionMode getPathReconstructionMode()
        {
            return pathReconstructionMode;
        }

        public void setPathReconstructionMode(PathReconstructionMode pathReconstructionMode)
        {
            this.pathReconstructionMode = pathReconstructionMode;
        }

        public PathBuildingAlgorithm getPathBuildingAlgorithm()
        {
            return pathBuildingAlgorithm;
        }

        public void setPathBuildingAlgorithm(PathBuildingAlgorithm pathBuildingAlgorithm)
        {
            this.pathBuildingAlgorithm = pathBuildingAlgorithm;
        }

        public void setMaxCallStackSize(int maxCallStackSize)
        {
            this.maxCallStackSize = maxCallStackSize;
        }

        public int getMaxCallStackSize()
        {
            return maxCallStackSize;
        }

        public int getMaxPathLength()
        {
            return maxPathLength;
        }

        public void setMaxPathLength(int maxPathLength)
        {
            this.maxPathLength = maxPathLength;
        }

        public int getMaxPathsPerAbstraction()
        {
            return maxPathsPerAbstraction;
        }

        public void setMaxPathsPerAbstraction(int maxPathsPerAbstraction)
        {
            this.maxPathsPerAbstraction = maxPathsPerAbstraction;
        }

        public long getPathReconstructionTimeout()
        {
            return pathReconstructionTimeout;
        }

        public void setPathReconstructionTimeout(long timeout)
        {
            pathReconstructionTimeout = timeout;
        }

        public int getPathReconstructionBatchSize()
        {
            return pathReconstructionBatchSize;
        }

        public void setPathReconstructionBatchSize(int pathReconstructionBatchSize)
        {
            this.pathReconstructionBatchSize = pathReconstructionBatchSize;
        }

        public boolean mustKeepStatements()
        {
            return pathReconstructionMode.reconstructPaths() || pathBuildingAlgorithm == PathBuildingAlgorithm.ContextSensitive;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + maxCallStackSize;
            result = 31 * result + maxPathLength;
            result = 31 * result + maxPathsPerAbstraction;
            result = 31 * result + (pathBuildingAlgorithm != null ? pathBuildingAlgorithm.hashCode() : 0);
            result = 31 * result + pathReconstructionBatchSize;
            result = 31 * result + (pathReconstructionMode != null ? pathReconstructionMode.hashCode() : 0);
            result = 31 * result + (int)(pathReconstructionTimeout ^ pathReconstructionTimeout >>> 32);
            result = 31 * result + (sequentialPathProcessing ? 1231 : '\u04D5');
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
            PathConfiguration other = (PathConfiguration)obj;
            if(maxCallStackSize != other.maxCallStackSize)
                return false;
            if(maxPathLength != other.maxPathLength)
                return false;
            if(maxPathsPerAbstraction != other.maxPathsPerAbstraction)
                return false;
            if(pathBuildingAlgorithm != other.pathBuildingAlgorithm)
                return false;
            if(pathReconstructionBatchSize != other.pathReconstructionBatchSize)
                return false;
            if(pathReconstructionMode != other.pathReconstructionMode)
                return false;
            if(pathReconstructionTimeout != other.pathReconstructionTimeout)
                return false;
            return sequentialPathProcessing == other.sequentialPathProcessing;
        }

        private boolean sequentialPathProcessing;
        private PathReconstructionMode pathReconstructionMode;
        private PathBuildingAlgorithm pathBuildingAlgorithm;
        private int maxCallStackSize;
        private int maxPathLength;
        private int maxPathsPerAbstraction;
        private long pathReconstructionTimeout;
        private int pathReconstructionBatchSize;

        public PathConfiguration()
        {
            sequentialPathProcessing = false;
            pathReconstructionMode = PathReconstructionMode.NoPaths;
            pathBuildingAlgorithm = PathBuildingAlgorithm.ContextSensitive;
            maxCallStackSize = 30;
            maxPathLength = 75;
            maxPathsPerAbstraction = 15;
            pathReconstructionTimeout = 0L;
            pathReconstructionBatchSize = 5;
        }
    }

    public static class SourceSinkConfiguration
    {

        public void merge(SourceSinkConfiguration ssConfig)
        {
            callbackSourceMode = ssConfig.callbackSourceMode;
            enableLifecycleSources = ssConfig.enableLifecycleSources;
            layoutMatchingMode = ssConfig.layoutMatchingMode;
            sourceFilterMode = ssConfig.sourceFilterMode;
            sinkFilterMode = ssConfig.sinkFilterMode;
        }

        public void setSourceFilterMode(SourceSinkFilterMode sourceFilterMode)
        {
            this.sourceFilterMode = sourceFilterMode;
        }

        public SourceSinkFilterMode getSinkFilterMode()
        {
            return sinkFilterMode;
        }

        public void setSinkFilterMode(SourceSinkFilterMode sinkFilterMode)
        {
            this.sinkFilterMode = sinkFilterMode;
        }

        public void setCallbackSourceMode(CallbackSourceMode callbackSourceMode)
        {
            this.callbackSourceMode = callbackSourceMode;
        }

        public CallbackSourceMode getCallbackSourceMode()
        {
            return callbackSourceMode;
        }

        public void setEnableLifecycleSources(boolean enableLifecycleSources)
        {
            this.enableLifecycleSources = enableLifecycleSources;
        }

        public boolean getEnableLifecycleSources()
        {
            return enableLifecycleSources;
        }

        public void setLayoutMatchingMode(LayoutMatchingMode mode)
        {
            layoutMatchingMode = mode;
        }

        public LayoutMatchingMode getLayoutMatchingMode()
        {
            return layoutMatchingMode;
        }

        public SourceSinkFilterMode getSourceFilterMode()
        {
            return sourceFilterMode;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (callbackSourceMode != null ? callbackSourceMode.hashCode() : 0);
            result = 31 * result + (enableLifecycleSources ? 1231 : '\u04D5');
            result = 31 * result + (layoutMatchingMode != null ? layoutMatchingMode.hashCode() : 0);
            result = 31 * result + (sinkFilterMode != null ? sinkFilterMode.hashCode() : 0);
            result = 31 * result + (sourceFilterMode != null ? sourceFilterMode.hashCode() : 0);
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
            if(callbackSourceMode != other.callbackSourceMode)
                return false;
            if(enableLifecycleSources != other.enableLifecycleSources)
                return false;
            if(layoutMatchingMode != other.layoutMatchingMode)
                return false;
            if(sinkFilterMode != other.sinkFilterMode)
                return false;
            return sourceFilterMode == other.sourceFilterMode;
        }

        private CallbackSourceMode callbackSourceMode;
        private boolean enableLifecycleSources;
        private LayoutMatchingMode layoutMatchingMode;
        private SourceSinkFilterMode sourceFilterMode;
        private SourceSinkFilterMode sinkFilterMode;

        public SourceSinkConfiguration()
        {
            callbackSourceMode = CallbackSourceMode.SourceListOnly;
            enableLifecycleSources = false;
            layoutMatchingMode = LayoutMatchingMode.MatchSensitiveOnly;
            sourceFilterMode = SourceSinkFilterMode.UseAllButExcluded;
            sinkFilterMode = SourceSinkFilterMode.UseAllButExcluded;
        }
    }

    public static final class LayoutMatchingMode extends Enum
    {

        public static LayoutMatchingMode[] values()
        {
            return (LayoutMatchingMode[])$VALUES.clone();
        }

        public static LayoutMatchingMode valueOf(String name)
        {
            return (LayoutMatchingMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$LayoutMatchingMode, name);
        }

        public static final LayoutMatchingMode NoMatch;
        public static final LayoutMatchingMode MatchAll;
        public static final LayoutMatchingMode MatchSensitiveOnly;
        private static final LayoutMatchingMode $VALUES[];

        static 
        {
            NoMatch = new LayoutMatchingMode("NoMatch", 0);
            MatchAll = new LayoutMatchingMode("MatchAll", 1);
            MatchSensitiveOnly = new LayoutMatchingMode("MatchSensitiveOnly", 2);
            $VALUES = (new LayoutMatchingMode[] {
                NoMatch, MatchAll, MatchSensitiveOnly
            });
        }

        private LayoutMatchingMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class CallbackSourceMode extends Enum
    {

        public static CallbackSourceMode[] values()
        {
            return (CallbackSourceMode[])$VALUES.clone();
        }

        public static CallbackSourceMode valueOf(String name)
        {
            return (CallbackSourceMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$CallbackSourceMode, name);
        }

        public static final CallbackSourceMode NoParametersAsSources;
        public static final CallbackSourceMode AllParametersAsSources;
        public static final CallbackSourceMode SourceListOnly;
        private static final CallbackSourceMode $VALUES[];

        static 
        {
            NoParametersAsSources = new CallbackSourceMode("NoParametersAsSources", 0);
            AllParametersAsSources = new CallbackSourceMode("AllParametersAsSources", 1);
            SourceListOnly = new CallbackSourceMode("SourceListOnly", 2);
            $VALUES = (new CallbackSourceMode[] {
                NoParametersAsSources, AllParametersAsSources, SourceListOnly
            });
        }

        private CallbackSourceMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class CategoryMode extends Enum
    {

        public static CategoryMode[] values()
        {
            return (CategoryMode[])$VALUES.clone();
        }

        public static CategoryMode valueOf(String name)
        {
            return (CategoryMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$CategoryMode, name);
        }

        public static final CategoryMode Include;
        public static final CategoryMode Exclude;
        private static final CategoryMode $VALUES[];

        static 
        {
            Include = new CategoryMode("Include", 0);
            Exclude = new CategoryMode("Exclude", 1);
            $VALUES = (new CategoryMode[] {
                Include, Exclude
            });
        }

        private CategoryMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class SourceSinkFilterMode extends Enum
    {

        public static SourceSinkFilterMode[] values()
        {
            return (SourceSinkFilterMode[])$VALUES.clone();
        }

        public static SourceSinkFilterMode valueOf(String name)
        {
            return (SourceSinkFilterMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$SourceSinkFilterMode, name);
        }

        public static final SourceSinkFilterMode UseAllButExcluded;
        public static final SourceSinkFilterMode UseOnlyIncluded;
        private static final SourceSinkFilterMode $VALUES[];

        static 
        {
            UseAllButExcluded = new SourceSinkFilterMode("UseAllButExcluded", 0);
            UseOnlyIncluded = new SourceSinkFilterMode("UseOnlyIncluded", 1);
            $VALUES = (new SourceSinkFilterMode[] {
                UseAllButExcluded, UseOnlyIncluded
            });
        }

        private SourceSinkFilterMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class StaticFieldTrackingMode extends Enum
    {

        public static StaticFieldTrackingMode[] values()
        {
            return (StaticFieldTrackingMode[])$VALUES.clone();
        }

        public static StaticFieldTrackingMode valueOf(String name)
        {
            return (StaticFieldTrackingMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$StaticFieldTrackingMode, name);
        }

        public static final StaticFieldTrackingMode ContextFlowSensitive;
        public static final StaticFieldTrackingMode ContextFlowInsensitive;
        public static final StaticFieldTrackingMode None;
        private static final StaticFieldTrackingMode $VALUES[];

        static 
        {
            ContextFlowSensitive = new StaticFieldTrackingMode("ContextFlowSensitive", 0);
            ContextFlowInsensitive = new StaticFieldTrackingMode("ContextFlowInsensitive", 1);
            None = new StaticFieldTrackingMode("None", 2);
            $VALUES = (new StaticFieldTrackingMode[] {
                ContextFlowSensitive, ContextFlowInsensitive, None
            });
        }

        private StaticFieldTrackingMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class PathBuildingAlgorithm extends Enum
    {

        public static PathBuildingAlgorithm[] values()
        {
            return (PathBuildingAlgorithm[])$VALUES.clone();
        }

        public static PathBuildingAlgorithm valueOf(String name)
        {
            return (PathBuildingAlgorithm)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$PathBuildingAlgorithm, name);
        }

        public static final PathBuildingAlgorithm Recursive;
        public static final PathBuildingAlgorithm ContextSensitive;
        public static final PathBuildingAlgorithm ContextInsensitive;
        public static final PathBuildingAlgorithm ContextInsensitiveSourceFinder;
        public static final PathBuildingAlgorithm None;
        private static final PathBuildingAlgorithm $VALUES[];

        static 
        {
            Recursive = new PathBuildingAlgorithm("Recursive", 0);
            ContextSensitive = new PathBuildingAlgorithm("ContextSensitive", 1);
            ContextInsensitive = new PathBuildingAlgorithm("ContextInsensitive", 2);
            ContextInsensitiveSourceFinder = new PathBuildingAlgorithm("ContextInsensitiveSourceFinder", 3);
            None = new PathBuildingAlgorithm("None", 4);
            $VALUES = (new PathBuildingAlgorithm[] {
                Recursive, ContextSensitive, ContextInsensitive, ContextInsensitiveSourceFinder, None
            });
        }

        private PathBuildingAlgorithm(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class PathReconstructionMode extends Enum
    {

        public static PathReconstructionMode[] values()
        {
            return (PathReconstructionMode[])$VALUES.clone();
        }

        public static PathReconstructionMode valueOf(String name)
        {
            return (PathReconstructionMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$PathReconstructionMode, name);
        }

        public boolean reconstructPaths()
        {
            return this != NoPaths;
        }

        public static final PathReconstructionMode NoPaths;
        public static final PathReconstructionMode Fast;
        public static final PathReconstructionMode Precise;
        private static final PathReconstructionMode $VALUES[];

        static 
        {
            NoPaths = new PathReconstructionMode("NoPaths", 0);
            Fast = new PathReconstructionMode("Fast", 1);
            Precise = new PathReconstructionMode("Precise", 2);
            $VALUES = (new PathReconstructionMode[] {
                NoPaths, Fast, Precise
            });
        }

        private PathReconstructionMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class ImplicitFlowMode extends Enum
    {

        public static ImplicitFlowMode[] values()
        {
            return (ImplicitFlowMode[])$VALUES.clone();
        }

        public static ImplicitFlowMode valueOf(String name)
        {
            return (ImplicitFlowMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$ImplicitFlowMode, name);
        }

        public boolean trackArrayAccesses()
        {
            return this == AllImplicitFlows || this == ArrayAccesses;
        }

        public boolean trackControlFlowDependencies()
        {
            return this == AllImplicitFlows;
        }

        public static final ImplicitFlowMode NoImplicitFlows;
        public static final ImplicitFlowMode ArrayAccesses;
        public static final ImplicitFlowMode AllImplicitFlows;
        private static final ImplicitFlowMode $VALUES[];

        static 
        {
            NoImplicitFlows = new ImplicitFlowMode("NoImplicitFlows", 0);
            ArrayAccesses = new ImplicitFlowMode("ArrayAccesses", 1);
            AllImplicitFlows = new ImplicitFlowMode("AllImplicitFlows", 2);
            $VALUES = (new ImplicitFlowMode[] {
                NoImplicitFlows, ArrayAccesses, AllImplicitFlows
            });
        }

        private ImplicitFlowMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class DataFlowSolver extends Enum
    {

        public static DataFlowSolver[] values()
        {
            return (DataFlowSolver[])$VALUES.clone();
        }

        public static DataFlowSolver valueOf(String name)
        {
            return (DataFlowSolver)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$DataFlowSolver, name);
        }

        public static final DataFlowSolver ContextFlowSensitive;
        public static final DataFlowSolver FlowInsensitive;
        public static final DataFlowSolver GarbageCollecting;
        private static final DataFlowSolver $VALUES[];

        static 
        {
            ContextFlowSensitive = new DataFlowSolver("ContextFlowSensitive", 0);
            FlowInsensitive = new DataFlowSolver("FlowInsensitive", 1);
            GarbageCollecting = new DataFlowSolver("GarbageCollecting", 2);
            $VALUES = (new DataFlowSolver[] {
                ContextFlowSensitive, FlowInsensitive, GarbageCollecting
            });
        }

        private DataFlowSolver(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class CodeEliminationMode extends Enum
    {

        public static CodeEliminationMode[] values()
        {
            return (CodeEliminationMode[])$VALUES.clone();
        }

        public static CodeEliminationMode valueOf(String name)
        {
            return (CodeEliminationMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$CodeEliminationMode, name);
        }

        public static final CodeEliminationMode NoCodeElimination;
        public static final CodeEliminationMode PropagateConstants;
        public static final CodeEliminationMode RemoveSideEffectFreeCode;
        private static final CodeEliminationMode $VALUES[];

        static 
        {
            NoCodeElimination = new CodeEliminationMode("NoCodeElimination", 0);
            PropagateConstants = new CodeEliminationMode("PropagateConstants", 1);
            RemoveSideEffectFreeCode = new CodeEliminationMode("RemoveSideEffectFreeCode", 2);
            $VALUES = (new CodeEliminationMode[] {
                NoCodeElimination, PropagateConstants, RemoveSideEffectFreeCode
            });
        }

        private CodeEliminationMode(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class AliasingAlgorithm extends Enum
    {

        public static AliasingAlgorithm[] values()
        {
            return (AliasingAlgorithm[])$VALUES.clone();
        }

        public static AliasingAlgorithm valueOf(String name)
        {
            return (AliasingAlgorithm)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$AliasingAlgorithm, name);
        }

        public static final AliasingAlgorithm FlowSensitive;
        public static final AliasingAlgorithm PtsBased;
        public static final AliasingAlgorithm None;
        public static final AliasingAlgorithm Lazy;
        private static final AliasingAlgorithm $VALUES[];

        static 
        {
            FlowSensitive = new AliasingAlgorithm("FlowSensitive", 0);
            PtsBased = new AliasingAlgorithm("PtsBased", 1);
            None = new AliasingAlgorithm("None", 2);
            Lazy = new AliasingAlgorithm("Lazy", 3);
            $VALUES = (new AliasingAlgorithm[] {
                FlowSensitive, PtsBased, None, Lazy
            });
        }

        private AliasingAlgorithm(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class CallgraphAlgorithm extends Enum
    {

        public static CallgraphAlgorithm[] values()
        {
            return (CallgraphAlgorithm[])$VALUES.clone();
        }

        public static CallgraphAlgorithm valueOf(String name)
        {
            return (CallgraphAlgorithm)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$CallgraphAlgorithm, name);
        }

        public static final CallgraphAlgorithm AutomaticSelection;
        public static final CallgraphAlgorithm CHA;
        public static final CallgraphAlgorithm VTA;
        public static final CallgraphAlgorithm RTA;
        public static final CallgraphAlgorithm SPARK;
        public static final CallgraphAlgorithm GEOM;
        public static final CallgraphAlgorithm OnDemand;
        private static final CallgraphAlgorithm $VALUES[];

        static 
        {
            AutomaticSelection = new CallgraphAlgorithm("AutomaticSelection", 0);
            CHA = new CallgraphAlgorithm("CHA", 1);
            VTA = new CallgraphAlgorithm("VTA", 2);
            RTA = new CallgraphAlgorithm("RTA", 3);
            SPARK = new CallgraphAlgorithm("SPARK", 4);
            GEOM = new CallgraphAlgorithm("GEOM", 5);
            OnDemand = new CallgraphAlgorithm("OnDemand", 6);
            $VALUES = (new CallgraphAlgorithm[] {
                AutomaticSelection, CHA, VTA, RTA, SPARK, GEOM, OnDemand
            });
        }

        private CallgraphAlgorithm(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class SootIntegrationMode extends Enum
    {

        public static SootIntegrationMode[] values()
        {
            return (SootIntegrationMode[])$VALUES.clone();
        }

        public static SootIntegrationMode valueOf(String name)
        {
            return (SootIntegrationMode)Enum.valueOf(soot/jimple/infoflow/InfoflowConfiguration$SootIntegrationMode, name);
        }

        public boolean needsToBuildCallgraph()
        {
            return this == CreateNewInstance || this == UseExistingInstance;
        }

        public boolean needsToInitializeSoot()
        {
            return this == CreateNewInstance;
        }

        public static final SootIntegrationMode CreateNewInstance;
        public static final SootIntegrationMode UseExistingInstance;
        public static final SootIntegrationMode UseExistingCallgraph;
        private static final SootIntegrationMode $VALUES[];

        static 
        {
            CreateNewInstance = new SootIntegrationMode("CreateNewInstance", 0);
            UseExistingInstance = new SootIntegrationMode("UseExistingInstance", 1);
            UseExistingCallgraph = new SootIntegrationMode("UseExistingCallgraph", 2);
            $VALUES = (new SootIntegrationMode[] {
                CreateNewInstance, UseExistingInstance, UseExistingCallgraph
            });
        }

        private SootIntegrationMode(String s, int i)
        {
            super(s, i);
        }
    }


    public InfoflowConfiguration()
    {
        stopAfterFirstKFlows = 0;
        implicitFlowMode = ImplicitFlowMode.NoImplicitFlows;
        enableExceptions = true;
        enableArrays = true;
        enableArraySizeTainting = true;
        flowSensitiveAliasing = true;
        enableTypeChecking = true;
        ignoreFlowsInSystemPackages = false;
        excludeSootLibraryClasses = false;
        maxThreadNum = -1;
        writeOutputFiles = false;
        logSourcesAndSinks = false;
        enableReflection = false;
        enableLineNumbers = false;
        enableOriginalNames = false;
        inspectSources = false;
        inspectSinks = false;
        pathConfiguration = new PathConfiguration();
        outputConfiguration = new OutputConfiguration();
        solverConfiguration = new SolverConfiguration();
        accessPathConfiguration = new AccessPathConfiguration();
        callgraphAlgorithm = CallgraphAlgorithm.AutomaticSelection;
        aliasingAlgorithm = AliasingAlgorithm.FlowSensitive;
        codeEliminationMode = CodeEliminationMode.PropagateConstants;
        staticFieldTrackingMode = StaticFieldTrackingMode.ContextFlowSensitive;
        sootIntegrationMode = SootIntegrationMode.CreateNewInstance;
        taintAnalysisEnabled = true;
        incrementalResultReporting = false;
        dataFlowTimeout = 0L;
        memoryThreshold = 0.90000000000000002D;
        oneSourceAtATime = false;
    }

    public void merge(InfoflowConfiguration config)
    {
        stopAfterFirstKFlows = config.stopAfterFirstKFlows;
        implicitFlowMode = config.implicitFlowMode;
        enableExceptions = config.enableExceptions;
        enableArrays = config.enableArrays;
        enableArraySizeTainting = config.enableArraySizeTainting;
        flowSensitiveAliasing = config.flowSensitiveAliasing;
        enableTypeChecking = config.enableTypeChecking;
        ignoreFlowsInSystemPackages = config.ignoreFlowsInSystemPackages;
        excludeSootLibraryClasses = config.excludeSootLibraryClasses;
        maxThreadNum = config.maxThreadNum;
        writeOutputFiles = config.writeOutputFiles;
        logSourcesAndSinks = config.logSourcesAndSinks;
        enableReflection = config.enableReflection;
        enableLineNumbers = config.enableLineNumbers;
        enableOriginalNames = config.enableOriginalNames;
        pathConfiguration.merge(config.pathConfiguration);
        outputConfiguration.merge(config.outputConfiguration);
        solverConfiguration.merge(config.solverConfiguration);
        accessPathConfiguration.merge(config.accessPathConfiguration);
        callgraphAlgorithm = config.callgraphAlgorithm;
        aliasingAlgorithm = config.aliasingAlgorithm;
        codeEliminationMode = config.codeEliminationMode;
        staticFieldTrackingMode = config.staticFieldTrackingMode;
        sootIntegrationMode = config.sootIntegrationMode;
        inspectSources = config.inspectSources;
        inspectSinks = config.inspectSinks;
        taintAnalysisEnabled = config.writeOutputFiles;
        incrementalResultReporting = config.incrementalResultReporting;
        dataFlowTimeout = config.dataFlowTimeout;
        memoryThreshold = config.memoryThreshold;
        oneSourceAtATime = config.oneSourceAtATime;
        InfoflowConfiguration _tmp = this;
        InfoflowConfiguration _tmp1 = config;
        baseDirectory = baseDirectory;
    }

    public static void setPathAgnosticResults(boolean pathAgnosticResults)
    {
        pathAgnosticResults = pathAgnosticResults;
    }

    public static boolean getPathAgnosticResults()
    {
        return pathAgnosticResults;
    }

    public static boolean getOneResultPerAccessPath()
    {
        return oneResultPerAccessPath;
    }

    public static void setOneResultPerAccessPath(boolean oneResultPerAP)
    {
        oneResultPerAccessPath = oneResultPerAP;
    }

    public static boolean getMergeNeighbors()
    {
        return mergeNeighbors;
    }

    public static void setMergeNeighbors(boolean value)
    {
        mergeNeighbors = value;
    }

    public void setStopAfterFirstKFlows(int stopAfterFirstKFlows)
    {
        this.stopAfterFirstKFlows = stopAfterFirstKFlows;
    }

    public int getStopAfterFirstKFlows()
    {
        return stopAfterFirstKFlows;
    }

    public void setStopAfterFirstFlow(boolean stopAfterFirstFlow)
    {
        stopAfterFirstKFlows = stopAfterFirstFlow ? 1 : 0;
    }

    public boolean getStopAfterFirstFlow()
    {
        return stopAfterFirstKFlows == 1;
    }

    public void setInspectSources(boolean inspect)
    {
        inspectSources = inspect;
    }

    public boolean getInspectSources()
    {
        return inspectSources;
    }

    public void setInspectSinks(boolean inspect)
    {
        inspectSinks = inspect;
    }

    public boolean getInspectSinks()
    {
        return inspectSinks;
    }

    public void setImplicitFlowMode(ImplicitFlowMode implicitFlowMode)
    {
        this.implicitFlowMode = implicitFlowMode;
    }

    public ImplicitFlowMode getImplicitFlowMode()
    {
        return implicitFlowMode;
    }

    public void setStaticFieldTrackingMode(StaticFieldTrackingMode staticFieldTrackingMode)
    {
        this.staticFieldTrackingMode = staticFieldTrackingMode;
    }

    public StaticFieldTrackingMode getStaticFieldTrackingMode()
    {
        return staticFieldTrackingMode;
    }

    public void setSootIntegrationMode(SootIntegrationMode sootIntegrationMode)
    {
        this.sootIntegrationMode = sootIntegrationMode;
    }

    public SootIntegrationMode getSootIntegrationMode()
    {
        return sootIntegrationMode;
    }

    public void setFlowSensitiveAliasing(boolean flowSensitiveAliasing)
    {
        this.flowSensitiveAliasing = flowSensitiveAliasing;
    }

    public boolean getFlowSensitiveAliasing()
    {
        return flowSensitiveAliasing;
    }

    public void setEnableExceptionTracking(boolean enableExceptions)
    {
        this.enableExceptions = enableExceptions;
    }

    public boolean getEnableExceptionTracking()
    {
        return enableExceptions;
    }

    public void setEnableArrayTracking(boolean enableArrays)
    {
        this.enableArrays = enableArrays;
    }

    public boolean getEnableArrayTracking()
    {
        return enableArrays;
    }

    public void setEnableArraySizeTainting(boolean arrayLengthTainting)
    {
        enableArraySizeTainting = arrayLengthTainting;
    }

    public boolean getEnableArraySizeTainting()
    {
        return enableArraySizeTainting;
    }

    public void setCallgraphAlgorithm(CallgraphAlgorithm algorithm)
    {
        callgraphAlgorithm = algorithm;
    }

    public CallgraphAlgorithm getCallgraphAlgorithm()
    {
        return callgraphAlgorithm;
    }

    public void setAliasingAlgorithm(AliasingAlgorithm algorithm)
    {
        aliasingAlgorithm = algorithm;
    }

    public AliasingAlgorithm getAliasingAlgorithm()
    {
        return aliasingAlgorithm;
    }

    public void setEnableTypeChecking(boolean enableTypeChecking)
    {
        this.enableTypeChecking = enableTypeChecking;
    }

    public boolean getEnableTypeChecking()
    {
        return enableTypeChecking;
    }

    public void setIgnoreFlowsInSystemPackages(boolean ignoreFlowsInSystemPackages)
    {
        this.ignoreFlowsInSystemPackages = ignoreFlowsInSystemPackages;
    }

    public boolean getIgnoreFlowsInSystemPackages()
    {
        return ignoreFlowsInSystemPackages;
    }

    public void setExcludeSootLibraryClasses(boolean excludeSootLibraryClasses)
    {
        this.excludeSootLibraryClasses = excludeSootLibraryClasses;
    }

    public boolean getExcludeSootLibraryClasses()
    {
        return excludeSootLibraryClasses;
    }

    public void setMaxThreadNum(int threadNum)
    {
        maxThreadNum = threadNum;
    }

    public int getMaxThreadNum()
    {
        return maxThreadNum;
    }

    public boolean getWriteOutputFiles()
    {
        return writeOutputFiles;
    }

    public void setWriteOutputFiles(boolean writeOutputFiles)
    {
        this.writeOutputFiles = writeOutputFiles;
    }

    public void setCodeEliminationMode(CodeEliminationMode mode)
    {
        codeEliminationMode = mode;
    }

    public CodeEliminationMode getCodeEliminationMode()
    {
        return codeEliminationMode;
    }

    public boolean getLogSourcesAndSinks()
    {
        return logSourcesAndSinks;
    }

    public void setLogSourcesAndSinks(boolean logSourcesAndSinks)
    {
        this.logSourcesAndSinks = logSourcesAndSinks;
    }

    public boolean getEnableReflection()
    {
        return enableReflection;
    }

    public void setEnableReflection(boolean enableReflections)
    {
        enableReflection = enableReflections;
    }

    public boolean getEnableLineNumbers()
    {
        return enableLineNumbers;
    }

    public void setEnableLineNumbers(boolean enableLineNumbers)
    {
        this.enableLineNumbers = enableLineNumbers;
    }

    public boolean getEnableOriginalNames()
    {
        return enableOriginalNames;
    }

    public void setEnableOriginalNames(boolean enableOriginalNames)
    {
        this.enableOriginalNames = enableOriginalNames;
    }

    public boolean isTaintAnalysisEnabled()
    {
        return taintAnalysisEnabled;
    }

    public void setTaintAnalysisEnabled(boolean taintAnalysisEnabled)
    {
        this.taintAnalysisEnabled = taintAnalysisEnabled;
    }

    public boolean getIncrementalResultReporting()
    {
        return incrementalResultReporting;
    }

    public void setIncrementalResultReporting(boolean incrementalReporting)
    {
        incrementalResultReporting = incrementalReporting;
    }

    public long getDataFlowTimeout()
    {
        return dataFlowTimeout;
    }

    public void setDataFlowTimeout(long timeout)
    {
        dataFlowTimeout = timeout;
    }

    public double getMemoryThreshold()
    {
        return memoryThreshold;
    }

    public void setMemoryThreshold(double memoryThreshold)
    {
        this.memoryThreshold = memoryThreshold;
    }

    public boolean getOneSourceAtATime()
    {
        return oneSourceAtATime;
    }

    public void setOneSourceAtATime(boolean oneSourceAtATime)
    {
        this.oneSourceAtATime = oneSourceAtATime;
    }

    public PathConfiguration getPathConfiguration()
    {
        return pathConfiguration;
    }

    public OutputConfiguration getOutputConfiguration()
    {
        return outputConfiguration;
    }

    public SolverConfiguration getSolverConfiguration()
    {
        return solverConfiguration;
    }

    public AccessPathConfiguration getAccessPathConfiguration()
    {
        return accessPathConfiguration;
    }

    public static String getBaseDirectory()
    {
        return baseDirectory;
    }

    public static void setBaseDirectory(String baseDirectory)
    {
        baseDirectory = baseDirectory;
    }

    public void printSummary()
    {
        if(staticFieldTrackingMode == StaticFieldTrackingMode.None)
            logger.warn("Static field tracking is disabled, results may be incomplete");
        if(!flowSensitiveAliasing)
            logger.warn("Using flow-insensitive alias tracking, results may be imprecise");
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$ImplicitFlowMode[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$ImplicitFlowMode = new int[ImplicitFlowMode.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$ImplicitFlowMode[ImplicitFlowMode.AllImplicitFlows.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$ImplicitFlowMode[ImplicitFlowMode.ArrayAccesses.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$InfoflowConfiguration$ImplicitFlowMode[ImplicitFlowMode.NoImplicitFlows.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode[implicitFlowMode.ordinal()])
        {
        case 1: // '\001'
            logger.info("Implicit flow tracking is enabled");
            break;

        case 2: // '\002'
            logger.info("Tracking of implicit array accesses is enabled");
            break;

        case 3: // '\003'
            logger.info("Implicit flow tracking is NOT enabled");
            break;
        }
        if(enableExceptions)
            logger.info("Exceptional flow tracking is enabled");
        else
            logger.info("Exceptional flow tracking is NOT enabled");
        logger.info("Running with a maximum access path length of {}", Integer.valueOf(accessPathConfiguration.getAccessPathLength()));
        if(pathAgnosticResults)
            logger.info("Using path-agnostic result collection");
        else
            logger.info("Using path-sensitive result collection");
        if(accessPathConfiguration.useRecursiveAccessPaths)
            logger.info("Recursive access path shortening is enabled");
        else
            logger.info("Recursive access path shortening is NOT enabled");
        logger.info((new StringBuilder()).append("Taint analysis enabled: ").append(taintAnalysisEnabled).toString());
        if(oneSourceAtATime)
            logger.info("Running with one source at a time");
        logger.info((new StringBuilder()).append("Using alias algorithm ").append(aliasingAlgorithm).toString());
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (accessPathConfiguration != null ? accessPathConfiguration.hashCode() : 0);
        result = 31 * result + (aliasingAlgorithm != null ? aliasingAlgorithm.hashCode() : 0);
        result = 31 * result + (callgraphAlgorithm != null ? callgraphAlgorithm.hashCode() : 0);
        result = 31 * result + (codeEliminationMode != null ? codeEliminationMode.hashCode() : 0);
        result = 31 * result + (int)(dataFlowTimeout ^ dataFlowTimeout >>> 32);
        result = 31 * result + (enableArraySizeTainting ? 1231 : '\u04D5');
        result = 31 * result + (enableArrays ? 1231 : '\u04D5');
        result = 31 * result + (enableExceptions ? 1231 : '\u04D5');
        result = 31 * result + (enableReflection ? 1231 : '\u04D5');
        result = 31 * result + (enableLineNumbers ? 1231 : '\u04D5');
        result = 31 * result + (enableOriginalNames ? 1231 : '\u04D5');
        result = 31 * result + (enableTypeChecking ? 1231 : '\u04D5');
        result = 31 * result + (excludeSootLibraryClasses ? 1231 : '\u04D5');
        result = 31 * result + (flowSensitiveAliasing ? 1231 : '\u04D5');
        result = 31 * result + (ignoreFlowsInSystemPackages ? 1231 : '\u04D5');
        result = 31 * result + (implicitFlowMode != null ? implicitFlowMode.hashCode() : 0);
        result = 31 * result + (incrementalResultReporting ? 1231 : '\u04D5');
        result = 31 * result + (inspectSinks ? 1231 : '\u04D5');
        result = 31 * result + (inspectSources ? 1231 : '\u04D5');
        result = 31 * result + (logSourcesAndSinks ? 1231 : '\u04D5');
        result = 31 * result + maxThreadNum;
        long temp = Double.doubleToLongBits(memoryThreshold);
        result = 31 * result + (int)(temp ^ temp >>> 32);
        result = 31 * result + (oneSourceAtATime ? 1231 : '\u04D5');
        result = 31 * result + (outputConfiguration != null ? outputConfiguration.hashCode() : 0);
        result = 31 * result + (pathConfiguration != null ? pathConfiguration.hashCode() : 0);
        result = 31 * result + (solverConfiguration != null ? solverConfiguration.hashCode() : 0);
        result = 31 * result + (staticFieldTrackingMode != null ? staticFieldTrackingMode.hashCode() : 0);
        result = 31 * result + (sootIntegrationMode != null ? sootIntegrationMode.hashCode() : 0);
        result = 31 * result + stopAfterFirstKFlows;
        result = 31 * result + (taintAnalysisEnabled ? 1231 : '\u04D5');
        result = 31 * result + (writeOutputFiles ? 1231 : '\u04D5');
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
        InfoflowConfiguration other = (InfoflowConfiguration)obj;
        if(accessPathConfiguration == null)
        {
            if(other.accessPathConfiguration != null)
                return false;
        } else
        if(!accessPathConfiguration.equals(other.accessPathConfiguration))
            return false;
        if(aliasingAlgorithm != other.aliasingAlgorithm)
            return false;
        if(callgraphAlgorithm != other.callgraphAlgorithm)
            return false;
        if(codeEliminationMode != other.codeEliminationMode)
            return false;
        if(dataFlowTimeout != other.dataFlowTimeout)
            return false;
        if(enableArraySizeTainting != other.enableArraySizeTainting)
            return false;
        if(enableArrays != other.enableArrays)
            return false;
        if(enableExceptions != other.enableExceptions)
            return false;
        if(enableReflection != other.enableReflection)
            return false;
        if(enableLineNumbers != other.enableLineNumbers)
            return false;
        if(enableOriginalNames != other.enableOriginalNames)
            return false;
        if(enableTypeChecking != other.enableTypeChecking)
            return false;
        if(excludeSootLibraryClasses != other.excludeSootLibraryClasses)
            return false;
        if(flowSensitiveAliasing != other.flowSensitiveAliasing)
            return false;
        if(ignoreFlowsInSystemPackages != other.ignoreFlowsInSystemPackages)
            return false;
        if(implicitFlowMode != other.implicitFlowMode)
            return false;
        if(incrementalResultReporting != other.incrementalResultReporting)
            return false;
        if(inspectSinks != other.inspectSinks)
            return false;
        if(inspectSources != other.inspectSources)
            return false;
        if(logSourcesAndSinks != other.logSourcesAndSinks)
            return false;
        if(maxThreadNum != other.maxThreadNum)
            return false;
        if(Double.doubleToLongBits(memoryThreshold) != Double.doubleToLongBits(other.memoryThreshold))
            return false;
        if(oneSourceAtATime != other.oneSourceAtATime)
            return false;
        if(outputConfiguration == null)
        {
            if(other.outputConfiguration != null)
                return false;
        } else
        if(!outputConfiguration.equals(other.outputConfiguration))
            return false;
        if(pathConfiguration == null)
        {
            if(other.pathConfiguration != null)
                return false;
        } else
        if(!pathConfiguration.equals(other.pathConfiguration))
            return false;
        if(solverConfiguration == null)
        {
            if(other.solverConfiguration != null)
                return false;
        } else
        if(!solverConfiguration.equals(other.solverConfiguration))
            return false;
        if(staticFieldTrackingMode != other.staticFieldTrackingMode)
            return false;
        if(sootIntegrationMode != other.sootIntegrationMode)
            return false;
        if(stopAfterFirstKFlows != other.stopAfterFirstKFlows)
            return false;
        if(taintAnalysisEnabled != other.taintAnalysisEnabled)
            return false;
        return writeOutputFiles == other.writeOutputFiles;
    }

    public SourceSinkConfiguration getSourceSinkConfig()
    {
        return sourceSinkConfig;
    }

    protected static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/InfoflowConfiguration);
    private final SourceSinkConfiguration sourceSinkConfig = new SourceSinkConfiguration();
    private static boolean pathAgnosticResults = true;
    private static boolean oneResultPerAccessPath = false;
    private static boolean mergeNeighbors = false;
    private int stopAfterFirstKFlows;
    private ImplicitFlowMode implicitFlowMode;
    private boolean enableExceptions;
    private boolean enableArrays;
    private boolean enableArraySizeTainting;
    private boolean flowSensitiveAliasing;
    private boolean enableTypeChecking;
    private boolean ignoreFlowsInSystemPackages;
    private boolean excludeSootLibraryClasses;
    private int maxThreadNum;
    private boolean writeOutputFiles;
    private boolean logSourcesAndSinks;
    private boolean enableReflection;
    private boolean enableLineNumbers;
    private boolean enableOriginalNames;
    private boolean inspectSources;
    private boolean inspectSinks;
    private PathConfiguration pathConfiguration;
    private OutputConfiguration outputConfiguration;
    private SolverConfiguration solverConfiguration;
    private AccessPathConfiguration accessPathConfiguration;
    private CallgraphAlgorithm callgraphAlgorithm;
    private AliasingAlgorithm aliasingAlgorithm;
    private CodeEliminationMode codeEliminationMode;
    private StaticFieldTrackingMode staticFieldTrackingMode;
    private SootIntegrationMode sootIntegrationMode;
    private boolean taintAnalysisEnabled;
    private boolean incrementalResultReporting;
    private long dataFlowTimeout;
    private double memoryThreshold;
    private boolean oneSourceAtATime;
    private static String baseDirectory = "";

}
