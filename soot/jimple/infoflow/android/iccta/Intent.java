// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   App.java

package soot.jimple.infoflow.android.iccta;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            App, Ic3Data, LoggingPoint

class Intent
{

    public Intent(App app, LoggingPoint point)
    {
        categories = new HashSet();
        extras = new HashMap();
        dataPort = -1;
        this.app = app;
        this.point = point;
    }

    public void seal()
    {
    }

    public LoggingPoint getLoggingPoint()
    {
        return point;
    }

    public boolean isImplicit()
    {
        return component == null || component.isEmpty() || component.contains("*") || component.contains("NULL-CONSTANT");
    }

    public Intent clone()
    {
        Intent intent = new Intent(app, point);
        intent.component = component;
        intent.componentPackage = componentPackage;
        intent.componentClass = componentClass;
        intent.action = action;
        Set tmpCategories = new HashSet();
        String str;
        for(Iterator iterator = categories.iterator(); iterator.hasNext(); tmpCategories.add(str))
            str = (String)iterator.next();

        intent.categories = tmpCategories;
        Map tmpExtras = new HashMap();
        java.util.Map.Entry entry;
        for(Iterator iterator1 = extras.entrySet().iterator(); iterator1.hasNext(); tmpExtras.put(entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator1.next();

        intent.extras = tmpExtras;
        intent.dataScheme = dataScheme;
        intent.dataHost = dataHost;
        intent.dataPort = dataPort;
        intent.dataPath = dataPath;
        intent.data = data;
        intent.flags = flags;
        intent.app = app;
        return intent;
    }

    public String toString()
    {
        return (new StringBuilder()).append("Intent [component=").append(component).append(", componentPackage=").append(componentPackage).append(", componentClass=").append(componentClass).append(", action=").append(action).append(", categories=").append(categories).append(", dataScheme=").append(dataScheme).append(", dataHost=").append(dataHost).append(", dataPort=").append(dataPort).append(", dataPath=").append(dataPath).append(", data=").append(data).append("]").toString();
    }

    public boolean equals(Object o)
    {
        if(o == null)
            return false;
        else
            return toString().equals(o.toString());
    }

    public int hashCode()
    {
        return toString().hashCode();
    }

    public String getComponent()
    {
        return component;
    }

    public void setComponent(String component)
    {
        this.component = component;
        if(component.contains("/") && !component.startsWith("/"))
        {
            setComponentPackage(component.split("/")[0]);
            if(!component.endsWith("/"))
                setComponentClass(component.split("/")[1]);
        }
    }

    public String getComponentPackage()
    {
        return componentPackage;
    }

    public void setComponentPackage(String componentPackage)
    {
        this.componentPackage = componentPackage;
    }

    public String getComponentClass()
    {
        return componentClass;
    }

    public void setComponentClass(String componentClass)
    {
        this.componentClass = componentClass;
    }

    public String getAction()
    {
        return action;
    }

    public void setAction(String action)
    {
        if(action.equals("<INTENT>"))
        {
            return;
        } else
        {
            this.action = action;
            return;
        }
    }

    public Set getCategories()
    {
        return categories;
    }

    public void setCategories(Set categories)
    {
        categories.remove("<INTENT>");
        if(!categories.isEmpty())
            this.categories = categories;
    }

    public Map getExtras()
    {
        return extras;
    }

    public void setExtras(Map extras)
    {
        this.extras = extras;
    }

    public String getDataScheme()
    {
        return dataScheme;
    }

    public void setDataScheme(String dataScheme)
    {
        if(dataScheme.equals("(.*)"))
        {
            return;
        } else
        {
            this.dataScheme = dataScheme;
            return;
        }
    }

    public String getDataHost()
    {
        return dataHost;
    }

    public void setDataHost(String dataHost)
    {
        if(dataHost.equals("(.*)"))
        {
            return;
        } else
        {
            this.dataHost = dataHost;
            return;
        }
    }

    public int getDataPort()
    {
        return dataPort;
    }

    public void setDataPort(int dataPort)
    {
        if(dataPort == 0)
            dataPort = -1;
        this.dataPort = dataPort;
    }

    public String getDataPath()
    {
        return dataPath;
    }

    public void setDataPath(String dataPath)
    {
        if(dataPath.equals("(.*)"))
        {
            return;
        } else
        {
            this.dataPath = dataPath;
            return;
        }
    }

    public String getData()
    {
        return data;
    }

    public void setData(String data)
    {
        if(data.equals("(.*)"))
            return;
        this.data = data;
        if(data.contains("://"))
        {
            if(dataScheme == null)
            {
                dataScheme = data.substring(0, data.indexOf("://"));
                data = data.substring(data.indexOf("://") + 3);
                if(dataScheme.contains(".*"))
                    dataScheme = null;
            }
            if(!data.isEmpty())
            {
                if(dataHost == null)
                {
                    if(data.contains("/"))
                        dataHost = data.substring(0, data.indexOf("/"));
                    else
                        dataHost = data;
                    if(dataHost.contains(".*"))
                        dataHost = null;
                }
                if(dataPath == null && !data.isEmpty())
                {
                    if(data.contains("/"))
                        dataPath = data.substring(data.indexOf("/") + 1);
                    else
                        dataPath = data;
                    if(dataPath.contains(".*"))
                        dataPath = null;
                }
            }
        }
    }

    public int getFlags()
    {
        return flags;
    }

    public void setFlags(int flags)
    {
        this.flags = flags;
    }

    public void setAuthority(String value)
    {
        authority = value;
    }

    public String getAuthority()
    {
        return authority;
    }

    public App getApp()
    {
        return app;
    }

    public boolean hasImpreciseValues()
    {
        String string = toString();
        return isImprecise(string);
    }

    private boolean isImprecise(String string)
    {
        if(string == null)
            return false;
        if(string.toLowerCase().contains("harvester"))
            return true;
        return string.contains(".*");
    }

    public boolean hasImportantImpreciseValues()
    {
        return isImprecise(getAction()) || isImprecise(authority);
    }

    public List resolve(List list)
    {
        boolean isImplicit = isImplicit();
        String packageName = getComponentPackage();
        String componentName = getComponent();
        if(componentName != null && componentName.contains("/"))
        {
            if(packageName == null)
                packageName = componentName.substring(0, componentName.indexOf("/"));
            componentName = componentName.substring(componentName.indexOf("/") + 1);
        }
        if(packageName != null && packageName.contains(".*"))
            packageName = null;
        if(componentName != null && componentName.contains(".*"))
            componentName = null;
        if(componentName != null && componentName.contains("NULL-CONSTANT"))
            componentName = null;
        List results = new ArrayList();
        Iterator iterator = list.iterator();
label0:
        do
        {
            if(!iterator.hasNext())
                break;
            Ic3Data.Application.Component component = (Ic3Data.Application.Component)iterator.next();
            if(packageName != null && !component.getApp().getAppName().equals(packageName))
                continue;
            if(componentName != null && componentName.equals(component.getName()))
            {
                results.add(component);
                continue;
            }
            boolean exported;
            if(component.getIntentFiltersCount() > 0)
                exported = true;
            else
                exported = false;
            if(component.hasExported())
                exported = component.getExported();
            if(!exported && !component.getApp().getAppName().equals(getApp().getAppName()) || !isImplicit)
                continue;
            Iterator iterator1 = component.getIntentFiltersList().iterator();
            boolean passedCategory;
            boolean passedData;
            boolean passedActionPart;
            do
            {
                if(!iterator1.hasNext())
                    continue label0;
                Ic3Data.Application.Component.IntentFilter filter = (Ic3Data.Application.Component.IntentFilter)iterator1.next();
                boolean hasSpecifiedAnAction = false;
                boolean passedAction = false;
                passedCategory = false;
                passedData = false;
                List schemes = new ArrayList();
                List hosts = new ArrayList();
                List paths = new ArrayList();
                List ports = new ArrayList();
                List authorities = new ArrayList();
                List types = new ArrayList();
                if(getAction() == null)
                    passedAction = true;
                boolean categoryVisited = false;
                Iterator iterator2 = filter.getAttributesList().iterator();
                do
                {
                    if(!iterator2.hasNext())
                        break;
                    Ic3Data.Attribute attribute = (Ic3Data.Attribute)iterator2.next();
                    static class _cls1
                    {

                        static final int $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[];

                        static 
                        {
                            $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind = new int[Ic3Data.AttributeKind.values().length];
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.ACTION.ordinal()] = 1;
                            }
                            catch(NoSuchFieldError nosuchfielderror) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.CATEGORY.ordinal()] = 2;
                            }
                            catch(NoSuchFieldError nosuchfielderror1) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.HOST.ordinal()] = 3;
                            }
                            catch(NoSuchFieldError nosuchfielderror2) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.SCHEME.ordinal()] = 4;
                            }
                            catch(NoSuchFieldError nosuchfielderror3) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PORT.ordinal()] = 5;
                            }
                            catch(NoSuchFieldError nosuchfielderror4) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PATH.ordinal()] = 6;
                            }
                            catch(NoSuchFieldError nosuchfielderror5) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.AUTHORITY.ordinal()] = 7;
                            }
                            catch(NoSuchFieldError nosuchfielderror6) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.TYPE.ordinal()] = 8;
                            }
                            catch(NoSuchFieldError nosuchfielderror7) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PRIORITY.ordinal()] = 9;
                            }
                            catch(NoSuchFieldError nosuchfielderror8) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.EXTRA.ordinal()] = 10;
                            }
                            catch(NoSuchFieldError nosuchfielderror9) { }
                            try
                            {
                                $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.FLAG.ordinal()] = 11;
                            }
                            catch(NoSuchFieldError nosuchfielderror10) { }
                        }
                    }

                    switch(_cls1..SwitchMap.soot.jimple.infoflow.android.iccta.Ic3Data.AttributeKind[attribute.getKind().ordinal()])
                    {
                    case 1: // '\001'
                        hasSpecifiedAnAction = true;
                        if(attribute.getValueList().contains(getAction()))
                            passedAction = true;
                        break;

                    case 2: // '\002'
                        passedCategory = attribute.getValueList().containsAll(getCategories());
                        categoryVisited = true;
                        break;

                    case 3: // '\003'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        hosts.add(attribute.getValueList().get(0));
                        break;

                    case 4: // '\004'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        schemes.add(attribute.getValueList().get(0));
                        break;

                    case 5: // '\005'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        ports.add(Integer.valueOf(Integer.parseInt((String)attribute.getValueList().get(0))));
                        break;

                    case 6: // '\006'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        paths.add(attribute.getValueList().get(0));
                        break;

                    case 7: // '\007'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        authorities.add(attribute.getValueList().get(0));
                        break;

                    case 8: // '\b'
                        if(attribute.getValueCount() != 1)
                            throw new RuntimeException("Valuecount != 1");
                        types.add(attribute.getValueList().get(0));
                        break;

                    default:
                        throw new RuntimeException((new StringBuilder()).append("Unexpected: ").append(attribute.getKind().toString()).toString());

                    case 9: // '\t'
                    case 10: // '\n'
                    case 11: // '\013'
                        break;
                    }
                } while(true);
                if(!categoryVisited && getCategories().isEmpty())
                    passedCategory = true;
                if(schemes.isEmpty() && hosts.isEmpty())
                    paths.clear();
                if(schemes.isEmpty())
                    hosts.clear();
                if(hosts.isEmpty())
                    ports.clear();
                boolean matchesURI = false;
                if(!schemes.isEmpty())
                    matchesURI |= schemes.contains(getDataScheme());
                if(!authorities.isEmpty())
                    matchesURI |= authorities.contains(getAuthority());
                if(!paths.isEmpty())
                {
                    for(Iterator iterator3 = paths.iterator(); iterator3.hasNext();)
                    {
                        String input = (String)iterator3.next();
                        String regex = (new StringBuilder()).append("\\Q").append(input).append("\\E").toString().replace("*", "\\E.*\\Q");
                        String s = getDataPath();
                        if(s == null)
                            s = "";
                        matchesURI |= s.matches(regex);
                    }

                }
                if(!hosts.isEmpty())
                    matchesURI |= hosts.contains(getDataHost());
                if(!ports.isEmpty())
                    matchesURI |= ports.contains(Integer.valueOf(getDataPort()));
                if(!types.isEmpty())
                    matchesURI |= types.contains(getType());
                boolean containsURI = getDataScheme() != null;
                boolean intentFilterSpecifiesURI = !schemes.isEmpty();
                if(getType() == null && getAuthority() == null && getDataScheme() == null && getDataPort() == -1 && getDataPath() == null && getDataHost() == null)
                    passedData = ports.isEmpty() && paths.isEmpty() && hosts.isEmpty() && authorities.isEmpty() && schemes.isEmpty() && types.isEmpty();
                if(containsURI && getType() == null)
                    passedData = matchesURI && types.isEmpty();
                if(getType() != null && !containsURI)
                    if(getType() == null)
                        passedData = !intentFilterSpecifiesURI;
                    else
                        passedData = types.contains(getType()) && !intentFilterSpecifiesURI;
                if(getType() != null && containsURI)
                {
                    boolean mimetype = types.contains(getType());
                    boolean urlpart = matchesURI;
                    if(getDataScheme() != null)
                        urlpart = urlpart || (getDataScheme().equals("content") || getDataScheme().equals("file")) && !intentFilterSpecifiesURI;
                    passedData = mimetype && urlpart;
                }
                passedActionPart = passedAction || !hasSpecifiedAnAction;
            } while(!passedActionPart || !passedCategory || !passedData);
            results.add(component);
        } while(true);
        return results;
    }

    public void setType(String value)
    {
        if(value.isEmpty() || value.equals("(.*)"))
        {
            return;
        } else
        {
            dataType = value;
            return;
        }
    }

    public String getType()
    {
        return dataType;
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private String component;
    private String componentPackage;
    private String componentClass;
    private String action;
    private Set categories;
    private Map extras;
    private String dataScheme;
    private String dataHost;
    private int dataPort;
    private String dataPath;
    private String data;
    private int flags;
    private App app;
    private LoggingPoint point;
    private String authority;
    private String dataType;
}
