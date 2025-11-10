// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Aliasing.java

package soot.jimple.infoflow.aliasing;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.util.TypeUtils;
import soot.jimple.toolkits.pointer.LocalMustAliasAnalysis;
import soot.jimple.toolkits.pointer.StrongLocalMustAliasAnalysis;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.jimple.infoflow.aliasing:
//            ImplicitFlowAliasStrategy, IAliasingStrategy

public class Aliasing
{

    public Aliasing(IAliasingStrategy aliasingStrategy, InfoflowManager manager)
    {
        strongAliasAnalysis = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public LocalMustAliasAnalysis load(SootMethod method)
                throws Exception
            {
                return new StrongLocalMustAliasAnalysis((UnitGraph)manager.getICFG().getOrCreateUnitGraph(method));
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootMethod)obj);
            }

            final Aliasing this$0;

            
            {
                this.this$0 = Aliasing.this;
                super();
            }
        }
);
        this.aliasingStrategy = aliasingStrategy;
        implicitFlowAliasingStrategy = new ImplicitFlowAliasStrategy(manager);
        this.manager = manager;
    }

    public void computeAliases(Abstraction d1, Stmt src, Value targetValue, Set taintSet, SootMethod method, Abstraction newAbs)
    {
        if(!canHaveAliases(newAbs.getAccessPath()) && !isStringConstructorCall(src))
            return;
        if(!d1.getAccessPath().isEmpty())
            aliasingStrategy.computeAliasTaints(d1, src, targetValue, taintSet, method, newAbs);
        else
        if(targetValue instanceof InstanceFieldRef)
            implicitFlowAliasingStrategy.computeAliasTaints(d1, src, targetValue, taintSet, method, newAbs);
    }

    private AccessPath getReferencedAPBase(AccessPath taintedAP, SootField referencedFields[])
    {
        Collection bases = taintedAP.isStaticFieldRef() ? manager.getAccessPathFactory().getBaseForType(taintedAP.getFirstFieldType()) : manager.getAccessPathFactory().getBaseForType(taintedAP.getBaseType());
        int fieldIdx = 0;
label0:
        do
        {
label1:
            {
label2:
                {
                    if(fieldIdx >= referencedFields.length)
                        break label0;
                    if(fieldIdx >= taintedAP.getFieldCount())
                        if(taintedAP.getTaintSubFields())
                            return taintedAP;
                        else
                            return null;
                    if(taintedAP.getFields()[fieldIdx] == referencedFields[fieldIdx])
                        break label1;
                    if(bases == null || taintedAP.isStaticFieldRef() && fieldIdx == 0)
                        break label2;
                    Iterator iterator = bases.iterator();
                    soot.jimple.infoflow.data.AccessPathFactory.BasePair base;
                    do
                    {
                        if(!iterator.hasNext())
                            break label2;
                        base = (soot.jimple.infoflow.data.AccessPathFactory.BasePair)iterator.next();
                    } while(base.getFields()[0] != referencedFields[fieldIdx]);
                    SootField cutFields[] = new SootField[taintedAP.getFieldCount() + base.getFields().length];
                    Type cutFieldTypes[] = new Type[cutFields.length];
                    System.arraycopy(taintedAP.getFields(), 0, cutFields, 0, fieldIdx);
                    System.arraycopy(base.getFields(), 0, cutFields, fieldIdx, base.getFields().length);
                    System.arraycopy(taintedAP.getFields(), fieldIdx, cutFields, fieldIdx + base.getFields().length, taintedAP.getFieldCount() - fieldIdx);
                    System.arraycopy(taintedAP.getFieldTypes(), 0, cutFieldTypes, 0, fieldIdx);
                    System.arraycopy(base.getTypes(), 0, cutFieldTypes, fieldIdx, base.getTypes().length);
                    System.arraycopy(taintedAP.getFieldTypes(), fieldIdx, cutFieldTypes, fieldIdx + base.getTypes().length, taintedAP.getFieldCount() - fieldIdx);
                    return manager.getAccessPathFactory().createAccessPath(taintedAP.getPlainValue(), cutFields, taintedAP.getBaseType(), cutFieldTypes, taintedAP.getTaintSubFields(), false, false, taintedAP.getArrayTaintType());
                }
                return null;
            }
            fieldIdx++;
        } while(true);
        return taintedAP;
    }

    public boolean mayAlias(Value val1, Value val2)
    {
        if(!AccessPath.canContainValue(val1) || !AccessPath.canContainValue(val2))
            return false;
        if((val1 instanceof Constant) || (val2 instanceof Constant))
            return false;
        if(val1 == val2)
            return true;
        if(aliasingStrategy.isInteractive())
            return aliasingStrategy.mayAlias(manager.getAccessPathFactory().createAccessPath(val1, false), manager.getAccessPathFactory().createAccessPath(val2, false));
        else
            return false;
    }

    public AccessPath mayAlias(AccessPath ap, Value val)
    {
        if(!AccessPath.canContainValue(val))
            return null;
        if(val instanceof Constant)
            return null;
        if(aliasingStrategy.isInteractive())
        {
            if(!aliasingStrategy.mayAlias(ap, manager.getAccessPathFactory().createAccessPath(val, true)))
                return null;
        } else
        {
            if((val instanceof Local) && ap.getPlainValue() != val)
                return null;
            if((val instanceof ArrayRef) && ap.getPlainValue() != ((ArrayRef)val).getBase())
                return null;
            if(val instanceof InstanceFieldRef)
            {
                if(!ap.isLocal() && !ap.isInstanceFieldRef())
                    return null;
                if(((InstanceFieldRef)val).getBase() != ap.getPlainValue())
                    return null;
            }
        }
        if((val instanceof StaticFieldRef) && !ap.isStaticFieldRef())
        {
            return null;
        } else
        {
            SootField fields[] = (val instanceof FieldRef) ? (new SootField[] {
                ((FieldRef)val).getField()
            }) : new SootField[0];
            return getReferencedAPBase(ap, fields);
        }
    }

    public boolean mustAlias(SootField field1, SootField field2)
    {
        return field1 == field2;
    }

    public boolean mustAlias(Local val1, Local val2, Stmt position)
    {
        if(val1 == val2)
            return true;
        if(!(val1.getType() instanceof RefLikeType) || !(val2.getType() instanceof RefLikeType))
            return false;
        SootMethod method = (SootMethod)manager.getICFG().getMethodOf(position);
        if(excludedFromMustAliasAnalysis.contains(method))
            return false;
        if(manager.isAnalysisAborted())
            return false;
        try
        {
            LocalMustAliasAnalysis lmaa = (LocalMustAliasAnalysis)strongAliasAnalysis.getUnchecked(method);
            return lmaa.mustAlias(val1, position, val2, position);
        }
        catch(Exception ex)
        {
            logger.error("Error in local must alias analysis", ex);
        }
        return false;
    }

    public boolean canHaveAliases(Stmt stmt, Value val, Abstraction source)
    {
        if(stmt instanceof DefinitionStmt)
        {
            DefinitionStmt defStmt = (DefinitionStmt)stmt;
            if((defStmt.getLeftOp() instanceof Local) && defStmt.getLeftOp() == source.getAccessPath().getPlainValue())
                return false;
            if(val instanceof ArrayRef)
                return true;
            if(val instanceof FieldRef)
                return true;
        }
        if(val instanceof InstanceFieldRef)
        {
            InstanceFieldRef instanceFieldRef = (InstanceFieldRef)val;
            Value base = instanceFieldRef.getBase();
            if(base.getType() instanceof PrimType)
                return false;
        } else
        if((val instanceof Local) && (val.getType() instanceof PrimType))
            return false;
        if(val instanceof Constant)
            return false;
        if(TypeUtils.isStringType(val.getType()) && !isStringConstructorCall(stmt) && !source.getAccessPath().getCanHaveImmutableAliases())
            return false;
        else
            return (val instanceof FieldRef) || (val instanceof Local) && (((Local)val).getType() instanceof ArrayType);
    }

    public boolean isStringConstructorCall(Stmt iStmt)
    {
label0:
        {
            SootClass scString = Scene.v().getSootClassUnsafe("java.lang.String");
            Collection callees = manager.getICFG().getCalleesOfCallAt(iStmt);
            if(callees == null || callees.isEmpty())
                break label0;
            Iterator iterator = callees.iterator();
            SootMethod callee;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                callee = (SootMethod)iterator.next();
            } while(callee.getDeclaringClass() != scString || !callee.isConstructor());
            return true;
        }
        return false;
    }

    public static boolean canHaveAliases(AccessPath ap)
    {
        if(TypeUtils.isStringType(ap.getBaseType()) && !ap.getCanHaveImmutableAliases())
            return false;
        if(ap.isStaticFieldRef())
        {
            if(ap.getFirstFieldType() instanceof PrimType)
                return false;
        } else
        if(ap.getBaseType() instanceof PrimType)
            return false;
        return true;
    }

    public static boolean baseMatches(Value baseValue, Abstraction source)
    {
        if(baseValue instanceof Local)
        {
            if(baseValue.equals(source.getAccessPath().getPlainValue()))
                return true;
        } else
        if(baseValue instanceof InstanceFieldRef)
        {
            InstanceFieldRef ifr = (InstanceFieldRef)baseValue;
            if(ifr.getBase().equals(source.getAccessPath().getPlainValue()) && source.getAccessPath().firstFieldMatches(ifr.getField()))
                return true;
        } else
        if(baseValue instanceof StaticFieldRef)
        {
            StaticFieldRef sfr = (StaticFieldRef)baseValue;
            if(source.getAccessPath().firstFieldMatches(sfr.getField()))
                return true;
        }
        return false;
    }

    public static boolean baseMatchesStrict(Value baseValue, Abstraction source)
    {
        if(!baseMatches(baseValue, source))
            return false;
        if(baseValue instanceof Local)
            return source.getAccessPath().isLocal();
        if((baseValue instanceof InstanceFieldRef) || (baseValue instanceof StaticFieldRef))
            return source.getAccessPath().getFieldCount() == 1;
        else
            throw new RuntimeException("Unexpected left side");
    }

    public void excludeMethodFromMustAlias(SootMethod method)
    {
        excludedFromMustAliasAnalysis.add(method);
    }

    public IAliasingStrategy getAliasingStrategy()
    {
        return aliasingStrategy;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private final IAliasingStrategy aliasingStrategy;
    private final IAliasingStrategy implicitFlowAliasingStrategy;
    private final InfoflowManager manager;
    private final Set excludedFromMustAliasAnalysis = new HashSet();
    protected final LoadingCache strongAliasAnalysis;

}
