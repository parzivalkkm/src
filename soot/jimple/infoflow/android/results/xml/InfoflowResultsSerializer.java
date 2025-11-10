// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResultsSerializer.java

package soot.jimple.infoflow.android.results.xml;

import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.android.data.CategoryDefinition;
import soot.jimple.infoflow.results.ResultSinkInfo;
import soot.jimple.infoflow.results.ResultSourceInfo;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition;

// Referenced classes of package soot.jimple.infoflow.android.results.xml:
//            XmlConstants

public class InfoflowResultsSerializer extends soot.jimple.infoflow.results.xml.InfoflowResultsSerializer
{

    public InfoflowResultsSerializer(InfoflowConfiguration config)
    {
        super(config);
    }

    public InfoflowResultsSerializer(IInfoflowCFG cfg, InfoflowConfiguration config)
    {
        super(cfg, config);
    }

    protected void writeAdditionalSourceInfo(ResultSourceInfo source, XMLStreamWriter writer)
        throws XMLStreamException
    {
        super.writeAdditionalSourceInfo(source, writer);
        if(source.getDefinition() != null && (source.getDefinition() instanceof MethodSourceSinkDefinition))
        {
            MethodSourceSinkDefinition mssd = (MethodSourceSinkDefinition)source.getDefinition();
            if((mssd.getMethod() instanceof AndroidMethod) && mssd.getCategory() != null)
            {
                writer.writeAttribute("SystemCategory", mssd.getCategory().toString());
                if(mssd.getCategory() instanceof CategoryDefinition)
                {
                    CategoryDefinition catDef = (CategoryDefinition)mssd.getCategory();
                    String customCat = catDef.getCustomCategory();
                    if(customCat != null && !customCat.isEmpty())
                        writer.writeAttribute("UserCategory", customCat);
                }
            }
        }
    }

    protected void writeAdditionalSinkInfo(ResultSinkInfo sink, XMLStreamWriter writer)
        throws XMLStreamException
    {
        super.writeAdditionalSinkInfo(sink, writer);
        if(sink.getDefinition() != null && (sink.getDefinition() instanceof MethodSourceSinkDefinition))
        {
            MethodSourceSinkDefinition mssd = (MethodSourceSinkDefinition)sink.getDefinition();
            if((mssd.getMethod() instanceof AndroidMethod) && mssd.getCategory() != null)
            {
                writer.writeAttribute("SystemCategory", mssd.getCategory().toString());
                if(mssd.getCategory() instanceof CategoryDefinition)
                {
                    CategoryDefinition catDef = (CategoryDefinition)mssd.getCategory();
                    String customCat = catDef.getCustomCategory();
                    if(customCat != null && !customCat.isEmpty())
                        writer.writeAttribute("UserCategory", customCat);
                }
            }
        }
    }
}
