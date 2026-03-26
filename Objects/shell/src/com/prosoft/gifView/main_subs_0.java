package com.prosoft.gifView;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.pc.*;

public class main_subs_0 {


public static RemoteObject  _activity_create(RemoteObject _firsttime) throws Exception{
try {
		Debug.PushSubsStack("Activity_Create (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,37);
if (RapidSub.canDelegate("activity_create")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","activity_create", _firsttime);}
RemoteObject _duration = RemoteObject.createImmutable(0);
Debug.locals.put("FirstTime", _firsttime);
 BA.debugLineNum = 37;BA.debugLine="Sub Activity_Create(FirstTime As Boolean)";
Debug.ShouldStop(16);
 BA.debugLineNum = 38;BA.debugLine="Activity.LoadLayout(\"Layout\")";
Debug.ShouldStop(32);
main.mostCurrent._activity.runMethodAndSync(false,"LoadLayout",(Object)(RemoteObject.createImmutable("Layout")),main.mostCurrent.activityBA);
 BA.debugLineNum = 39;BA.debugLine="gifTimer.Initialize(\"giftmr\",20)";
Debug.ShouldStop(64);
main._giftimer.runVoidMethod ("Initialize",main.processBA,(Object)(BA.ObjectToString("giftmr")),(Object)(BA.numberCast(long.class, 20)));
 BA.debugLineNum = 40;BA.debugLine="gifTimer.Enabled= True";
Debug.ShouldStop(128);
main._giftimer.runMethod(true,"setEnabled",main.mostCurrent.__c.getField(true,"True"));
 BA.debugLineNum = 42;BA.debugLine="Panel1= xui.CreatePanel(\"\")";
Debug.ShouldStop(512);
main.mostCurrent._panel1 = RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.PanelWrapper"), main._xui.runMethod(false,"CreatePanel",main.processBA,(Object)(RemoteObject.createImmutable(""))).getObject());
 BA.debugLineNum = 43;BA.debugLine="Activity.AddView(Panel1, 0, 0, 100%x, 100%y)";
Debug.ShouldStop(1024);
main.mostCurrent._activity.runVoidMethod ("AddView",(Object)((main.mostCurrent._panel1.getObject())),(Object)(BA.numberCast(int.class, 0)),(Object)(BA.numberCast(int.class, 0)),(Object)(main.mostCurrent.__c.runMethod(true,"PerXToCurrent",(Object)(BA.numberCast(float.class, 100)),main.mostCurrent.activityBA)),(Object)(main.mostCurrent.__c.runMethod(true,"PerYToCurrent",(Object)(BA.numberCast(float.class, 100)),main.mostCurrent.activityBA)));
 BA.debugLineNum = 51;BA.debugLine="GifView1.Initialize(Panel1)";
Debug.ShouldStop(262144);
main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_initialize" /*RemoteObject*/ ,main.mostCurrent.activityBA,(Object)(main.mostCurrent._panel1));
 BA.debugLineNum = 52;BA.debugLine="Panel1.As(B4XView).SetColorAndBorder(Colors.Tr";
Debug.ShouldStop(524288);
(RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.B4XViewWrapper"), main.mostCurrent._panel1.getObject())).runVoidMethod ("SetColorAndBorder",(Object)(main.mostCurrent.__c.getField(false,"Colors").getField(true,"Transparent")),(Object)(main.mostCurrent.__c.runMethod(true,"DipToCurrent",(Object)(BA.numberCast(int.class, 0)))),(Object)(main.mostCurrent.__c.getField(false,"Colors").getField(true,"Transparent")),(Object)(main.mostCurrent.__c.runMethod(true,"DipToCurrent",(Object)(BA.numberCast(int.class, 0)))));
 BA.debugLineNum = 54;BA.debugLine="GifView1.LoadFromAssets(\"boy.gif\")";
Debug.ShouldStop(2097152);
main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_loadfromassets" /*RemoteObject*/ ,(Object)(RemoteObject.createImmutable("boy.gif")));
 BA.debugLineNum = 58;BA.debugLine="Dim duration As Int = GifView1.GetDuration";
Debug.ShouldStop(33554432);
_duration = main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ );Debug.locals.put("duration", _duration);Debug.locals.put("duration", _duration);
 BA.debugLineNum = 59;BA.debugLine="If duration > 0 Then";
Debug.ShouldStop(67108864);
if (RemoteObject.solveBoolean(">",_duration,BA.numberCast(double.class, 0))) { 
 BA.debugLineNum = 60;BA.debugLine="SeekBar1.Max = duration";
Debug.ShouldStop(134217728);
main.mostCurrent._seekbar1.runMethod(true,"setMax",_duration);
 }else {
 BA.debugLineNum = 62;BA.debugLine="SeekBar1.Max = 1000 ' Default if duration is 0";
Debug.ShouldStop(536870912);
main.mostCurrent._seekbar1.runMethod(true,"setMax",BA.numberCast(int.class, 1000));
 };
 BA.debugLineNum = 65;BA.debugLine="End Sub";
Debug.ShouldStop(1);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _activity_pause(RemoteObject _userclosed) throws Exception{
try {
		Debug.PushSubsStack("Activity_Pause (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,103);
if (RapidSub.canDelegate("activity_pause")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","activity_pause", _userclosed);}
Debug.locals.put("UserClosed", _userclosed);
 BA.debugLineNum = 103;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
Debug.ShouldStop(64);
 BA.debugLineNum = 106;BA.debugLine="End Sub";
Debug.ShouldStop(512);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _activity_resume() throws Exception{
try {
		Debug.PushSubsStack("Activity_Resume (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,352);
if (RapidSub.canDelegate("activity_resume")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","activity_resume");}
 BA.debugLineNum = 352;BA.debugLine="Sub Activity_Resume";
Debug.ShouldStop(-2147483648);
 BA.debugLineNum = 353;BA.debugLine="GifView1.Play()";
Debug.ShouldStop(1);
main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_play" /*RemoteObject*/ );
 BA.debugLineNum = 355;BA.debugLine="End Sub";
Debug.ShouldStop(4);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _button1_click() throws Exception{
try {
		Debug.PushSubsStack("Button1_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,108);
if (RapidSub.canDelegate("button1_click")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","button1_click");}
 BA.debugLineNum = 108;BA.debugLine="Sub Button1_Click";
Debug.ShouldStop(2048);
 BA.debugLineNum = 117;BA.debugLine="Log($\" Duration: ${GifView1.GetDuration}\"$)";
Debug.ShouldStop(1048576);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0589833",(RemoteObject.concat(RemoteObject.createImmutable(" Duration: "),main.mostCurrent.__c.runMethod(true,"SmartStringFormatter",(Object)(BA.ObjectToString("")),(Object)((main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ )))),RemoteObject.createImmutable(""))),0);
 BA.debugLineNum = 118;BA.debugLine="Log($\" Current Time: ${GifView1.GetCurrentTime}\"$";
Debug.ShouldStop(2097152);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0589834",(RemoteObject.concat(RemoteObject.createImmutable(" Current Time: "),main.mostCurrent.__c.runMethod(true,"SmartStringFormatter",(Object)(BA.ObjectToString("")),(Object)((main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getcurrenttime" /*RemoteObject*/ )))),RemoteObject.createImmutable(""))),0);
 BA.debugLineNum = 119;BA.debugLine="Log($\" Height: ${GifView1.GetHeight)}\"$";
Debug.ShouldStop(4194304);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0589835",RemoteObject.concat((RemoteObject.concat(RemoteObject.createImmutable(" Height: "),main.mostCurrent.__c.runMethod(true,"SmartStringFormatter",(Object)(BA.ObjectToString("")),(Object)((main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getheight" /*RemoteObject*/ )))))),RemoteObject.createImmutable("")),0);
 BA.debugLineNum = 120;BA.debugLine="Log($\" Wdith: ${GifView1.GetWidth)}\"$";
Debug.ShouldStop(8388608);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0589836",RemoteObject.concat((RemoteObject.concat(RemoteObject.createImmutable(" Wdith: "),main.mostCurrent.__c.runMethod(true,"SmartStringFormatter",(Object)(BA.ObjectToString("")),(Object)((main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getwidth" /*RemoteObject*/ )))))),RemoteObject.createImmutable("")),0);
 BA.debugLineNum = 122;BA.debugLine="Log(GifView1.GetFrameCount)";
Debug.ShouldStop(33554432);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0589838",BA.NumberToString(main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getframecount" /*RemoteObject*/ )),0);
 BA.debugLineNum = 124;BA.debugLine="GifView1.DisplayFrameRange(10, 50, ImageView1, 20";
Debug.ShouldStop(134217728);
main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_displayframerange" /*void*/ ,(Object)(BA.numberCast(int.class, 10)),(Object)(BA.numberCast(int.class, 50)),(Object)(main.mostCurrent._imageview1),(Object)(BA.numberCast(int.class, 20)));
 BA.debugLineNum = 127;BA.debugLine="End Sub";
Debug.ShouldStop(1073741824);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _giftmr_tick() throws Exception{
try {
		Debug.PushSubsStack("giftmr_Tick (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,70);
if (RapidSub.canDelegate("giftmr_tick")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","giftmr_tick");}
RemoteObject _currenttime = RemoteObject.createImmutable(0);
 BA.debugLineNum = 70;BA.debugLine="Sub giftmr_Tick";
Debug.ShouldStop(32);
 BA.debugLineNum = 71;BA.debugLine="If GifView1.IsPlaying Then";
Debug.ShouldStop(64);
if (main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_isplaying" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 72;BA.debugLine="Dim currentTime As Int = GifView1.GetCurrentTime";
Debug.ShouldStop(128);
_currenttime = main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getcurrenttime" /*RemoteObject*/ );Debug.locals.put("currentTime", _currenttime);Debug.locals.put("currentTime", _currenttime);
 BA.debugLineNum = 74;BA.debugLine="If Not(IsSeekBarPressed(SeekBar1)) Then";
Debug.ShouldStop(512);
if (main.mostCurrent.__c.runMethod(true,"Not",(Object)(_isseekbarpressed(main.mostCurrent._seekbar1))).<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 75;BA.debugLine="SeekBar1.Value = currentTime";
Debug.ShouldStop(1024);
main.mostCurrent._seekbar1.runMethod(true,"setValue",_currenttime);
 BA.debugLineNum = 76;BA.debugLine="Log(GifView1.CurrentFrame)";
Debug.ShouldStop(2048);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0262150",BA.NumberToString(main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getcurrentframe" /*RemoteObject*/ )),0);
 };
 };
 BA.debugLineNum = 80;BA.debugLine="End Sub";
Debug.ShouldStop(32768);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _globals() throws Exception{
 //BA.debugLineNum = 29;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 31;BA.debugLine="Private Panel1 As Panel";
main.mostCurrent._panel1 = RemoteObject.createNew ("anywheresoftware.b4a.objects.PanelWrapper");
 //BA.debugLineNum = 32;BA.debugLine="Private GifView1 As MovieGifView";
main.mostCurrent._gifview1 = RemoteObject.createNew ("com.prosoft.gifView.moviegifview");
 //BA.debugLineNum = 33;BA.debugLine="Private ImageView1 As ImageView";
main.mostCurrent._imageview1 = RemoteObject.createNew ("anywheresoftware.b4a.objects.ImageViewWrapper");
 //BA.debugLineNum = 34;BA.debugLine="Private SeekBar1 As SeekBar";
main.mostCurrent._seekbar1 = RemoteObject.createNew ("anywheresoftware.b4a.objects.SeekBarWrapper");
 //BA.debugLineNum = 35;BA.debugLine="End Sub";
return RemoteObject.createImmutable("");
}
public static RemoteObject  _isseekbarpressed(RemoteObject _sb) throws Exception{
try {
		Debug.PushSubsStack("IsSeekBarPressed (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,66);
if (RapidSub.canDelegate("isseekbarpressed")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","isseekbarpressed", _sb);}
RemoteObject _jo = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
Debug.locals.put("Sb", _sb);
 BA.debugLineNum = 66;BA.debugLine="Sub IsSeekBarPressed(Sb As SeekBar) As Boolean";
Debug.ShouldStop(2);
 BA.debugLineNum = 67;BA.debugLine="Dim jo As JavaObject = Sb";
Debug.ShouldStop(4);
_jo = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_jo = RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4j.object.JavaObject"), _sb.getObject());Debug.locals.put("jo", _jo);Debug.locals.put("jo", _jo);
 BA.debugLineNum = 68;BA.debugLine="Return jo.RunMethod(\"isPressed\", Null)";
Debug.ShouldStop(8);
if (true) return BA.ObjectToBoolean(_jo.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("isPressed")),(Object)((main.mostCurrent.__c.getField(false,"Null")))));
 BA.debugLineNum = 69;BA.debugLine="End Sub";
Debug.ShouldStop(16);
return RemoteObject.createImmutable(false);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _loadgiffromassets(RemoteObject _filename) throws Exception{
try {
		Debug.PushSubsStack("LoadGifFromAssets (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,91);
if (RapidSub.canDelegate("loadgiffromassets")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","loadgiffromassets", _filename);}
RemoteObject _inputstream = RemoteObject.declareNull("anywheresoftware.b4a.objects.streams.File.InputStreamWrapper");
Debug.locals.put("FileName", _filename);
 BA.debugLineNum = 91;BA.debugLine="Sub LoadGifFromAssets(FileName As String)";
Debug.ShouldStop(67108864);
 BA.debugLineNum = 92;BA.debugLine="Dim inputStream As InputStream = File.OpenInput(F";
Debug.ShouldStop(134217728);
_inputstream = RemoteObject.createNew ("anywheresoftware.b4a.objects.streams.File.InputStreamWrapper");
_inputstream = main.mostCurrent.__c.getField(false,"File").runMethod(false,"OpenInput",(Object)(main.mostCurrent.__c.getField(false,"File").runMethod(true,"getDirAssets")),(Object)(_filename));Debug.locals.put("inputStream", _inputstream);Debug.locals.put("inputStream", _inputstream);
 BA.debugLineNum = 93;BA.debugLine="gifView.RunMethod(\"_loadGif\", Array(gifView, inpu";
Debug.ShouldStop(268435456);
main._gifview.runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_loadGif")),(Object)(RemoteObject.createNewArray("Object",new int[] {2},new Object[] {(main._gifview.getObject()),(_inputstream.getObject())})));
 BA.debugLineNum = 94;BA.debugLine="End Sub";
Debug.ShouldStop(536870912);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main_subs_0._process_globals();
starter_subs_0._process_globals();
main.myClass = BA.getDeviceClass ("com.prosoft.gifView.main");
starter.myClass = BA.getDeviceClass ("com.prosoft.gifView.starter");
moviegifview.myClass = BA.getDeviceClass ("com.prosoft.gifView.moviegifview");
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static RemoteObject  _process_globals() throws Exception{
 //BA.debugLineNum = 17;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 20;BA.debugLine="Private xui As XUI";
main._xui = RemoteObject.createNew ("anywheresoftware.b4a.objects.B4XViewWrapper.XUI");
 //BA.debugLineNum = 21;BA.debugLine="Private gifView As JavaObject";
main._gifview = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
 //BA.debugLineNum = 22;BA.debugLine="Private gifMovie As JavaObject";
main._gifmovie = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
 //BA.debugLineNum = 23;BA.debugLine="Private gifPaused As Boolean = False";
main._gifpaused = main.mostCurrent.__c.getField(true,"False");
 //BA.debugLineNum = 24;BA.debugLine="Private gifTimer As Timer";
main._giftimer = RemoteObject.createNew ("anywheresoftware.b4a.objects.Timer");
 //BA.debugLineNum = 25;BA.debugLine="Private WasPlayingBeforeSeek As Boolean = False";
main._wasplayingbeforeseek = main.mostCurrent.__c.getField(true,"False");
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
return RemoteObject.createImmutable("");
}
public static RemoteObject  _seekbar1_valuechanged(RemoteObject _value,RemoteObject _userchanged) throws Exception{
try {
		Debug.PushSubsStack("SeekBar1_ValueChanged (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,82);
if (RapidSub.canDelegate("seekbar1_valuechanged")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","seekbar1_valuechanged", _value, _userchanged);}
Debug.locals.put("Value", _value);
Debug.locals.put("UserChanged", _userchanged);
 BA.debugLineNum = 82;BA.debugLine="Sub SeekBar1_ValueChanged (Value As Int, UserChang";
Debug.ShouldStop(131072);
 BA.debugLineNum = 83;BA.debugLine="If UserChanged Then";
Debug.ShouldStop(262144);
if (_userchanged.<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 85;BA.debugLine="GifView1.SeekTo(Value)";
Debug.ShouldStop(1048576);
main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_seekto" /*RemoteObject*/ ,(Object)(_value));
 BA.debugLineNum = 87;BA.debugLine="Log( Floor((SeekBar1.Value / GifView1.GetDuratio";
Debug.ShouldStop(4194304);
main.mostCurrent.__c.runVoidMethod ("LogImpl","0327685",BA.NumberToString(main.mostCurrent.__c.runMethod(true,"Floor",(Object)(RemoteObject.solve(new RemoteObject[] {(RemoteObject.solve(new RemoteObject[] {main.mostCurrent._seekbar1.runMethod(true,"getValue"),main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ )}, "/",0, 0)),main.mostCurrent._gifview1.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getframecount" /*RemoteObject*/ )}, "*",0, 0)))),0);
 };
 BA.debugLineNum = 89;BA.debugLine="End Sub";
Debug.ShouldStop(16777216);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _showgifwithwebview() throws Exception{
try {
		Debug.PushSubsStack("ShowGifWithWebView (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,95);
if (RapidSub.canDelegate("showgifwithwebview")) { return com.prosoft.gifView.main.remoteMe.runUserSub(false, "main","showgifwithwebview");}
RemoteObject _wv = RemoteObject.declareNull("anywheresoftware.b4a.objects.WebViewWrapper");
 BA.debugLineNum = 95;BA.debugLine="Sub ShowGifWithWebView";
Debug.ShouldStop(1073741824);
 BA.debugLineNum = 96;BA.debugLine="Dim wv As WebView";
Debug.ShouldStop(-2147483648);
_wv = RemoteObject.createNew ("anywheresoftware.b4a.objects.WebViewWrapper");Debug.locals.put("wv", _wv);
 BA.debugLineNum = 97;BA.debugLine="wv.Initialize(\"wv\")";
Debug.ShouldStop(1);
_wv.runVoidMethod ("Initialize",main.mostCurrent.activityBA,(Object)(RemoteObject.createImmutable("wv")));
 BA.debugLineNum = 98;BA.debugLine="Activity.AddView(wv, 0, 0, -1, -1)";
Debug.ShouldStop(2);
main.mostCurrent._activity.runVoidMethod ("AddView",(Object)((_wv.getObject())),(Object)(BA.numberCast(int.class, 0)),(Object)(BA.numberCast(int.class, 0)),(Object)(BA.numberCast(int.class, -(double) (0 + 1))),(Object)(BA.numberCast(int.class, -(double) (0 + 1))));
 BA.debugLineNum = 100;BA.debugLine="wv.AllowFileAccess=True";
Debug.ShouldStop(8);
_wv.runMethod(true,"setAllowFileAccess",main.mostCurrent.__c.getField(true,"True"));
 BA.debugLineNum = 101;BA.debugLine="wv.LoadUrl(xui.FileUri(File.DirAssets, \"gif_heart";
Debug.ShouldStop(16);
_wv.runVoidMethod ("LoadUrl",(Object)(main._xui.runMethod(true,"FileUri",(Object)(main.mostCurrent.__c.getField(false,"File").runMethod(true,"getDirAssets")),(Object)(RemoteObject.createImmutable("gif_heart.gif")))));
 BA.debugLineNum = 102;BA.debugLine="End Sub";
Debug.ShouldStop(32);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}