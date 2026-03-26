package com.prosoft.gifView;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.pc.*;

public class moviegifview_subs_0 {


public static RemoteObject  _class_globals(RemoteObject __ref) throws Exception{
 //BA.debugLineNum = 3;BA.debugLine="Sub Class_Globals";
 //BA.debugLineNum = 4;BA.debugLine="Private mGifView As JavaObject";
moviegifview._mgifview = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");__ref.setField("_mgifview",moviegifview._mgifview);
 //BA.debugLineNum = 5;BA.debugLine="Private mParent As Panel";
moviegifview._mparent = RemoteObject.createNew ("anywheresoftware.b4a.objects.PanelWrapper");__ref.setField("_mparent",moviegifview._mparent);
 //BA.debugLineNum = 7;BA.debugLine="End Sub";
return RemoteObject.createImmutable("");
}
public static void  _displayframerange(RemoteObject __ref,RemoteObject _startframe,RemoteObject _endframe,RemoteObject _imageview,RemoteObject _frameinterval) throws Exception{
try {
		Debug.PushSubsStack("DisplayFrameRange (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,158);
if (RapidSub.canDelegate("displayframerange")) { __ref.runUserSub(false, "moviegifview","displayframerange", __ref, _startframe, _endframe, _imageview, _frameinterval); return;}
ResumableSub_DisplayFrameRange rsub = new ResumableSub_DisplayFrameRange(null,__ref,_startframe,_endframe,_imageview,_frameinterval);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_DisplayFrameRange extends BA.ResumableSub {
public ResumableSub_DisplayFrameRange(com.prosoft.gifView.moviegifview parent,RemoteObject __ref,RemoteObject _startframe,RemoteObject _endframe,RemoteObject _imageview,RemoteObject _frameinterval) {
this.parent = parent;
this.__ref = __ref;
this._startframe = _startframe;
this._endframe = _endframe;
this._imageview = _imageview;
this._frameinterval = _frameinterval;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
RemoteObject __ref;
com.prosoft.gifView.moviegifview parent;
RemoteObject _startframe;
RemoteObject _endframe;
RemoteObject _imageview;
RemoteObject _frameinterval;
RemoteObject _frametimes = null;
RemoteObject _temp = RemoteObject.createImmutable(0);
int _i = 0;
RemoteObject _frame = RemoteObject.declareNull("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper");
int step10;
int limit10;

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("DisplayFrameRange (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,158);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
Debug.locals.put("_ref", __ref);
Debug.locals.put("StartFrame", _startframe);
Debug.locals.put("EndFrame", _endframe);
Debug.locals.put("ImageView", _imageview);
Debug.locals.put("FrameInterval", _frameinterval);
 BA.debugLineNum = 159;BA.debugLine="Dim frameTimes() As Int = GetAllFrameTimes";
Debug.ShouldStop(1073741824);
_frametimes = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getallframetimes" /*RemoteObject*/ );Debug.locals.put("frameTimes", _frametimes);Debug.locals.put("frameTimes", _frametimes);
 BA.debugLineNum = 160;BA.debugLine="If frameTimes.Length = 0 Then Return";
Debug.ShouldStop(-2147483648);
if (true) break;

case 1:
//if
this.state = 6;
if (RemoteObject.solveBoolean("=",_frametimes.getField(true,"length"),BA.numberCast(double.class, 0))) { 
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
 BA.debugLineNum = 163;BA.debugLine="If StartFrame < 1 Then StartFrame = 1";
Debug.ShouldStop(4);
if (true) break;

case 7:
//if
this.state = 12;
if (RemoteObject.solveBoolean("<",_startframe,BA.numberCast(double.class, 1))) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_startframe = BA.numberCast(int.class, 1);Debug.locals.put("StartFrame", _startframe);
if (true) break;

case 12:
//C
this.state = 13;
;
 BA.debugLineNum = 164;BA.debugLine="If EndFrame > frameTimes.Length Then EndFrame";
Debug.ShouldStop(8);
if (true) break;

case 13:
//if
this.state = 18;
if (RemoteObject.solveBoolean(">",_endframe,BA.numberCast(double.class, _frametimes.getField(true,"length")))) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_endframe = _frametimes.getField(true,"length");Debug.locals.put("EndFrame", _endframe);
if (true) break;

case 18:
//C
this.state = 19;
;
 BA.debugLineNum = 165;BA.debugLine="If StartFrame > EndFrame Then";
Debug.ShouldStop(16);
if (true) break;

case 19:
//if
this.state = 22;
if (RemoteObject.solveBoolean(">",_startframe,BA.numberCast(double.class, _endframe))) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
 BA.debugLineNum = 166;BA.debugLine="Dim temp As Int = StartFrame";
Debug.ShouldStop(32);
_temp = _startframe;Debug.locals.put("temp", _temp);Debug.locals.put("temp", _temp);
 BA.debugLineNum = 167;BA.debugLine="StartFrame = EndFrame";
Debug.ShouldStop(64);
_startframe = _endframe;Debug.locals.put("StartFrame", _startframe);
 BA.debugLineNum = 168;BA.debugLine="EndFrame = temp";
Debug.ShouldStop(128);
_endframe = _temp;Debug.locals.put("EndFrame", _endframe);
 if (true) break;
;
 BA.debugLineNum = 171;BA.debugLine="For i = StartFrame - 1 To EndFrame - 1 ' Conve";
Debug.ShouldStop(1024);

case 22:
//for
this.state = 33;
step10 = 1;
limit10 = RemoteObject.solve(new RemoteObject[] {_endframe,RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue();
_i = RemoteObject.solve(new RemoteObject[] {_startframe,RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue() ;
Debug.locals.put("i", _i);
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
Debug.locals.put("i", _i);
if (true) break;

case 24:
//C
this.state = 25;
 BA.debugLineNum = 172;BA.debugLine="If i >= 0 And i < frameTimes.Length Then";
Debug.ShouldStop(2048);
if (true) break;

case 25:
//if
this.state = 32;
if (RemoteObject.solveBoolean("g",RemoteObject.createImmutable(_i),BA.numberCast(double.class, 0)) && RemoteObject.solveBoolean("<",RemoteObject.createImmutable(_i),BA.numberCast(double.class, _frametimes.getField(true,"length")))) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
 BA.debugLineNum = 173;BA.debugLine="Dim frame As Bitmap = GetFrameAtTime(f";
Debug.ShouldStop(4096);
_frame = RemoteObject.createNew ("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper");
_frame = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getframeattime" /*RemoteObject*/ ,(Object)(_frametimes.getArrayElement(true,BA.numberCast(int.class, _i))));Debug.locals.put("frame", _frame);Debug.locals.put("frame", _frame);
 BA.debugLineNum = 174;BA.debugLine="If frame <> Null Then";
Debug.ShouldStop(8192);
if (true) break;

case 28:
//if
this.state = 31;
if (RemoteObject.solveBoolean("N",_frame)) { 
this.state = 30;
}if (true) break;

case 30:
//C
this.state = 31;
 BA.debugLineNum = 175;BA.debugLine="ImageView.Bitmap = frame";
Debug.ShouldStop(16384);
_imageview.runMethod(false,"setBitmap",(_frame.getObject()));
 if (true) break;

case 31:
//C
this.state = 32;
;
 BA.debugLineNum = 177;BA.debugLine="Sleep(FrameInterval)";
Debug.ShouldStop(65536);
parent.__c.runVoidMethod ("Sleep",__ref.getField(false, "ba"),anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "moviegifview", "displayframerange"),_frameinterval);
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
Debug.locals.put("i", _i);
;
 BA.debugLineNum = 180;BA.debugLine="End Sub";
Debug.ShouldStop(524288);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static void  _displayframerangewithcallback(RemoteObject __ref,RemoteObject _startframe,RemoteObject _endframe,RemoteObject _frameinterval,RemoteObject _callback,RemoteObject _eventname) throws Exception{
try {
		Debug.PushSubsStack("DisplayFrameRangeWithCallback (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,183);
if (RapidSub.canDelegate("displayframerangewithcallback")) { __ref.runUserSub(false, "moviegifview","displayframerangewithcallback", __ref, _startframe, _endframe, _frameinterval, _callback, _eventname); return;}
ResumableSub_DisplayFrameRangeWithCallback rsub = new ResumableSub_DisplayFrameRangeWithCallback(null,__ref,_startframe,_endframe,_frameinterval,_callback,_eventname);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_DisplayFrameRangeWithCallback extends BA.ResumableSub {
public ResumableSub_DisplayFrameRangeWithCallback(com.prosoft.gifView.moviegifview parent,RemoteObject __ref,RemoteObject _startframe,RemoteObject _endframe,RemoteObject _frameinterval,RemoteObject _callback,RemoteObject _eventname) {
this.parent = parent;
this.__ref = __ref;
this._startframe = _startframe;
this._endframe = _endframe;
this._frameinterval = _frameinterval;
this._callback = _callback;
this._eventname = _eventname;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
RemoteObject __ref;
com.prosoft.gifView.moviegifview parent;
RemoteObject _startframe;
RemoteObject _endframe;
RemoteObject _frameinterval;
RemoteObject _callback;
RemoteObject _eventname;
RemoteObject _frametimes = null;
RemoteObject _temp = RemoteObject.createImmutable(0);
int _i = 0;
RemoteObject _frame = RemoteObject.declareNull("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper");
int step10;
int limit10;

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("DisplayFrameRangeWithCallback (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,183);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
Debug.locals.put("_ref", __ref);
Debug.locals.put("StartFrame", _startframe);
Debug.locals.put("EndFrame", _endframe);
Debug.locals.put("FrameInterval", _frameinterval);
Debug.locals.put("Callback", _callback);
Debug.locals.put("EventName", _eventname);
 BA.debugLineNum = 184;BA.debugLine="Dim frameTimes() As Int = GetAllFrameTimes";
Debug.ShouldStop(8388608);
_frametimes = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getallframetimes" /*RemoteObject*/ );Debug.locals.put("frameTimes", _frametimes);Debug.locals.put("frameTimes", _frametimes);
 BA.debugLineNum = 185;BA.debugLine="If frameTimes.Length = 0 Then Return";
Debug.ShouldStop(16777216);
if (true) break;

case 1:
//if
this.state = 6;
if (RemoteObject.solveBoolean("=",_frametimes.getField(true,"length"),BA.numberCast(double.class, 0))) { 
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
 BA.debugLineNum = 188;BA.debugLine="If StartFrame < 1 Then StartFrame = 1";
Debug.ShouldStop(134217728);
if (true) break;

case 7:
//if
this.state = 12;
if (RemoteObject.solveBoolean("<",_startframe,BA.numberCast(double.class, 1))) { 
this.state = 9;
;}if (true) break;

case 9:
//C
this.state = 12;
_startframe = BA.numberCast(int.class, 1);Debug.locals.put("StartFrame", _startframe);
if (true) break;

case 12:
//C
this.state = 13;
;
 BA.debugLineNum = 189;BA.debugLine="If EndFrame > frameTimes.Length Then EndFrame";
Debug.ShouldStop(268435456);
if (true) break;

case 13:
//if
this.state = 18;
if (RemoteObject.solveBoolean(">",_endframe,BA.numberCast(double.class, _frametimes.getField(true,"length")))) { 
this.state = 15;
;}if (true) break;

case 15:
//C
this.state = 18;
_endframe = _frametimes.getField(true,"length");Debug.locals.put("EndFrame", _endframe);
if (true) break;

case 18:
//C
this.state = 19;
;
 BA.debugLineNum = 190;BA.debugLine="If StartFrame > EndFrame Then";
Debug.ShouldStop(536870912);
if (true) break;

case 19:
//if
this.state = 22;
if (RemoteObject.solveBoolean(">",_startframe,BA.numberCast(double.class, _endframe))) { 
this.state = 21;
}if (true) break;

case 21:
//C
this.state = 22;
 BA.debugLineNum = 191;BA.debugLine="Dim temp As Int = StartFrame";
Debug.ShouldStop(1073741824);
_temp = _startframe;Debug.locals.put("temp", _temp);Debug.locals.put("temp", _temp);
 BA.debugLineNum = 192;BA.debugLine="StartFrame = EndFrame";
Debug.ShouldStop(-2147483648);
_startframe = _endframe;Debug.locals.put("StartFrame", _startframe);
 BA.debugLineNum = 193;BA.debugLine="EndFrame = temp";
Debug.ShouldStop(1);
_endframe = _temp;Debug.locals.put("EndFrame", _endframe);
 if (true) break;
;
 BA.debugLineNum = 196;BA.debugLine="For i = StartFrame - 1 To EndFrame - 1";
Debug.ShouldStop(8);

case 22:
//for
this.state = 33;
step10 = 1;
limit10 = RemoteObject.solve(new RemoteObject[] {_endframe,RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue();
_i = RemoteObject.solve(new RemoteObject[] {_startframe,RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue() ;
Debug.locals.put("i", _i);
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
Debug.locals.put("i", _i);
if (true) break;

case 24:
//C
this.state = 25;
 BA.debugLineNum = 197;BA.debugLine="If i >= 0 And i < frameTimes.Length Then";
Debug.ShouldStop(16);
if (true) break;

case 25:
//if
this.state = 32;
if (RemoteObject.solveBoolean("g",RemoteObject.createImmutable(_i),BA.numberCast(double.class, 0)) && RemoteObject.solveBoolean("<",RemoteObject.createImmutable(_i),BA.numberCast(double.class, _frametimes.getField(true,"length")))) { 
this.state = 27;
}if (true) break;

case 27:
//C
this.state = 28;
 BA.debugLineNum = 198;BA.debugLine="Dim frame As Bitmap = GetFrameAtTime(f";
Debug.ShouldStop(32);
_frame = RemoteObject.createNew ("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper");
_frame = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getframeattime" /*RemoteObject*/ ,(Object)(_frametimes.getArrayElement(true,BA.numberCast(int.class, _i))));Debug.locals.put("frame", _frame);Debug.locals.put("frame", _frame);
 BA.debugLineNum = 199;BA.debugLine="If frame <> Null Then";
Debug.ShouldStop(64);
if (true) break;

case 28:
//if
this.state = 31;
if (RemoteObject.solveBoolean("N",_frame)) { 
this.state = 30;
}if (true) break;

case 30:
//C
this.state = 31;
 BA.debugLineNum = 201;BA.debugLine="CallSub3(Callback, EventName, fram";
Debug.ShouldStop(256);
parent.__c.runMethodAndSync(false,"CallSubNew3",__ref.getField(false, "ba"),(Object)(_callback),(Object)(_eventname),(Object)((_frame)),(Object)((RemoteObject.solve(new RemoteObject[] {RemoteObject.createImmutable(_i),RemoteObject.createImmutable(1)}, "+",1, 1))));
 if (true) break;

case 31:
//C
this.state = 32;
;
 BA.debugLineNum = 203;BA.debugLine="Sleep(FrameInterval)";
Debug.ShouldStop(1024);
parent.__c.runVoidMethod ("Sleep",__ref.getField(false, "ba"),anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "moviegifview", "displayframerangewithcallback"),_frameinterval);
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
Debug.locals.put("i", _i);
;
 BA.debugLineNum = 206;BA.debugLine="End Sub";
Debug.ShouldStop(8192);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static RemoteObject  _drawframeatpercentage(RemoteObject __ref,RemoteObject _percentage) throws Exception{
try {
		Debug.PushSubsStack("DrawFrameAtPercentage (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,90);
if (RapidSub.canDelegate("drawframeatpercentage")) { return __ref.runUserSub(false, "moviegifview","drawframeatpercentage", __ref, _percentage);}
RemoteObject _duration = RemoteObject.createImmutable(0);
RemoteObject _reltime = RemoteObject.createImmutable(0);
Debug.locals.put("Percentage", _percentage);
 BA.debugLineNum = 90;BA.debugLine="Public Sub DrawFrameAtPercentage(Percentage As Flo";
Debug.ShouldStop(33554432);
 BA.debugLineNum = 91;BA.debugLine="If Percentage < 0 Then Percentage = 0";
Debug.ShouldStop(67108864);
if (RemoteObject.solveBoolean("<",_percentage,BA.numberCast(double.class, 0))) { 
_percentage = BA.numberCast(float.class, 0);Debug.locals.put("Percentage", _percentage);};
 BA.debugLineNum = 92;BA.debugLine="If Percentage > 1 Then Percentage = 1";
Debug.ShouldStop(134217728);
if (RemoteObject.solveBoolean(">",_percentage,BA.numberCast(double.class, 1))) { 
_percentage = BA.numberCast(float.class, 1);Debug.locals.put("Percentage", _percentage);};
 BA.debugLineNum = 94;BA.debugLine="Dim duration As Int = GetDuration";
Debug.ShouldStop(536870912);
_duration = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ );Debug.locals.put("duration", _duration);Debug.locals.put("duration", _duration);
 BA.debugLineNum = 95;BA.debugLine="Dim relTime As Int = Percentage * duration";
Debug.ShouldStop(1073741824);
_reltime = BA.numberCast(int.class, RemoteObject.solve(new RemoteObject[] {_percentage,_duration}, "*",0, 0));Debug.locals.put("relTime", _reltime);Debug.locals.put("relTime", _reltime);
 BA.debugLineNum = 96;BA.debugLine="DrawFrameAtTime(relTime)";
Debug.ShouldStop(-2147483648);
__ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_drawframeattime" /*RemoteObject*/ ,(Object)(_reltime));
 BA.debugLineNum = 97;BA.debugLine="End Sub";
Debug.ShouldStop(1);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _drawframeattime(RemoteObject __ref,RemoteObject _reltime) throws Exception{
try {
		Debug.PushSubsStack("DrawFrameAtTime (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,79);
if (RapidSub.canDelegate("drawframeattime")) { return __ref.runUserSub(false, "moviegifview","drawframeattime", __ref, _reltime);}
RemoteObject _movie = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
Debug.locals.put("RelTime", _reltime);
 BA.debugLineNum = 79;BA.debugLine="Public Sub DrawFrameAtTime(RelTime As Int)";
Debug.ShouldStop(16384);
 BA.debugLineNum = 80;BA.debugLine="Dim movie As JavaObject = GetMovie";
Debug.ShouldStop(32768);
_movie = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_movie = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getmovie" /*RemoteObject*/ );Debug.locals.put("movie", _movie);Debug.locals.put("movie", _movie);
 BA.debugLineNum = 81;BA.debugLine="If movie.IsInitialized Then";
Debug.ShouldStop(65536);
if (_movie.runMethod(true,"IsInitialized").<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 82;BA.debugLine="movie.RunMethod(\"setTime\", Array(RelTime))";
Debug.ShouldStop(131072);
_movie.runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("setTime")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(_reltime)})));
 BA.debugLineNum = 85;BA.debugLine="mGifView.RunMethod(\"invalidate\", Null) ' Force r";
Debug.ShouldStop(1048576);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("invalidate")),(Object)((moviegifview.__c.getField(false,"Null"))));
 };
 BA.debugLineNum = 87;BA.debugLine="End Sub";
Debug.ShouldStop(4194304);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getallframetimes(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetAllFrameTimes (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,150);
if (RapidSub.canDelegate("getallframetimes")) { return __ref.runUserSub(false, "moviegifview","getallframetimes", __ref);}
RemoteObject _times = null;
 BA.debugLineNum = 150;BA.debugLine="Public Sub GetAllFrameTimes As Int()";
Debug.ShouldStop(2097152);
 BA.debugLineNum = 151;BA.debugLine="Dim times() As Int = mGifView.RunMethod(\"_getAllF";
Debug.ShouldStop(4194304);
_times = (__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"RunMethod",(Object)(BA.ObjectToString("_getAllFrameTimes")),(Object)((moviegifview.__c.getField(false,"Null")))));Debug.locals.put("times", _times);Debug.locals.put("times", _times);
 BA.debugLineNum = 152;BA.debugLine="Return times";
Debug.ShouldStop(8388608);
if (true) return _times;
 BA.debugLineNum = 153;BA.debugLine="End Sub";
Debug.ShouldStop(16777216);
return RemoteObject.createImmutable(null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getcurrentframe(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("getCurrentFrame (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,115);
if (RapidSub.canDelegate("getcurrentframe")) { return __ref.runUserSub(false, "moviegifview","getcurrentframe", __ref);}
RemoteObject _currtime = RemoteObject.createImmutable(0);
 BA.debugLineNum = 115;BA.debugLine="Public Sub getCurrentFrame As Int";
Debug.ShouldStop(262144);
 BA.debugLineNum = 116;BA.debugLine="Dim currTime As Int = GetCurrentTime";
Debug.ShouldStop(524288);
_currtime = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getcurrenttime" /*RemoteObject*/ );Debug.locals.put("currTime", _currtime);Debug.locals.put("currTime", _currtime);
 BA.debugLineNum = 117;BA.debugLine="Return (currTime / GetDuration ) * GetFrameCount";
Debug.ShouldStop(1048576);
if (true) return BA.numberCast(int.class, RemoteObject.solve(new RemoteObject[] {(RemoteObject.solve(new RemoteObject[] {_currtime,__ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ )}, "/",0, 0)),__ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getframecount" /*RemoteObject*/ )}, "*",0, 0));
 BA.debugLineNum = 119;BA.debugLine="End Sub";
Debug.ShouldStop(4194304);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getcurrentframeasbitmap(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetCurrentFrameAsBitmap (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,126);
if (RapidSub.canDelegate("getcurrentframeasbitmap")) { return __ref.runUserSub(false, "moviegifview","getcurrentframeasbitmap", __ref);}
RemoteObject _bmp = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
 BA.debugLineNum = 126;BA.debugLine="Public Sub GetCurrentFrameAsBitmap As Bitmap";
Debug.ShouldStop(536870912);
 BA.debugLineNum = 127;BA.debugLine="Dim bmp As JavaObject = mGifView.RunMethod(\"_getC";
Debug.ShouldStop(1073741824);
_bmp = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_bmp = RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4j.object.JavaObject"), __ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"RunMethod",(Object)(BA.ObjectToString("_getCurrentFrame")),(Object)((moviegifview.__c.getField(false,"Null")))));Debug.locals.put("bmp", _bmp);Debug.locals.put("bmp", _bmp);
 BA.debugLineNum = 128;BA.debugLine="If bmp <> Null And bmp.IsInitialized Then";
Debug.ShouldStop(-2147483648);
if (RemoteObject.solveBoolean("N",_bmp) && RemoteObject.solveBoolean(".",_bmp.runMethod(true,"IsInitialized"))) { 
 BA.debugLineNum = 130;BA.debugLine="Return bmp";
Debug.ShouldStop(2);
if (true) return RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper"), _bmp.getObject());
 }else {
 BA.debugLineNum = 132;BA.debugLine="Return Null";
Debug.ShouldStop(8);
if (true) return RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper"), moviegifview.__c.getField(false,"Null"));
 };
 BA.debugLineNum = 134;BA.debugLine="End Sub";
Debug.ShouldStop(32);
return RemoteObject.createImmutable(null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getcurrenttime(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetCurrentTime (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,100);
if (RapidSub.canDelegate("getcurrenttime")) { return __ref.runUserSub(false, "moviegifview","getcurrenttime", __ref);}
RemoteObject _systemclock = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
RemoteObject _now = RemoteObject.createImmutable(0L);
RemoteObject _moviestart = RemoteObject.createImmutable(0L);
RemoteObject _dur = RemoteObject.createImmutable(0);
 BA.debugLineNum = 100;BA.debugLine="Public Sub GetCurrentTime As Int";
Debug.ShouldStop(8);
 BA.debugLineNum = 101;BA.debugLine="If IsPlaying Then";
Debug.ShouldStop(16);
if (__ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_isplaying" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 103;BA.debugLine="Dim systemClock As JavaObject";
Debug.ShouldStop(64);
_systemclock = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");Debug.locals.put("systemClock", _systemclock);
 BA.debugLineNum = 104;BA.debugLine="systemClock.InitializeStatic(\"android.os.SystemC";
Debug.ShouldStop(128);
_systemclock.runVoidMethod ("InitializeStatic",(Object)(RemoteObject.createImmutable("android.os.SystemClock")));
 BA.debugLineNum = 105;BA.debugLine="Dim now As Long = systemClock.RunMethod(\"uptimeM";
Debug.ShouldStop(256);
_now = BA.numberCast(long.class, _systemclock.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("uptimeMillis")),(Object)((moviegifview.__c.getField(false,"Null")))));Debug.locals.put("now", _now);Debug.locals.put("now", _now);
 BA.debugLineNum = 107;BA.debugLine="Dim movieStart As Long = mGifView.GetField(\"movi";
Debug.ShouldStop(1024);
_moviestart = BA.numberCast(long.class, __ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"GetField",(Object)(RemoteObject.createImmutable("movieStart"))));Debug.locals.put("movieStart", _moviestart);Debug.locals.put("movieStart", _moviestart);
 BA.debugLineNum = 108;BA.debugLine="Dim dur As Int = GetDuration";
Debug.ShouldStop(2048);
_dur = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getduration" /*RemoteObject*/ );Debug.locals.put("dur", _dur);Debug.locals.put("dur", _dur);
 BA.debugLineNum = 109;BA.debugLine="If dur = 0 Then dur = 1000 ' Avoid division by z";
Debug.ShouldStop(4096);
if (RemoteObject.solveBoolean("=",_dur,BA.numberCast(double.class, 0))) { 
_dur = BA.numberCast(int.class, 1000);Debug.locals.put("dur", _dur);};
 BA.debugLineNum = 110;BA.debugLine="Return (now - movieStart) Mod dur";
Debug.ShouldStop(8192);
if (true) return BA.numberCast(int.class, RemoteObject.solve(new RemoteObject[] {(RemoteObject.solve(new RemoteObject[] {_now,_moviestart}, "-",1, 2)),_dur}, "%",0, 2));
 }else {
 BA.debugLineNum = 112;BA.debugLine="Return 0";
Debug.ShouldStop(32768);
if (true) return BA.numberCast(int.class, 0);
 };
 BA.debugLineNum = 114;BA.debugLine="End Sub";
Debug.ShouldStop(131072);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getduration(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetDuration (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,59);
if (RapidSub.canDelegate("getduration")) { return __ref.runUserSub(false, "moviegifview","getduration", __ref);}
RemoteObject _movie = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
RemoteObject _duration = RemoteObject.createImmutable(0);
 BA.debugLineNum = 59;BA.debugLine="Public Sub GetDuration As Int";
Debug.ShouldStop(67108864);
 BA.debugLineNum = 60;BA.debugLine="Dim movie As JavaObject = GetMovie";
Debug.ShouldStop(134217728);
_movie = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_movie = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getmovie" /*RemoteObject*/ );Debug.locals.put("movie", _movie);Debug.locals.put("movie", _movie);
 BA.debugLineNum = 61;BA.debugLine="If movie.IsInitialized Then";
Debug.ShouldStop(268435456);
if (_movie.runMethod(true,"IsInitialized").<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 62;BA.debugLine="Dim duration As Int = movie.RunMethod(\"duration\"";
Debug.ShouldStop(536870912);
_duration = BA.numberCast(int.class, _movie.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("duration")),(Object)((moviegifview.__c.getField(false,"Null")))));Debug.locals.put("duration", _duration);Debug.locals.put("duration", _duration);
 BA.debugLineNum = 63;BA.debugLine="If duration = 0 Then duration = 1000 ' Default i";
Debug.ShouldStop(1073741824);
if (RemoteObject.solveBoolean("=",_duration,BA.numberCast(double.class, 0))) { 
_duration = BA.numberCast(int.class, 1000);Debug.locals.put("duration", _duration);};
 BA.debugLineNum = 64;BA.debugLine="Return duration";
Debug.ShouldStop(-2147483648);
if (true) return _duration;
 }else {
 BA.debugLineNum = 66;BA.debugLine="Return 0";
Debug.ShouldStop(2);
if (true) return BA.numberCast(int.class, 0);
 };
 BA.debugLineNum = 68;BA.debugLine="End Sub";
Debug.ShouldStop(8);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getframeattime(RemoteObject __ref,RemoteObject _reltime) throws Exception{
try {
		Debug.PushSubsStack("GetFrameAtTime (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,136);
if (RapidSub.canDelegate("getframeattime")) { return __ref.runUserSub(false, "moviegifview","getframeattime", __ref, _reltime);}
RemoteObject _bmp = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
Debug.locals.put("RelTime", _reltime);
 BA.debugLineNum = 136;BA.debugLine="Public Sub GetFrameAtTime(RelTime As Int) As Bitma";
Debug.ShouldStop(128);
 BA.debugLineNum = 137;BA.debugLine="Dim bmp As JavaObject = mGifView.RunMethod(\"_getF";
Debug.ShouldStop(256);
_bmp = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_bmp = RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4j.object.JavaObject"), __ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"RunMethod",(Object)(BA.ObjectToString("_getFrameAtTime")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(_reltime)}))));Debug.locals.put("bmp", _bmp);Debug.locals.put("bmp", _bmp);
 BA.debugLineNum = 138;BA.debugLine="If bmp <> Null And bmp.IsInitialized Then";
Debug.ShouldStop(512);
if (RemoteObject.solveBoolean("N",_bmp) && RemoteObject.solveBoolean(".",_bmp.runMethod(true,"IsInitialized"))) { 
 BA.debugLineNum = 139;BA.debugLine="Return bmp";
Debug.ShouldStop(1024);
if (true) return RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper"), _bmp.getObject());
 }else {
 BA.debugLineNum = 141;BA.debugLine="Return Null";
Debug.ShouldStop(4096);
if (true) return RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper"), moviegifview.__c.getField(false,"Null"));
 };
 BA.debugLineNum = 143;BA.debugLine="End Sub";
Debug.ShouldStop(16384);
return RemoteObject.createImmutable(null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getframecount(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetFrameCount (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,145);
if (RapidSub.canDelegate("getframecount")) { return __ref.runUserSub(false, "moviegifview","getframecount", __ref);}
 BA.debugLineNum = 145;BA.debugLine="Public Sub GetFrameCount As Int";
Debug.ShouldStop(65536);
 BA.debugLineNum = 146;BA.debugLine="Return mGifView.RunMethod(\"_getFrameCount\", Null)";
Debug.ShouldStop(131072);
if (true) return BA.numberCast(int.class, __ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"RunMethod",(Object)(BA.ObjectToString("_getFrameCount")),(Object)((moviegifview.__c.getField(false,"Null")))));
 BA.debugLineNum = 147;BA.debugLine="End Sub";
Debug.ShouldStop(262144);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getheight(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetHeight (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,49);
if (RapidSub.canDelegate("getheight")) { return __ref.runUserSub(false, "moviegifview","getheight", __ref);}
RemoteObject _movie = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
 BA.debugLineNum = 49;BA.debugLine="Public Sub GetHeight As Int";
Debug.ShouldStop(65536);
 BA.debugLineNum = 50;BA.debugLine="Dim movie As JavaObject = GetMovie";
Debug.ShouldStop(131072);
_movie = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_movie = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getmovie" /*RemoteObject*/ );Debug.locals.put("movie", _movie);Debug.locals.put("movie", _movie);
 BA.debugLineNum = 51;BA.debugLine="If movie.IsInitialized Then";
Debug.ShouldStop(262144);
if (_movie.runMethod(true,"IsInitialized").<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 52;BA.debugLine="Return movie.RunMethod(\"height\", Null)";
Debug.ShouldStop(524288);
if (true) return BA.numberCast(int.class, _movie.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("height")),(Object)((moviegifview.__c.getField(false,"Null")))));
 }else {
 BA.debugLineNum = 54;BA.debugLine="Return 0";
Debug.ShouldStop(2097152);
if (true) return BA.numberCast(int.class, 0);
 };
 BA.debugLineNum = 56;BA.debugLine="End Sub";
Debug.ShouldStop(8388608);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getmovie(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetMovie (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,34);
if (RapidSub.canDelegate("getmovie")) { return __ref.runUserSub(false, "moviegifview","getmovie", __ref);}
 BA.debugLineNum = 34;BA.debugLine="Public Sub GetMovie As JavaObject";
Debug.ShouldStop(2);
 BA.debugLineNum = 35;BA.debugLine="Return mGifView.GetField(\"movie\")";
Debug.ShouldStop(4);
if (true) return RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4j.object.JavaObject"), __ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"GetField",(Object)(RemoteObject.createImmutable("movie"))));
 BA.debugLineNum = 36;BA.debugLine="End Sub";
Debug.ShouldStop(8);
return RemoteObject.createImmutable(null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getview(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("getView (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,21);
if (RapidSub.canDelegate("getview")) { return __ref.runUserSub(false, "moviegifview","getview", __ref);}
 BA.debugLineNum = 21;BA.debugLine="Public Sub getView As JavaObject";
Debug.ShouldStop(1048576);
 BA.debugLineNum = 22;BA.debugLine="Return mGifView";
Debug.ShouldStop(2097152);
if (true) return __ref.getField(false,"_mgifview" /*RemoteObject*/ );
 BA.debugLineNum = 23;BA.debugLine="End Sub";
Debug.ShouldStop(4194304);
return RemoteObject.createImmutable(null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _getwidth(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("GetWidth (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,39);
if (RapidSub.canDelegate("getwidth")) { return __ref.runUserSub(false, "moviegifview","getwidth", __ref);}
RemoteObject _movie = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
 BA.debugLineNum = 39;BA.debugLine="Public Sub GetWidth As Int";
Debug.ShouldStop(64);
 BA.debugLineNum = 40;BA.debugLine="Dim movie As JavaObject = GetMovie";
Debug.ShouldStop(128);
_movie = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");
_movie = __ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_getmovie" /*RemoteObject*/ );Debug.locals.put("movie", _movie);Debug.locals.put("movie", _movie);
 BA.debugLineNum = 41;BA.debugLine="If movie.IsInitialized Then";
Debug.ShouldStop(256);
if (_movie.runMethod(true,"IsInitialized").<Boolean>get().booleanValue()) { 
 BA.debugLineNum = 42;BA.debugLine="Return movie.RunMethod(\"width\", Null)";
Debug.ShouldStop(512);
if (true) return BA.numberCast(int.class, _movie.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("width")),(Object)((moviegifview.__c.getField(false,"Null")))));
 }else {
 BA.debugLineNum = 44;BA.debugLine="Return 0";
Debug.ShouldStop(2048);
if (true) return BA.numberCast(int.class, 0);
 };
 BA.debugLineNum = 46;BA.debugLine="End Sub";
Debug.ShouldStop(8192);
return RemoteObject.createImmutable(0);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _initialize(RemoteObject __ref,RemoteObject _ba,RemoteObject _parent) throws Exception{
try {
		Debug.PushSubsStack("Initialize (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,9);
if (RapidSub.canDelegate("initialize")) { return __ref.runUserSub(false, "moviegifview","initialize", __ref, _ba, _parent);}
__ref.runVoidMethodAndSync("innerInitializeHelper", _ba);
RemoteObject _jo = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
Debug.locals.put("ba", _ba);
Debug.locals.put("Parent", _parent);
 BA.debugLineNum = 9;BA.debugLine="Public Sub Initialize(Parent As Panel)";
Debug.ShouldStop(256);
 BA.debugLineNum = 10;BA.debugLine="mParent = Parent";
Debug.ShouldStop(512);
__ref.setField ("_mparent" /*RemoteObject*/ ,_parent);
 BA.debugLineNum = 11;BA.debugLine="Dim jo As JavaObject";
Debug.ShouldStop(1024);
_jo = RemoteObject.createNew ("anywheresoftware.b4j.object.JavaObject");Debug.locals.put("jo", _jo);
 BA.debugLineNum = 12;BA.debugLine="jo.InitializeContext";
Debug.ShouldStop(2048);
_jo.runVoidMethod ("InitializeContext",__ref.getField(false, "ba"));
 BA.debugLineNum = 13;BA.debugLine="mGifView = jo.RunMethod(\"_createGifView\", Array(m";
Debug.ShouldStop(4096);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).setObject (_jo.runMethod(false,"RunMethod",(Object)(BA.ObjectToString("_createGifView")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(__ref.getField(false,"_mparent" /*RemoteObject*/ ).getObject())}))));
 BA.debugLineNum = 14;BA.debugLine="End Sub";
Debug.ShouldStop(8192);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _isplaying(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("IsPlaying (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,71);
if (RapidSub.canDelegate("isplaying")) { return __ref.runUserSub(false, "moviegifview","isplaying", __ref);}
 BA.debugLineNum = 71;BA.debugLine="Public Sub IsPlaying As Boolean";
Debug.ShouldStop(64);
 BA.debugLineNum = 72;BA.debugLine="Return mGifView.GetField(\"isPlaying\")";
Debug.ShouldStop(128);
if (true) return BA.ObjectToBoolean(__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runMethod(false,"GetField",(Object)(RemoteObject.createImmutable("isPlaying"))));
 BA.debugLineNum = 73;BA.debugLine="End Sub";
Debug.ShouldStop(256);
return RemoteObject.createImmutable(false);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _loadfromassets(RemoteObject __ref,RemoteObject _filename) throws Exception{
try {
		Debug.PushSubsStack("LoadFromAssets (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,16);
if (RapidSub.canDelegate("loadfromassets")) { return __ref.runUserSub(false, "moviegifview","loadfromassets", __ref, _filename);}
RemoteObject _inputstream = RemoteObject.declareNull("anywheresoftware.b4a.objects.streams.File.InputStreamWrapper");
Debug.locals.put("FileName", _filename);
 BA.debugLineNum = 16;BA.debugLine="Public Sub LoadFromAssets(FileName As String)";
Debug.ShouldStop(32768);
 BA.debugLineNum = 17;BA.debugLine="Dim inputStream As InputStream = File.OpenInput(F";
Debug.ShouldStop(65536);
_inputstream = RemoteObject.createNew ("anywheresoftware.b4a.objects.streams.File.InputStreamWrapper");
_inputstream = moviegifview.__c.getField(false,"File").runMethod(false,"OpenInput",(Object)(moviegifview.__c.getField(false,"File").runMethod(true,"getDirAssets")),(Object)(_filename));Debug.locals.put("inputStream", _inputstream);Debug.locals.put("inputStream", _inputstream);
 BA.debugLineNum = 18;BA.debugLine="mGifView.RunMethod(\"_loadGif\", Array(inputStream)";
Debug.ShouldStop(131072);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_loadGif")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(_inputstream.getObject())})));
 BA.debugLineNum = 19;BA.debugLine="Play";
Debug.ShouldStop(262144);
__ref.runClassMethod (com.prosoft.gifView.moviegifview.class, "_play" /*RemoteObject*/ );
 BA.debugLineNum = 20;BA.debugLine="End Sub";
Debug.ShouldStop(524288);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _pause(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("Pause (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,28);
if (RapidSub.canDelegate("pause")) { return __ref.runUserSub(false, "moviegifview","pause", __ref);}
 BA.debugLineNum = 28;BA.debugLine="Public Sub Pause()";
Debug.ShouldStop(134217728);
 BA.debugLineNum = 29;BA.debugLine="mGifView.RunMethod(\"_pause\", Null)";
Debug.ShouldStop(268435456);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_pause")),(Object)((moviegifview.__c.getField(false,"Null"))));
 BA.debugLineNum = 30;BA.debugLine="End Sub";
Debug.ShouldStop(536870912);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _play(RemoteObject __ref) throws Exception{
try {
		Debug.PushSubsStack("Play (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,24);
if (RapidSub.canDelegate("play")) { return __ref.runUserSub(false, "moviegifview","play", __ref);}
 BA.debugLineNum = 24;BA.debugLine="Public Sub Play()";
Debug.ShouldStop(8388608);
 BA.debugLineNum = 25;BA.debugLine="mGifView.RunMethod(\"_play\", Null)";
Debug.ShouldStop(16777216);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_play")),(Object)((moviegifview.__c.getField(false,"Null"))));
 BA.debugLineNum = 26;BA.debugLine="End Sub";
Debug.ShouldStop(33554432);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _seekto(RemoteObject __ref,RemoteObject _reltime) throws Exception{
try {
		Debug.PushSubsStack("SeekTo (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,121);
if (RapidSub.canDelegate("seekto")) { return __ref.runUserSub(false, "moviegifview","seekto", __ref, _reltime);}
Debug.locals.put("RelTime", _reltime);
 BA.debugLineNum = 121;BA.debugLine="Public Sub SeekTo(RelTime As Int)";
Debug.ShouldStop(16777216);
 BA.debugLineNum = 122;BA.debugLine="mGifView.RunMethod(\"_seekTo\", Array(RelTime))";
Debug.ShouldStop(33554432);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_seekTo")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(_reltime)})));
 BA.debugLineNum = 123;BA.debugLine="End Sub";
Debug.ShouldStop(67108864);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _setmoviestarttime(RemoteObject __ref,RemoteObject _starttime) throws Exception{
try {
		Debug.PushSubsStack("SetMovieStartTime (moviegifview) ","moviegifview",2,__ref.getField(false, "ba"),__ref,75);
if (RapidSub.canDelegate("setmoviestarttime")) { return __ref.runUserSub(false, "moviegifview","setmoviestarttime", __ref, _starttime);}
Debug.locals.put("StartTime", _starttime);
 BA.debugLineNum = 75;BA.debugLine="Public Sub SetMovieStartTime(StartTime As Long)";
Debug.ShouldStop(1024);
 BA.debugLineNum = 76;BA.debugLine="mGifView.RunMethod(\"_setMovieStartTime\", Array(St";
Debug.ShouldStop(2048);
__ref.getField(false,"_mgifview" /*RemoteObject*/ ).runVoidMethod ("RunMethod",(Object)(BA.ObjectToString("_setMovieStartTime")),(Object)(RemoteObject.createNewArray("Object",new int[] {1},new Object[] {(_starttime)})));
 BA.debugLineNum = 77;BA.debugLine="End Sub";
Debug.ShouldStop(4096);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}