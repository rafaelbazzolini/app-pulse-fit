package br.com.rafaelazzolini.fit;
import org.junit.Test;import static org.junit.Assert.*;
public class SelfUpdatePolicyTest {
 @Test public void requiresSupportedAndroidAndDeclaredPermission(){assertFalse(SelfUpdatePolicy.nativeSelfUpdate(30,35,true));assertFalse(SelfUpdatePolicy.nativeSelfUpdate(35,35,false));assertTrue(SelfUpdatePolicy.nativeSelfUpdate(33,35,true));}
 @Test public void usesSameSelfUpdateRulesOnPhoneAndWatch(){assertTrue(SelfUpdatePolicy.nativeSelfUpdate(35,35,true));assertFalse(SelfUpdatePolicy.nativeSelfUpdate(38,35,true));}
 @Test public void targetSdkBoundaryTracksAndroidRequirements(){int[][] pairs={{31,29},{32,29},{33,30},{34,31},{35,33},{36,34},{37,35}};for(int[] pair:pairs){assertTrue(SelfUpdatePolicy.nativeSelfUpdate(pair[0],pair[1],true));assertFalse(SelfUpdatePolicy.nativeSelfUpdate(pair[0],pair[1]-1,true));}}
 @Test public void returnsFromPermissionScreenOnlyWithFreshAuthorizedRequest(){assertTrue(SelfUpdatePolicy.resumeAfterPermission(1000,2000,true,113,111,true));assertFalse(SelfUpdatePolicy.resumeAfterPermission(1000,2000,false,113,111,true));assertFalse(SelfUpdatePolicy.resumeAfterPermission(1000,2000,true,113,111,false));}
 @Test public void openingCachedDownloadDoesNotAuthorizeInstallation(){assertFalse(SelfUpdatePolicy.resumeAfterPermission(0,2000,true,113,111,true));assertFalse(SelfUpdatePolicy.resumeAfterPermission(1000,1000000,true,113,111,true));assertFalse(SelfUpdatePolicy.resumeAfterPermission(1000,2000,true,111,111,true));assertFalse(SelfUpdatePolicy.resumeAfterPermission(2000,1000,true,113,111,true));}
}
