// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeAssigner.java

package soot.jimple.toolkits.typing;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dexpler.Util;
import soot.jimple.*;
import soot.jimple.toolkits.scalar.ConstantPropagatorAndFolder;
import soot.jimple.toolkits.scalar.DeadAssignmentEliminator;
import soot.jimple.toolkits.typing.fast.AugHierarchy;
import soot.jimple.toolkits.typing.fast.TypeResolver;
import soot.options.JBTROptions;
import soot.options.Options;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeResolver

public class TypeAssigner extends BodyTransformer
{

    public TypeAssigner(soot.Singletons.Global g)
    {
    }

    public static TypeAssigner v()
    {
        return G.v().soot_jimple_toolkits_typing_TypeAssigner();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(b == null)
            throw new NullPointerException();
        Date start;
        if(Options.v().verbose())
        {
            start = new Date();
            logger.debug((new StringBuilder()).append("[TypeAssigner] typing system started on ").append(start).toString());
        } else
        {
            start = null;
        }
        JBTROptions opt = new JBTROptions(options);
        JimpleBody jb = (JimpleBody)b;
        if(opt.compare_type_assigners())
            compareTypeAssigners(jb, opt.use_older_type_assigner());
        else
        if(opt.use_older_type_assigner())
            TypeResolver.resolve(jb, Scene.v());
        else
            (new TypeResolver(jb)).inferTypes();
        if(Options.v().verbose())
        {
            Date finish = new Date();
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = (runtime % 60000L) / 1000L;
            logger.debug((new StringBuilder()).append("[TypeAssigner] typing system ended. It took ").append(mins).append(" mins and ").append(secs).append(" secs.").toString());
        }
        if(!opt.ignore_nullpointer_dereferences())
            replaceNullType(jb);
        if(typingFailed(jb))
            throw new RuntimeException("type inference failed!");
        else
            return;
    }

    protected static void replaceNullType(Body b)
    {
        boolean hasNullType = false;
        Map opts = b.getLocals().iterator();
        do
        {
            if(!opts.hasNext())
                break;
            Local l = (Local)opts.next();
            if(!(l.getType() instanceof NullType))
                continue;
            hasNullType = true;
            break;
        } while(true);
        if(!hasNullType)
            return;
        opts = PhaseOptions.v().getPhaseOptions("jop.cpf");
        if(!opts.containsKey("enabled") || !"true".equals(opts.get("enabled")))
        {
            logger.warn("Cannot run TypeAssigner.replaceNullType(Body). Try to enable jop.cfg.");
            return;
        }
        ConstantPropagatorAndFolder.v().transform(b);
        List unitToReplaceByException = new ArrayList();
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt s = (Stmt)u;
            Iterator iterator2 = u.getUseBoxes().iterator();
            while(iterator2.hasNext()) 
            {
                ValueBox vb = (ValueBox)iterator2.next();
                Value value = vb.getValue();
                if((value instanceof Local) && (value.getType() instanceof NullType))
                {
                    boolean replace = false;
                    if(s.containsArrayRef())
                    {
                        ArrayRef r = s.getArrayRef();
                        if(r.getBase() == value)
                            replace = true;
                    } else
                    if(s.containsFieldRef())
                    {
                        soot.jimple.FieldRef r = s.getFieldRef();
                        if(r instanceof InstanceFieldRef)
                        {
                            InstanceFieldRef ir = (InstanceFieldRef)r;
                            if(ir.getBase() == value)
                                replace = true;
                        }
                    } else
                    if(s.containsInvokeExpr())
                    {
                        soot.jimple.InvokeExpr ie = s.getInvokeExpr();
                        if(ie instanceof InstanceInvokeExpr)
                        {
                            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
                            if(iie.getBase() == value)
                                replace = true;
                        }
                    }
                    if(replace)
                        unitToReplaceByException.add(u);
                }
            }
        }

        Unit u;
        for(Iterator iterator1 = unitToReplaceByException.iterator(); iterator1.hasNext(); b.getUnits().remove(u))
        {
            u = (Unit)iterator1.next();
            Util.addExceptionAfterUnit(b, "java.lang.NullPointerException", u, (new StringBuilder()).append("This statement would have triggered an Exception: ").append(u).toString());
        }

        DeadAssignmentEliminator.v().transform(b);
        UnusedLocalEliminator.v().transform(b);
    }

    private void compareTypeAssigners(JimpleBody jb, boolean useOlderTypeAssigner)
    {
        int size = jb.getUnits().size();
        JimpleBody oldJb;
        JimpleBody newJb;
        long oldTime;
        long newTime;
        if(useOlderTypeAssigner)
        {
            newJb = (JimpleBody)jb.clone();
            newTime = System.currentTimeMillis();
            (new TypeResolver(newJb)).inferTypes();
            newTime = System.currentTimeMillis() - newTime;
            oldTime = System.currentTimeMillis();
            TypeResolver.resolve(jb, Scene.v());
            oldTime = System.currentTimeMillis() - oldTime;
            oldJb = jb;
        } else
        {
            oldJb = (JimpleBody)jb.clone();
            oldTime = System.currentTimeMillis();
            TypeResolver.resolve(oldJb, Scene.v());
            oldTime = System.currentTimeMillis() - oldTime;
            newTime = System.currentTimeMillis();
            (new TypeResolver(jb)).inferTypes();
            newTime = System.currentTimeMillis() - newTime;
            newJb = jb;
        }
        int cmp;
        if(newJb.getLocals().size() < oldJb.getLocals().size())
            cmp = 2;
        else
        if(newJb.getLocals().size() > oldJb.getLocals().size())
            cmp = -2;
        else
            cmp = compareTypings(oldJb, newJb);
        logger.debug((new StringBuilder()).append("cmp;").append(jb.getMethod()).append(";").append(size).append(";").append(oldTime).append(";").append(newTime).append(";").append(cmp).toString());
    }

    private boolean typingFailed(JimpleBody b)
    {
        UnknownType unknownType = UnknownType.v();
        ErroneousType erroneousType = ErroneousType.v();
        for(Iterator iterator = b.getLocals().iterator(); iterator.hasNext();)
        {
            Local l = (Local)iterator.next();
            Type t = l.getType();
            if(unknownType.equals(t) || erroneousType.equals(t))
                return true;
        }

        return false;
    }

    private static int compareTypings(JimpleBody a, JimpleBody b)
    {
        int r = 0;
        Iterator ib = b.getLocals().iterator();
        Iterator iterator = a.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local v = (Local)iterator.next();
            Type ta = v.getType();
            Type tb = ((Local)ib.next()).getType();
            if(!TypeResolver.typesEqual(ta, tb) && (!(ta instanceof CharType) || !(tb instanceof ByteType) && !(tb instanceof ShortType)) && (!(tb instanceof CharType) || !(ta instanceof ByteType) && !(ta instanceof ShortType)))
                if(AugHierarchy.ancestor_(ta, tb))
                {
                    if(r == -1)
                        return 3;
                    r = 1;
                } else
                if(AugHierarchy.ancestor_(tb, ta))
                {
                    if(r == 1)
                        return 3;
                    r = -1;
                } else
                {
                    return 3;
                }
        } while(true);
        return r;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeAssigner);

}
