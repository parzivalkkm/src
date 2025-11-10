// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JastAddInitialResolver.java

package soot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.JastAddJ.BodyDecl;
import soot.JastAddJ.CompilationUnit;
import soot.JastAddJ.ConstructorDecl;
import soot.JastAddJ.MethodDecl;
import soot.JastAddJ.Problem;
import soot.JastAddJ.Program;
import soot.JastAddJ.TypeDecl;
import soot.javaToJimple.IInitialResolver;

// Referenced classes of package soot:
//            CompilationDeathException, SootClass, SootMethod, G, 
//            SootResolver, Singletons, MethodSource, Body

public class JastAddInitialResolver
    implements IInitialResolver
{

    public JastAddInitialResolver(Singletons.Global g)
    {
        classNameToCU = new HashMap();
    }

    public static JastAddInitialResolver v()
    {
        return G.v().soot_JastAddInitialResolver();
    }

    public void formAst(String fullPath, List locations, String className)
    {
        Program program = SootResolver.v().getProgram();
        CompilationUnit u = program.getCachedOrLoadCompilationUnit(fullPath);
        if(u != null && !u.isResolved)
        {
            u.isResolved = true;
            ArrayList errors = new ArrayList();
            u.errorCheck(errors);
            if(!errors.isEmpty())
            {
                Problem p;
                for(Iterator iterator = errors.iterator(); iterator.hasNext(); logger.debug((new StringBuilder()).append("").append(p).toString()))
                    p = (Problem)iterator.next();

                throw new CompilationDeathException(0, "there were errors during parsing and/or type checking (JastAdd frontend)");
            }
            u.transformation();
            u.jimplify1phase1();
            u.jimplify1phase2();
            HashSet types = new HashSet();
            TypeDecl typeDecl;
            for(Iterator iterator1 = u.getTypeDecls().iterator(); iterator1.hasNext(); collectTypeDecl(typeDecl, types))
                typeDecl = (TypeDecl)iterator1.next();

            if(types.isEmpty())
            {
                classNameToCU.put(className, u);
            } else
            {
                SootClass sc;
                for(Iterator iterator2 = types.iterator(); iterator2.hasNext(); classNameToCU.put(sc.getName(), u))
                    sc = (SootClass)iterator2.next();

            }
        }
    }

    private void collectTypeDecl(TypeDecl typeDecl, HashSet types)
    {
        types.add(typeDecl.getSootClassDecl());
        TypeDecl nestedType;
        for(Iterator iterator = typeDecl.nestedTypes().iterator(); iterator.hasNext(); collectTypeDecl(nestedType, types))
            nestedType = (TypeDecl)iterator.next();

    }

    private TypeDecl findNestedTypeDecl(TypeDecl typeDecl, SootClass sc)
    {
        if(typeDecl.sootClass() == sc)
            return typeDecl;
        for(Iterator iterator = typeDecl.nestedTypes().iterator(); iterator.hasNext();)
        {
            TypeDecl nestedType = (TypeDecl)iterator.next();
            TypeDecl t = findNestedTypeDecl(nestedType, sc);
            if(t != null)
                return t;
        }

        return null;
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolveFromJavaFile(SootClass sootclass)
    {
        CompilationUnit u = (CompilationUnit)classNameToCU.get(sootclass.getName());
        if(u == null)
            throw new RuntimeException((new StringBuilder()).append("Error: couldn't find class: ").append(sootclass.getName()).append(" are the packages set properly?").toString());
        HashSet types = new HashSet();
        TypeDecl typeDecl;
        for(Iterator iterator = u.getTypeDecls().iterator(); iterator.hasNext(); collectTypeDecl(typeDecl, types))
            typeDecl = (TypeDecl)iterator.next();

        soot.javaToJimple.IInitialResolver.Dependencies deps = new soot.javaToJimple.IInitialResolver.Dependencies();
        u.collectTypesToHierarchy(deps.typesToHierarchy);
        u.collectTypesToSignatures(deps.typesToSignature);
        for(Iterator iterator1 = types.iterator(); iterator1.hasNext();)
        {
            SootClass sc = (SootClass)iterator1.next();
            Iterator iterator2 = sc.getMethods().iterator();
            while(iterator2.hasNext()) 
            {
                SootMethod m = (SootMethod)iterator2.next();
                m.setSource(new MethodSource() {

                    public Body getBody(SootMethod m, String phaseName)
                    {
                        SootClass sc;
                        Iterator iterator3;
                        sc = m.getDeclaringClass();
                        CompilationUnit u = (CompilationUnit)classNameToCU.get(sc.getName());
                        iterator3 = u.getTypeDecls().iterator();
_L2:
                        Iterator iterator4;
                        if(!iterator3.hasNext())
                            break MISSING_BLOCK_LABEL_209;
                        TypeDecl typeDecl = (TypeDecl)iterator3.next();
                        typeDecl = findNestedTypeDecl(typeDecl, sc);
                        if(typeDecl == null)
                            continue; /* Loop/switch isn't completed */
                        if(typeDecl.clinit == m)
                        {
                            typeDecl.jimplify2clinit();
                            return m.getActiveBody();
                        }
                        iterator4 = typeDecl.getBodyDecls().iterator();
_L4:
                        BodyDecl bodyDecl;
                        MethodDecl methodDecl;
                        do
                        {
                            if(!iterator4.hasNext())
                                continue; /* Loop/switch isn't completed */
                            bodyDecl = (BodyDecl)iterator4.next();
                            if(!(bodyDecl instanceof MethodDecl))
                                continue; /* Loop/switch isn't completed */
                            methodDecl = (MethodDecl)bodyDecl;
                        } while(!m.equals(methodDecl.sootMethod));
                        break; /* Loop/switch isn't completed */
                        if(true) goto _L2; else goto _L1
_L1:
                        methodDecl.jimplify2();
                        return m.getActiveBody();
                        if(!(bodyDecl instanceof ConstructorDecl)) goto _L4; else goto _L3
_L3:
                        ConstructorDecl constrDecl = (ConstructorDecl)bodyDecl;
                        if(!m.equals(constrDecl.sootMethod)) goto _L4; else goto _L5
_L5:
                        constrDecl.jimplify2();
                        return m.getActiveBody();
                        throw new RuntimeException((new StringBuilder()).append("Could not find body for ").append(m.getSignature()).append(" in ").append(m.getDeclaringClass().getName()).toString());
                    }

                    final JastAddInitialResolver this$0;

            
            {
                this.this$0 = JastAddInitialResolver.this;
                super();
            }
                }
);
            }
        }

        return deps;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/JastAddInitialResolver);
    protected Map classNameToCU;


}
