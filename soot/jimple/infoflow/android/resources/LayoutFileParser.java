// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LayoutFileParser.java

package soot.jimple.infoflow.android.resources;

import java.io.InputStream;
import java.util.*;
import org.slf4j.Logger;
import pxb.android.axml.AxmlVisitor;
import soot.*;
import soot.jimple.infoflow.android.axml.*;
import soot.jimple.infoflow.android.axml.parsers.AXML20Parser;
import soot.jimple.infoflow.android.resources.controls.AndroidLayoutControl;
import soot.jimple.infoflow.android.resources.controls.LayoutControlFactory;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.android.resources:
//            AbstractResourceParser, ARSCFileParser, IResourceHandler

public class LayoutFileParser extends AbstractResourceParser
{

    public LayoutFileParser(String packageName, ARSCFileParser resParser)
    {
        loadOnlySensitiveControls = false;
        scViewGroup = null;
        scView = null;
        scWebView = null;
        controlFactory = new LayoutControlFactory();
        this.packageName = packageName;
        this.resParser = resParser;
    }

    private boolean isRealClass(SootClass sc)
    {
        if(sc == null)
            return false;
        else
            return !sc.isPhantom() || sc.getMethodCount() != 0 || sc.getFieldCount() != 0;
    }

    private SootClass getLayoutClass(String className)
    {
        if(className.startsWith(";"))
            className = className.substring(1);
        if(className.contains("(") || className.contains("<") || className.contains("/"))
        {
            logger.warn("Invalid class name %s", className);
            return null;
        }
        SootClass sc = Scene.v().forceResolve(className, 3);
        if((sc == null || sc.isPhantom()) && !packageName.isEmpty())
            sc = Scene.v().forceResolve((new StringBuilder()).append(packageName).append(".").append(className).toString(), 3);
        if(!isRealClass(sc))
            sc = Scene.v().forceResolve((new StringBuilder()).append("android.view.").append(className).toString(), 3);
        if(!isRealClass(sc))
            sc = Scene.v().forceResolve((new StringBuilder()).append("android.widget.").append(className).toString(), 3);
        if(!isRealClass(sc))
            sc = Scene.v().forceResolve((new StringBuilder()).append("android.webkit.").append(className).toString(), 3);
        if(!isRealClass(sc))
            return null;
        else
            return sc;
    }

    private boolean isLayoutClass(SootClass theClass)
    {
        return theClass != null && Scene.v().getOrMakeFastHierarchy().canStoreType(theClass.getType(), scViewGroup.getType());
    }

    private boolean isViewClass(SootClass theClass)
    {
        if(theClass == null)
            return false;
        if(Scene.v().getOrMakeFastHierarchy().canStoreType(theClass.getType(), scView.getType()))
            return true;
        if(Scene.v().getOrMakeFastHierarchy().canStoreType(theClass.getType(), scWebView.getType()))
        {
            return true;
        } else
        {
            logger.warn(String.format("Layout class %s is not derived from android.view.View", new Object[] {
                theClass.getName()
            }));
            return false;
        }
    }

    private void addCallbackMethod(String layoutFile, String callback)
    {
        layoutFile = layoutFile.replace("/layout-large/", "/layout/");
        callbackMethods.put(layoutFile, callback);
        if(includeDependencies.containsKey(layoutFile))
        {
            String target;
            for(Iterator iterator = includeDependencies.get(layoutFile).iterator(); iterator.hasNext(); addCallbackMethod(target, callback))
                target = (String)iterator.next();

        }
    }

    private void addFragment(String layoutFile, SootClass fragment)
    {
        if(fragment == null)
            return;
        layoutFile = layoutFile.replace("/layout-large/", "/layout/");
        fragments.put(layoutFile, fragment);
        if(includeDependencies.containsKey(layoutFile))
        {
            String target;
            for(Iterator iterator = includeDependencies.get(layoutFile).iterator(); iterator.hasNext(); addFragment(target, fragment))
                target = (String)iterator.next();

        }
    }

    public void parseLayoutFile(final String fileName)
    {
        Transform transform = new Transform("wjtp.lfp", new SceneTransformer() {

            protected void internalTransform(String phaseName, Map options)
            {
                parseLayoutFileDirect(fileName);
            }

            final String val$fileName;
            final LayoutFileParser this$0;

            
            {
                this.this$0 = LayoutFileParser.this;
                fileName = s;
                super();
            }
        }
);
        PackManager.v().getPack("wjtp").add(transform);
    }

    public void parseLayoutFileDirect(String fileName)
    {
        handleAndroidResourceFiles(fileName, null, new IResourceHandler() {

            public void handleResourceFile(String fileName, Set fileNameFilter, InputStream stream)
            {
                if(!fileName.startsWith("res/layout") && !fileName.startsWith("res/navigation"))
                    return;
                if(!fileName.endsWith(".xml"))
                {
                    logger.warn(String.format("Skipping file %s in layout folder...", new Object[] {
                        fileName
                    }));
                    return;
                }
                scViewGroup = Scene.v().getSootClassUnsafe("android.view.ViewGroup");
                scView = Scene.v().getSootClassUnsafe("android.view.View");
                scWebView = Scene.v().getSootClassUnsafe("android.webkit.WebView");
                String entryClass = fileName.substring(0, fileName.lastIndexOf("."));
                if(!packageName.isEmpty())
                    entryClass = (new StringBuilder()).append(packageName).append(".").append(entryClass).toString();
                if(fileNameFilter != null)
                {
                    boolean found = false;
                    Iterator iterator = fileNameFilter.iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        String s = (String)iterator.next();
                        if(!s.equalsIgnoreCase(entryClass))
                            continue;
                        found = true;
                        break;
                    } while(true);
                    if(!found)
                        return;
                }
                try
                {
                    AXmlHandler handler = new AXmlHandler(stream, new AXML20Parser());
                    parseLayoutNode(fileName, handler.getDocument().getRootNode());
                }
                catch(Exception ex)
                {
                    logger.error((new StringBuilder()).append("Could not read binary XML file: ").append(ex.getMessage()).toString(), ex);
                }
            }

            final LayoutFileParser this$0;

            
            {
                this.this$0 = LayoutFileParser.this;
                super();
            }
        }
);
    }

    private void parseLayoutNode(String layoutFile, AXmlNode rootNode)
    {
        if(rootNode.getTag() == null || rootNode.getTag().isEmpty())
        {
            logger.warn("Encountered a null or empty node name in file %s, skipping node...", layoutFile);
            return;
        }
        String tname = rootNode.getTag().trim();
        if(!tname.equals("dummy"))
            if(tname.equals("include"))
                parseIncludeAttributes(layoutFile, rootNode);
            else
            if(!tname.equals("merge"))
                if(tname.equals("fragment"))
                {
                    AXmlAttribute attr = rootNode.getAttribute("name");
                    if(attr == null)
                        logger.warn("Fragment without class name or id detected");
                    else
                    if(rootNode.getAttribute("navGraph") != null)
                    {
                        parseIncludeAttributes(layoutFile, rootNode);
                    } else
                    {
                        addFragment(layoutFile, getLayoutClass(attr.getValue().toString()));
                        if(attr.getType() != 3)
                            logger.warn((new StringBuilder()).append("Invalid target resource ").append(attr.getValue()).append("for fragment class value").toString());
                        getLayoutClass(attr.getValue().toString());
                    }
                } else
                {
                    SootClass childClass = getLayoutClass(tname);
                    if(childClass != null && (isLayoutClass(childClass) || isViewClass(childClass)))
                        parseLayoutAttributes(layoutFile, childClass, rootNode);
                }
        AXmlNode childNode;
        for(Iterator iterator = rootNode.getChildren().iterator(); iterator.hasNext(); parseLayoutNode(layoutFile, childNode))
            childNode = (AXmlNode)iterator.next();

    }

    private void parseIncludeAttributes(String layoutFile, AXmlNode rootNode)
    {
        Iterator iterator = rootNode.getAttributes().entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            String attrName = (String)entry.getKey();
            if(attrName != null && !attrName.isEmpty())
            {
                attrName = attrName.trim();
                AXmlAttribute attr = (AXmlAttribute)entry.getValue();
                if((attrName.equals("layout") || attrName.equals("navGraph")) && (attr.getType() == 1 || attr.getType() == 17) && (attr.getValue() instanceof Integer))
                {
                    ARSCFileParser.AbstractResource targetRes = resParser.findResource(((Integer)attr.getValue()).intValue());
                    if(targetRes == null)
                    {
                        logger.warn((new StringBuilder()).append("Target resource ").append(attr.getValue()).append(" for layout include not found").toString());
                        return;
                    }
                    if(!(targetRes instanceof ARSCFileParser.StringResource))
                    {
                        logger.warn(String.format("Invalid target node for include tag in layout XML, was %s", new Object[] {
                            targetRes.getClass().getName()
                        }));
                        return;
                    }
                    String targetFile = ((ARSCFileParser.StringResource)targetRes).getValue();
                    if(callbackMethods.containsKey(targetFile))
                    {
                        Iterator iterator1 = callbackMethods.get(targetFile).iterator();
                        while(iterator1.hasNext()) 
                        {
                            String callback = (String)iterator1.next();
                            addCallbackMethod(layoutFile, callback);
                        }
                    } else
                    {
                        includeDependencies.put(targetFile, layoutFile);
                    }
                }
            }
        } while(true);
    }

    private void parseLayoutAttributes(String layoutFile, SootClass layoutClass, AXmlNode rootNode)
    {
        AndroidLayoutControl lc = controlFactory.createLayoutControl(layoutFile, layoutClass, rootNode);
        if(lc.getClickListener() != null)
            addCallbackMethod(layoutFile, lc.getClickListener());
        if(!loadOnlySensitiveControls || lc.isSensitive())
            userControls.put(layoutFile, lc);
    }

    public Map getUserControlsByID()
    {
        Map res = new HashMap();
        Iterator iterator = userControls.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AndroidLayoutControl lc = (AndroidLayoutControl)iterator.next();
            if(lc.getID() != -1)
                res.put(Integer.valueOf(lc.getID()), lc);
        } while(true);
        return res;
    }

    public MultiMap getUserControls()
    {
        return userControls;
    }

    public MultiMap getCallbackMethods()
    {
        return callbackMethods;
    }

    public MultiMap getFragments()
    {
        return fragments;
    }

    public boolean getLoadOnlySensitiveControls()
    {
        return loadOnlySensitiveControls;
    }

    public void setControlFactory(LayoutControlFactory controlFactory)
    {
        this.controlFactory = controlFactory;
    }

    protected final MultiMap userControls = new HashMultiMap();
    protected final MultiMap callbackMethods = new HashMultiMap();
    protected final MultiMap includeDependencies = new HashMultiMap();
    protected final MultiMap fragments = new HashMultiMap();
    protected final String packageName;
    protected final ARSCFileParser resParser;
    private boolean loadOnlySensitiveControls;
    private SootClass scViewGroup;
    private SootClass scView;
    private SootClass scWebView;
    private LayoutControlFactory controlFactory;




}
