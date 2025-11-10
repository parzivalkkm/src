// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RIFLSourceSinkDefinitionProvider.java

package soot.jimple.infoflow.rifl;

import java.io.File;
import java.io.IOException;
import java.util.*;
import org.xml.sax.SAXException;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.sourcesSinks.definitions.*;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;

// Referenced classes of package soot.jimple.infoflow.rifl:
//            RIFLParser, RIFLDocument

public class RIFLSourceSinkDefinitionProvider
    implements ISourceSinkDefinitionProvider
{

    public RIFLSourceSinkDefinitionProvider(String file)
        throws SAXException, IOException
    {
        allMethods = null;
        lastCategory = null;
        RIFLParser parser = new RIFLParser();
        RIFLDocument doc = parser.parseRIFL(new File(file));
        RIFLDocument.Assignable assign;
        for(Iterator iterator = doc.getInterfaceSpec().getSourcesSinks().iterator(); iterator.hasNext(); parseRawDefinition(assign.getElement()))
            assign = (RIFLDocument.Assignable)iterator.next();

    }

    private void parseRawDefinition(RIFLDocument.SourceSinkSpec element)
    {
        RIFLDocument.Category cat;
        String s[];
        int i;
        if(element.getType() == RIFLDocument.SourceSinkType.Source)
        {
            ISourceSinkDefinition sourceSinkDefinition = parseDefinition(element, RIFLDocument.SourceSinkType.Source);
            final String permanentCategory = lastCategory;
            sourceSinkDefinition.setCategory(new ISourceSinkCategory() {

                public String getHumanReadableDescription()
                {
                    return permanentCategory;
                }

                public String getID()
                {
                    return permanentCategory;
                }

                final String val$permanentCategory;
                final RIFLSourceSinkDefinitionProvider this$0;

            
            {
                this.this$0 = RIFLSourceSinkDefinitionProvider.this;
                permanentCategory = s;
                super();
            }
            }
);
            sources.add(sourceSinkDefinition);
            break MISSING_BLOCK_LABEL_277;
        }
        if(element.getType() == RIFLDocument.SourceSinkType.Sink)
        {
            ISourceSinkDefinition sourceSinkDefinition = parseDefinition(element, RIFLDocument.SourceSinkType.Sink);
            final String permanentCategory = lastCategory;
            sourceSinkDefinition.setCategory(new ISourceSinkCategory() {

                public String getHumanReadableDescription()
                {
                    return permanentCategory;
                }

                public String getID()
                {
                    return permanentCategory.toUpperCase(Locale.US);
                }

                final String val$permanentCategory;
                final RIFLSourceSinkDefinitionProvider this$0;

            
            {
                this.this$0 = RIFLSourceSinkDefinitionProvider.this;
                permanentCategory = s;
                super();
            }
            }
);
            sinks.add(sourceSinkDefinition);
            break MISSING_BLOCK_LABEL_277;
        }
        if(element.getType() != RIFLDocument.SourceSinkType.Category)
            break MISSING_BLOCK_LABEL_267;
        cat = (RIFLDocument.Category)element;
        lastCategory = cat.getName();
        s = lastCategory.split("_");
        lastCategory = "";
        i = 0;
_L2:
        if(i >= s.length - 1)
            break; /* Loop/switch isn't completed */
        if(i != 0)
            lastCategory = (new StringBuilder()).append(lastCategory).append(" ").toString();
        new StringBuilder();
        this;
        JVM INSTR dup_x1 ;
        lastCategory;
        append();
        s[i];
        append();
        toString();
        lastCategory;
        i++;
        if(true) goto _L2; else goto _L1
_L1:
        RIFLDocument.SourceSinkSpec spec;
        for(Iterator iterator = cat.getElements().iterator(); iterator.hasNext(); parseRawDefinition(spec))
            spec = (RIFLDocument.SourceSinkSpec)iterator.next();

        break MISSING_BLOCK_LABEL_277;
        throw new RuntimeException("Invalid element type");
    }

    private ISourceSinkDefinition parseDefinition(RIFLDocument.SourceSinkSpec element, RIFLDocument.SourceSinkType sourceSinkType)
    {
        if(element instanceof RIFLDocument.JavaMethodSourceSinkSpec)
        {
            RIFLDocument.JavaMethodSourceSinkSpec javaElement = (RIFLDocument.JavaMethodSourceSinkSpec)element;
            String methodName = SootMethodRepresentationParser.v().getMethodNameFromSubSignature(javaElement.getHalfSignature());
            String parameters[] = SootMethodRepresentationParser.v().getParameterTypesFromSubSignature(javaElement.getHalfSignature());
            List parameterTypes = new ArrayList();
            if(parameters != null)
            {
                String as[] = parameters;
                int i = as.length;
                for(int j = 0; j < i; j++)
                {
                    String p = as[j];
                    parameterTypes.add(p);
                }

            }
            if(element instanceof RIFLDocument.JavaParameterSpec)
            {
                RIFLDocument.JavaParameterSpec paramSpec = (RIFLDocument.JavaParameterSpec)element;
                Set returnValue = new HashSet();
                SootMethodAndClass am = new SootMethodAndClass(methodName, javaElement.getClassName(), "", parameterTypes);
                return new MethodSourceSinkDefinition(am, null, null, returnValue, soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
            }
            if(element instanceof RIFLDocument.JavaReturnValueSpec)
            {
                AccessPathTuple apt = AccessPathTuple.fromPathElements((String[])null, null, sourceSinkType == RIFLDocument.SourceSinkType.Source, sourceSinkType == RIFLDocument.SourceSinkType.Sink);
                SootMethodAndClass am = new SootMethodAndClass(methodName, javaElement.getClassName(), "", parameterTypes);
                return new MethodSourceSinkDefinition(am, null, null, null, soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition.CallType.MethodCall);
            }
        } else
        if(!(element instanceof RIFLDocument.JavaFieldSpec));
        throw new RuntimeException("Invalid source/sink specification element");
    }

    public Set getSources()
    {
        return sources;
    }

    public Set getSinks()
    {
        return sinks;
    }

    public Set getAllMethods()
    {
        if(allMethods == null)
        {
            allMethods = new HashSet(sources.size() + sinks.size());
            allMethods.addAll(sources);
            allMethods.addAll(sinks);
        }
        return allMethods;
    }

    public volatile Collection getAllMethods()
    {
        return getAllMethods();
    }

    public volatile Collection getSinks()
    {
        return getSinks();
    }

    public volatile Collection getSources()
    {
        return getSources();
    }

    private final Set sources = new HashSet();
    private final Set sinks = new HashSet();
    private Set allMethods;
    private String lastCategory;
}
