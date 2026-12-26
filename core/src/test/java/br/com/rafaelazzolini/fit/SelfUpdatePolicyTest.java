package br.com.rafaelazzolini.fit;
import org.junit.Test;import static org.junit.Assert.*;
public class SelfUpdatePolicyTest {
 @Test public void watchRequiresSupportedAndroidAndDeclaredPermission(){assertFalse(SelfUpdatePolicy.nativeWatchUpdate(true,30,35,true));assertFalse(SelfUpdatePolicy.nativeWatchUpdate(true,35,35,false));assertTrue(SelfUpdatePolicy.nativeWatchUpdate(true,33,35,true));}
 @Test public void phoneAlwaysKeepsSystemConfirmation(){assertFalse(SelfUpdatePolicy.nativeWatchUpdate(false,35,35,true));}
 @Test public void targetSdkBoundaryTracksAndroidRequirements(){int[][] pairs={{31,29},{32,29},{33,30},{34,31},{35,33},{36,34},{37,35}};for(int[] pair:pairs){assertTrue(SelfUpdatePolicy.nativeWatchUpdate(true,pair[0],pair[1],true));assertFalse(SelfUpdatePolicy.nativeWatchUpdate(true,pair[0],pair[1]-1,true));}}
}
