// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PAGDumper.java

package soot.jimple.spark.pag;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.spark.solver.TopoSorter;
import soot.options.SparkOptions;
import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            VarNode, AllocNode, FieldRefNode, Node, 
//            LocalVarNode, PAG, SparkField

public class PAGDumper
{
    class ObjectNumberer
    {

        ObjectNumberer findOrAdd(Object child)
        {
            if(children == null)
                children = new HashMap();
            ObjectNumberer ret = (ObjectNumberer)children.get(child);
            if(ret == null)
            {
                ret = new ObjectNumberer(child, nextChildNum++);
                children.put(child, ret);
            }
            return ret;
        }

        Object o;
        int num;
        int nextChildNum;
        HashMap children;
        final PAGDumper this$0;

        ObjectNumberer(Object o, int num)
        {
            this.this$0 = PAGDumper.this;
            super();
            this.o = null;
            this.num = 0;
            nextChildNum = 1;
            children = null;
            this.o = o;
            this.num = num;
        }
    }


    public PAGDumper(PAG pag, String output_dir)
    {
        fieldNum = 0;
        fieldMap = new HashMap();
        root = new ObjectNumberer(null, 0);
        this.pag = pag;
        this.output_dir = output_dir;
    }

    public void dumpPointsToSets()
    {
        try
        {
            final PrintWriter file = new PrintWriter(new FileOutputStream(new File(output_dir, "solution")));
            file.println("Solution:");
            Iterator vnIt = pag.getVarNodeNumberer().iterator();
            do
            {
                if(!vnIt.hasNext())
                    break;
                final VarNode vn = (VarNode)vnIt.next();
                if(vn.getReplacement() == vn)
                {
                    PointsToSetInternal p2set = vn.getP2Set();
                    if(p2set != null)
                        p2set.forall(new P2SetVisitor() {

                            public final void visit(Node n)
                            {
                                try
                                {
                                    dumpNode(vn, file);
                                    file.print(" ");
                                    dumpNode(n, file);
                                    file.println("");
                                }
                                catch(IOException e)
                                {
                                    throw new RuntimeException((new StringBuilder()).append("Couldn't dump solution.").append(e).toString());
                                }
                            }

                            final VarNode val$vn;
                            final PrintWriter val$file;
                            final PAGDumper this$0;

            
            {
                this.this$0 = PAGDumper.this;
                vn = varnode;
                file = printwriter;
                super();
            }
                        }
);
                }
            } while(true);
            file.close();
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Couldn't dump solution.").append(e).toString());
        }
    }

    public void dump()
    {
        try
        {
            PrintWriter file = new PrintWriter(new FileOutputStream(new File(output_dir, "pag")));
            if(pag.getOpts().topo_sort())
                (new TopoSorter(pag, false)).sort();
            file.println("Allocations:");
            Iterator iterator = pag.allocSources().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object object = iterator.next();
                AllocNode n = (AllocNode)object;
                if(n.getReplacement() == n)
                {
                    Node succs[] = pag.allocLookup(n);
                    Node anode[] = succs;
                    int i = anode.length;
                    int i1 = 0;
                    while(i1 < i) 
                    {
                        Node element0 = anode[i1];
                        dumpNode(n, file);
                        file.print(" ");
                        dumpNode(element0, file);
                        file.println("");
                        i1++;
                    }
                }
            } while(true);
            file.println("Assignments:");
            iterator = pag.simpleSources().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object object = iterator.next();
                VarNode n = (VarNode)object;
                if(n.getReplacement() == n)
                {
                    Node succs[] = pag.simpleLookup(n);
                    Node anode1[] = succs;
                    int j = anode1.length;
                    int j1 = 0;
                    while(j1 < j) 
                    {
                        Node element0 = anode1[j1];
                        dumpNode(n, file);
                        file.print(" ");
                        dumpNode(element0, file);
                        file.println("");
                        j1++;
                    }
                }
            } while(true);
            file.println("Loads:");
            for(iterator = pag.loadSources().iterator(); iterator.hasNext();)
            {
                Object object = iterator.next();
                FieldRefNode n = (FieldRefNode)object;
                Node succs[] = pag.loadLookup(n);
                Node anode2[] = succs;
                int k = anode2.length;
                int k1 = 0;
                while(k1 < k) 
                {
                    Node element0 = anode2[k1];
                    dumpNode(n, file);
                    file.print(" ");
                    dumpNode(element0, file);
                    file.println("");
                    k1++;
                }
            }

            file.println("Stores:");
            iterator = pag.storeSources().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object object = iterator.next();
                VarNode n = (VarNode)object;
                if(n.getReplacement() == n)
                {
                    Node succs[] = pag.storeLookup(n);
                    Node anode3[] = succs;
                    int l = anode3.length;
                    int l1 = 0;
                    while(l1 < l) 
                    {
                        Node element0 = anode3[l1];
                        dumpNode(n, file);
                        file.print(" ");
                        dumpNode(element0, file);
                        file.println("");
                        l1++;
                    }
                }
            } while(true);
            if(pag.getOpts().dump_types())
                dumpTypes(file);
            file.close();
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Couldn't dump PAG.").append(e).toString());
        }
    }

    protected void dumpTypes(PrintWriter file)
        throws IOException
    {
        HashSet declaredTypes = new HashSet();
        HashSet actualTypes = new HashSet();
        HashSet allFields = new HashSet();
        Iterator nIt = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Node n = (Node)nIt.next();
            Type t = n.getType();
            if(t != null)
                declaredTypes.add(t);
        } while(true);
        nIt = pag.loadSources().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Object object = nIt.next();
            Node n = (Node)object;
            if(n.getReplacement() == n)
            {
                Type t = n.getType();
                if(t != null)
                    declaredTypes.add(t);
                allFields.add(((FieldRefNode)n).getField());
            }
        } while(true);
        nIt = pag.storeInvSources().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Object object = nIt.next();
            Node n = (Node)object;
            if(n.getReplacement() == n)
            {
                Type t = n.getType();
                if(t != null)
                    declaredTypes.add(t);
                allFields.add(((FieldRefNode)n).getField());
            }
        } while(true);
        nIt = pag.allocSources().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Object object = nIt.next();
            Node n = (Node)object;
            if(n.getReplacement() == n)
            {
                Type t = n.getType();
                if(t != null)
                    actualTypes.add(t);
            }
        } while(true);
        HashMap typeToInt = new HashMap();
        int nextint = 1;
        Type type;
        for(Iterator iterator = declaredTypes.iterator(); iterator.hasNext(); typeToInt.put(type, new Integer(nextint++)))
            type = (Type)iterator.next();

        Iterator nIt = actualTypes.iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Type t = (Type)nIt.next();
            if(!typeToInt.containsKey(t))
                typeToInt.put(t, new Integer(nextint++));
        } while(true);
        file.println("Declared Types:");
        for(nIt = declaredTypes.iterator(); nIt.hasNext();)
        {
            Type declType = (Type)nIt.next();
            Iterator iterator1 = actualTypes.iterator();
            while(iterator1.hasNext()) 
            {
                Type actType = (Type)iterator1.next();
                if(pag.getTypeManager().castNeverFails(actType, declType))
                    file.println((new StringBuilder()).append("").append(typeToInt.get(declType)).append(" ").append(typeToInt.get(actType)).toString());
            }
        }

        file.println("Allocation Types:");
        nIt = pag.allocSources().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Object object = nIt.next();
            Node n = (Node)object;
            if(n.getReplacement() == n)
            {
                Type t = n.getType();
                dumpNode(n, file);
                if(t == null)
                    throw new RuntimeException("allocnode with null type");
                file.println((new StringBuilder()).append(" ").append(typeToInt.get(t)).toString());
            }
        } while(true);
        file.println("Variable Types:");
        nIt = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!nIt.hasNext())
                break;
            Node n = (Node)nIt.next();
            if(n.getReplacement() == n)
            {
                Type t = n.getType();
                dumpNode(n, file);
                if(t == null)
                    file.println(" 0");
                else
                    file.println((new StringBuilder()).append(" ").append(typeToInt.get(t)).toString());
            }
        } while(true);
    }

    protected int fieldToNum(SparkField f)
    {
        Integer ret = (Integer)fieldMap.get(f);
        if(ret == null)
        {
            ret = new Integer(++fieldNum);
            fieldMap.put(f, ret);
        }
        return ret.intValue();
    }

    protected void dumpNode(Node n, PrintWriter out)
        throws IOException
    {
        if(n.getReplacement() != n)
            throw new RuntimeException("Attempt to dump collapsed node.");
        if(n instanceof FieldRefNode)
        {
            FieldRefNode fn = (FieldRefNode)n;
            dumpNode(((Node) (fn.getBase())), out);
            out.print((new StringBuilder()).append(" ").append(fieldToNum(fn.getField())).toString());
        } else
        if(pag.getOpts().class_method_var() && (n instanceof VarNode))
        {
            VarNode vn = (VarNode)n;
            SootMethod m = null;
            if(vn instanceof LocalVarNode)
                m = ((LocalVarNode)vn).getMethod();
            SootClass c = null;
            if(m != null)
                c = m.getDeclaringClass();
            ObjectNumberer cl = root.findOrAdd(c);
            ObjectNumberer me = cl.findOrAdd(m);
            ObjectNumberer vr = me.findOrAdd(vn);
            out.print((new StringBuilder()).append("").append(cl.num).append(" ").append(me.num).append(" ").append(vr.num).toString());
        } else
        if(pag.getOpts().topo_sort() && (n instanceof VarNode))
            out.print((new StringBuilder()).append("").append(((VarNode)n).finishingNumber).toString());
        else
            out.print((new StringBuilder()).append("").append(n.getNumber()).toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/pag/PAGDumper);
    protected PAG pag;
    protected String output_dir;
    protected int fieldNum;
    protected HashMap fieldMap;
    protected ObjectNumberer root;

}
