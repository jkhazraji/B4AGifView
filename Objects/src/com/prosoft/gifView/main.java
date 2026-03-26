package com.prosoft.gifView;

import android.graphics.Movie;
import android.graphics.Canvas;
import android.view.View;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class main extends Activity implements B4AActivity{
	public static main mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = false;
	public static final boolean includeTitle = true;
    public static WeakReference<Activity> previousOne;
    public static boolean dontPause;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new anywheresoftware.b4a.ShellBA(this.getApplicationContext(), null, null, "com.prosoft.gifView", "com.prosoft.gifView.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, false))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "com.prosoft.gifView", "com.prosoft.gifView.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "com.prosoft.gifView.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create " + (isFirst ? "(first time)" : "") + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        if (!dontPause)
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        else
            BA.LogInfo("** Activity (main) Pause event (activity is not paused). **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        if (!dontPause) {
            processBA.setActivityPaused(true);
            mostCurrent = null;
        }

        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }



public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}
public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
return vis;}

private static BA killProgramHelper(BA ba) {
    if (ba == null)
        return null;
    anywheresoftware.b4a.BA.SharedProcessBA sharedProcessBA = ba.sharedProcessBA;
    if (sharedProcessBA == null || sharedProcessBA.activityBA == null)
        return null;
    return sharedProcessBA.activityBA.get();
}
public static void killProgram() {
     {
            Activity __a = null;
            if (main.previousOne != null) {
				__a = main.previousOne.get();
			}
            else {
                BA ba = killProgramHelper(main.mostCurrent == null ? null : main.mostCurrent.processBA);
                if (ba != null) __a = ba.activity;
            }
            if (__a != null)
				__a.finish();}

BA.applicationContext.stopService(new android.content.Intent(BA.applicationContext, starter.class));
}
public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public static anywheresoftware.b4j.object.JavaObject _gifview = null;
public static anywheresoftware.b4j.object.JavaObject _gifmovie = null;
public static boolean _gifpaused = false;
public static anywheresoftware.b4a.objects.Timer _giftimer = null;
public static boolean _wasplayingbeforeseek = false;
public anywheresoftware.b4a.objects.PanelWrapper _panel1 = null;
public com.prosoft.gifView.moviegifview _gifview1 = null;
public anywheresoftware.b4a.objects.ImageViewWrapper _imageview1 = null;
public anywheresoftware.b4a.objects.SeekBarWrapper _seekbar1 = null;
public com.prosoft.gifView.starter _starter = null;
public static String  _activity_create(boolean _firsttime) throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "activity_create", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "activity_create", new Object[] {_firsttime}));}
int _duration = 0;
RDebugUtils.currentLine=131072;
 //BA.debugLineNum = 131072;BA.debugLine="Sub Activity_Create(FirstTime As Boolean)";
RDebugUtils.currentLine=131073;
 //BA.debugLineNum = 131073;BA.debugLine="Activity.LoadLayout(\"Layout\")";
mostCurrent._activity.LoadLayout("Layout",mostCurrent.activityBA);
RDebugUtils.currentLine=131074;
 //BA.debugLineNum = 131074;BA.debugLine="gifTimer.Initialize(\"giftmr\",20)";
_giftimer.Initialize(processBA,"giftmr",(long) (20));
RDebugUtils.currentLine=131075;
 //BA.debugLineNum = 131075;BA.debugLine="gifTimer.Enabled= True";
_giftimer.setEnabled(anywheresoftware.b4a.keywords.Common.True);
RDebugUtils.currentLine=131077;
 //BA.debugLineNum = 131077;BA.debugLine="Panel1= xui.CreatePanel(\"\")";
mostCurrent._panel1 = (anywheresoftware.b4a.objects.PanelWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.PanelWrapper(), (android.view.ViewGroup)(_xui.CreatePanel(processBA,"").getObject()));
RDebugUtils.currentLine=131078;
 //BA.debugLineNum = 131078;BA.debugLine="Activity.AddView(Panel1, 0, 0, 100%x, 100%y)";
mostCurrent._activity.AddView((android.view.View)(mostCurrent._panel1.getObject()),(int) (0),(int) (0),anywheresoftware.b4a.keywords.Common.PerXToCurrent((float) (100),mostCurrent.activityBA),anywheresoftware.b4a.keywords.Common.PerYToCurrent((float) (100),mostCurrent.activityBA));
RDebugUtils.currentLine=131086;
 //BA.debugLineNum = 131086;BA.debugLine="GifView1.Initialize(Panel1)";
mostCurrent._gifview1._initialize /*String*/ (null,mostCurrent.activityBA,mostCurrent._panel1);
RDebugUtils.currentLine=131087;
 //BA.debugLineNum = 131087;BA.debugLine="Panel1.As(B4XView).SetColorAndBorder(Colors.Tr";
((anywheresoftware.b4a.objects.B4XViewWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.B4XViewWrapper(), (java.lang.Object)(mostCurrent._panel1.getObject()))).SetColorAndBorder(anywheresoftware.b4a.keywords.Common.Colors.Transparent,anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (0)),anywheresoftware.b4a.keywords.Common.Colors.Transparent,anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (0)));
RDebugUtils.currentLine=131089;
 //BA.debugLineNum = 131089;BA.debugLine="GifView1.LoadFromAssets(\"boy.gif\")";
mostCurrent._gifview1._loadfromassets /*String*/ (null,"boy.gif");
RDebugUtils.currentLine=131093;
 //BA.debugLineNum = 131093;BA.debugLine="Dim duration As Int = GifView1.GetDuration";
_duration = mostCurrent._gifview1._getduration /*int*/ (null);
RDebugUtils.currentLine=131094;
 //BA.debugLineNum = 131094;BA.debugLine="If duration > 0 Then";
if (_duration>0) { 
RDebugUtils.currentLine=131095;
 //BA.debugLineNum = 131095;BA.debugLine="SeekBar1.Max = duration";
mostCurrent._seekbar1.setMax(_duration);
 }else {
RDebugUtils.currentLine=131097;
 //BA.debugLineNum = 131097;BA.debugLine="SeekBar1.Max = 1000 ' Default if duration is 0";
mostCurrent._seekbar1.setMax((int) (1000));
 };
RDebugUtils.currentLine=131100;
 //BA.debugLineNum = 131100;BA.debugLine="End Sub";
return "";
}
public static String  _activity_pause(boolean _userclosed) throws Exception{
RDebugUtils.currentModule="main";
RDebugUtils.currentLine=524288;
 //BA.debugLineNum = 524288;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
RDebugUtils.currentLine=524291;
 //BA.debugLineNum = 524291;BA.debugLine="End Sub";
return "";
}
public static String  _activity_resume() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "activity_resume", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "activity_resume", null));}
RDebugUtils.currentLine=655360;
 //BA.debugLineNum = 655360;BA.debugLine="Sub Activity_Resume";
RDebugUtils.currentLine=655361;
 //BA.debugLineNum = 655361;BA.debugLine="GifView1.Play()";
mostCurrent._gifview1._play /*String*/ (null);
RDebugUtils.currentLine=655363;
 //BA.debugLineNum = 655363;BA.debugLine="End Sub";
return "";
}
public static String  _button1_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "button1_click", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "button1_click", null));}
RDebugUtils.currentLine=589824;
 //BA.debugLineNum = 589824;BA.debugLine="Sub Button1_Click";
RDebugUtils.currentLine=589833;
 //BA.debugLineNum = 589833;BA.debugLine="Log($\" Duration: ${GifView1.GetDuration}\"$)";
anywheresoftware.b4a.keywords.Common.LogImpl("0589833",(" Duration: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(mostCurrent._gifview1._getduration /*int*/ (null)))+""),0);
RDebugUtils.currentLine=589834;
 //BA.debugLineNum = 589834;BA.debugLine="Log($\" Current Time: ${GifView1.GetCurrentTime}\"$";
anywheresoftware.b4a.keywords.Common.LogImpl("0589834",(" Current Time: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(mostCurrent._gifview1._getcurrenttime /*int*/ (null)))+""),0);
RDebugUtils.currentLine=589835;
 //BA.debugLineNum = 589835;BA.debugLine="Log($\" Height: ${GifView1.GetHeight)}\"$";
anywheresoftware.b4a.keywords.Common.LogImpl("0589835",(" Height: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(mostCurrent._gifview1._getheight /*int*/ (null))))+"",0);
RDebugUtils.currentLine=589836;
 //BA.debugLineNum = 589836;BA.debugLine="Log($\" Wdith: ${GifView1.GetWidth)}\"$";
anywheresoftware.b4a.keywords.Common.LogImpl("0589836",(" Wdith: "+anywheresoftware.b4a.keywords.Common.SmartStringFormatter("",(Object)(mostCurrent._gifview1._getwidth /*int*/ (null))))+"",0);
RDebugUtils.currentLine=589838;
 //BA.debugLineNum = 589838;BA.debugLine="Log(GifView1.GetFrameCount)";
anywheresoftware.b4a.keywords.Common.LogImpl("0589838",BA.NumberToString(mostCurrent._gifview1._getframecount /*int*/ (null)),0);
RDebugUtils.currentLine=589840;
 //BA.debugLineNum = 589840;BA.debugLine="GifView1.DisplayFrameRange(10, 50, ImageView1, 20";
mostCurrent._gifview1._displayframerange /*void*/ (null,(int) (10),(int) (50),mostCurrent._imageview1,(int) (20));
RDebugUtils.currentLine=589843;
 //BA.debugLineNum = 589843;BA.debugLine="End Sub";
return "";
}
public static String  _giftmr_tick() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "giftmr_tick", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "giftmr_tick", null));}
int _currenttime = 0;
RDebugUtils.currentLine=262144;
 //BA.debugLineNum = 262144;BA.debugLine="Sub giftmr_Tick";
RDebugUtils.currentLine=262145;
 //BA.debugLineNum = 262145;BA.debugLine="If GifView1.IsPlaying Then";
if (mostCurrent._gifview1._isplaying /*boolean*/ (null)) { 
RDebugUtils.currentLine=262146;
 //BA.debugLineNum = 262146;BA.debugLine="Dim currentTime As Int = GifView1.GetCurrentTime";
_currenttime = mostCurrent._gifview1._getcurrenttime /*int*/ (null);
RDebugUtils.currentLine=262148;
 //BA.debugLineNum = 262148;BA.debugLine="If Not(IsSeekBarPressed(SeekBar1)) Then";
if (anywheresoftware.b4a.keywords.Common.Not(_isseekbarpressed(mostCurrent._seekbar1))) { 
RDebugUtils.currentLine=262149;
 //BA.debugLineNum = 262149;BA.debugLine="SeekBar1.Value = currentTime";
mostCurrent._seekbar1.setValue(_currenttime);
RDebugUtils.currentLine=262150;
 //BA.debugLineNum = 262150;BA.debugLine="Log(GifView1.CurrentFrame)";
anywheresoftware.b4a.keywords.Common.LogImpl("0262150",BA.NumberToString(mostCurrent._gifview1._getcurrentframe /*int*/ (null)),0);
 };
 };
RDebugUtils.currentLine=262154;
 //BA.debugLineNum = 262154;BA.debugLine="End Sub";
return "";
}
public static boolean  _isseekbarpressed(anywheresoftware.b4a.objects.SeekBarWrapper _sb) throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "isseekbarpressed", false))
	 {return ((Boolean) Debug.delegate(mostCurrent.activityBA, "isseekbarpressed", new Object[] {_sb}));}
anywheresoftware.b4j.object.JavaObject _jo = null;
RDebugUtils.currentLine=196608;
 //BA.debugLineNum = 196608;BA.debugLine="Sub IsSeekBarPressed(Sb As SeekBar) As Boolean";
RDebugUtils.currentLine=196609;
 //BA.debugLineNum = 196609;BA.debugLine="Dim jo As JavaObject = Sb";
_jo = new anywheresoftware.b4j.object.JavaObject();
_jo = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_sb.getObject()));
RDebugUtils.currentLine=196610;
 //BA.debugLineNum = 196610;BA.debugLine="Return jo.RunMethod(\"isPressed\", Null)";
if (true) return BA.ObjectToBoolean(_jo.RunMethod("isPressed",(Object[])(anywheresoftware.b4a.keywords.Common.Null)));
RDebugUtils.currentLine=196611;
 //BA.debugLineNum = 196611;BA.debugLine="End Sub";
return false;
}
public static String  _loadgiffromassets(String _filename) throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "loadgiffromassets", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "loadgiffromassets", new Object[] {_filename}));}
anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _inputstream = null;
RDebugUtils.currentLine=393216;
 //BA.debugLineNum = 393216;BA.debugLine="Sub LoadGifFromAssets(FileName As String)";
RDebugUtils.currentLine=393217;
 //BA.debugLineNum = 393217;BA.debugLine="Dim inputStream As InputStream = File.OpenInput(F";
_inputstream = new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper();
_inputstream = anywheresoftware.b4a.keywords.Common.File.OpenInput(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename);
RDebugUtils.currentLine=393218;
 //BA.debugLineNum = 393218;BA.debugLine="gifView.RunMethod(\"_loadGif\", Array(gifView, inpu";
_gifview.RunMethod("_loadGif",new Object[]{(Object)(_gifview.getObject()),(Object)(_inputstream.getObject())});
RDebugUtils.currentLine=393219;
 //BA.debugLineNum = 393219;BA.debugLine="End Sub";
return "";
}
public static String  _seekbar1_valuechanged(int _value,boolean _userchanged) throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "seekbar1_valuechanged", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "seekbar1_valuechanged", new Object[] {_value,_userchanged}));}
RDebugUtils.currentLine=327680;
 //BA.debugLineNum = 327680;BA.debugLine="Sub SeekBar1_ValueChanged (Value As Int, UserChang";
RDebugUtils.currentLine=327681;
 //BA.debugLineNum = 327681;BA.debugLine="If UserChanged Then";
if (_userchanged) { 
RDebugUtils.currentLine=327683;
 //BA.debugLineNum = 327683;BA.debugLine="GifView1.SeekTo(Value)";
mostCurrent._gifview1._seekto /*String*/ (null,_value);
RDebugUtils.currentLine=327685;
 //BA.debugLineNum = 327685;BA.debugLine="Log( Floor((SeekBar1.Value / GifView1.GetDuratio";
anywheresoftware.b4a.keywords.Common.LogImpl("0327685",BA.NumberToString(anywheresoftware.b4a.keywords.Common.Floor((mostCurrent._seekbar1.getValue()/(double)mostCurrent._gifview1._getduration /*int*/ (null))*mostCurrent._gifview1._getframecount /*int*/ (null))),0);
 };
RDebugUtils.currentLine=327687;
 //BA.debugLineNum = 327687;BA.debugLine="End Sub";
return "";
}
public static String  _showgifwithwebview() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "showgifwithwebview", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "showgifwithwebview", null));}
anywheresoftware.b4a.objects.WebViewWrapper _wv = null;
RDebugUtils.currentLine=458752;
 //BA.debugLineNum = 458752;BA.debugLine="Sub ShowGifWithWebView";
RDebugUtils.currentLine=458753;
 //BA.debugLineNum = 458753;BA.debugLine="Dim wv As WebView";
_wv = new anywheresoftware.b4a.objects.WebViewWrapper();
RDebugUtils.currentLine=458754;
 //BA.debugLineNum = 458754;BA.debugLine="wv.Initialize(\"wv\")";
_wv.Initialize(mostCurrent.activityBA,"wv");
RDebugUtils.currentLine=458755;
 //BA.debugLineNum = 458755;BA.debugLine="Activity.AddView(wv, 0, 0, -1, -1)";
mostCurrent._activity.AddView((android.view.View)(_wv.getObject()),(int) (0),(int) (0),(int) (-1),(int) (-1));
RDebugUtils.currentLine=458757;
 //BA.debugLineNum = 458757;BA.debugLine="wv.AllowFileAccess=True";
_wv.setAllowFileAccess(anywheresoftware.b4a.keywords.Common.True);
RDebugUtils.currentLine=458758;
 //BA.debugLineNum = 458758;BA.debugLine="wv.LoadUrl(xui.FileUri(File.DirAssets, \"gif_heart";
_wv.LoadUrl(_xui.FileUri(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"gif_heart.gif"));
RDebugUtils.currentLine=458759;
 //BA.debugLineNum = 458759;BA.debugLine="End Sub";
return "";
}


public class GifMovieView extends View {
    public Movie movie;
    public long movieStart;
    public boolean isPlaying = true;
    private int seekTime = -1; // -1 means no seeking
    
	public GifMovieView(android.content.Context context) {
        super(context);
		//Don't turn off hardware acceleration for the whole application. That's crippling. Just turn it off for the view:
		//https://stackoverflow.com/questions/14482415/show-gif-with-android-graphics-movie
		setLayerType(View.LAYER_TYPE_SOFTWARE, null); // disable hardware acceleration. Without this, it does not work
    }
    
    public void _loadGif(InputStream is) {
        try {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            int nRead;
            byte[] data = new byte[16384];
            while ((nRead = is.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }
            buffer.flush();
            movie = Movie.decodeByteArray(buffer.toByteArray(), 0, buffer.size());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        invalidate();
    }
    
    public void _pause() {
        isPlaying = false;
		seekTime = -1;
    }
    
    public void _play() {
        isPlaying = true;
        movieStart = android.os.SystemClock.uptimeMillis(); //0;
		seekTime = -1;
        invalidate();
    }
	public void _setMovieStartTime(long startTime) {
    movieStart = startTime;
    seekTime = -1; // Reset seek time
	}
   ///////////////////////onDraw ///////////////////////////////
   
   @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (movie == null) return;
        
        int relTime;
        
        if (seekTime >= 0) {
            // Manual seek mode - use the seekTime directly
            relTime = seekTime;
        } else if (isPlaying) {
            // Normal playback mode
            long now = android.os.SystemClock.uptimeMillis();
            if (movieStart == 0) {
                movieStart = now;
            }
            
            int dur = movie.duration();
            if (dur == 0) dur = 1000;
            
            relTime = (int)((now - movieStart) % dur);
        } else {
            // Paused mode - don't change the frame, just redraw current
            relTime = movie.duration() > 0 ? (int)((android.os.SystemClock.uptimeMillis() - movieStart) % movie.duration()) : 0;
        }
        
        // Set the movie time and draw
        movie.setTime(relTime);
        
        float scale = Math.min((float)getWidth()/movie.width(), 
                            (float)getHeight()/movie.height());
        canvas.scale(scale, scale);
        movie.draw(canvas, 0, 0);
        
        // Continue animation if playing and not seeking
        if (isPlaying && seekTime < 0) {
            postInvalidateDelayed(16);
        }
    }

   ////////////////////////////////////////////////////////////
    /*@Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        
        if (movie == null || !isPlaying) return;
        
        long now = android.os.SystemClock.uptimeMillis();
        if (movieStart == 0) {
            movieStart = now;
        }
        
        int dur = movie.duration();
        if (dur == 0) dur = 1000;
        
        int relTime = (int)((now - movieStart) % dur);
        movie.setTime(relTime);
        
        float scale = Math.min((float)getWidth()/movie.width(), 
                            (float)getHeight()/movie.height());
        canvas.scale(scale, scale);
        movie.draw(canvas, 0, 0);
        
        if (isPlaying) {
            postInvalidateDelayed(16);
        }
    }*/
	public android.graphics.Bitmap _getFirstFrame() {
    if (movie == null) return null;
    
    android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(
        movie.width(), movie.height(), android.graphics.Bitmap.Config.ARGB_8888);
    android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
    movie.draw(canvas, 0, 0);
    return bitmap;
}
	public android.graphics.Bitmap _getCurrentFrame() {
	    if (movie == null) return null;
	    
	    // Calculate the current relative time like in onDraw
	    long now = android.os.SystemClock.uptimeMillis();
	    int relTime = 0;
	    
	    if (isPlaying && movieStart != 0) {
	        int dur = movie.duration();
	        if (dur == 0) dur = 1000;
	        relTime = (int)((now - movieStart) % dur);
	    }
	    
	    android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(
	        movie.width(), movie.height(), android.graphics.Bitmap.Config.ARGB_8888);
	    android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
	    
	    movie.setTime(relTime);
	    movie.draw(canvas, 0, 0);
	    
	    return bitmap;
	}
	public int[] _getAllFrameTimes() {
    if (movie == null) return new int[0];
    
    int duration = movie.duration();
    if (duration == 0) duration = 1000;
    
    // For simplicity, we'll assume equal frame timing
    // In a real implementation, you'd parse the GIF frame delays
    int frameCount = duration / 40; // Assume ~25fps (40ms per frame)
    int[] frameTimes = new int[frameCount];
    
    for (int i = 0; i < frameCount; i++) {
        frameTimes[i] = (i * duration) / frameCount;
    }
    
    return frameTimes;
	}

	public int _getFrameCount() {
	    if (movie == null) return 0;
	    int duration = movie.duration();
	    if (duration == 0) duration = 1000;
	    return duration / 40; // Estimate frame count
	}
	public void _seekTo(int relTime) {
    if (movie != null) {
        // Store the seek time and force a redraw
        movie.setTime(relTime);
        /*isPlaying = false; // Pause playback when seeking
        invalidate(); // Force redraw with the new time*/
		seekTime = relTime;
        isPlaying = false; // Pause when seeking
        invalidate();
	    }
	}

	// Also update the _getCurrentFrame method to handle seeking
	public android.graphics.Bitmap _getFrameAtTime(int relTime) {
	    if (movie == null) return null;
	    
	    movie.setTime(relTime);
	    
	    android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(
	        movie.width(), movie.height(), android.graphics.Bitmap.Config.ARGB_8888);
	    android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
	    movie.draw(canvas, 0, 0);
	    
	    return bitmap;
	}
}

public Object _createGifView(Object parent) {
    android.view.ViewGroup vg = (android.view.ViewGroup)parent;
    GifMovieView gv = new GifMovieView(vg.getContext());
    android.view.ViewGroup.LayoutParams lp = new android.view.ViewGroup.LayoutParams(
        android.view.ViewGroup.LayoutParams.MATCH_PARENT,
        android.view.ViewGroup.LayoutParams.MATCH_PARENT);
    vg.addView(gv, lp);
    return gv;
}

}