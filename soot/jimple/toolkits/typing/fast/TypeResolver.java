// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeResolver.java

package soot.jimple.toolkits.typing.fast;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import soot.ArrayType;
import soot.BooleanType;
import soot.ByteType;
import soot.G;
import soot.IntegerType;
import soot.Local;
import soot.LocalGenerator;
import soot.PatchingChain;
import soot.PrimType;
import soot.RefType;
import soot.Scene;
import soot.ShortType;
import soot.SootClass;
import soot.SootMethodRef;
import soot.Type;
import soot.Unit;
import soot.UnitPatchingChain;
import soot.Value;
import soot.jimple.ArrayRef;
import soot.jimple.AssignStmt;
import soot.jimple.BinopExpr;
import soot.jimple.CastExpr;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.DefinitionStmt;
import soot.jimple.InvokeExpr;
import soot.jimple.InvokeStmt;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.jimple.NegExpr;
import soot.jimple.NewExpr;
import soot.jimple.SpecialInvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.toolkits.typing.Util;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            AugEvalFunction, BytecodeHierarchy, AugHierarchy, UseChecker, 
//            TypePromotionUseVisitor, Typing, Integer1Type, Integer127Type, 
//            Integer32767Type, WeakObjectType, ITypingStrategy, BottomType, 
//            IEvalFunction, IHierarchy, DefaultTypingStrategy, IUseVisitor

public class TypeResolver
{
    static class WorklistElement
    {

        public String toString()
        {
            return (new StringBuilder()).append("Left in worklist: ").append(worklist.size()).append(", typing: ").append(typing).toString();
        }

        Typing typing;
        BitSet worklist;

        public WorklistElement(Typing tg, BitSet wl)
        {
            typing = tg;
            worklist = wl;
        }
    }

    public class CastInsertionUseVisitor
        implements IUseVisitor
    {

        public Value visit(Value op, Type useType, Stmt stmt, boolean checkOnly)
        {
            Type t = AugEvalFunction.eval_(tg, op, stmt, jb);
            if(useType == t)
                return op;
            boolean needCast = false;
            if((useType instanceof PrimType) && (t instanceof PrimType) && t.isAllowedInFinalCode() && useType.isAllowedInFinalCode())
                needCast = true;
            if(!needCast && h.ancestor(useType, t))
                return op;
            count++;
            if(countOnly)
                return op;
            if(stmt.containsArrayRef() && stmt.getArrayRef().getBase() == op && (stmt instanceof DefinitionStmt))
            {
                Value leftOp = ((DefinitionStmt)stmt).getLeftOp();
                if(leftOp instanceof Local)
                {
                    Type baseType = tg.get((Local)op);
                    if((baseType instanceof RefType) && isObjectLikeType((RefType)baseType))
                        tg.set((Local)leftOp, ((ArrayType)useType).getElementType());
                }
            }
            Local vold;
            if(op instanceof Local)
            {
                vold = (Local)op;
            } else
            {
                vold = localGenerator.generateLocal(t);
                tg.set(vold, t);
                jb.getUnits().insertBefore(Jimple.v().newAssignStmt(vold, op), Util.findFirstNonIdentityUnit(jb, stmt));
            }
            return createCast(useType, stmt, vold, false);
        }

        private boolean isObjectLikeType(RefType rt)
        {
            if(rt instanceof WeakObjectType)
            {
                return true;
            } else
            {
                String name = rt.getSootClass().getName();
                return "java.lang.Object".equals(name) || "java.io.Serializable".equals(name) || "java.lang.Cloneable".equals(name);
            }
        }

        protected Local createCast(Type useType, Stmt stmt, Local old, boolean after)
        {
            Local vnew = localGenerator.generateLocal(useType);
            tg.set(vnew, useType);
            Jimple jimple = Jimple.v();
            AssignStmt newStmt = jimple.newAssignStmt(vnew, jimple.newCastExpr(old, useType));
            Unit u = Util.findFirstNonIdentityUnit(jb, stmt);
            if(after)
                jb.getUnits().insertAfter(newStmt, u);
            else
                jb.getUnits().insertBefore(newStmt, u);
            return vnew;
        }

        public int getCount()
        {
            return count;
        }

        public boolean finish()
        {
            return false;
        }

        protected JimpleBody jb;
        protected Typing tg;
        protected IHierarchy h;
        private final boolean countOnly;
        private int count;
        final TypeResolver this$0;

        public CastInsertionUseVisitor(boolean countOnly, JimpleBody jb, Typing tg, IHierarchy h)
        {
            this.this$0 = TypeResolver.this;
            super();
            this.jb = jb;
            this.tg = tg;
            this.h = h;
            this.countOnly = countOnly;
            count = 0;
        }
    }


    public TypeResolver(JimpleBody jb)
    {
        this.jb = jb;
        depends = new HashMap(jb.getLocalCount());
        localGenerator = Scene.v().createLocalGenerator(jb);
        initAssignments();
    }

    private void initAssignments()
    {
        Iterator iterator = jb.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit stmt = (Unit)iterator.next();
            if(stmt instanceof DefinitionStmt)
                initAssignment((DefinitionStmt)stmt);
        } while(true);
    }

    private void initAssignment(DefinitionStmt ds)
    {
        Value lhs = ds.getLeftOp();
        if((lhs instanceof Local) || (lhs instanceof ArrayRef))
        {
            int assignmentIdx = assignments.size();
            assignments.add(ds);
            Value rhs = ds.getRightOp();
            if(rhs instanceof Local)
                addDepend((Local)rhs, assignmentIdx);
            else
            if(rhs instanceof BinopExpr)
            {
                BinopExpr be = (BinopExpr)rhs;
                Value lop = be.getOp1();
                Value rop = be.getOp2();
                if(lop instanceof Local)
                    addDepend((Local)lop, assignmentIdx);
                if(rop instanceof Local)
                    addDepend((Local)rop, assignmentIdx);
            } else
            if(rhs instanceof NegExpr)
            {
                Value op = ((NegExpr)rhs).getOp();
                if(op instanceof Local)
                    addDepend((Local)op, assignmentIdx);
            } else
            if(rhs instanceof CastExpr)
            {
                Value op = ((CastExpr)rhs).getOp();
                if(op instanceof Local)
                    addDepend((Local)op, assignmentIdx);
            } else
            if(rhs instanceof ArrayRef)
                addDepend((Local)((ArrayRef)rhs).getBase(), assignmentIdx);
        }
    }

    private void addDepend(Local v, int stmtIndex)
    {
        BitSet d = (BitSet)depends.get(v);
        if(d == null)
        {
            d = new BitSet();
            depends.put(v, d);
        }
        d.set(stmtIndex);
    }

    public void inferTypes()
    {
        ITypingStrategy typingStrategy = getTypingStrategy();
        AugEvalFunction ef = new AugEvalFunction(jb);
        BytecodeHierarchy bh = new BytecodeHierarchy();
        Collection sigma = applyAssignmentConstraints(typingStrategy.createTyping(jb.getLocals()), ef, bh);
        if(sigma.isEmpty())
            return;
        int castCount[] = new int[1];
        Typing tg = minCasts(sigma, bh, castCount);
        if(castCount[0] != 0)
        {
            split_new();
            sigma = applyAssignmentConstraints(typingStrategy.createTyping(jb.getLocals()), ef, bh);
            tg = minCasts(sigma, bh, castCount);
        }
        insertCasts(tg, bh, false);
        BottomType bottom = BottomType.v();
        Local v;
        Type t;
        for(Iterator iterator = jb.getLocals().iterator(); iterator.hasNext(); v.setType(t))
        {
            v = (Local)iterator.next();
            t = tg.get(v);
            if(t instanceof IntegerType)
                tg.set(v, bottom);
        }

        tg = typePromotion(tg);
        if(tg == null)
        {
            soot.jimple.toolkits.typing.integer.TypeResolver.resolve(jb);
        } else
        {
            Local v;
            Type type;
            for(Iterator iterator1 = jb.getLocals().iterator(); iterator1.hasNext(); v.setType(type))
            {
                v = (Local)iterator1.next();
                type = tg.get(v);
            }

        }
    }

    protected ITypingStrategy getTypingStrategy()
    {
        return DefaultTypingStrategy.INSTANCE;
    }

    private Typing typePromotion(Typing tg)
    {
        boolean conversionsPending;
        do
        {
            AugEvalFunction ef = new AugEvalFunction(jb);
            AugHierarchy h = new AugHierarchy();
            UseChecker uc = new UseChecker(jb);
            TypePromotionUseVisitor uv = new TypePromotionUseVisitor(jb, tg);
            do
            {
                Collection sigma = applyAssignmentConstraints(tg, ef, h);
                if(sigma.isEmpty())
                    return null;
                tg = (Typing)sigma.iterator().next();
                uv.typingChanged = false;
                uc.check(tg, uv);
                if(uv.fail)
                    return null;
            } while(uv.typingChanged);
            conversionsPending = false;
            Iterator iterator = jb.getLocals().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Local v = (Local)iterator.next();
                Type t = tg.get(v);
                Type r = convert(t);
                if(r != null)
                {
                    tg.set(v, r);
                    conversionsPending = true;
                }
            } while(true);
        } while(conversionsPending);
        return tg;
    }

    protected Type convert(Type t)
    {
        if(t instanceof Integer1Type)
            return booleanType;
        if(t instanceof Integer127Type)
            return byteType;
        if(t instanceof Integer32767Type)
            return shortType;
        if(t instanceof WeakObjectType)
            return RefType.v(((WeakObjectType)t).getClassName());
        if(t instanceof ArrayType)
        {
            ArrayType r = (ArrayType)t;
            Type cv = convert(r.getElementType());
            if(cv != null)
                return ArrayType.v(cv, r.numDimensions);
        }
        return null;
    }

    private int insertCasts(Typing tg, IHierarchy h, boolean countOnly)
    {
        UseChecker uc = new UseChecker(jb);
        CastInsertionUseVisitor uv = createCastInsertionUseVisitor(tg, h, countOnly);
        uc.check(tg, uv);
        return uv.getCount();
    }

    protected CastInsertionUseVisitor createCastInsertionUseVisitor(Typing tg, IHierarchy h, boolean countOnly)
    {
        return new CastInsertionUseVisitor(countOnly, jb, tg, h);
    }

    private Typing minCasts(Collection sigma, IHierarchy h, int count[])
    {
        count[0] = -1;
        Typing r = null;
        Iterator iterator = sigma.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Typing tg = (Typing)iterator.next();
            int n = insertCasts(tg, h, true);
            if(count[0] == -1 || n < count[0])
            {
                count[0] = n;
                r = tg;
            }
        } while(true);
        return r;
    }

    protected Collection applyAssignmentConstraints(Typing tg, IEvalFunction ef, IHierarchy h)
    {
        List r;
        ITypingStrategy typingStrategy;
label0:
        {
            int numAssignments = assignments.size();
            if(numAssignments == 0)
                return Collections.emptyList();
            ArrayDeque sigma = createSigmaQueue();
            r = createResultList();
            typingStrategy = getTypingStrategy();
            BitSet wl = new BitSet(numAssignments);
            wl.set(0, numAssignments);
            sigma.add(new WorklistElement(tg, wl));
            Set throwable = null;
            do
            {
                if(sigma.isEmpty())
                    break label0;
                WorklistElement element = (WorklistElement)sigma.element();
                tg = element.typing;
                wl = element.worklist;
                int defIdx = wl.nextSetBit(0);
                if(defIdx == -1)
                {
                    r.add(tg);
                    sigma.remove();
                } else
                {
                    wl.clear(defIdx);
                    DefinitionStmt stmt = (DefinitionStmt)assignments.get(defIdx);
                    Value lhs = stmt.getLeftOp();
                    Local v = (lhs instanceof Local) ? (Local)lhs : (Local)((ArrayRef)lhs).getBase();
                    Type told = tg.get(v);
                    boolean isFirstType = true;
                    Iterator iterator = ef.eval(tg, stmt.getRightOp(), stmt).iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Type t_ = (Type)iterator.next();
                        if(lhs instanceof ArrayRef)
                        {
                            if(!(t_ instanceof RefType) && !(t_ instanceof ArrayType) && !(t_ instanceof WeakObjectType))
                                continue;
                            t_ = t_.makeArrayType();
                        }
                        Collection lcas;
                        if(!typesEqual(told, t_) && (told instanceof RefType) && (t_ instanceof RefType) && (((RefType)told).getSootClass().isPhantom() || ((RefType)t_).getSootClass().isPhantom()) && (stmt.getRightOp() instanceof CaughtExceptionRef))
                        {
                            if(throwable == null)
                                throwable = Collections.singleton(Scene.v().getBaseExceptionType());
                            lcas = throwable;
                        } else
                        {
                            lcas = h.lcas(told, t_, true);
                        }
                        Iterator iterator1 = lcas.iterator();
                        while(iterator1.hasNext()) 
                        {
                            Type t = (Type)iterator1.next();
                            if(!typesEqual(t, told))
                            {
                                BitSet dependsV = (BitSet)depends.get(v);
                                Typing tg_;
                                BitSet wl_;
                                if(isFirstType)
                                {
                                    tg_ = tg;
                                    wl_ = wl;
                                } else
                                {
                                    tg_ = typingStrategy.createTyping(tg);
                                    wl_ = (BitSet)wl.clone();
                                    WorklistElement e = new WorklistElement(tg_, wl_);
                                    sigma.add(e);
                                }
                                tg_.set(v, t);
                                if(dependsV != null)
                                    wl_.or(dependsV);
                            }
                            isFirstType = false;
                        }
                    } while(true);
                }
            } while(true);
        }
        typingStrategy.minimize(r, h);
        return r;
    }

    protected ArrayDeque createSigmaQueue()
    {
        return new ArrayDeque();
    }

    protected List createResultList()
    {
        return new ArrayList();
    }

    public static boolean typesEqual(Type a, Type b)
    {
        if((a instanceof ArrayType) && (b instanceof ArrayType))
        {
            ArrayType a_ = (ArrayType)a;
            ArrayType b_ = (ArrayType)b;
            return a_.numDimensions == b_.numDimensions && a_.baseType.equals(b_.baseType);
        } else
        {
            return a.equals(b);
        }
    }

    private void split_new()
    {
        Jimple jimp = Jimple.v();
        JimpleBody body = jb;
        LocalDefs defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(body);
        PatchingChain units = body.getUnits();
        Iterator it = units.snapshotIterator();
label0:
        do
        {
            if(!it.hasNext())
                break;
            Unit stmt = (Unit)it.next();
            if(!(stmt instanceof InvokeStmt))
                continue;
            InvokeExpr invokeExpr = ((InvokeStmt)stmt).getInvokeExpr();
            if(!(invokeExpr instanceof SpecialInvokeExpr) || !"<init>".equals(invokeExpr.getMethodRef().getName()))
                continue;
            SpecialInvokeExpr special = (SpecialInvokeExpr)invokeExpr;
            List deflist = defs.getDefsOfAt((Local)special.getBase(), stmt);
            AssignStmt assign;
            Value rightOp;
            do
            {
                if(deflist.size() != 1)
                    continue label0;
                Stmt stmt2 = (Stmt)deflist.get(0);
                if(!(stmt2 instanceof AssignStmt))
                    continue label0;
                assign = (AssignStmt)stmt2;
                rightOp = assign.getRightOp();
                if(!(rightOp instanceof Local))
                    break;
                deflist = defs.getDefsOfAt((Local)rightOp, assign);
            } while(true);
            if(rightOp instanceof NewExpr)
            {
                Local newlocal = localGenerator.generateLocal(assign.getLeftOp().getType());
                special.setBase(newlocal);
                DefinitionStmt assignStmt = jimp.newAssignStmt(assign.getLeftOp(), newlocal);
                units.insertAfter(assignStmt, Util.findLastIdentityUnit(body, assign));
                assign.setLeftOp(newlocal);
                initAssignment(assignStmt);
            }
        } while(true);
    }

    protected final JimpleBody jb;
    private final List assignments = new ArrayList();
    private final HashMap depends;
    private final LocalGenerator localGenerator;
    final BooleanType booleanType = BooleanType.v();
    final ByteType byteType = ByteType.v();
    final ShortType shortType = ShortType.v();

}
