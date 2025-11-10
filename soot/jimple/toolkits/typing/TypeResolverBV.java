// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeResolverBV.java

package soot.jimple.toolkits.typing;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.typing.integer.TypeResolver;
import soot.options.Options;
import soot.toolkits.scalar.LocalDefs;
import soot.toolkits.scalar.LocalDefsFactory;
import soot.util.*;

// Referenced classes of package soot.jimple.toolkits.typing:
//            TypeVariableBV, TypeException, ConstraintCollectorBV, StronglyConnectedComponentsBV, 
//            ConstraintCheckerBV, TypeNode, ClassHierarchy

/**
 * @deprecated Class TypeResolverBV is deprecated
 */

public class TypeResolverBV
{

    public ClassHierarchy hierarchy()
    {
        return hierarchy;
    }

    public TypeNode typeNode(Type type)
    {
        return hierarchy.typeNode(type);
    }

    TypeVariableBV typeVariable(Local local)
    {
        TypeVariableBV result = (TypeVariableBV)typeVariableMap.get(local);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariableBV(id, this);
            typeVariableList.set(id, result);
            typeVariableMap.put(local, result);
        }
        return result;
    }

    public TypeVariableBV typeVariable(TypeNode typeNode)
    {
        TypeVariableBV result = (TypeVariableBV)typeVariableMap.get(typeNode);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariableBV(id, this, typeNode);
            typeVariableList.set(id, result);
            typeVariableMap.put(typeNode, result);
        }
        return result;
    }

    public TypeVariableBV typeVariable(SootClass sootClass)
    {
        return typeVariable(hierarchy.typeNode(sootClass.getType()));
    }

    public TypeVariableBV typeVariable(Type type)
    {
        return typeVariable(hierarchy.typeNode(type));
    }

    public TypeVariableBV typeVariable()
    {
        int id = typeVariableList.size();
        typeVariableList.add(null);
        TypeVariableBV result = new TypeVariableBV(id, this);
        typeVariableList.set(id, result);
        return result;
    }

    private TypeResolverBV(JimpleBody stmtBody, Scene scene)
    {
        this.stmtBody = stmtBody;
        hierarchy = ClassHierarchy.classHierarchy(scene);
        OBJECT = hierarchy.OBJECT;
        NULL = hierarchy.NULL;
        typeVariable(OBJECT);
        typeVariable(NULL);
        if(!Options.v().j2me())
        {
            typeVariable(hierarchy.CLONEABLE);
            typeVariable(hierarchy.SERIALIZABLE);
        }
    }

    public static void resolve(JimpleBody stmtBody, Scene scene)
    {
        try
        {
            TypeResolverBV resolver = new TypeResolverBV(stmtBody, scene);
            resolver.resolve_step_1();
        }
        catch(TypeException e1)
        {
            try
            {
                TypeResolverBV resolver = new TypeResolverBV(stmtBody, scene);
                resolver.resolve_step_2();
            }
            catch(TypeException e2)
            {
                try
                {
                    TypeResolverBV resolver = new TypeResolverBV(stmtBody, scene);
                    resolver.resolve_step_3();
                }
                catch(TypeException e3)
                {
                    StringWriter st = new StringWriter();
                    PrintWriter pw = new PrintWriter(st);
                    logger.error(e3.getMessage(), e3);
                    pw.close();
                    throw new RuntimeException(st.toString());
                }
            }
        }
        TypeResolver.resolve(stmtBody);
    }

    private void debug_vars(String s)
    {
    }

    private void debug_body()
    {
    }

    private void resolve_step_1()
        throws TypeException
    {
        collect_constraints_1_2();
        debug_vars("constraints");
        compute_array_depth();
        propagate_array_constraints();
        debug_vars("arrays");
        merge_primitive_types();
        debug_vars("primitive");
        merge_connected_components();
        debug_vars("components");
        remove_transitive_constraints();
        debug_vars("transitive");
        merge_single_constraints();
        debug_vars("single");
        assign_types_1_2();
        debug_vars("assign");
        check_constraints();
    }

    private void resolve_step_2()
        throws TypeException
    {
        debug_body();
        split_new();
        debug_body();
        collect_constraints_1_2();
        debug_vars("constraints");
        compute_array_depth();
        propagate_array_constraints();
        debug_vars("arrays");
        merge_primitive_types();
        debug_vars("primitive");
        merge_connected_components();
        debug_vars("components");
        remove_transitive_constraints();
        debug_vars("transitive");
        merge_single_constraints();
        debug_vars("single");
        assign_types_1_2();
        debug_vars("assign");
        check_constraints();
    }

    private void resolve_step_3()
        throws TypeException
    {
        collect_constraints_3();
        compute_approximate_types();
        assign_types_3();
        check_and_fix_constraints();
    }

    private void collect_constraints_1_2()
    {
        ConstraintCollectorBV collector = new ConstraintCollectorBV(this, true);
        Stmt stmt;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext(); collector.collect(stmt, stmtBody))
            stmt = (Stmt)stmtIt.next();

    }

    private void collect_constraints_3()
    {
        ConstraintCollectorBV collector = new ConstraintCollectorBV(this, false);
        Stmt stmt;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext(); collector.collect(stmt, stmtBody))
            stmt = (Stmt)stmtIt.next();

    }

    private void compute_array_depth()
        throws TypeException
    {
        compute_approximate_types();
        TypeVariableBV vars[] = new TypeVariableBV[typeVariableList.size()];
        vars = (TypeVariableBV[])typeVariableList.toArray(vars);
        TypeVariableBV atypevariablebv[] = vars;
        int i = atypevariablebv.length;
        for(int j = 0; j < i; j++)
        {
            TypeVariableBV element = atypevariablebv[j];
            element.fixDepth();
        }

    }

    private void propagate_array_constraints()
    {
        int max = 0;
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariableBV var = (TypeVariableBV)iterator.next();
            int depth = var.depth();
            if(depth > max)
                max = depth;
        } while(true);
        if(max > 1 && !Options.v().j2me() && Options.v().src_prec() != 7)
        {
            typeVariable(ArrayType.v(RefType.v("java.lang.Cloneable"), max - 1));
            typeVariable(ArrayType.v(RefType.v("java.io.Serializable"), max - 1));
        }
        LinkedList lists[] = new LinkedList[max + 1];
        for(int i = 0; i <= max; i++)
            lists[i] = new LinkedList();

        TypeVariableBV var;
        int depth;
        for(Iterator iterator1 = typeVariableList.iterator(); iterator1.hasNext(); lists[depth].add(var))
        {
            var = (TypeVariableBV)iterator1.next();
            depth = var.depth();
        }

        for(int i = max; i >= 0; i--)
        {
            TypeVariableBV var;
            for(Iterator iterator2 = typeVariableList.iterator(); iterator2.hasNext(); var.propagate())
                var = (TypeVariableBV)iterator2.next();

        }

    }

    private void merge_primitive_types()
        throws TypeException
    {
        compute_solved();
        BitSetIterator varIt = solved.iterator();
        do
        {
            if(!varIt.hasNext())
                break;
            TypeVariableBV var = typeVariableForId(varIt.next());
            boolean finished;
            if((var.type().type() instanceof IntType) || (var.type().type() instanceof LongType) || (var.type().type() instanceof FloatType) || (var.type().type() instanceof DoubleType))
                do
                {
                    finished = true;
                    BitVector parents = var.parents();
                    if(parents.length() != 0)
                    {
                        finished = false;
                        for(BitSetIterator j = parents.iterator(); j.hasNext();)
                        {
                            TypeVariableBV parent = typeVariableForId(j.next());
                            var = var.union(parent);
                        }

                    }
                    BitVector children = var.children();
                    if(children.length() != 0)
                    {
                        finished = false;
                        for(BitSetIterator j = children.iterator(); j.hasNext();)
                        {
                            TypeVariableBV child = typeVariableForId(j.next());
                            var = var.union(child);
                        }

                    }
                } while(!finished);
        } while(true);
    }

    private void merge_connected_components()
        throws TypeException
    {
        refresh_solved();
        BitVector list = new BitVector();
        list.or(solved);
        list.or(unsolved);
        new StronglyConnectedComponentsBV(list, this);
    }

    private void remove_transitive_constraints()
        throws TypeException
    {
        refresh_solved();
        BitVector list = new BitVector();
        list.or(solved);
        list.or(unsolved);
        TypeVariableBV var;
        for(BitSetIterator varIt = list.iterator(); varIt.hasNext(); var.removeIndirectRelations())
            var = typeVariableForId(varIt.next());

    }

    private void merge_single_constraints()
        throws TypeException
    {
        boolean finished = false;
        boolean modified = false;
        do
        {
            categorize();
            if(single_child_not_null.length() != 0)
            {
                finished = false;
                modified = true;
                BitSetIterator i = single_child_not_null.iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    TypeVariableBV var = typeVariableForId(i.next());
                    if(single_child_not_null.get(var.id()))
                    {
                        TypeVariableBV child = typeVariableForId(var.children().iterator().next());
                        var = var.union(child);
                    }
                } while(true);
            }
            if(finished)
            {
                if(single_soft_parent.length() != 0)
                {
                    finished = false;
                    modified = true;
                    BitSetIterator i = single_soft_parent.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariableBV var = typeVariableForId(i.next());
                        if(single_soft_parent.get(var.id()))
                        {
                            TypeVariableBV parent = typeVariableForId(var.parents().iterator().next());
                            var = var.union(parent);
                        }
                    } while(true);
                }
                if(single_hard_parent.length() != 0)
                {
                    finished = false;
                    modified = true;
                    BitSetIterator i = single_hard_parent.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariableBV var = typeVariableForId(i.next());
                        if(single_hard_parent.get(var.id()))
                        {
                            TypeVariableBV parent = typeVariableForId(var.parents().iterator().next());
                            debug_vars((new StringBuilder()).append("union single parent\n ").append(var).append("\n ").append(parent).toString());
                            var = var.union(parent);
                        }
                    } while(true);
                }
                if(single_null_child.length() != 0)
                {
                    finished = false;
                    modified = true;
                    BitSetIterator i = single_null_child.iterator();
                    do
                    {
                        if(!i.hasNext())
                            break;
                        TypeVariableBV var = typeVariableForId(i.next());
                        if(single_null_child.get(var.id()))
                        {
                            TypeVariableBV child = typeVariableForId(var.children().iterator().next());
                            var = var.union(child);
                        }
                    } while(true);
                }
                if(finished)
                    break;
            } else
            if(modified)
            {
                modified = false;
            } else
            {
                finished = true;
                BitSetIterator varIt = multiple_children.iterator();
label0:
                do
                {
                    if(!varIt.hasNext())
                        break;
                    TypeVariableBV var = typeVariableForId(varIt.next());
                    TypeNode lca = null;
                    BitVector children_to_remove = new BitVector();
                    for(BitSetIterator childIt = var.children().iterator(); childIt.hasNext();)
                    {
                        TypeVariableBV child = typeVariableForId(childIt.next());
                        TypeNode type = child.type();
                        if(type != null && type.isNull())
                            var.removeChild(child);
                        else
                        if(type != null && type.isClass())
                        {
                            children_to_remove.set(child.id());
                            if(lca == null)
                            {
                                lca = type;
                            } else
                            {
                                lca = lca.lcaIfUnique(type);
                                if(lca == null)
                                    continue label0;
                            }
                        }
                    }

                    if(lca != null)
                    {
                        TypeVariableBV child;
                        for(BitSetIterator childIt = children_to_remove.iterator(); childIt.hasNext(); var.removeChild(child))
                            child = typeVariableForId(childIt.next());

                        var.addChild(typeVariable(lca));
                    }
                } while(true);
                varIt = multiple_parents.iterator();
                while(varIt.hasNext()) 
                {
                    TypeVariableBV var = typeVariableForId(varIt.next());
                    LinkedList hp = new LinkedList();
                    BitSetIterator parentIt = var.parents().iterator();
                    while(parentIt.hasNext()) 
                    {
                        TypeVariableBV parent = typeVariableForId(parentIt.next());
                        TypeNode type = parent.type();
                        if(type != null)
                        {
                            Iterator k = hp.iterator();
                            do
                            {
                                if(!k.hasNext())
                                    break;
                                TypeVariableBV otherparent = (TypeVariableBV)k.next();
                                TypeNode othertype = otherparent.type();
                                if(type.hasDescendant(othertype))
                                {
                                    var.removeParent(parent);
                                    type = null;
                                    break;
                                }
                                if(type.hasAncestor(othertype))
                                {
                                    var.removeParent(otherparent);
                                    k.remove();
                                }
                            } while(true);
                            if(type != null)
                                hp.add(parent);
                        }
                    }
                }
            }
        } while(true);
    }

    private void assign_types_1_2()
        throws TypeException
    {
        for(Iterator localIt = stmtBody.getLocals().iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            TypeVariableBV var = typeVariable(local);
            if(var == null)
                local.setType(Scene.v().getObjectType());
            else
            if(var.depth() == 0)
            {
                if(var.type() == null)
                    TypeVariableBV.error("Type Error(5):  Variable without type");
                else
                    local.setType(var.type().type());
            } else
            {
                TypeVariableBV element = var.element();
                for(int j = 1; j < var.depth(); j++)
                    element = element.element();

                if(element.type() == null)
                    TypeVariableBV.error("Type Error(6):  Array variable without base type");
                else
                if(element.type().type() instanceof NullType)
                {
                    local.setType(NullType.v());
                } else
                {
                    Type t = element.type().type();
                    if(t instanceof IntType)
                        local.setType(var.approx().type());
                    else
                        local.setType(ArrayType.v(t, var.depth()));
                }
            }
        }

    }

    private void assign_types_3()
        throws TypeException
    {
        for(Iterator localIt = stmtBody.getLocals().iterator(); localIt.hasNext();)
        {
            Local local = (Local)localIt.next();
            TypeVariableBV var = typeVariable(local);
            if(var == null || var.approx() == null || var.approx().type() == null)
                local.setType(Scene.v().getObjectType());
            else
                local.setType(var.approx().type());
        }

    }

    private void check_constraints()
        throws TypeException
    {
        ConstraintCheckerBV checker = new ConstraintCheckerBV(this, false);
        StringBuffer s = null;
        for(Iterator stmtIt = stmtBody.getUnits().iterator(); stmtIt.hasNext();)
        {
            Stmt stmt = (Stmt)stmtIt.next();
            try
            {
                checker.check(stmt, stmtBody);
            }
            catch(TypeException e)
            {
                throw e;
            }
        }

    }

    private void check_and_fix_constraints()
        throws TypeException
    {
        ConstraintCheckerBV checker = new ConstraintCheckerBV(this, true);
        StringBuffer s = null;
        PatchingChain units = stmtBody.getUnits();
        Stmt stmts[] = new Stmt[units.size()];
        units.toArray(stmts);
        Stmt astmt[] = stmts;
        int i = astmt.length;
        for(int j = 0; j < i; j++)
        {
            Stmt stmt = astmt[j];
            try
            {
                checker.check(stmt, stmtBody);
            }
            catch(TypeException e)
            {
                throw e;
            }
        }

    }

    private void compute_approximate_types()
        throws TypeException
    {
        TreeSet workList = new TreeSet();
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariableBV var = (TypeVariableBV)iterator.next();
            if(var.type() != null)
                workList.add(var);
        } while(true);
        TypeVariableBV.computeApprox(workList);
        iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariableBV var = (TypeVariableBV)iterator.next();
            if(var.approx() == NULL)
                var.union(typeVariable(NULL));
            else
            if(var.approx() == null)
                var.union(typeVariable(NULL));
        } while(true);
    }

    private void compute_solved()
    {
        unsolved = new BitVector();
        solved = new BitVector();
        Iterator iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariableBV var = (TypeVariableBV)iterator.next();
            if(var.depth() == 0)
                if(var.type() == null)
                    unsolved.set(var.id());
                else
                    solved.set(var.id());
        } while(true);
    }

    private void refresh_solved()
        throws TypeException
    {
        unsolved = new BitVector();
        BitSetIterator varIt = unsolved.iterator();
        do
        {
            if(!varIt.hasNext())
                break;
            TypeVariableBV var = typeVariableForId(varIt.next());
            if(var.depth() == 0)
                if(var.type() == null)
                    unsolved.set(var.id());
                else
                    solved.set(var.id());
        } while(true);
    }

    private void categorize()
        throws TypeException
    {
        refresh_solved();
        single_soft_parent = new BitVector();
        single_hard_parent = new BitVector();
        multiple_parents = new BitVector();
        single_child_not_null = new BitVector();
        single_null_child = new BitVector();
        multiple_children = new BitVector();
        for(BitSetIterator i = unsolved.iterator(); i.hasNext();)
        {
            TypeVariableBV var = typeVariableForId(i.next());
            BitVector parents = var.parents();
            int size = parents.length();
            if(size == 0)
            {
                var.addParent(typeVariable(OBJECT));
                single_soft_parent.set(var.id());
            } else
            if(size == 1)
            {
                TypeVariableBV parent = typeVariableForId(parents.iterator().next());
                if(parent.type() == null)
                    single_soft_parent.set(var.id());
                else
                    single_hard_parent.set(var.id());
            } else
            {
                multiple_parents.set(var.id());
            }
            BitVector children = var.children();
            size = children.size();
            if(size == 0)
            {
                var.addChild(typeVariable(NULL));
                single_null_child.set(var.id());
            } else
            if(size == 1)
            {
                TypeVariableBV child = typeVariableForId(children.iterator().next());
                if(child.type() == NULL)
                    single_null_child.set(var.id());
                else
                    single_child_not_null.set(var.id());
            } else
            {
                multiple_children.set(var.id());
            }
        }

    }

    private void split_new()
    {
        LocalDefs defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(stmtBody);
        PatchingChain units = stmtBody.getUnits();
        Stmt stmts[] = new Stmt[units.size()];
        units.toArray(stmts);
        Stmt astmt[] = stmts;
        int i = astmt.length;
label0:
        for(int j = 0; j < i; j++)
        {
            Stmt stmt = astmt[j];
            if(!(stmt instanceof InvokeStmt))
                continue;
            InvokeStmt invoke = (InvokeStmt)stmt;
            if(!(invoke.getInvokeExpr() instanceof SpecialInvokeExpr))
                continue;
            SpecialInvokeExpr special = (SpecialInvokeExpr)invoke.getInvokeExpr();
            if(!special.getMethodRef().name().equals("<init>"))
                continue;
            List deflist = defs.getDefsOfAt((Local)special.getBase(), invoke);
            AssignStmt assign;
            do
            {
                if(deflist.size() != 1)
                    continue label0;
                Stmt stmt2 = (Stmt)deflist.get(0);
                if(!(stmt2 instanceof AssignStmt))
                    continue label0;
                assign = (AssignStmt)stmt2;
                if(!(assign.getRightOp() instanceof Local))
                    break;
                deflist = defs.getDefsOfAt((Local)assign.getRightOp(), assign);
            } while(true);
            if(assign.getRightOp() instanceof NewExpr)
            {
                Local newlocal = Jimple.v().newLocal("tmp", null);
                stmtBody.getLocals().add(newlocal);
                special.setBase(newlocal);
                units.insertAfter(Jimple.v().newAssignStmt(assign.getLeftOp(), newlocal), assign);
                assign.setLeftOp(newlocal);
            }
        }

    }

    public TypeVariableBV typeVariableForId(int idx)
    {
        return (TypeVariableBV)typeVariableList.get(idx);
    }

    public BitVector invalidIds()
    {
        return invalidIds;
    }

    public void invalidateId(int id)
    {
        invalidIds.set(id);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/TypeResolverBV);
    private final ClassHierarchy hierarchy;
    private final List typeVariableList = new ArrayList();
    private final BitVector invalidIds = new BitVector();
    private final Map typeVariableMap = new HashMap();
    private final JimpleBody stmtBody;
    final TypeNode NULL;
    private final TypeNode OBJECT;
    private static final boolean DEBUG = false;
    private BitVector unsolved;
    private BitVector solved;
    private BitVector single_soft_parent;
    private BitVector single_hard_parent;
    private BitVector multiple_parents;
    private BitVector single_child_not_null;
    private BitVector single_null_child;
    private BitVector multiple_children;

}
