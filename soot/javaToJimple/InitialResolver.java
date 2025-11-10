// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitialResolver.java

package soot.javaToJimple;

import java.util.*;
import polyglot.ast.*;
import polyglot.frontend.*;
import polyglot.types.*;
import polyglot.util.IdentityKey;
import soot.*;
import soot.tagkit.InnerClassTag;
import soot.tagkit.Tag;

// Referenced classes of package soot.javaToJimple:
//            JimpleBodyBuilderFactory, JavaToJimple, ClassDeclFinder, ClassResolver, 
//            BiMap, InnerClassInfoFinder, MethodFinalsChecker, AnonLocalClassInfo, 
//            IInitialResolver, Util, AbstractJBBFactory

public class InitialResolver
    implements IInitialResolver
{

    public void addToAnonConstructorMap(New anonNew, ConstructorInstance ci)
    {
        if(anonConstructorMap == null)
            anonConstructorMap = new HashMap();
        anonConstructorMap.put(anonNew, ci);
    }

    public ConstructorInstance getConstructorForAnon(New anonNew)
    {
        if(anonConstructorMap == null)
            return null;
        else
            return (ConstructorInstance)anonConstructorMap.get(anonNew);
    }

    public void setJBBFactory(AbstractJBBFactory jbbFactory)
    {
        this.jbbFactory = jbbFactory;
    }

    public AbstractJBBFactory getJBBFactory()
    {
        return jbbFactory;
    }

    public boolean hasASTForSootName(String name)
    {
        if(sootNameToAST == null)
            return false;
        return sootNameToAST.containsKey(name);
    }

    public void setASTForSootName(String name)
    {
        if(!hasASTForSootName(name))
        {
            throw new RuntimeException("Can only set AST for name if it exists.You should probably not be calling this method unless you know what you're doing!");
        } else
        {
            setAst((Node)sootNameToAST.get(name));
            return;
        }
    }

    public InitialResolver(soot.Singletons.Global g)
    {
        privateAccessCounter = 0;
        sootNameToAST = null;
        jbbFactory = new JimpleBodyBuilderFactory();
    }

    public static InitialResolver v()
    {
        return G.v().soot_javaToJimple_InitialResolver();
    }

    public void formAst(String fullPath, List locations, String className)
    {
        JavaToJimple jtj = new JavaToJimple();
        ExtensionInfo extInfo = jtj.initExtInfo(fullPath, locations);
        if(compiler == null)
            compiler = new Compiler(extInfo);
        astNode = jtj.compile(compiler, fullPath, extInfo);
        resolveAST();
    }

    public void setAst(Node ast)
    {
        astNode = ast;
    }

    public Node getAst()
    {
        return astNode;
    }

    private void makeASTMap()
    {
        ClassDeclFinder finder = new ClassDeclFinder();
        astNode.visit(finder);
        ClassType type;
        for(Iterator it = finder.declsFound().iterator(); it.hasNext(); addNameToAST(Util.getSootType(type).toString()))
        {
            ClassDecl decl = (ClassDecl)it.next();
            type = decl.type();
            if(!type.flags().isInterface())
                continue;
            if(interfacesList == null)
                interfacesList = new ArrayList();
            interfacesList.add(Util.getSootType(type).toString());
        }

    }

    protected void addNameToAST(String name)
    {
        if(sootNameToAST == null)
            sootNameToAST = new HashMap();
        sootNameToAST.put(name, astNode);
    }

    public void resolveAST()
    {
        buildInnerClassInfo();
        if(astNode instanceof SourceFile)
            createClassToSourceMap((SourceFile)astNode);
    }

    public IInitialResolver.Dependencies resolveFromJavaFile(SootClass sc)
    {
        IInitialResolver.Dependencies dependencies = new IInitialResolver.Dependencies();
        ClassResolver cr = new ClassResolver(sc, dependencies.typesToSignature);
        if(astNode instanceof SourceFile)
            cr.createSource((SourceFile)astNode);
        cr.addSourceFileTag(sc);
        makeASTMap();
        return dependencies;
    }

    private void createClassToSourceMap(SourceFile src)
    {
        String srcName = src.source().path();
        String srcFileName = null;
        if(src.package_() != null)
        {
            String slashedPkg = src.package_().package_().fullName().replaceAll(".", System.getProperty("file.separator"));
            srcFileName = srcName.substring(srcName.lastIndexOf(slashedPkg));
        } else
        {
            srcFileName = srcName.substring(srcName.lastIndexOf(System.getProperty("file.separator")) + 1);
        }
        ArrayList list = new ArrayList();
        ClassDecl nextDecl;
        for(Iterator it = src.decls().iterator(); it.hasNext(); addToClassToSourceMap(Util.getSootType(nextDecl.type()).toString(), srcFileName))
            nextDecl = (ClassDecl)it.next();

    }

    private void createLocalAndAnonClassNames(ArrayList anonBodyList, ArrayList localClassDeclList)
    {
        for(Iterator anonBodyIt = anonBodyList.iterator(); anonBodyIt.hasNext(); createAnonClassName((New)anonBodyIt.next()));
        for(Iterator localClassDeclIt = localClassDeclList.iterator(); localClassDeclIt.hasNext(); createLocalClassName((LocalClassDecl)localClassDeclIt.next()));
    }

    protected int getNextAnonNum()
    {
        if(anonTypeMap == null)
            return 1;
        else
            return anonTypeMap.size() + 1;
    }

    private void createAnonClassName(New nextNew)
    {
        if(anonClassMap == null)
            anonClassMap = new BiMap();
        if(anonTypeMap == null)
            anonTypeMap = new HashMap();
        if(!anonClassMap.containsKey(nextNew))
        {
            int nextAvailNum = 1;
            ClassType outerToMatch;
            for(outerToMatch = nextNew.anonType().outer(); outerToMatch.isNested(); outerToMatch = outerToMatch.outer());
            if(!anonTypeMap.isEmpty())
            {
                Iterator matchIt = anonTypeMap.keySet().iterator();
                do
                {
                    if(!matchIt.hasNext())
                        break;
                    ClassType pType = (ClassType)((IdentityKey)matchIt.next()).object();
                    ClassType outerMatch;
                    for(outerMatch = pType.outer(); outerMatch.isNested(); outerMatch = outerMatch.outer());
                    if(outerMatch.equals(outerToMatch))
                    {
                        int numFound = getAnonClassNum((String)anonTypeMap.get(new IdentityKey(pType)));
                        if(numFound >= nextAvailNum)
                            nextAvailNum = numFound + 1;
                    }
                } while(true);
            }
            String realName = (new StringBuilder()).append(outerToMatch.fullName()).append("$").append(nextAvailNum).toString();
            anonClassMap.put(nextNew, realName);
            anonTypeMap.put(new IdentityKey(nextNew.anonType()), realName);
            addNameToAST(realName);
        }
    }

    private void createLocalClassName(LocalClassDecl lcd)
    {
        if(localClassMap == null)
            localClassMap = new BiMap();
        if(localTypeMap == null)
            localTypeMap = new HashMap();
        if(!localClassMap.containsKey(lcd))
        {
            int nextAvailNum = 1;
            ClassType outerToMatch;
            for(outerToMatch = lcd.decl().type().outer(); outerToMatch.isNested(); outerToMatch = outerToMatch.outer());
            if(!localTypeMap.isEmpty())
            {
                Iterator matchIt = localTypeMap.keySet().iterator();
                do
                {
                    if(!matchIt.hasNext())
                        break;
                    ClassType pType = (ClassType)((IdentityKey)matchIt.next()).object();
                    ClassType outerMatch;
                    for(outerMatch = pType.outer(); outerMatch.isNested(); outerMatch = outerMatch.outer());
                    if(outerMatch.equals(outerToMatch))
                    {
                        int numFound = getLocalClassNum((String)localTypeMap.get(new IdentityKey(pType)), lcd.decl().name());
                        if(numFound >= nextAvailNum)
                            nextAvailNum = numFound + 1;
                    }
                } while(true);
            }
            String realName = (new StringBuilder()).append(outerToMatch.fullName()).append("$").append(nextAvailNum).append(lcd.decl().name()).toString();
            localClassMap.put(lcd, realName);
            localTypeMap.put(new IdentityKey(lcd.decl().type()), realName);
            addNameToAST(realName);
        }
    }

    private int getLocalClassNum(String realName, String simpleName)
    {
        int dIndex = realName.indexOf("$");
        int nIndex = realName.indexOf(simpleName, dIndex);
        if(nIndex == -1)
            return 0;
        if(dIndex == -1)
            throw new RuntimeException((new StringBuilder()).append("Matching an incorrectly named local inner class: ").append(realName).toString());
        String numString = realName.substring(dIndex + 1, nIndex);
        for(int i = 0; i < numString.length(); i++)
            if(!Character.isDigit(numString.charAt(i)))
                return 0;

        return (new Integer(numString)).intValue();
    }

    private int getAnonClassNum(String realName)
    {
        int dIndex = realName.indexOf("$");
        if(dIndex == -1)
            throw new RuntimeException((new StringBuilder()).append("Matching an incorrectly named anon inner class: ").append(realName).toString());
        else
            return (new Integer(realName.substring(dIndex + 1))).intValue();
    }

    private void addToClassToSourceMap(String className, String sourceName)
    {
        if(classToSourceMap == null)
            classToSourceMap = new HashMap();
        classToSourceMap.put(className, sourceName);
    }

    public boolean hasClassInnerTag(SootClass sc, String innerName)
    {
        for(Iterator it = sc.getTags().iterator(); it.hasNext();)
        {
            Tag t = (Tag)it.next();
            if(t instanceof InnerClassTag)
            {
                InnerClassTag tag = (InnerClassTag)t;
                if(tag.getInnerClass().equals(innerName))
                    return true;
            }
        }

        return false;
    }

    private void buildInnerClassInfo()
    {
        InnerClassInfoFinder icif = new InnerClassInfoFinder();
        astNode.visit(icif);
        createLocalAndAnonClassNames(icif.anonBodyList(), icif.localClassDeclList());
        buildFinalLocalMap(icif.memberList());
    }

    private void buildFinalLocalMap(ArrayList memberList)
    {
        for(Iterator it = memberList.iterator(); it.hasNext(); handleFinalLocals((ClassMember)it.next()));
    }

    private void handleFinalLocals(ClassMember member)
    {
        MethodFinalsChecker mfc = new MethodFinalsChecker();
        member.visit(mfc);
        if(cCallList == null)
            cCallList = new ArrayList();
        cCallList.addAll(mfc.ccallList());
        AnonLocalClassInfo alci = new AnonLocalClassInfo();
        if(member instanceof ProcedureDecl)
        {
            ProcedureDecl procedure = (ProcedureDecl)member;
            alci.finalLocalsAvail(mfc.finalLocals());
            if(procedure.flags().isStatic())
                alci.inStaticMethod(true);
        } else
        if(member instanceof FieldDecl)
        {
            alci.finalLocalsAvail(new ArrayList());
            if(((FieldDecl)member).flags().isStatic())
                alci.inStaticMethod(true);
        } else
        if(member instanceof Initializer)
        {
            alci.finalLocalsAvail(mfc.finalLocals());
            if(((Initializer)member).flags().isStatic())
                alci.inStaticMethod(true);
        }
        if(finalLocalInfo == null)
            finalLocalInfo = new HashMap();
        Iterator it = mfc.inners().iterator();
        do
        {
            if(!it.hasNext())
                break;
            ClassType cType = (ClassType)((IdentityKey)it.next()).object();
            HashMap typeToLocalUsed = mfc.typeToLocalsUsed();
            ArrayList localsUsed = new ArrayList();
            if(typeToLocalUsed.containsKey(new IdentityKey(cType)))
            {
                ArrayList localsNeeded = (ArrayList)typeToLocalUsed.get(new IdentityKey(cType));
                Iterator usesIt = localsNeeded.iterator();
                do
                {
                    if(!usesIt.hasNext())
                        break;
                    LocalInstance li = (LocalInstance)((IdentityKey)usesIt.next()).object();
                    if(alci.finalLocalsAvail().contains(new IdentityKey(li)))
                        localsUsed.add(new IdentityKey(li));
                } while(true);
            }
            AnonLocalClassInfo info = new AnonLocalClassInfo();
            info.inStaticMethod(alci.inStaticMethod());
            info.finalLocalsAvail(localsUsed);
            if(!finalLocalInfo.containsKey(new IdentityKey(cType)))
                finalLocalInfo.put(new IdentityKey(cType), info);
        } while(true);
    }

    public boolean isAnonInCCall(ClassType anonType)
    {
        Iterator it = cCallList.iterator();
label0:
        do
            if(it.hasNext())
            {
                ConstructorCall cCall = (ConstructorCall)it.next();
                Iterator argsIt = cCall.arguments().iterator();
                Object next;
                do
                {
                    if(!argsIt.hasNext())
                        continue label0;
                    next = argsIt.next();
                } while(!(next instanceof New) || ((New)next).anonType() == null || !((New)next).anonType().equals(anonType));
                break;
            } else
            {
                return false;
            }
        while(true);
        return true;
    }

    public BiMap getAnonClassMap()
    {
        return anonClassMap;
    }

    public BiMap getLocalClassMap()
    {
        return localClassMap;
    }

    public HashMap getAnonTypeMap()
    {
        return anonTypeMap;
    }

    public HashMap getLocalTypeMap()
    {
        return localTypeMap;
    }

    public HashMap finalLocalInfo()
    {
        return finalLocalInfo;
    }

    public int getNextPrivateAccessCounter()
    {
        int res = privateAccessCounter;
        privateAccessCounter++;
        return res;
    }

    public ArrayList getHasOuterRefInInit()
    {
        return hasOuterRefInInit;
    }

    public void setHasOuterRefInInit(ArrayList list)
    {
        hasOuterRefInInit = list;
    }

    public HashMap specialAnonMap()
    {
        return specialAnonMap;
    }

    public void setSpecialAnonMap(HashMap map)
    {
        specialAnonMap = map;
    }

    public void hierarchy(FastHierarchy fh)
    {
        hierarchy = fh;
    }

    public FastHierarchy hierarchy()
    {
        return hierarchy;
    }

    public HashMap getInnerClassInfoMap()
    {
        return innerClassInfoMap;
    }

    public void setInnerClassInfoMap(HashMap map)
    {
        innerClassInfoMap = map;
    }

    protected HashMap classToSourceMap()
    {
        return classToSourceMap;
    }

    public void addToPrivateFieldGetAccessMap(Field field, SootMethod meth)
    {
        if(privateFieldGetAccessMap == null)
            privateFieldGetAccessMap = new HashMap();
        privateFieldGetAccessMap.put(new IdentityKey(field.fieldInstance()), meth);
    }

    public HashMap getPrivateFieldGetAccessMap()
    {
        return privateFieldGetAccessMap;
    }

    public void addToPrivateFieldSetAccessMap(Field field, SootMethod meth)
    {
        if(privateFieldSetAccessMap == null)
            privateFieldSetAccessMap = new HashMap();
        privateFieldSetAccessMap.put(new IdentityKey(field.fieldInstance()), meth);
    }

    public HashMap getPrivateFieldSetAccessMap()
    {
        return privateFieldSetAccessMap;
    }

    public void addToPrivateMethodGetAccessMap(Call call, SootMethod meth)
    {
        if(privateMethodGetAccessMap == null)
            privateMethodGetAccessMap = new HashMap();
        privateMethodGetAccessMap.put(new IdentityKey(call.methodInstance()), meth);
    }

    public HashMap getPrivateMethodGetAccessMap()
    {
        return privateMethodGetAccessMap;
    }

    public ArrayList getInterfacesList()
    {
        return interfacesList;
    }

    private Node astNode;
    private Compiler compiler;
    private BiMap anonClassMap;
    private HashMap anonTypeMap;
    private BiMap localClassMap;
    private HashMap localTypeMap;
    private int privateAccessCounter;
    private HashMap finalLocalInfo;
    private HashMap sootNameToAST;
    private ArrayList hasOuterRefInInit;
    private HashMap classToSourceMap;
    private HashMap specialAnonMap;
    private HashMap privateFieldGetAccessMap;
    private HashMap privateFieldSetAccessMap;
    private HashMap privateMethodGetAccessMap;
    private ArrayList interfacesList;
    private ArrayList cCallList;
    private HashMap anonConstructorMap;
    private FastHierarchy hierarchy;
    private AbstractJBBFactory jbbFactory;
    private static final int NO_MATCH = 0;
    private HashMap innerClassInfoMap;
}
