// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurationBasedCategoryFilter.java

package soot.jimple.infoflow.android.source;

import java.util.Map;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.InfoflowAndroidConfiguration;
import soot.jimple.infoflow.android.data.CategoryDefinition;
import soot.jimple.infoflow.android.source.parsers.xml.AbstractXMLSourceSinkParser;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkCategory;
import soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType;

public class ConfigurationBasedCategoryFilter
    implements soot.jimple.infoflow.android.source.parsers.xml.AbstractXMLSourceSinkParser.ICategoryFilter
{

    public ConfigurationBasedCategoryFilter(soot.jimple.infoflow.android.InfoflowAndroidConfiguration.SourceSinkConfiguration config)
    {
        this.config = config;
    }

    public boolean acceptsCategory(ISourceSinkCategory category)
    {
        if(category instanceof CategoryDefinition)
        {
            CategoryDefinition catDef = (CategoryDefinition)category;
            catDef = catDef.getIdOnlyDescription();
            soot.jimple.infoflow.InfoflowConfiguration.CategoryMode sourceType = (soot.jimple.infoflow.InfoflowConfiguration.CategoryMode)config.getSourceCategoriesAndModes().get(catDef);
            soot.jimple.infoflow.InfoflowConfiguration.CategoryMode sinkType = (soot.jimple.infoflow.InfoflowConfiguration.CategoryMode)config.getSinkCategoriesAndModes().get(catDef);
            if(sourceType != null && sourceType == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Exclude && sinkType != null && sinkType == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Exclude)
                return false;
            if(config.getSinkFilterMode() == soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseOnlyIncluded)
            {
                if(sourceType != null && sourceType == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Include)
                    return true;
                return sinkType != null && sinkType == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Include;
            }
        }
        return true;
    }

    public SourceSinkType filter(ISourceSinkCategory category, SourceSinkType sourceSinkType)
    {
        if(category instanceof CategoryDefinition)
        {
            CategoryDefinition catDef = (CategoryDefinition)category;
            catDef = catDef.getIdOnlyDescription();
            soot.jimple.infoflow.InfoflowConfiguration.CategoryMode sourceMode = (soot.jimple.infoflow.InfoflowConfiguration.CategoryMode)config.getSourceCategoriesAndModes().get(category);
            soot.jimple.infoflow.InfoflowConfiguration.CategoryMode sinkMode = (soot.jimple.infoflow.InfoflowConfiguration.CategoryMode)config.getSinkCategoriesAndModes().get(category);
            if(sourceSinkType == SourceSinkType.Source || sourceSinkType == SourceSinkType.Both)
                if(config.getSourceFilterMode() == soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseAllButExcluded)
                {
                    if(sourceMode != null && sourceMode == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Exclude)
                        sourceSinkType = sourceSinkType.removeType(SourceSinkType.Source);
                } else
                if(config.getSourceFilterMode() == soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseOnlyIncluded && (sourceMode == null || sourceMode != soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Include))
                    sourceSinkType = sourceSinkType.removeType(SourceSinkType.Source);
            if(sourceSinkType == SourceSinkType.Sink || sourceSinkType == SourceSinkType.Both)
                if(config.getSinkFilterMode() == soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseAllButExcluded)
                {
                    if(sinkMode != null && sinkMode == soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Exclude)
                        sourceSinkType = sourceSinkType.removeType(SourceSinkType.Sink);
                } else
                if(config.getSinkFilterMode() == soot.jimple.infoflow.InfoflowConfiguration.SourceSinkFilterMode.UseOnlyIncluded && (sinkMode == null || sinkMode != soot.jimple.infoflow.InfoflowConfiguration.CategoryMode.Include))
                    sourceSinkType = sourceSinkType.removeType(SourceSinkType.Sink);
            return sourceSinkType;
        } else
        {
            return SourceSinkType.Undefined;
        }
    }

    private final soot.jimple.infoflow.android.InfoflowAndroidConfiguration.SourceSinkConfiguration config;
}
