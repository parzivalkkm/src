// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeResolver.java

package soot.jimple.toolkits.typing.integer;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.JimpleBody;
import soot.jimple.Stmt;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.typing.integer:
//            TypeException, TypeVariable, ConstraintCollector, ConstraintChecker, 
//            TypeNode, ClassHierarchy

public class TypeResolver
{

    private TypeResolver(JimpleBody stmtBody)
    {
        BOOLEAN = typeVariable(ClassHierarchy.v().BOOLEAN);
        BYTE = typeVariable(ClassHierarchy.v().BYTE);
        SHORT = typeVariable(ClassHierarchy.v().SHORT);
        CHAR = typeVariable(ClassHierarchy.v().CHAR);
        INT = typeVariable(ClassHierarchy.v().INT);
        TOP = typeVariable(ClassHierarchy.v().TOP);
        R0_1 = typeVariable(ClassHierarchy.v().R0_1);
        R0_127 = typeVariable(ClassHierarchy.v().R0_127);
        R0_32767 = typeVariable(ClassHierarchy.v().R0_32767);
        this.stmtBody = stmtBody;
    }

    public static void resolve(JimpleBody stmtBody)
    {
        try
        {
            TypeResolver resolver = new TypeResolver(stmtBody);
            resolver.resolve_step_1();
        }
        catch(TypeException e1)
        {
            try
            {
                TypeResolver resolver = new TypeResolver(stmtBody);
                resolver.resolve_step_2();
            }
            catch(TypeException e2)
            {
                StringWriter st = new StringWriter();
                PrintWriter pw = new PrintWriter(st);
                logger.error(e2.getMessage(), e2);
                pw.close();
                throw new RuntimeException(st.toString());
            }
        }
    }

    TypeVariable typeVariable(Local local)
    {
        TypeVariable result = (TypeVariable)typeVariableMap.get(local);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariable(id, this);
            typeVariableList.set(id, result);
            typeVariableMap.put(local, result);
        }
        return result;
    }

    public TypeVariable typeVariable(TypeNode typeNode)
    {
        TypeVariable result = (TypeVariable)typeVariableMap.get(typeNode);
        if(result == null)
        {
            int id = typeVariableList.size();
            typeVariableList.add(null);
            result = new TypeVariable(id, this, typeNode);
            typeVariableList.set(id, result);
            typeVariableMap.put(typeNode, result);
        }
        return result;
    }

    public TypeVariable typeVariable(Type type)
    {
        return typeVariable(ClassHierarchy.v().typeNode(type));
    }

    public TypeVariable typeVariable()
    {
        int id = typeVariableList.size();
        typeVariableList.add(null);
        TypeVariable result = new TypeVariable(id, this);
        typeVariableList.set(id, result);
        return result;
    }

    private void debug_vars(String s)
    {
    }

    private void resolve_step_1()
        throws TypeException
    {
        collect_constraints_1();
        debug_vars("constraints");
        compute_approximate_types();
        merge_connected_components();
        debug_vars("components");
        merge_single_constraints();
        debug_vars("single");
        assign_types_1();
        debug_vars("assign");
        check_and_fix_constraints();
    }

    private void resolve_step_2()
        throws TypeException
    {
        collect_constraints_2();
        compute_approximate_types();
        assign_types_2();
        check_and_fix_constraints();
    }

    private void collect_constraints_1()
    {
        ConstraintCollector collector = new ConstraintCollector(this, true);
        Stmt stmt;
        for(Iterator iterator = stmtBody.getUnits().iterator(); iterator.hasNext(); collector.collect(stmt, stmtBody))
        {
            Unit u = (Unit)iterator.next();
            stmt = (Stmt)u;
        }

    }

    private void collect_constraints_2()
    {
        ConstraintCollector collector = new ConstraintCollector(this, false);
        Stmt stmt;
        for(Iterator iterator = stmtBody.getUnits().iterator(); iterator.hasNext(); collector.collect(stmt, stmtBody))
        {
            Unit u = (Unit)iterator.next();
            stmt = (Stmt)u;
        }

    }

    private void merge_connected_components()
        throws TypeException
    {
        compute_solved();
    }

    private void merge_single_constraints()
        throws TypeException
    {
        for(boolean modified = true; modified;)
        {
            modified = false;
            refresh_solved();
            Iterator iterator = unsolved.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                TypeVariable var = (TypeVariable)iterator.next();
                var.fixChildren();
                TypeNode lca = null;
                List children_to_remove = new LinkedList();
                Iterator iterator7 = var.children().iterator();
                do
                {
                    if(!iterator7.hasNext())
                        break;
                    TypeVariable child = (TypeVariable)iterator7.next();
                    TypeNode type = child.type();
                    if(type != null)
                    {
                        children_to_remove.add(child);
                        lca = lca != null ? lca.lca_1(type) : type;
                    }
                } while(true);
                if(lca != null)
                {
                    TypeVariable child;
                    for(Iterator iterator8 = children_to_remove.iterator(); iterator8.hasNext(); var.removeChild(child))
                        child = (TypeVariable)iterator8.next();

                    var.addChild(typeVariable(lca));
                }
                if(var.children().size() == 1)
                {
                    TypeVariable child = (TypeVariable)var.children().get(0);
                    TypeNode type = child.type();
                    if(type == null || type.type() != null)
                    {
                        var.union(child);
                        modified = true;
                    }
                }
            } while(true);
            if(!modified)
            {
                Iterator iterator1 = unsolved.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator1.next();
                    var.fixParents();
                    TypeNode gcd = null;
                    List parents_to_remove = new LinkedList();
                    Iterator iterator9 = var.parents().iterator();
                    do
                    {
                        if(!iterator9.hasNext())
                            break;
                        TypeVariable parent = (TypeVariable)iterator9.next();
                        TypeNode type = parent.type();
                        if(type != null)
                        {
                            parents_to_remove.add(parent);
                            gcd = gcd != null ? gcd.gcd_1(type) : type;
                        }
                    } while(true);
                    if(gcd != null)
                    {
                        TypeVariable parent;
                        for(Iterator iterator10 = parents_to_remove.iterator(); iterator10.hasNext(); var.removeParent(parent))
                            parent = (TypeVariable)iterator10.next();

                        var.addParent(typeVariable(gcd));
                    }
                    if(var.parents().size() == 1)
                    {
                        TypeVariable parent = (TypeVariable)var.parents().get(0);
                        TypeNode type = parent.type();
                        if(type == null || type.type() != null)
                        {
                            var.union(parent);
                            modified = true;
                        }
                    }
                } while(true);
            }
            if(!modified)
            {
                Iterator iterator2 = unsolved.iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator2.next();
                    if(var.type() == null)
                    {
                        TypeNode inv_approx = var.inv_approx();
                        if(inv_approx != null && inv_approx.type() != null)
                        {
                            var.union(typeVariable(inv_approx));
                            modified = true;
                        }
                    }
                } while(true);
            }
            if(!modified)
            {
                Iterator iterator3 = unsolved.iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator3.next();
                    if(var.type() == null)
                    {
                        TypeNode approx = var.approx();
                        if(approx != null && approx.type() != null)
                        {
                            var.union(typeVariable(approx));
                            modified = true;
                        }
                    }
                } while(true);
            }
            if(!modified)
            {
                Iterator iterator4 = unsolved.iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator4.next();
                    if(var.type() == null && var.approx() == ClassHierarchy.v().R0_32767)
                    {
                        var.union(SHORT);
                        modified = true;
                    }
                } while(true);
            }
            if(!modified)
            {
                Iterator iterator5 = unsolved.iterator();
                do
                {
                    if(!iterator5.hasNext())
                        break;
                    TypeVariable var = (TypeVariable)iterator5.next();
                    if(var.type() == null && var.approx() == ClassHierarchy.v().R0_127)
                    {
                        var.union(BYTE);
                        modified = true;
                    }
                } while(true);
            }
            if(!modified)
            {
                Iterator iterator6 = R0_1.parents().iterator();
                while(iterator6.hasNext()) 
                {
                    TypeVariable var = (TypeVariable)iterator6.next();
                    if(var.type() == null && var.approx() == ClassHierarchy.v().R0_1)
                    {
                        var.union(BOOLEAN);
                        modified = true;
                    }
                }
            }
        }

    }

    private void assign_types_1()
        throws TypeException
    {
        Iterator iterator = stmtBody.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local local = (Local)iterator.next();
            if(local.getType() instanceof IntegerType)
            {
                TypeVariable var = typeVariable(local);
                TypeNode type = var.type();
                if(type == null || type.type() == null)
                    TypeVariable.error("Type Error(21):  Variable without type");
                else
                    local.setType(type.type());
            }
        } while(true);
    }

    private void assign_types_2()
        throws TypeException
    {
        Iterator iterator = stmtBody.getLocals().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Local local = (Local)iterator.next();
            if(local.getType() instanceof IntegerType)
            {
                TypeVariable var = typeVariable(local);
                TypeNode inv_approx = var.inv_approx();
                if(inv_approx != null && inv_approx.type() != null)
                {
                    local.setType(inv_approx.type());
                } else
                {
                    TypeNode approx = var.approx();
                    if(approx.type() != null)
                        local.setType(approx.type());
                    else
                    if(approx == ClassHierarchy.v().R0_1)
                        local.setType(BooleanType.v());
                    else
                    if(approx == ClassHierarchy.v().R0_127)
                        local.setType(ByteType.v());
                    else
                        local.setType(ShortType.v());
                }
            }
        } while(true);
    }

    private void check_constraints()
        throws TypeException
    {
        ConstraintChecker checker = new ConstraintChecker(this, false);
        StringBuilder s = null;
        for(Iterator iterator = stmtBody.getUnits().iterator(); iterator.hasNext();)
        {
            Unit stmt = (Unit)iterator.next();
            try
            {
                checker.check((Stmt)stmt, stmtBody);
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
        ConstraintChecker checker = new ConstraintChecker(this, true);
        StringBuilder s = null;
        for(Iterator it = stmtBody.getUnits().snapshotIterator(); it.hasNext();)
        {
            Unit stmt = (Unit)it.next();
            try
            {
                checker.check((Stmt)stmt, stmtBody);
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
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.type() != null)
                workList.add(var);
        } while(true);
        TypeVariable.computeApprox(workList);
        workList = new TreeSet();
        iterator = typeVariableList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.type() != null)
                workList.add(var);
        } while(true);
        TypeVariable.computeInvApprox(workList);
        workList = typeVariableList.iterator();
        do
        {
            if(!workList.hasNext())
                break;
            TypeVariable var = (TypeVariable)workList.next();
            if(var.approx() == null)
                var.union(INT);
        } while(true);
    }

    private void compute_solved()
    {
        Set unsolved_set = new TreeSet();
        Set solved_set = new TreeSet();
        for(Iterator iterator = typeVariableList.iterator(); iterator.hasNext();)
        {
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.type() == null)
                unsolved_set.add(var);
            else
                solved_set.add(var);
        }

        solved = solved_set;
        unsolved = unsolved_set;
    }

    private void refresh_solved()
        throws TypeException
    {
        Set unsolved_set = new TreeSet();
        Set solved_set = new TreeSet(solved);
        for(Iterator iterator = unsolved.iterator(); iterator.hasNext();)
        {
            TypeVariable var = (TypeVariable)iterator.next();
            if(var.type() == null)
                unsolved_set.add(var);
            else
                solved_set.add(var);
        }

        solved = solved_set;
        unsolved = unsolved_set;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/integer/TypeResolver);
    private static final boolean DEBUG = false;
    private static final boolean IMPERFORMANT_TYPE_CHECK = false;
    private final List typeVariableList = new ArrayList();
    private final Map typeVariableMap = new HashMap();
    final TypeVariable BOOLEAN;
    final TypeVariable BYTE;
    final TypeVariable SHORT;
    final TypeVariable CHAR;
    final TypeVariable INT;
    final TypeVariable TOP;
    final TypeVariable R0_1;
    final TypeVariable R0_127;
    final TypeVariable R0_32767;
    private final JimpleBody stmtBody;
    private Collection unsolved;
    private Collection solved;

}
