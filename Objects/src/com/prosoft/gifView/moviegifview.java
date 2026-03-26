package com.prosoft.gifView;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class moviegifview extends B4AClass.ImplB4AClass implements BA.SubDelegator{
    private static java.util.HashMap<String, java.lang.reflect.Method> htSubs;
    private void innerInitialize(BA _ba) throws Exception {
        if (ba == null) {
            ba = new anywheresoftware.b4a.ShellBA(_ba, this, htSubs, "com.prosoft.gifView.moviegifview");
            if (htSubs == null) {
                ba.loadHtSubs(this.getClass());
                htSubs = ba.htSubs;
            }
            
        }
        if (BA.isShellModeRuntimeCheck(ba)) 
			   this.getClass().getMethod("_class_globals", com.prosoft.gifView.moviegifview.class).invoke(this, new Object[] {null});
        else
            ba.raiseEvent2(null, true, "class_globals", false);
    }

 
    public void  innerInitializeHelper(anywheresoftware.b4a.BA _ba) throws Exception{
        innerInitialize(_ba);
    }
    public Object callSub(String sub, Object sender, Object[] args) throws Exception {
        return BA.SubDelegator.SubNotFound;
    }
public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4j.object.JavaObject _mgifview = null;
public anywheresoftware.b4a.objects.PanelWrapper _mparent = null;
public com.prosoft.gifView.main _main = null;
public com.prosoft.gifView.starter _starter = null;
public String  _initialize(com.prosoft.gifView.moviegifview __ref,anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.PanelWrapper _parent) throws Exception{
__ref = this;
innerInitialize(_ba);
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "initialize", false))
	 {return ((String) Debug.delegate(ba, "initialize", new Object[] {_ba,_parent}));}
anywheresoftware.b4j.object.JavaObject _jo = null;
RDebugUtils.currentLine=1179648;
 //BA.debugLineNum = 1179648;BA.debugLine="Public Sub Initialize(Parent As Panel)";
RDebugUtils.currentLine=1179649;
 //BA.debugLineNum = 1179649;BA.debugLine="mParent = Parent";
__ref._mparent /*anywheresoftware.b4a.objects.PanelWrapper*/  = _parent;
RDebugUtils.currentLine=1179650;
 //BA.debugLineNum = 1179650;BA.debugLine="Dim jo As JavaObject";
_jo = new anywheresoftware.b4j.object.JavaObject();
RDebugUtils.currentLine=1179651;
 //BA.debugLineNum = 1179651;BA.debugLine="jo.InitializeContext";
_jo.InitializeContext(ba);
RDebugUtils.currentLine=1179652;
 //BA.debugLineNum = 1179652;BA.debugLine="mGifView = jo.RunMethod(\"_createGifView\", Array(m";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/  = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(_jo.RunMethod("_createGifView",new Object[]{(Object)(__ref._mparent /*anywheresoftware.b4a.objects.PanelWrapper*/ .getObject())})));
RDebugUtils.currentLine=1179653;
 //BA.debugLineNum = 1179653;BA.debugLine="End Sub";
return "";
}
public String  _loadfromassets(com.prosoft.gifView.moviegifview __ref,String _filename) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "loadfromassets", false))
	 {return ((String) Debug.delegate(ba, "loadfromassets", new Object[] {_filename}));}
anywheresoftware.b4a.objects.streams.File.InputStreamWrapper _inputstream = null;
RDebugUtils.currentLine=1245184;
 //BA.debugLineNum = 1245184;BA.debugLine="Public Sub LoadFromAssets(FileName As String)";
RDebugUtils.currentLine=1245185;
 //BA.debugLineNum = 1245185;BA.debugLine="Dim inputStream As InputStream = File.OpenInput(F";
_inputstream = new anywheresoftware.b4a.objects.streams.File.InputStreamWrapper();
_inputstream = __c.File.OpenInput(__c.File.getDirAssets(),_filename);
RDebugUtils.currentLine=1245186;
 //BA.debugLineNum = 1245186;BA.debugLine="mGifView.RunMethod(\"_loadGif\", Array(inputStream)";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_loadGif",new Object[]{(Object)(_inputstream.getObject())});
RDebugUtils.currentLine=1245187;
 //BA.debugLineNum = 1245187;BA.debugLine="Play";
__ref._play /*String*/ (null);
RDebugUtils.currentLine=1245188;
 //BA.debugLineNum = 1245188;BA.debugLine="End Sub";
return "";
}
public int  _getduration(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getduration", false))
	 {return ((Integer) Debug.delegate(ba, "getduration", null));}
anywheresoftware.b4j.object.JavaObject _movie = null;
int _duration = 0;
RDebugUtils.currentLine=1703936;
 //BA.debugLineNum = 1703936;BA.debugLine="Public Sub GetDuration As Int";
RDebugUtils.currentLine=1703937;
 //BA.debugLineNum = 1703937;BA.debugLine="Dim movie As JavaObject = GetMovie";
_movie = new anywheresoftware.b4j.object.JavaObject();
_movie = __ref._getmovie /*anywheresoftware.b4j.object.JavaObject*/ (null);
RDebugUtils.currentLine=1703938;
 //BA.debugLineNum = 1703938;BA.debugLine="If movie.IsInitialized Then";
if (_movie.IsInitialized()) { 
RDebugUtils.currentLine=1703939;
 //BA.debugLineNum = 1703939;BA.debugLine="Dim duration As Int = movie.RunMethod(\"duration\"";
_duration = (int)(BA.ObjectToNumber(_movie.RunMethod("duration",(Object[])(__c.Null))));
RDebugUtils.currentLine=1703940;
 //BA.debugLineNum = 1703940;BA.debugLine="If duration = 0 Then duration = 1000 ' Default i";
if (_duration==0) { 
_duration = (int) (1000);};
RDebugUtils.currentLine=1703941;
 //BA.debugLineNum = 1703941;BA.debugLine="Return duration";
if (true) return _duration;
 }else {
RDebugUtils.currentLine=1703943;
 //BA.debugLineNum = 1703943;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
RDebugUtils.currentLine=1703945;
 //BA.debugLineNum = 1703945;BA.debugLine="End Sub";
return 0;
}
public String  _play(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "play", false))
	 {return ((String) Debug.delegate(ba, "play", null));}
RDebugUtils.currentLine=1376256;
 //BA.debugLineNum = 1376256;BA.debugLine="Public Sub Play()";
RDebugUtils.currentLine=1376257;
 //BA.debugLineNum = 1376257;BA.debugLine="mGifView.RunMethod(\"_play\", Null)";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_play",(Object[])(__c.Null));
RDebugUtils.currentLine=1376258;
 //BA.debugLineNum = 1376258;BA.debugLine="End Sub";
return "";
}
public int  _getcurrenttime(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getcurrenttime", false))
	 {return ((Integer) Debug.delegate(ba, "getcurrenttime", null));}
anywheresoftware.b4j.object.JavaObject _systemclock = null;
long _now = 0L;
long _moviestart = 0L;
int _dur = 0;
RDebugUtils.currentLine=2031616;
 //BA.debugLineNum = 2031616;BA.debugLine="Public Sub GetCurrentTime As Int";
RDebugUtils.currentLine=2031617;
 //BA.debugLineNum = 2031617;BA.debugLine="If IsPlaying Then";
if (__ref._isplaying /*boolean*/ (null)) { 
RDebugUtils.currentLine=2031619;
 //BA.debugLineNum = 2031619;BA.debugLine="Dim systemClock As JavaObject";
_systemclock = new anywheresoftware.b4j.object.JavaObject();
RDebugUtils.currentLine=2031620;
 //BA.debugLineNum = 2031620;BA.debugLine="systemClock.InitializeStatic(\"android.os.SystemC";
_systemclock.InitializeStatic("android.os.SystemClock");
RDebugUtils.currentLine=2031621;
 //BA.debugLineNum = 2031621;BA.debugLine="Dim now As Long = systemClock.RunMethod(\"uptimeM";
_now = BA.ObjectToLongNumber(_systemclock.RunMethod("uptimeMillis",(Object[])(__c.Null)));
RDebugUtils.currentLine=2031623;
 //BA.debugLineNum = 2031623;BA.debugLine="Dim movieStart As Long = mGifView.GetField(\"movi";
_moviestart = BA.ObjectToLongNumber(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .GetField("movieStart"));
RDebugUtils.currentLine=2031624;
 //BA.debugLineNum = 2031624;BA.debugLine="Dim dur As Int = GetDuration";
_dur = __ref._getduration /*int*/ (null);
RDebugUtils.currentLine=2031625;
 //BA.debugLineNum = 2031625;BA.debugLine="If dur = 0 Then dur = 1000 ' Avoid division by z";
if (_dur==0) { 
_dur = (int) (1000);};
RDebugUtils.currentLine=2031626;
 //BA.debugLineNum = 2031626;BA.debugLine="Return (now - movieStart) Mod dur";
if (true) return (int) ((_now-_moviestart)%_dur);
 }else {
RDebugUtils.currentLine=2031628;
 //BA.debugLineNum = 2031628;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
RDebugUtils.currentLine=2031630;
 //BA.debugLineNum = 2031630;BA.debugLine="End Sub";
return 0;
}
public int  _getheight(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getheight", false))
	 {return ((Integer) Debug.delegate(ba, "getheight", null));}
anywheresoftware.b4j.object.JavaObject _movie = null;
RDebugUtils.currentLine=1638400;
 //BA.debugLineNum = 1638400;BA.debugLine="Public Sub GetHeight As Int";
RDebugUtils.currentLine=1638401;
 //BA.debugLineNum = 1638401;BA.debugLine="Dim movie As JavaObject = GetMovie";
_movie = new anywheresoftware.b4j.object.JavaObject();
_movie = __ref._getmovie /*anywheresoftware.b4j.object.JavaObject*/ (null);
RDebugUtils.currentLine=1638402;
 //BA.debugLineNum = 1638402;BA.debugLine="If movie.IsInitialized Then";
if (_movie.IsInitialized()) { 
RDebugUtils.currentLine=1638403;
 //BA.debugLineNum = 1638403;BA.debugLine="Return movie.RunMethod(\"height\", Null)";
if (true) return (int)(BA.ObjectToNumber(_movie.RunMethod("height",(Object[])(__c.Null))));
 }else {
RDebugUtils.currentLine=1638405;
 //BA.debugLineNum = 1638405;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
RDebugUtils.currentLine=1638407;
 //BA.debugLineNum = 1638407;BA.debugLine="End Sub";
return 0;
}
public int  _getwidth(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getwidth", false))
	 {return ((Integer) Debug.delegate(ba, "getwidth", null));}
anywheresoftware.b4j.object.JavaObject _movie = null;
RDebugUtils.currentLine=1572864;
 //BA.debugLineNum = 1572864;BA.debugLine="Public Sub GetWidth As Int";
RDebugUtils.currentLine=1572865;
 //BA.debugLineNum = 1572865;BA.debugLine="Dim movie As JavaObject = GetMovie";
_movie = new anywheresoftware.b4j.object.JavaObject();
_movie = __ref._getmovie /*anywheresoftware.b4j.object.JavaObject*/ (null);
RDebugUtils.currentLine=1572866;
 //BA.debugLineNum = 1572866;BA.debugLine="If movie.IsInitialized Then";
if (_movie.IsInitialized()) { 
RDebugUtils.currentLine=1572867;
 //BA.debugLineNum = 1572867;BA.debugLine="Return movie.RunMethod(\"width\", Null)";
if (true) return (int)(BA.ObjectToNumber(_movie.RunMethod("width",(Object[])(__c.Null))));
 }else {
RDebugUtils.currentLine=1572869;
 //BA.debugLineNum = 1572869;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
RDebugUtils.currentLine=1572871;
 //BA.debugLineNum = 1572871;BA.debugLine="End Sub";
return 0;
}
public int  _getframecount(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getframecount", false))
	 {return ((Integer) Debug.delegate(ba, "getframecount", null));}
RDebugUtils.currentLine=2359296;
 //BA.debugLineNum = 2359296;BA.debugLine="Public Sub GetFrameCount As Int";
RDebugUtils.currentLine=2359297;
 //BA.debugLineNum = 2359297;BA.debugLine="Return mGifView.RunMethod(\"_getFrameCount\", Null)";
if (true) return (int)(BA.ObjectToNumber(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_getFrameCount",(Object[])(__c.Null))));
RDebugUtils.currentLine=2359298;
 //BA.debugLineNum = 2359298;BA.debugLine="End Sub";
return 0;
}
public void  _displayframerange(com.prosoft.gifView.moviegifview __ref,int _startframe,int _endframe,anywheresoftware.b4a.objects.ImageViewWrapper _imageview,int _frameinterval) throws Exception{
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "displayframerange", false))
	 {Debug.delegate(ba, "displayframerange", new Object[] {_startframe,_endframe,_imageview,_frameinterval}); return;}
ResumableSub_DisplayFrameRange rsub = new ResumableSub_DisplayFrameRange(this,__ref,_startframe,_endframe,_imageview,_frameinterval);
rsub.resume(ba, null);
}
public static class ResumableSub_DisplayFrameRange extends BA.ResumableSub {
public ResumableSub_DisplayFrameRange(com.prosoft.gifView.moviegifview parent,com.prosoft.gifView.moviegifview __ref,int _startframe,int _endframe,anywheresoftware.b4a.objects.ImageViewWrapper _imageview,int _frameinterval) {
this.parent = parent;
this.__ref = __ref;
this._startframe = _startframe;
this._endframe = _endframe;
this._imageview = _imageview;
this._frameinterval = _frameinterval;
this.__ref = parent;
}
com.prosoft.gifView.moviegifview __ref;
com.prosoft.gifView.moviegifview parent;
int _startframe;
int _endframe;
anywheresoftware.b4a.objects.ImageViewWrapper _imageview;
int _frameinterval;
int[] _frametimes = null;
int _temp = 0;
int _i = 0;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _frame = null;
int step10;
int limit10;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="moviegifview";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=2490369;
 //BA.debugLineNum = 2490369;BA.debugLine="Dim frameTimes() As Int = GetAllFrameTimes";
_frametimes = __ref._getallframetimes /*int[]*/ (null);
RDebugUtils.currentLine=2490370;
 //BA.debugLineNum = 2490370;BA.debugLine="If frameTimes.Length = 0 Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (_frametimes.length==0) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
RDebugUtils.currentLine=2490373;
 //BA.debugLineNum = 2490373;BA.debugLine="If StartFrame < 1 Then StartFrame = 1";
if (true) break;

case 7:
//if
this.state = 12;
if (_startframe<1) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_startframe = (int) (1);
if (true) break;

case 12:
//C
this.state = 13;
;
RDebugUtils.currentLine=2490374;
 //BA.debugLineNum = 2490374;BA.debugLine="If EndFrame > frameTimes.Length Then EndFrame";
if (true) break;

case 13:
//if
this.state = 18;
if (_endframe>_frametimes.length) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_endframe = _frametimes.length;
if (true) break;

case 18:
//C
this.state = 19;
;
RDebugUtils.currentLine=2490375;
 //BA.debugLineNum = 2490375;BA.debugLine="If StartFrame > EndFrame Then";
if (true) break;

case 19:
//if
this.state = 22;
if (_startframe>_endframe) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
RDebugUtils.currentLine=2490376;
 //BA.debugLineNum = 2490376;BA.debugLine="Dim temp As Int = StartFrame";
_temp = _startframe;
RDebugUtils.currentLine=2490377;
 //BA.debugLineNum = 2490377;BA.debugLine="StartFrame = EndFrame";
_startframe = _endframe;
RDebugUtils.currentLine=2490378;
 //BA.debugLineNum = 2490378;BA.debugLine="EndFrame = temp";
_endframe = _temp;
 if (true) break;
;
RDebugUtils.currentLine=2490381;
 //BA.debugLineNum = 2490381;BA.debugLine="For i = StartFrame - 1 To EndFrame - 1 ' Conve";

case 22:
//for
this.state = 33;
step10 = 1;
limit10 = (int) (_endframe-1);
_i = (int) (_startframe-1) ;
this.state = 34;
if (true) break;

case 34:
//C
this.state = 33;
if ((step10 > 0 && _i <= limit10) || (step10 < 0 && _i >= limit10)) this.state = 24;
if (true) break;

case 35:
//C
this.state = 34;
_i = ((int)(0 + _i + step10)) ;
if (true) break;

case 24:
//C
this.state = 25;
RDebugUtils.currentLine=2490382;
 //BA.debugLineNum = 2490382;BA.debugLine="If i >= 0 And i < frameTimes.Length Then";
if (true) break;

case 25:
//if
this.state = 32;
if (_i>=0 && _i<_frametimes.length) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
RDebugUtils.currentLine=2490383;
 //BA.debugLineNum = 2490383;BA.debugLine="Dim frame As Bitmap = GetFrameAtTime(f";
_frame = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_frame = __ref._getframeattime /*anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper*/ (null,_frametimes[_i]);
RDebugUtils.currentLine=2490384;
 //BA.debugLineNum = 2490384;BA.debugLine="If frame <> Null Then";
if (true) break;

case 28:
//if
this.state = 31;
if (_frame!= null) { 
this.state = 30;
}if (true) break;

case 30:
//C
this.state = 31;
RDebugUtils.currentLine=2490385;
 //BA.debugLineNum = 2490385;BA.debugLine="ImageView.Bitmap = frame";
_imageview.setBitmap((android.graphics.Bitmap)(_frame.getObject()));
 if (true) break;

case 31:
//C
this.state = 32;
;
RDebugUtils.currentLine=2490387;
 //BA.debugLineNum = 2490387;BA.debugLine="Sleep(FrameInterval)";
parent.__c.Sleep(ba,new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "moviegifview", "displayframerange"),_frameinterval);
this.state = 36;
return;
case 36:
//C
this.state = 32;
;
 if (true) break;

case 32:
//C
this.state = 35;
;
 if (true) break;
if (true) break;

case 33:
//C
this.state = -1;
;
RDebugUtils.currentLine=2490390;
 //BA.debugLineNum = 2490390;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public boolean  _isplaying(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "isplaying", false))
	 {return ((Boolean) Debug.delegate(ba, "isplaying", null));}
RDebugUtils.currentLine=1769472;
 //BA.debugLineNum = 1769472;BA.debugLine="Public Sub IsPlaying As Boolean";
RDebugUtils.currentLine=1769473;
 //BA.debugLineNum = 1769473;BA.debugLine="Return mGifView.GetField(\"isPlaying\")";
if (true) return BA.ObjectToBoolean(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .GetField("isPlaying"));
RDebugUtils.currentLine=1769474;
 //BA.debugLineNum = 1769474;BA.debugLine="End Sub";
return false;
}
public int  _getcurrentframe(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getcurrentframe", false))
	 {return ((Integer) Debug.delegate(ba, "getcurrentframe", null));}
int _currtime = 0;
RDebugUtils.currentLine=2097152;
 //BA.debugLineNum = 2097152;BA.debugLine="Public Sub getCurrentFrame As Int";
RDebugUtils.currentLine=2097153;
 //BA.debugLineNum = 2097153;BA.debugLine="Dim currTime As Int = GetCurrentTime";
_currtime = __ref._getcurrenttime /*int*/ (null);
RDebugUtils.currentLine=2097154;
 //BA.debugLineNum = 2097154;BA.debugLine="Return (currTime / GetDuration ) * GetFrameCount";
if (true) return (int) ((_currtime/(double)__ref._getduration /*int*/ (null))*__ref._getframecount /*int*/ (null));
RDebugUtils.currentLine=2097156;
 //BA.debugLineNum = 2097156;BA.debugLine="End Sub";
return 0;
}
public String  _seekto(com.prosoft.gifView.moviegifview __ref,int _reltime) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "seekto", false))
	 {return ((String) Debug.delegate(ba, "seekto", new Object[] {_reltime}));}
RDebugUtils.currentLine=2162688;
 //BA.debugLineNum = 2162688;BA.debugLine="Public Sub SeekTo(RelTime As Int)";
RDebugUtils.currentLine=2162689;
 //BA.debugLineNum = 2162689;BA.debugLine="mGifView.RunMethod(\"_seekTo\", Array(RelTime))";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_seekTo",new Object[]{(Object)(_reltime)});
RDebugUtils.currentLine=2162690;
 //BA.debugLineNum = 2162690;BA.debugLine="End Sub";
return "";
}
public String  _class_globals(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
RDebugUtils.currentLine=1114112;
 //BA.debugLineNum = 1114112;BA.debugLine="Sub Class_Globals";
RDebugUtils.currentLine=1114113;
 //BA.debugLineNum = 1114113;BA.debugLine="Private mGifView As JavaObject";
_mgifview = new anywheresoftware.b4j.object.JavaObject();
RDebugUtils.currentLine=1114114;
 //BA.debugLineNum = 1114114;BA.debugLine="Private mParent As Panel";
_mparent = new anywheresoftware.b4a.objects.PanelWrapper();
RDebugUtils.currentLine=1114116;
 //BA.debugLineNum = 1114116;BA.debugLine="End Sub";
return "";
}
public int[]  _getallframetimes(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getallframetimes", false))
	 {return ((int[]) Debug.delegate(ba, "getallframetimes", null));}
int[] _times = null;
RDebugUtils.currentLine=2424832;
 //BA.debugLineNum = 2424832;BA.debugLine="Public Sub GetAllFrameTimes As Int()";
RDebugUtils.currentLine=2424833;
 //BA.debugLineNum = 2424833;BA.debugLine="Dim times() As Int = mGifView.RunMethod(\"_getAllF";
_times = (int[])(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_getAllFrameTimes",(Object[])(__c.Null)));
RDebugUtils.currentLine=2424834;
 //BA.debugLineNum = 2424834;BA.debugLine="Return times";
if (true) return _times;
RDebugUtils.currentLine=2424835;
 //BA.debugLineNum = 2424835;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper  _getframeattime(com.prosoft.gifView.moviegifview __ref,int _reltime) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getframeattime", false))
	 {return ((anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) Debug.delegate(ba, "getframeattime", new Object[] {_reltime}));}
anywheresoftware.b4j.object.JavaObject _bmp = null;
RDebugUtils.currentLine=2293760;
 //BA.debugLineNum = 2293760;BA.debugLine="Public Sub GetFrameAtTime(RelTime As Int) As Bitma";
RDebugUtils.currentLine=2293761;
 //BA.debugLineNum = 2293761;BA.debugLine="Dim bmp As JavaObject = mGifView.RunMethod(\"_getF";
_bmp = new anywheresoftware.b4j.object.JavaObject();
_bmp = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_getFrameAtTime",new Object[]{(Object)(_reltime)})));
RDebugUtils.currentLine=2293762;
 //BA.debugLineNum = 2293762;BA.debugLine="If bmp <> Null And bmp.IsInitialized Then";
if (_bmp!= null && _bmp.IsInitialized()) { 
RDebugUtils.currentLine=2293763;
 //BA.debugLineNum = 2293763;BA.debugLine="Return bmp";
if (true) return (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(_bmp.getObject()));
 }else {
RDebugUtils.currentLine=2293765;
 //BA.debugLineNum = 2293765;BA.debugLine="Return Null";
if (true) return (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(__c.Null));
 };
RDebugUtils.currentLine=2293767;
 //BA.debugLineNum = 2293767;BA.debugLine="End Sub";
return null;
}
public void  _displayframerangewithcallback(com.prosoft.gifView.moviegifview __ref,int _startframe,int _endframe,int _frameinterval,Object _callback,String _eventname) throws Exception{
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "displayframerangewithcallback", false))
	 {Debug.delegate(ba, "displayframerangewithcallback", new Object[] {_startframe,_endframe,_frameinterval,_callback,_eventname}); return;}
ResumableSub_DisplayFrameRangeWithCallback rsub = new ResumableSub_DisplayFrameRangeWithCallback(this,__ref,_startframe,_endframe,_frameinterval,_callback,_eventname);
rsub.resume(ba, null);
}
public static class ResumableSub_DisplayFrameRangeWithCallback extends BA.ResumableSub {
public ResumableSub_DisplayFrameRangeWithCallback(com.prosoft.gifView.moviegifview parent,com.prosoft.gifView.moviegifview __ref,int _startframe,int _endframe,int _frameinterval,Object _callback,String _eventname) {
this.parent = parent;
this.__ref = __ref;
this._startframe = _startframe;
this._endframe = _endframe;
this._frameinterval = _frameinterval;
this._callback = _callback;
this._eventname = _eventname;
this.__ref = parent;
}
com.prosoft.gifView.moviegifview __ref;
com.prosoft.gifView.moviegifview parent;
int _startframe;
int _endframe;
int _frameinterval;
Object _callback;
String _eventname;
int[] _frametimes = null;
int _temp = 0;
int _i = 0;
anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper _frame = null;
int step10;
int limit10;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="moviegifview";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=2555905;
 //BA.debugLineNum = 2555905;BA.debugLine="Dim frameTimes() As Int = GetAllFrameTimes";
_frametimes = __ref._getallframetimes /*int[]*/ (null);
RDebugUtils.currentLine=2555906;
 //BA.debugLineNum = 2555906;BA.debugLine="If frameTimes.Length = 0 Then Return";
if (true) break;

case 1:
//if
this.state = 6;
if (_frametimes.length==0) { 
this.state = 3;
;}if (true) break;

case 3:
//C
this.state = 6;
if (true) return ;
if (true) break;

case 6:
//C
this.state = 7;
;
RDebugUtils.currentLine=2555909;
 //BA.debugLineNum = 2555909;BA.debugLine="If StartFrame < 1 Then StartFrame = 1";
if (true) break;

case 7:
//if
this.state = 12;
if (_startframe<1) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_startframe = (int) (1);
if (true) break;

case 12:
//C
this.state = 13;
;
RDebugUtils.currentLine=2555910;
 //BA.debugLineNum = 2555910;BA.debugLine="If EndFrame > frameTimes.Length Then EndFrame";
if (true) break;

case 13:
//if
this.state = 18;
if (_endframe>_frametimes.length) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_endframe = _frametimes.length;
if (true) break;

case 18:
//C
this.state = 19;
;
RDebugUtils.currentLine=2555911;
 //BA.debugLineNum = 2555911;BA.debugLine="If StartFrame > EndFrame Then";
if (true) break;

case 19:
//if
this.state = 22;
if (_startframe>_endframe) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
RDebugUtils.currentLine=2555912;
 //BA.debugLineNum = 2555912;BA.debugLine="Dim temp As Int = StartFrame";
_temp = _startframe;
RDebugUtils.currentLine=2555913;
 //BA.debugLineNum = 2555913;BA.debugLine="StartFrame = EndFrame";
_startframe = _endframe;
RDebugUtils.currentLine=2555914;
 //BA.debugLineNum = 2555914;BA.debugLine="EndFrame = temp";
_endframe = _temp;
 if (true) break;
;
RDebugUtils.currentLine=2555917;
 //BA.debugLineNum = 2555917;BA.debugLine="For i = StartFrame - 1 To EndFrame - 1";

case 22:
//for
this.state = 33;
step10 = 1;
limit10 = (int) (_endframe-1);
_i = (int) (_startframe-1) ;
this.state = 34;
if (true) break;

case 34:
//C
this.state = 33;
if ((step10 > 0 && _i <= limit10) || (step10 < 0 && _i >= limit10)) this.state = 24;
if (true) break;

case 35:
//C
this.state = 34;
_i = ((int)(0 + _i + step10)) ;
if (true) break;

case 24:
//C
this.state = 25;
RDebugUtils.currentLine=2555918;
 //BA.debugLineNum = 2555918;BA.debugLine="If i >= 0 And i < frameTimes.Length Then";
if (true) break;

case 25:
//if
this.state = 32;
if (_i>=0 && _i<_frametimes.length) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
RDebugUtils.currentLine=2555919;
 //BA.debugLineNum = 2555919;BA.debugLine="Dim frame As Bitmap = GetFrameAtTime(f";
_frame = new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper();
_frame = __ref._getframeattime /*anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper*/ (null,_frametimes[_i]);
RDebugUtils.currentLine=2555920;
 //BA.debugLineNum = 2555920;BA.debugLine="If frame <> Null Then";
if (true) break;

case 28:
//if
this.state = 31;
if (_frame!= null) { 
this.state = 30;
}if (true) break;

case 30:
//C
this.state = 31;
RDebugUtils.currentLine=2555922;
 //BA.debugLineNum = 2555922;BA.debugLine="CallSub3(Callback, EventName, fram";
parent.__c.CallSubNew3(ba,_callback,_eventname,(Object)(_frame),(Object)(_i+1));
 if (true) break;

case 31:
//C
this.state = 32;
;
RDebugUtils.currentLine=2555924;
 //BA.debugLineNum = 2555924;BA.debugLine="Sleep(FrameInterval)";
parent.__c.Sleep(ba,new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "moviegifview", "displayframerangewithcallback"),_frameinterval);
this.state = 36;
return;
case 36:
//C
this.state = 32;
;
 if (true) break;

case 32:
//C
this.state = 35;
;
 if (true) break;
if (true) break;

case 33:
//C
this.state = -1;
;
RDebugUtils.currentLine=2555927;
 //BA.debugLineNum = 2555927;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public String  _drawframeatpercentage(com.prosoft.gifView.moviegifview __ref,float _percentage) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "drawframeatpercentage", false))
	 {return ((String) Debug.delegate(ba, "drawframeatpercentage", new Object[] {_percentage}));}
int _duration = 0;
int _reltime = 0;
RDebugUtils.currentLine=1966080;
 //BA.debugLineNum = 1966080;BA.debugLine="Public Sub DrawFrameAtPercentage(Percentage As Flo";
RDebugUtils.currentLine=1966081;
 //BA.debugLineNum = 1966081;BA.debugLine="If Percentage < 0 Then Percentage = 0";
if (_percentage<0) { 
_percentage = (float) (0);};
RDebugUtils.currentLine=1966082;
 //BA.debugLineNum = 1966082;BA.debugLine="If Percentage > 1 Then Percentage = 1";
if (_percentage>1) { 
_percentage = (float) (1);};
RDebugUtils.currentLine=1966084;
 //BA.debugLineNum = 1966084;BA.debugLine="Dim duration As Int = GetDuration";
_duration = __ref._getduration /*int*/ (null);
RDebugUtils.currentLine=1966085;
 //BA.debugLineNum = 1966085;BA.debugLine="Dim relTime As Int = Percentage * duration";
_reltime = (int) (_percentage*_duration);
RDebugUtils.currentLine=1966086;
 //BA.debugLineNum = 1966086;BA.debugLine="DrawFrameAtTime(relTime)";
__ref._drawframeattime /*String*/ (null,_reltime);
RDebugUtils.currentLine=1966087;
 //BA.debugLineNum = 1966087;BA.debugLine="End Sub";
return "";
}
public String  _drawframeattime(com.prosoft.gifView.moviegifview __ref,int _reltime) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "drawframeattime", false))
	 {return ((String) Debug.delegate(ba, "drawframeattime", new Object[] {_reltime}));}
anywheresoftware.b4j.object.JavaObject _movie = null;
RDebugUtils.currentLine=1900544;
 //BA.debugLineNum = 1900544;BA.debugLine="Public Sub DrawFrameAtTime(RelTime As Int)";
RDebugUtils.currentLine=1900545;
 //BA.debugLineNum = 1900545;BA.debugLine="Dim movie As JavaObject = GetMovie";
_movie = new anywheresoftware.b4j.object.JavaObject();
_movie = __ref._getmovie /*anywheresoftware.b4j.object.JavaObject*/ (null);
RDebugUtils.currentLine=1900546;
 //BA.debugLineNum = 1900546;BA.debugLine="If movie.IsInitialized Then";
if (_movie.IsInitialized()) { 
RDebugUtils.currentLine=1900547;
 //BA.debugLineNum = 1900547;BA.debugLine="movie.RunMethod(\"setTime\", Array(RelTime))";
_movie.RunMethod("setTime",new Object[]{(Object)(_reltime)});
RDebugUtils.currentLine=1900550;
 //BA.debugLineNum = 1900550;BA.debugLine="mGifView.RunMethod(\"invalidate\", Null) ' Force r";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("invalidate",(Object[])(__c.Null));
 };
RDebugUtils.currentLine=1900552;
 //BA.debugLineNum = 1900552;BA.debugLine="End Sub";
return "";
}
public anywheresoftware.b4j.object.JavaObject  _getmovie(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getmovie", false))
	 {return ((anywheresoftware.b4j.object.JavaObject) Debug.delegate(ba, "getmovie", null));}
RDebugUtils.currentLine=1507328;
 //BA.debugLineNum = 1507328;BA.debugLine="Public Sub GetMovie As JavaObject";
RDebugUtils.currentLine=1507329;
 //BA.debugLineNum = 1507329;BA.debugLine="Return mGifView.GetField(\"movie\")";
if (true) return (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .GetField("movie")));
RDebugUtils.currentLine=1507330;
 //BA.debugLineNum = 1507330;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper  _getcurrentframeasbitmap(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getcurrentframeasbitmap", false))
	 {return ((anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) Debug.delegate(ba, "getcurrentframeasbitmap", null));}
anywheresoftware.b4j.object.JavaObject _bmp = null;
RDebugUtils.currentLine=2228224;
 //BA.debugLineNum = 2228224;BA.debugLine="Public Sub GetCurrentFrameAsBitmap As Bitmap";
RDebugUtils.currentLine=2228225;
 //BA.debugLineNum = 2228225;BA.debugLine="Dim bmp As JavaObject = mGifView.RunMethod(\"_getC";
_bmp = new anywheresoftware.b4j.object.JavaObject();
_bmp = (anywheresoftware.b4j.object.JavaObject) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4j.object.JavaObject(), (java.lang.Object)(__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_getCurrentFrame",(Object[])(__c.Null))));
RDebugUtils.currentLine=2228226;
 //BA.debugLineNum = 2228226;BA.debugLine="If bmp <> Null And bmp.IsInitialized Then";
if (_bmp!= null && _bmp.IsInitialized()) { 
RDebugUtils.currentLine=2228228;
 //BA.debugLineNum = 2228228;BA.debugLine="Return bmp";
if (true) return (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(_bmp.getObject()));
 }else {
RDebugUtils.currentLine=2228230;
 //BA.debugLineNum = 2228230;BA.debugLine="Return Null";
if (true) return (anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(__c.Null));
 };
RDebugUtils.currentLine=2228232;
 //BA.debugLineNum = 2228232;BA.debugLine="End Sub";
return null;
}
public anywheresoftware.b4j.object.JavaObject  _getview(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "getview", false))
	 {return ((anywheresoftware.b4j.object.JavaObject) Debug.delegate(ba, "getview", null));}
RDebugUtils.currentLine=1310720;
 //BA.debugLineNum = 1310720;BA.debugLine="Public Sub getView As JavaObject";
RDebugUtils.currentLine=1310721;
 //BA.debugLineNum = 1310721;BA.debugLine="Return mGifView";
if (true) return __ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ ;
RDebugUtils.currentLine=1310722;
 //BA.debugLineNum = 1310722;BA.debugLine="End Sub";
return null;
}
public String  _pause(com.prosoft.gifView.moviegifview __ref) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "pause", false))
	 {return ((String) Debug.delegate(ba, "pause", null));}
RDebugUtils.currentLine=1441792;
 //BA.debugLineNum = 1441792;BA.debugLine="Public Sub Pause()";
RDebugUtils.currentLine=1441793;
 //BA.debugLineNum = 1441793;BA.debugLine="mGifView.RunMethod(\"_pause\", Null)";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_pause",(Object[])(__c.Null));
RDebugUtils.currentLine=1441794;
 //BA.debugLineNum = 1441794;BA.debugLine="End Sub";
return "";
}
public String  _setmoviestarttime(com.prosoft.gifView.moviegifview __ref,long _starttime) throws Exception{
__ref = this;
RDebugUtils.currentModule="moviegifview";
if (Debug.shouldDelegate(ba, "setmoviestarttime", false))
	 {return ((String) Debug.delegate(ba, "setmoviestarttime", new Object[] {_starttime}));}
RDebugUtils.currentLine=1835008;
 //BA.debugLineNum = 1835008;BA.debugLine="Public Sub SetMovieStartTime(StartTime As Long)";
RDebugUtils.currentLine=1835009;
 //BA.debugLineNum = 1835009;BA.debugLine="mGifView.RunMethod(\"_setMovieStartTime\", Array(St";
__ref._mgifview /*anywheresoftware.b4j.object.JavaObject*/ .RunMethod("_setMovieStartTime",new Object[]{(Object)(_starttime)});
RDebugUtils.currentLine=1835010;
 //BA.debugLineNum = 1835010;BA.debugLine="End Sub";
return "";
}
}