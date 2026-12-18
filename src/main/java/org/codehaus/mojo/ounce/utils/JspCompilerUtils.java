package org.codehaus.mojo.ounce.utils;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

import org.codehaus.plexus.util.StringUtils;

public class JspCompilerUtils
{
    private static final String JSP_COMPILER_MAPPING_BUNDLE = "jsp-compiler-mappings";
    private static final String DEFAULT_JSP_COMPILER_NAME = "Tomcat 9";
    private static final String DEFAULT_JSP_COMPILER_TYPE = "15";

    private static ResourceBundle getBundle()
    {
        return ResourceBundle.getBundle( JSP_COMPILER_MAPPING_BUNDLE, Locale.ROOT,
            JspCompilerUtils.class.getClassLoader() );
    }

    public static String resolveJspCompilerName( String jspCompilerInfoName, String jspCompilerType )
    {
        if ( StringUtils.isNotEmpty( jspCompilerInfoName ) )
        {
            String compilerType = findCompilerTypeByName( jspCompilerInfoName );
            if ( compilerType != null )
            {
                return jspCompilerInfoName.trim();
            }
            return DEFAULT_JSP_COMPILER_NAME;
        }

        if ( StringUtils.isNotEmpty( jspCompilerType ) )
        {
            String compilerName = findCompilerNameByType( jspCompilerType );
            if ( compilerName != null )
            {
                return compilerName;
            }
            return DEFAULT_JSP_COMPILER_NAME;
        }

        return jspCompilerInfoName;
    }

    public static String resolveJspCompilerType( String jspCompilerInfoName, String jspCompilerType )
    {
        if ( StringUtils.isNotEmpty( jspCompilerInfoName ) )
        {
            String compilerType = findCompilerTypeByName( jspCompilerInfoName );
            if ( compilerType != null )
            {
                return compilerType;
            }

            return DEFAULT_JSP_COMPILER_TYPE;
        }

        if ( StringUtils.isNotEmpty( jspCompilerType ) )
        {
            String compilerName = findCompilerNameByType( jspCompilerType );
            if ( compilerName != null )
            {
                return findCompilerTypeByName( compilerName );
            }

            return DEFAULT_JSP_COMPILER_TYPE;
        }

        return jspCompilerType;
    }

    private static String findCompilerTypeByName( String compilerName )
    {
        try
        {
            String compilerType = getBundle().getString( compilerName.trim() );
            if ( StringUtils.isNotEmpty( compilerType ) )
            {
                return compilerType.trim();
            }
        }
        catch ( MissingResourceException e )
        {
            return null;
        }
        return null;
    }

    private static String findCompilerNameByType( String compilerType )
    {
        try
        {
            ResourceBundle mappings = getBundle();
            for ( String compilerName : mappings.keySet() )
            {
                String knownType = mappings.getString( compilerName );
                if ( StringUtils.isNotEmpty( knownType ) && knownType.trim().equals( compilerType.trim() ) )
                {
                    return compilerName.trim();
                }
            }
        }
        catch ( MissingResourceException e )
        {
            return null;
        }
        return null;
    }
}
