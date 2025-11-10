// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VirtualEdgesSummaries.java

package soot.jimple.toolkits.callgraph;

import com.google.common.collect.Iterables;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.xml.parsers.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.*;
import org.xml.sax.SAXException;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.util.NumberedString;
import soot.util.StringNumberer;

public class VirtualEdgesSummaries
{
    public static class VirtualEdge
    {

        public Kind getEdgeType()
        {
            return edgeType;
        }

        public VirtualEdgeSource getSource()
        {
            return source;
        }

        public Set getTargets()
        {
            return targets;
        }

        public void addTargets(Collection newTargets)
        {
            targets.addAll(newTargets);
        }

        public String toString()
        {
            StringBuilder sb = new StringBuilder();
            VirtualEdgeTarget t;
            for(Iterator iterator = targets.iterator(); iterator.hasNext(); sb.append(t.toString()).append(' '))
                t = (VirtualEdgeTarget)iterator.next();

            return String.format("%s %s => %s\n", new Object[] {
                edgeType, source.toString(), sb.toString()
            });
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (edgeType != null ? edgeType.hashCode() : 0);
            result = 31 * result + (source != null ? source.hashCode() : 0);
            result = 31 * result + (targets != null ? targets.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || getClass() != obj.getClass())
                return false;
            VirtualEdge other = (VirtualEdge)obj;
            if(edgeType == null)
            {
                if(other.edgeType != null)
                    return false;
            } else
            if(!edgeType.equals(other.edgeType))
                return false;
            if(source == null)
            {
                if(other.source != null)
                    return false;
            } else
            if(!source.equals(other.source))
                return false;
            if(targets == null)
            {
                if(other.targets != null)
                    return false;
            } else
            if(!targets.equals(other.targets))
                return false;
            return true;
        }

        Kind edgeType;
        VirtualEdgeSource source;
        Set targets;

        VirtualEdge()
        {
        }

        public VirtualEdge(Kind edgeType, VirtualEdgeSource source, VirtualEdgeTarget target)
        {
            this(edgeType, source, ((Collection) (new ArrayList(Collections.singletonList(target)))));
        }

        public VirtualEdge(Kind edgeType, VirtualEdgeSource source, Collection targets)
        {
            this.edgeType = edgeType;
            this.source = source;
            this.targets = new HashSet(targets);
        }
    }

    public static class IndirectTarget extends VirtualEdgeTarget
    {

        public void addTarget(VirtualEdgeTarget target)
        {
            if(!targets.contains(target))
                targets.add(target);
        }

        public void addTargets(Collection targets)
        {
            VirtualEdgeTarget target;
            for(Iterator iterator = targets.iterator(); iterator.hasNext(); addTarget(target))
                target = (VirtualEdgeTarget)iterator.next();

        }

        public List getTargets()
        {
            return targets;
        }

        public String toString()
        {
            StringBuilder sb = new StringBuilder();
            VirtualEdgeTarget t;
            for(Iterator iterator = targets.iterator(); iterator.hasNext(); sb.append('(').append(t.toString()).append(") "))
                t = (VirtualEdgeTarget)iterator.next();

            return String.format((new StringBuilder()).append("(Instances passed to <").append(targetType == null ? "?" : ((Object) (targetType))).append(": %s> on %s => %s)").toString(), new Object[] {
                targetMethod.toString(), super.toString(), sb.toString()
            });
        }

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + (targets != null ? targets.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj) || getClass() != obj.getClass())
                return false;
            IndirectTarget other = (IndirectTarget)obj;
            if(targets == null)
            {
                if(other.targets != null)
                    return false;
            } else
            if(!targets.equals(other.targets))
                return false;
            return true;
        }

        List targets;

        IndirectTarget()
        {
            targets = new ArrayList();
        }

        public IndirectTarget(RefType targetType, MethodSubSignature targetMethod, int argIndex)
        {
            super(targetType, targetMethod, argIndex);
            targets = new ArrayList();
        }

        public IndirectTarget(InstanceinvokeSource source)
        {
            super(source.declaringType, source.subSignature);
            targets = new ArrayList();
        }

        public IndirectTarget(RefType targetType, MethodSubSignature targetMethod)
        {
            super(targetType, targetMethod);
            targets = new ArrayList();
        }
    }

    public static class DirectTarget extends VirtualEdgeTarget
    {

        public String toString()
        {
            return String.format("Direct to %s%s on %s", new Object[] {
                targetType == null ? "" : (new StringBuilder()).append(targetType.getClassName()).append(": ").toString(), targetMethod.toString(), super.toString()
            });
        }

        public int hashCode()
        {
            return super.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            return super.equals(obj) && getClass() == obj.getClass();
        }

        DirectTarget()
        {
        }

        public DirectTarget(RefType targetType, MethodSubSignature targetMethod, int argIndex)
        {
            super(targetType, targetMethod, argIndex);
        }

        public DirectTarget(RefType targetType, MethodSubSignature targetMethod)
        {
            super(targetType, targetMethod);
        }
    }

    public static abstract class VirtualEdgeTarget
    {

        public RefType getTargetType()
        {
            return targetType;
        }

        public String toString()
        {
            return isBase() ? "base" : String.format("argument %d", new Object[] {
                Integer.valueOf(argIndex)
            });
        }

        public boolean isBase()
        {
            return argIndex == -1;
        }

        public int getArgIndex()
        {
            return argIndex;
        }

        public MethodSubSignature getTargetMethod()
        {
            return targetMethod;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + argIndex;
            result = 31 * result + (targetMethod != null ? targetMethod.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || getClass() != obj.getClass())
                return false;
            VirtualEdgeTarget other = (VirtualEdgeTarget)obj;
            if(argIndex != other.argIndex)
                return false;
            if(targetMethod == null)
            {
                if(other.targetMethod != null)
                    return false;
            } else
            if(!targetMethod.equals(other.targetMethod))
                return false;
            return true;
        }

        protected int argIndex;
        protected MethodSubSignature targetMethod;
        protected RefType targetType;

        VirtualEdgeTarget()
        {
        }

        public VirtualEdgeTarget(RefType targetType, MethodSubSignature targetMethod)
        {
            argIndex = -1;
            this.targetMethod = targetMethod;
            this.targetType = targetType;
        }

        public VirtualEdgeTarget(RefType targetType, MethodSubSignature targetMethod, int argIndex)
        {
            this.argIndex = argIndex;
            this.targetMethod = targetMethod;
            this.targetType = targetType;
        }
    }

    public static class InstanceinvokeSource extends VirtualEdgeSource
    {

        public String toString()
        {
            return (new StringBuilder()).append(declaringType == null ? "" : (new StringBuilder()).append(declaringType).append(": ").toString()).append(subSignature.toString()).toString();
        }

        public RefType getDeclaringType()
        {
            return declaringType;
        }

        public MethodSubSignature getSubSignature()
        {
            return subSignature;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (declaringType != null ? declaringType.hashCode() : 0);
            result = 31 * result + (subSignature != null ? subSignature.hashCode() : 0);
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
            InstanceinvokeSource other = (InstanceinvokeSource)obj;
            if(declaringType == null)
            {
                if(other.declaringType != null)
                    return false;
            } else
            if(!declaringType.equals(other.declaringType))
                return false;
            if(subSignature == null)
            {
                if(other.subSignature != null)
                    return false;
            } else
            if(!subSignature.equals(other.subSignature))
                return false;
            return true;
        }

        MethodSubSignature subSignature;
        RefType declaringType;

        public InstanceinvokeSource(RefType declaringType, String subSignature)
        {
            this.subSignature = new MethodSubSignature(Scene.v().getSubSigNumberer().findOrAdd(subSignature));
            this.declaringType = declaringType;
        }

        public InstanceinvokeSource(Stmt invokeStmt)
        {
            this(invokeStmt.getInvokeExpr().getMethodRef().getDeclaringClass().getType(), invokeStmt.getInvokeExpr().getMethodRef().getSubSignature().getString());
        }
    }

    public static class StaticinvokeSource extends VirtualEdgeSource
    {

        public String getSignature()
        {
            return signature;
        }

        public String toString()
        {
            return signature;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (signature != null ? signature.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || getClass() != obj.getClass())
                return false;
            StaticinvokeSource other = (StaticinvokeSource)obj;
            if(signature == null)
            {
                if(other.signature != null)
                    return false;
            } else
            if(!signature.equals(other.signature))
                return false;
            return true;
        }

        String signature;

        public StaticinvokeSource(String signature)
        {
            this.signature = signature;
        }
    }

    public static abstract class VirtualEdgeSource
    {

        public VirtualEdgeSource()
        {
        }
    }


    public VirtualEdgesSummaries()
    {
        Path summariesFile;
        instanceinvokeEdges = new LinkedHashMap();
        staticinvokeEdges = new LinkedHashMap();
        summariesFile = Paths.get("virtualedges.xml", new String[0]);
        InputStream in;
        Throwable throwable;
        in = Files.exists(summariesFile, new LinkOption[0]) ? Files.newInputStream(summariesFile, new OpenOption[0]) : soot/ModuleUtil.getResourceAsStream("/virtualedges.xml");
        throwable = null;
        try
        {
            if(in == null)
                logger.error("Virtual edge summaries file not found");
            else
                loadSummaries(in);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                in.close();
        break MISSING_BLOCK_LABEL_181;
        Exception exception;
        exception;
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                in.close();
        throw exception;
        Exception e1;
        e1;
        logger.error("An error occurred while reading in virtual edge summaries", e1);
    }

    public VirtualEdgesSummaries(File summariesFile)
    {
        instanceinvokeEdges = new LinkedHashMap();
        staticinvokeEdges = new LinkedHashMap();
        InputStream in;
        Throwable throwable;
        in = new FileInputStream(summariesFile);
        throwable = null;
        try
        {
            loadSummaries(in);
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                in.close();
        break MISSING_BLOCK_LABEL_133;
        Exception exception;
        exception;
        if(in != null)
            if(throwable != null)
                try
                {
                    in.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                in.close();
        throw exception;
        Exception e1;
        e1;
        logger.error("An error occurred while reading in virtual edge summaries", e1);
    }

    protected void loadSummaries(InputStream in)
        throws SAXException, IOException, ParserConfigurationException
    {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(in);
        doc.getDocumentElement().normalize();
        NodeList edges = doc.getElementsByTagName("edge");
        int i = 0;
        for(int e = edges.getLength(); i < e; i++)
        {
            if(edges.item(i).getNodeType() != 1)
                continue;
            Element edge = (Element)edges.item(i);
            VirtualEdge edg = new VirtualEdge();
            Element targetsElement = edge.getAttribute("type");
            byte byte0 = -1;
            switch(targetsElement.hashCode())
            {
            case -1821113846: 
                if(targetsElement.equals("THREAD"))
                    byte0 = 0;
                break;

            case -1469323053: 
                if(targetsElement.equals("EXECUTOR"))
                    byte0 = 1;
                break;

            case 1410786090: 
                if(targetsElement.equals("HANDLER"))
                    byte0 = 2;
                break;

            case 1079880161: 
                if(targetsElement.equals("ASYNCTASK"))
                    byte0 = 3;
                break;

            case -1169306669: 
                if(targetsElement.equals("PRIVILEGED"))
                    byte0 = 4;
                break;

            case 2083712221: 
                if(targetsElement.equals("GENERIC_FAKE"))
                    byte0 = 5;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                edg.edgeType = Kind.THREAD;
                break;

            case 1: // '\001'
                edg.edgeType = Kind.EXECUTOR;
                break;

            case 2: // '\002'
                edg.edgeType = Kind.HANDLER;
                break;

            case 3: // '\003'
                edg.edgeType = Kind.ASYNCTASK;
                break;

            case 4: // '\004'
                edg.edgeType = Kind.PRIVILEGED;
                break;

            case 5: // '\005'
            default:
                edg.edgeType = Kind.GENERIC_FAKE;
                break;
            }
            edg.source = parseEdgeSource((Element)(Element)edge.getElementsByTagName("source").item(0));
            edg.targets = new HashSet();
            targetsElement = (Element)edge.getElementsByTagName("targets").item(0);
            edg.targets.addAll(parseEdgeTargets(targetsElement));
            if(edg.source instanceof InstanceinvokeSource)
            {
                InstanceinvokeSource inst = (InstanceinvokeSource)edg.source;
                MethodSubSignature subsig = inst.subSignature;
                addInstanceInvoke(edg, subsig);
            }
            if(edg.source instanceof StaticinvokeSource)
            {
                StaticinvokeSource stat = (StaticinvokeSource)edg.source;
                staticinvokeEdges.put(stat.signature, edg);
            }
        }

        logger.debug("Found {} instanceinvoke, {} staticinvoke edge descriptions", Integer.valueOf(instanceinvokeEdges.size()), Integer.valueOf(staticinvokeEdges.size()));
    }

    protected void addInstanceInvoke(VirtualEdge edg, MethodSubSignature subsig)
    {
        VirtualEdge existing = (VirtualEdge)instanceinvokeEdges.get(subsig);
        if(existing != null)
            existing.targets.addAll(edg.targets);
        else
            instanceinvokeEdges.put(subsig, edg);
    }

    public VirtualEdgesSummaries(Collection edges)
    {
        instanceinvokeEdges = new LinkedHashMap();
        staticinvokeEdges = new LinkedHashMap();
        Iterator iterator = edges.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            VirtualEdge vi = (VirtualEdge)iterator.next();
            if(vi.source instanceof InstanceinvokeSource)
            {
                InstanceinvokeSource inst = (InstanceinvokeSource)vi.source;
                addInstanceInvoke(vi, inst.subSignature);
            } else
            if(vi.source instanceof StaticinvokeSource)
            {
                StaticinvokeSource stat = (StaticinvokeSource)vi.source;
                staticinvokeEdges.put(stat.signature, vi);
            }
        } while(true);
    }

    public Document toXMLDocument()
        throws ParserConfigurationException
    {
        DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
        Document document = documentBuilder.newDocument();
        Element root = document.createElement("virtualedges");
        document.appendChild(root);
        Node e;
        for(Iterator iterator = Iterables.concat(instanceinvokeEdges.values(), staticinvokeEdges.values()).iterator(); iterator.hasNext(); root.appendChild(e))
        {
            VirtualEdge edge = (VirtualEdge)iterator.next();
            e = edgeToXML(document, edge);
        }

        return document;
    }

    private static Element edgeToXML(Document doc, VirtualEdge edge)
    {
        Element node = doc.createElement("edge");
        node.setAttribute("type", edge.edgeType.name());
        Element source = doc.createElement("source");
        node.appendChild(source);
        if(edge.source instanceof StaticinvokeSource)
        {
            StaticinvokeSource inv = (StaticinvokeSource)edge.source;
            source.setAttribute("invoketype", "static");
            source.setAttribute("signature", inv.signature);
        } else
        if(edge.source instanceof InstanceinvokeSource)
        {
            InstanceinvokeSource inv = (InstanceinvokeSource)edge.source;
            source.setAttribute("invoketype", "instance");
            source.setAttribute("subsignature", inv.subSignature.toString());
            if(inv.declaringType != null)
                source.setAttribute("declaringclass", inv.declaringType.getClassName());
        } else
        if(edge.source == null)
            throw new IllegalArgumentException("Unsupported null source type");
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported source type ").append(edge.source.getClass()).toString());
        Element targets = doc.createElement("targets");
        node.appendChild(targets);
        Element target;
        for(Iterator iterator = edge.targets.iterator(); iterator.hasNext(); targets.appendChild(target))
        {
            VirtualEdgeTarget e = (VirtualEdgeTarget)iterator.next();
            target = edgeTargetToXML(doc, e);
        }

        return node;
    }

    private static Element edgeTargetToXML(Document doc, VirtualEdgeTarget e)
    {
        Element target;
        if(e instanceof DirectTarget)
            target = doc.createElement("direct");
        else
        if(e instanceof IndirectTarget)
        {
            target = doc.createElement("indirect");
            IndirectTarget id = (IndirectTarget)e;
            VirtualEdgeTarget i;
            for(Iterator iterator = id.targets.iterator(); iterator.hasNext(); target.appendChild(edgeTargetToXML(doc, i)))
                i = (VirtualEdgeTarget)iterator.next();

        } else
        if(e == null)
            throw new IllegalArgumentException("Unsupported null edge type");
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported source type ").append(e.getClass()).toString());
        if(e.targetType != null)
            target.setAttribute("declaringclass", e.targetType.getClassName());
        target.setAttribute("subsignature", e.targetMethod.toString());
        if(e.isBase())
        {
            target.setAttribute("target-position", "base");
        } else
        {
            target.setAttribute("index", String.valueOf(e.argIndex));
            target.setAttribute("target-position", "argument");
        }
        return target;
    }

    public VirtualEdge getVirtualEdgesMatchingSubSig(MethodSubSignature subsig)
    {
        return (VirtualEdge)instanceinvokeEdges.get(subsig);
    }

    public VirtualEdge getVirtualEdgesMatchingFunction(String signature)
    {
        return (VirtualEdge)staticinvokeEdges.get(signature);
    }

    private static VirtualEdgeSource parseEdgeSource(Element source)
    {
        String s = source.getAttribute("invoketype");
        byte byte0 = -1;
        switch(s.hashCode())
        {
        case 555127957: 
            if(s.equals("instance"))
                byte0 = 0;
            break;

        case -892481938: 
            if(s.equals("static"))
                byte0 = 1;
            break;
        }
        switch(byte0)
        {
        case 0: // '\0'
            RefType dClass = getDeclaringClassType(source);
            return new InstanceinvokeSource(dClass, source.getAttribute("subsignature"));

        case 1: // '\001'
            return new StaticinvokeSource(source.getAttribute("signature"));
        }
        return null;
    }

    private static RefType getDeclaringClassType(Element source)
    {
        String declClass = source.getAttribute("declaringclass");
        RefType dClass = null;
        if(declClass != null && !declClass.isEmpty())
            dClass = RefType.v(declClass);
        return dClass;
    }

    private static List parseEdgeTargets(Element targetsElement)
    {
        List targets = new ArrayList();
        StringNumberer nmbr = Scene.v().getSubSigNumberer();
        NodeList children = targetsElement.getChildNodes();
        int i = 0;
        for(int e = children.getLength(); i < e; i++)
            if(children.item(i).getNodeType() == 1)
            {
                Element targetElement = (Element)children.item(i);
                String s = targetElement.getTagName();
                byte byte0 = -1;
                switch(s.hashCode())
                {
                case -1331586071: 
                    if(s.equals("direct"))
                        byte0 = 0;
                    break;

                case 116029774: 
                    if(s.equals("indirect"))
                        byte0 = 1;
                    break;
                }
                switch(byte0)
                {
                default:
                    break;

                case 0: // '\0'
                {
                    MethodSubSignature subsignature = new MethodSubSignature(nmbr.findOrAdd(targetElement.getAttribute("subsignature")));
                    String tpos = targetElement.getAttribute("target-position");
                    RefType type = getDeclaringClassType(targetElement);
                    String s1 = tpos;
                    byte byte1 = -1;
                    switch(s1.hashCode())
                    {
                    case -1589682499: 
                        if(s1.equals("argument"))
                            byte1 = 0;
                        break;

                    case 3016401: 
                        if(s1.equals("base"))
                            byte1 = 1;
                        break;
                    }
                    switch(byte1)
                    {
                    case 0: // '\0'
                        int argIdx = Integer.valueOf(targetElement.getAttribute("index")).intValue();
                        targets.add(new DirectTarget(type, subsignature, argIdx));
                        break;

                    case 1: // '\001'
                        targets.add(new DirectTarget(type, subsignature));
                        break;

                    default:
                        throw new IllegalArgumentException((new StringBuilder()).append("Unsupported target position ").append(tpos).toString());
                    }
                    break;
                }

                case 1: // '\001'
                {
                    MethodSubSignature subsignature = new MethodSubSignature(nmbr.findOrAdd(targetElement.getAttribute("subsignature")));
                    String tpos = targetElement.getAttribute("target-position");
                    RefType dClass = getDeclaringClassType(targetElement);
                    String s2 = tpos;
                    byte byte2 = -1;
                    switch(s2.hashCode())
                    {
                    case -1589682499: 
                        if(s2.equals("argument"))
                            byte2 = 0;
                        break;

                    case 3016401: 
                        if(s2.equals("base"))
                            byte2 = 1;
                        break;
                    }
                    IndirectTarget target;
                    switch(byte2)
                    {
                    case 0: // '\0'
                        int argIdx = Integer.valueOf(targetElement.getAttribute("index")).intValue();
                        target = new IndirectTarget(dClass, subsignature, argIdx);
                        break;

                    case 1: // '\001'
                        target = new IndirectTarget(dClass, subsignature);
                        break;

                    default:
                        throw new IllegalArgumentException((new StringBuilder()).append("Unsupported target position ").append(tpos).toString());
                    }
                    targets.add(target);
                    target.addTargets(parseEdgeTargets(targetElement));
                    targets.add(target);
                    break;
                }
                }
            }

        return targets;
    }

    public boolean isEmpty()
    {
        return instanceinvokeEdges.isEmpty() && staticinvokeEdges.isEmpty();
    }

    public Set getAllVirtualEdges()
    {
        Set allEdges = new HashSet(instanceinvokeEdges.size() + staticinvokeEdges.size());
        allEdges.addAll(instanceinvokeEdges.values());
        allEdges.addAll(staticinvokeEdges.values());
        return allEdges;
    }

    public static final int BASE_INDEX = -1;
    private static final String SUMMARIESFILE = "virtualedges.xml";
    protected final HashMap instanceinvokeEdges;
    protected final HashMap staticinvokeEdges;
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/callgraph/VirtualEdgesSummaries);

}
