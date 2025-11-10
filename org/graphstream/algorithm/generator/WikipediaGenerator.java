// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WikipediaGenerator.java

package org.graphstream.algorithm.generator;

import java.net.URISyntaxException;

// Referenced classes of package org.graphstream.algorithm.generator:
//            URLGenerator

public class WikipediaGenerator extends URLGenerator
{
    public static final class Lang extends Enum
    {

        public static Lang[] values()
        {
            return (Lang[])$VALUES.clone();
        }

        public static Lang valueOf(String name)
        {
            return (Lang)Enum.valueOf(org/graphstream/algorithm/generator/WikipediaGenerator$Lang, name);
        }

        public static final Lang EN;
        public static final Lang FR;
        final String host;
        final String mainPage;
        final String specialFiles;
        private static final Lang $VALUES[];

        static 
        {
            EN = new Lang("EN", 0, "en.wikipedia.org", "Main_Page", "Wikipedia|File|Special|Category|Talk|Portal|Help|Template|Template_talk");
            FR = new Lang("FR", 1, "fr.wikipedia.org", "Wikip\351dia:Accueil_Principal", "Wikip\351dia|Aide|Sp\351cial|Cat\351gorie|Portail|Discussion|Special");
            $VALUES = (new Lang[] {
                EN, FR
            });
        }

        private Lang(String s, int i, String host, String mainPage, String special)
        {
            super(s, i);
            this.host = host;
            this.mainPage = mainPage;
            specialFiles = special;
        }
    }


    public transient WikipediaGenerator(String articles[])
    {
        this(Lang.EN, articles);
    }

    public transient WikipediaGenerator(Lang lang, String articles[])
    {
        super(new String[0]);
        this.lang = lang;
        setDirected(true);
        setMode(URLGenerator.Mode.PATH);
        addHostFilter(new String[] {
            lang.host
        });
        declineMatchingURL((new StringBuilder()).append("^https?://").append(lang.host).append("/wiki/index.php.*").toString());
        declineMatchingURL((new StringBuilder()).append("^https?://").append(lang.host).append("/wiki/").append(lang.mainPage).toString());
        declineMatchingURL((new StringBuilder()).append("^https?://").append(lang.host).append("/wiki/[\\w_]+:.*$").toString());
        acceptOnlyMatchingURL((new StringBuilder()).append("^https?://").append(lang.host).append("/wiki/.*$").toString());
        if(articles != null)
        {
            for(int i = 0; i < articles.length; i++)
                addArticle(articles[i]);

        }
    }

    public void addArticle(String name)
    {
        addURL((new StringBuilder()).append("https://").append(lang.host).append("/wiki/").append(name).toString());
    }

    protected String getNodeLabel(String url)
        throws URISyntaxException
    {
        return url.substring(url.indexOf("/wiki/") + 6);
    }

    public static final String SPECIAL_URLS = "^https://%s[.]wikipedia[.]org/wiki/(Wikipedia|File|Special|Category|Talk|Portal|Help|Template|Template_talk):.*$";
    protected final Lang lang;
}
