
package com.prosoft.gifView;

import anywheresoftware.b4a.pc.PCBA;
import anywheresoftware.b4a.pc.RemoteObject;

public class moviegifview {
    public static RemoteObject myClass;
	public moviegifview() {
	}
    public static PCBA staticBA = new PCBA(null, moviegifview.class);

public static RemoteObject __c = RemoteObject.declareNull("anywheresoftware.b4a.keywords.Common");
public static RemoteObject _mgifview = RemoteObject.declareNull("anywheresoftware.b4j.object.JavaObject");
public static RemoteObject _mparent = RemoteObject.declareNull("anywheresoftware.b4a.objects.PanelWrapper");
public static com.prosoft.gifView.main _main = null;
public static com.prosoft.gifView.starter _starter = null;
public static Object[] GetGlobals(RemoteObject _ref) throws Exception {
		return new Object[] {"mGifView",_ref.getField(false, "_mgifview"),"mParent",_ref.getField(false, "_mparent")};
}
}