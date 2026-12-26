package br.com.rafaelazzolini.fit;
import java.net.URI;
public final class UpdatePolicy {
 public static final String REPOSITORY="rafaelbazzolini/app-pulse-fit";
 public static final String MANIFEST="https://raw.githubusercontent.com/"+REPOSITORY+"/main/updates/latest.json";
 public static boolean allowed(String raw){try{URI u=new URI(raw);String h=u.getHost(),p=u.getPath();if(p==null||p.contains("/../")||p.endsWith("/..")||p.contains("/./")||u.getRawPath().contains("%"))return false;return "https".equalsIgnoreCase(u.getScheme())&&u.getUserInfo()==null&&u.getPort()==-1&&u.getFragment()==null&&u.getQuery()==null&&(("github.com".equals(h)&&p.startsWith("/"+REPOSITORY+"/releases/download/"))||("raw.githubusercontent.com".equals(h)&&p.startsWith("/"+REPOSITORY+"/main/")));}catch(Exception e){return false;}}
 public static boolean redirectAllowed(String raw){try{URI u=new URI(raw);if(!"https".equalsIgnoreCase(u.getScheme())||u.getUserInfo()!=null||u.getPort()!=-1)return false;return allowed(raw)||"release-assets.githubusercontent.com".equals(u.getHost())||"objects.githubusercontent.com".equals(u.getHost());}catch(Exception e){return false;}}
}
