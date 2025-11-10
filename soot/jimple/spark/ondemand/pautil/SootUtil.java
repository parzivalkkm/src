// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootUtil.java

package soot.jimple.spark.ondemand.pautil;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dotnet.members.DotnetMethod;
import soot.jimple.spark.ondemand.genericutil.*;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.*;
import soot.jimple.toolkits.callgraph.VirtualCalls;
import soot.options.Options;
import soot.toolkits.scalar.Pair;
import soot.util.*;
import soot.util.queue.ChunkedQueue;

public class SootUtil
{
    public static final class FieldToEdgesMap extends ArraySetMultiMap
    {

        public FieldToEdgesMap()
        {
        }
    }

    public static final class FieldAccessMap extends ArraySetMultiMap
    {

        public FieldAccessMap()
        {
        }
    }

    public static final class CallSiteAndContext extends Pair
    {

        public CallSiteAndContext(Integer callSite, ImmutableStack callingContext)
        {
            super(callSite, callingContext);
        }
    }


    public SootUtil()
    {
    }

    public static FieldAccessMap buildStoreMap(PAG pag)
    {
        FieldAccessMap ret = new FieldAccessMap();
        for(Iterator frNodeIter = pag.storeInvSourcesIterator(); frNodeIter.hasNext();)
        {
            FieldRefNode frNode = (FieldRefNode)frNodeIter.next();
            SparkField field = frNode.getField();
            Node targets[] = pag.storeInvLookup(frNode);
            int i = 0;
            while(i < targets.length) 
            {
                VarNode target = (VarNode)targets[i];
                if(!(target instanceof GlobalVarNode))
                    ret.put(field, new Pair(frNode, (LocalVarNode)target));
                i++;
            }
        }

        return ret;
    }

    public static boolean isRetNode(VarNode node)
    {
        if(node.getVariable() instanceof Parm)
        {
            Parm parm = (Parm)node.getVariable();
            return parm.getIndex() == -2;
        } else
        {
            return false;
        }
    }

    public static boolean isParamNode(VarNode node)
    {
        if(node.getVariable() instanceof Pair)
        {
            Pair pair = (Pair)node.getVariable();
            return (pair.getO1() instanceof SootMethod) && ((pair.getO2() instanceof Integer) || pair.getO2() == "THIS_NODE");
        } else
        {
            return false;
        }
    }

    public static boolean isThisNode(VarNode node)
    {
        if(node.getVariable() instanceof Pair)
        {
            Pair pair = (Pair)node.getVariable();
            return (pair.getO1() instanceof SootMethod) && pair.getO2() == "THIS_NODE";
        } else
        {
            return false;
        }
    }

    public static boolean inLibrary(String className)
    {
        for(int i = 0; i < lib13Packages.length; i++)
        {
            String libPackage = lib13Packages[i];
            if(className.startsWith(libPackage))
                return true;
        }

        return false;
    }

    public static boolean inLibrary(RefType type)
    {
        return inLibrary(type.getClassName());
    }

    public static boolean isStringNode(VarNode node)
    {
        if(node instanceof GlobalVarNode)
        {
            GlobalVarNode global = (GlobalVarNode)node;
            if(global.getVariable() instanceof AllocNode)
            {
                AllocNode alloc = (AllocNode)global.getVariable();
                return alloc.getNewExpr() == "STRING_NODE" || (alloc instanceof StringConstantNode);
            }
        }
        return false;
    }

    public static boolean isExceptionNode(VarNode node)
    {
        if(node instanceof GlobalVarNode)
        {
            GlobalVarNode global = (GlobalVarNode)node;
            return global.getVariable() == "EXCEPTION_NODE";
        } else
        {
            return false;
        }
    }

    public static FieldToEdgesMap storesOnField(PAG pag)
    {
        FieldToEdgesMap storesOnField = new FieldToEdgesMap();
        for(Iterator frNodeIter = pag.storeInvSourcesIterator(); frNodeIter.hasNext();)
        {
            FieldRefNode frNode = (FieldRefNode)frNodeIter.next();
            VarNode source = frNode.getBase();
            SparkField field = frNode.getField();
            Node targets[] = pag.storeInvLookup(frNode);
            int i = 0;
            while(i < targets.length) 
            {
                VarNode target = (VarNode)targets[i];
                storesOnField.put(field, new Pair(target, source));
                i++;
            }
        }

        return storesOnField;
    }

    public static FieldToEdgesMap loadsOnField(PAG pag)
    {
        FieldToEdgesMap loadsOnField = new FieldToEdgesMap();
        for(Iterator frNodeIter = pag.loadSourcesIterator(); frNodeIter.hasNext();)
        {
            FieldRefNode frNode = (FieldRefNode)frNodeIter.next();
            VarNode source = frNode.getBase();
            SparkField field = frNode.getField();
            Node targets[] = pag.loadLookup(frNode);
            int i = 0;
            while(i < targets.length) 
            {
                VarNode target = (VarNode)targets[i];
                loadsOnField.put(field, new Pair(target, source));
                i++;
            }
        }

        return loadsOnField;
    }

    public static PointsToSetInternal constructIntersection(PointsToSetInternal set1, PointsToSetInternal set2, PAG pag)
    {
        HybridPointsToSet hybridSet1 = null;
        HybridPointsToSet hybridSet2 = null;
        hybridSet1 = convertToHybrid(set1);
        hybridSet2 = convertToHybrid(set2);
        HybridPointsToSet intersection = HybridPointsToSet.intersection(hybridSet1, hybridSet2, pag);
        return intersection;
    }

    private static void checkSetsEqual(HybridPointsToSet intersection, PointsToSetInternal set1, PointsToSetInternal set2, PAG pag)
    {
        PointsToSetInternal ret = HybridPointsToSet.getFactory().newSet(Scene.v().getObjectType(), pag);
        set1.forall(new P2SetVisitor(set2, ret) {

            public void visit(Node n)
            {
                if(set2.contains(n))
                    ret.add(n);
            }

            final PointsToSetInternal val$set2;
            final PointsToSetInternal val$ret;

            
            {
                set2 = pointstosetinternal;
                ret = pointstosetinternal1;
                super();
            }
        }
);
        ret.forall(new P2SetVisitor(intersection, set1, set2, ret) {

            public void visit(Node n)
            {
                if(!intersection.contains(n))
                {
                    SootUtil.logger.debug((new StringBuilder()).append("").append(n).append(" missing from intersection").toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(set1).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(set2).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(intersection).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(ret).toString());
                    throw new RuntimeException("intersection too small");
                } else
                {
                    return;
                }
            }

            final HybridPointsToSet val$intersection;
            final PointsToSetInternal val$set1;
            final PointsToSetInternal val$set2;
            final PointsToSetInternal val$ret;

            
            {
                intersection = hybridpointstoset;
                set1 = pointstosetinternal;
                set2 = pointstosetinternal1;
                ret = pointstosetinternal2;
                super();
            }
        }
);
        intersection.forall(new P2SetVisitor(ret, set1, set2, intersection) {

            public void visit(Node n)
            {
                if(!ret.contains(n))
                {
                    SootUtil.logger.debug((new StringBuilder()).append("").append(n).append(" missing from ret").toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(set1).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(set2).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(intersection).toString());
                    SootUtil.logger.debug((new StringBuilder()).append("").append(ret).toString());
                    throw new RuntimeException("old way too small???");
                } else
                {
                    return;
                }
            }

            final PointsToSetInternal val$ret;
            final PointsToSetInternal val$set1;
            final PointsToSetInternal val$set2;
            final HybridPointsToSet val$intersection;

            
            {
                ret = pointstosetinternal;
                set1 = pointstosetinternal1;
                set2 = pointstosetinternal2;
                intersection = hybridpointstoset;
                super();
            }
        }
);
    }

    private static HybridPointsToSet convertToHybrid(PointsToSetInternal set)
    {
        HybridPointsToSet ret = null;
        if(set instanceof HybridPointsToSet)
            ret = (HybridPointsToSet)set;
        else
        if(set instanceof DoublePointsToSet)
        {
            if(!$assertionsDisabled && !((DoublePointsToSet)set).getNewSet().isEmpty())
                throw new AssertionError();
            ret = (HybridPointsToSet)((DoublePointsToSet)set).getOldSet();
        }
        return ret;
    }

    public static boolean isThreadGlobal(VarNode node)
    {
        if(node instanceof GlobalVarNode)
        {
            GlobalVarNode global = (GlobalVarNode)node;
            return global.getVariable() == "MAIN_THREAD_GROUP_NODE_LOCAL";
        } else
        {
            return false;
        }
    }

    public static boolean isThreadStartMethod(SootMethod method)
    {
        return method.toString().equals("<java.lang.Thread: void start()>");
    }

    public static boolean hasRecursiveField(SootClass sootClass)
    {
        Chain fields = sootClass.getFields();
        for(Iterator iter = fields.iterator(); iter.hasNext();)
        {
            SootField sootField = (SootField)iter.next();
            Type type = sootField.getType();
            if(type instanceof RefType)
            {
                RefType refType = (RefType)type;
                SootClass sootClass2 = refType.getSootClass();
                if(sootClass == sootClass2)
                    return true;
            }
        }

        return false;
    }

    public static void dumpVarNodeInfo(PAG pag)
    {
        PrintWriter varNodeWriter = null;
        try
        {
            varNodeWriter = new PrintWriter(new BufferedWriter(new FileWriter("varNodeInfo")));
        }
        catch(IOException e)
        {
            logger.error(e.getMessage(), e);
        }
        VarNode varNode;
        for(Iterator iter = pag.getVarNodeNumberer().iterator(); iter.hasNext(); varNodeWriter.println((new StringBuilder()).append(varNode.getNumber()).append(" ").append(varNode).toString()))
            varNode = (VarNode)iter.next();

        varNodeWriter.flush();
        varNodeWriter.close();
    }

    public static boolean noRefTypeParameters(SootMethod method)
    {
        if(!method.isStatic())
        {
            return false;
        } else
        {
            Predicate notRefTypePred = new Predicate() {

                public boolean test(Type obj_)
                {
                    return !(obj_ instanceof RefType) && !(obj_ instanceof ArrayType);
                }

                public volatile boolean test(Object obj)
                {
                    return test((Type)obj);
                }

            }
;
            return notRefTypePred.test(method.getReturnType()) && Util.forAll(method.getParameterTypes(), notRefTypePred);
        }
    }

    public static SootMethod getMainMethod()
    {
        return Options.v().src_prec() == 7 ? Scene.v().getMainClass().getMethod(Scene.v().getSubSigNumberer().findOrAdd("void Main(System.String[])")) : Scene.v().getMainClass().getMethod(Scene.v().getSubSigNumberer().findOrAdd("void main(java.lang.String[])"));
    }

    public static boolean isResolvableCall(SootMethod invokedMethod)
    {
        return invokedMethod.isStatic() || isConstructor(invokedMethod);
    }

    public static Collection getCallTargets(Type type, SootMethod invokedMethod)
    {
        if(isConstructor(invokedMethod))
            return Collections.singleton(invokedMethod);
        Type receiverType = invokedMethod.getDeclaringClass().getType();
        ChunkedQueue chunkedQueue = new ChunkedQueue();
        Iterator iter = chunkedQueue.reader();
        VirtualCalls.v().resolve(type, receiverType, invokedMethod.makeRef(), null, chunkedQueue);
        Set ret = new ArraySet();
        SootMethod target;
        for(; iter.hasNext(); ret.add(target))
            target = (SootMethod)iter.next();

        return ret;
    }

    private static boolean isConstructor(SootMethod invokedMethod)
    {
        return invokedMethod.getName().equals("<init>");
    }

    public static String createDirIfNotExist(String dirName)
    {
        File dir = new File(dirName);
        if(!dir.exists())
            try
            {
                if(!Options.v().output_jar())
                    dir.mkdirs();
            }
            catch(SecurityException se)
            {
                logger.debug((new StringBuilder()).append("Unable to create ").append(dirName).toString());
                throw new CompilationDeathException(0);
            }
        return dirName;
    }

    public static long getFreeLiveMemory()
    {
        Runtime r = Runtime.getRuntime();
        r.gc();
        return r.freeMemory();
    }

    public static void printNodeNumberMapping(String fileName, PAG pag)
    {
        try
        {
            PrintWriter pw = new PrintWriter(new FileOutputStream(fileName));
            VarNode vn;
            for(Iterator iter = pag.getVarNodeNumberer().iterator(); iter.hasNext(); pw.println((new StringBuilder()).append(vn.getNumber()).append("\t").append(vn).toString()))
                vn = (VarNode)iter.next();

            pw.close();
        }
        catch(FileNotFoundException e)
        {
            logger.error(e.getMessage(), e);
        }
    }

    public static SootMethod getAmbiguousMethodByName(String methodName)
    {
        SootClass sc = Scene.v().tryLoadClass(getClassName(methodName), 2);
        SootMethod sm = sc.getMethodByName(getMethodName(methodName));
        return sm;
    }

    public static String fakeSignature(String qualifiedName)
    {
        String cname = qualifiedName.substring(0, qualifiedName.lastIndexOf('.'));
        String mname = qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1, qualifiedName.length());
        return (new StringBuilder()).append("<").append(cname).append(": ").append(mname).append(">").toString();
    }

    public static String getClassName(String qualifiedName)
    {
        return qualifiedName.substring(0, qualifiedName.lastIndexOf('.'));
    }

    public static String getMethodName(String qualifiedName)
    {
        return qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1, qualifiedName.length());
    }

    public static boolean isNewInstanceMethod(SootMethod method)
    {
        return method.toString().equals("<java.lang.Class: java.lang.Object newInstance()>");
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/pautil/SootUtil);
    private static final String lib13Packages[] = {
        "java.applet", "java.awt", "java.awt.color", "java.awt.datatransfer", "java.awt.dnd", "java.awt.dnd.peer", "java.awt.event", "java.awt.font", "java.awt.geom", "java.awt.im", 
        "java.awt.im.spi", "java.awt.image", "java.awt.image.renderable", "java.awt.peer", "java.awt.print", "java.beans", "java.beans.beancontext", "java.io", "java.lang", "java.lang.ref", 
        "java.lang.reflect", "java.math", "java.net", "java.rmi", "java.rmi.activation", "java.rmi.dgc", "java.rmi.registry", "java.rmi.server", "java.security", "java.security.acl", 
        "java.security.cert", "java.security.interfaces", "java.security.spec", "java.sql", "java.text", "java.text.resources", "java.util", "java.util.jar", "java.util.zip", "javax.accessibility", 
        "javax.naming", "javax.naming.directory", "javax.naming.event", "javax.naming.ldap", "javax.naming.spi", "javax.rmi", "javax.rmi.CORBA", "javax.sound.midi", "javax.sound.midi.spi", "javax.sound.sampled", 
        "javax.sound.sampled.spi", "javax.swing", "javax.swing.border", "javax.swing.colorchooser", "javax.swing.event", "javax.swing.filechooser", "javax.swing.plaf", "javax.swing.plaf.basic", "javax.swing.plaf.metal", "javax.swing.plaf.multi", 
        "javax.swing.table", "javax.swing.text", "javax.swing.text.html", "javax.swing.text.html.parser", "javax.swing.text.rtf", "javax.swing.tree", "javax.swing.undo", "javax.transaction", "org.omg.CORBA", "org.omg.CORBA.DynAnyPackage", 
        "org.omg.CORBA.ORBPackage", "org.omg.CORBA.TypeCodePackage", "org.omg.CORBA.portable", "org.omg.CORBA_2_3", "org.omg.CORBA_2_3.portable", "org.omg.CosNaming", "org.omg.CosNaming.NamingContextPackage", "org.omg.SendingContext", "org.omg.stub.java.rmi", "sun.applet", 
        "sun.applet.resources", "sun.audio", "sun.awt", "sun.awt.color", "sun.awt.dnd", "sun.awt.font", "sun.awt.geom", "sun.awt.im", "sun.awt.image", "sun.awt.image.codec", 
        "sun.awt.motif", "sun.awt.print", "sun.beans.editors", "sun.beans.infos", "sun.dc.path", "sun.dc.pr", "sun.io", "sun.java2d", "sun.java2d.loops", "sun.java2d.pipe", 
        "sun.jdbc.odbc", "sun.misc", "sun.net", "sun.net.ftp", "sun.net.nntp", "sun.net.smtp", "sun.net.www", "sun.net.www.content.audio", "sun.net.www.content.image", "sun.net.www.content.text", 
        "sun.net.www.http", "sun.net.www.protocol.doc", "sun.net.www.protocol.file", "sun.net.www.protocol.ftp", "sun.net.www.protocol.gopher", "sun.net.www.protocol.http", "sun.net.www.protocol.jar", "sun.net.www.protocol.mailto", "sun.net.www.protocol.netdoc", "sun.net.www.protocol.systemresource", 
        "sun.net.www.protocol.verbatim", "sun.rmi.log", "sun.rmi.registry", "sun.rmi.server", "sun.rmi.transport", "sun.rmi.transport.proxy", "sun.rmi.transport.tcp", "sun.security.acl", "sun.security.action", "sun.security.pkcs", 
        "sun.security.provider", "sun.security.tools", "sun.security.util", "sun.security.x509", "sun.tools.jar", "sun.tools.util", "sunw.io", "sunw.util", "com.sun.corba.se.internal.CosNaming", "com.sun.corba.se.internal.corba", 
        "com.sun.corba.se.internal.core", "com.sun.corba.se.internal.iiop", "com.sun.corba.se.internal.io", "com.sun.corba.se.internal.io.lang", "com.sun.corba.se.internal.io.util", "com.sun.corba.se.internal.javax.rmi", "com.sun.corba.se.internal.javax.rmi.CORBA", "com.sun.corba.se.internal.orbutil", "com.sun.corba.se.internal.util", "com.sun.image.codec.jpeg", 
        "com.sun.java.swing.plaf.motif", "com.sun.java.swing.plaf.windows", "com.sun.jndi.cosnaming", "com.sun.jndi.ldap", "com.sun.jndi.rmi.registry", "com.sun.jndi.toolkit.corba", "com.sun.jndi.toolkit.ctx", "com.sun.jndi.toolkit.dir", "com.sun.jndi.toolkit.url", "com.sun.jndi.url.iiop", 
        "com.sun.jndi.url.iiopname", "com.sun.jndi.url.ldap", "com.sun.jndi.url.rmi", "com.sun.media.sound", "com.sun.naming.internal", "com.sun.org.omg.CORBA", "com.sun.org.omg.CORBA.ValueDefPackage", "com.sun.org.omg.CORBA.portable", "com.sun.org.omg.SendingContext", "com.sun.org.omg.SendingContext.CodeBasePackage", 
        "com.sun.rmi.rmid", "com.sun.rsajca", "com.sun.rsasign"
    };
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/pautil/SootUtil.desiredAssertionStatus();


}
