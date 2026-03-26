B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=Class
Version=13.4
@EndOfDesignText@
'Class module: GifView

Sub Class_Globals
	Private mGifView As JavaObject
	Private mParent As Panel
	
End Sub

Public Sub Initialize(Parent As Panel)
	mParent = Parent
	Dim jo As JavaObject
	jo.InitializeContext
	mGifView = jo.RunMethod("_createGifView", Array(mParent))
End Sub

Public Sub LoadFromAssets(FileName As String)
	Dim inputStream As InputStream = File.OpenInput(File.DirAssets, FileName)
	mGifView.RunMethod("_loadGif", Array(inputStream))
	Play
End Sub
Public Sub getView As JavaObject
	Return mGifView
End Sub
Public Sub Play()
	mGifView.RunMethod("_play", Null)
End Sub

Public Sub Pause()
	mGifView.RunMethod("_pause", Null)
End Sub


' Get the underlying Movie object (for advanced operations)
Public Sub GetMovie As JavaObject
	Return mGifView.GetField("movie")
End Sub

' Get GIF width in pixels
Public Sub GetWidth As Int
	Dim movie As JavaObject = GetMovie
	If movie.IsInitialized Then
		Return movie.RunMethod("width", Null)
	Else
		Return 0
	End If
End Sub

' Get GIF height in pixels
Public Sub GetHeight As Int
	Dim movie As JavaObject = GetMovie
	If movie.IsInitialized Then
		Return movie.RunMethod("height", Null)
	Else
		Return 0
	End If
End Sub

' Get total duration in milliseconds
Public Sub GetDuration As Int
	Dim movie As JavaObject = GetMovie
	If movie.IsInitialized Then
		Dim duration As Int = movie.RunMethod("duration", Null)
		If duration = 0 Then duration = 1000 ' Default if no duration
		Return duration
	Else
		Return 0
	End If
End Sub

' Check if GIF is currently playing
Public Sub IsPlaying As Boolean
	Return mGifView.GetField("isPlaying")
End Sub
' Set the movie start time to allow playback from specific position
Public Sub SetMovieStartTime(StartTime As Long)
	mGifView.RunMethod("_setMovieStartTime", Array(StartTime))
End Sub
' Draw a specific frame at the given time (in milliseconds)
Public Sub DrawFrameAtTime(RelTime As Int)
	Dim movie As JavaObject = GetMovie
	If movie.IsInitialized Then
		movie.RunMethod("setTime", Array(RelTime))
		'Or (by Me)
		'mGifView.SetField("movieStart", RelTime)
		mGifView.RunMethod("invalidate", Null) ' Force redraw
	End If
End Sub

' Draw a specific frame by percentage (0.0 to 1.0)
Public Sub DrawFrameAtPercentage(Percentage As Float)
	If Percentage < 0 Then Percentage = 0
	If Percentage > 1 Then Percentage = 1
	
	Dim duration As Int = GetDuration
	Dim relTime As Int = Percentage * duration
	DrawFrameAtTime(relTime)
End Sub

' Get current playback time (relative time in milliseconds)
Public Sub GetCurrentTime As Int
	If IsPlaying Then
		' Use SystemClock.uptimeMillis() directly
		Dim systemClock As JavaObject
		systemClock.InitializeStatic("android.os.SystemClock")
		Dim now As Long = systemClock.RunMethod("uptimeMillis", Null)
		
		Dim movieStart As Long = mGifView.GetField("movieStart")
		Dim dur As Int = GetDuration
		If dur = 0 Then dur = 1000 ' Avoid division by zero
		Return (now - movieStart) Mod dur
	Else
		Return 0
	End If
End Sub
Public Sub getCurrentFrame As Int
	Dim currTime As Int = GetCurrentTime
	Return (currTime / GetDuration ) * GetFrameCount
	
End Sub
' Seek to specific time (in milliseconds)
Public Sub SeekTo(RelTime As Int)
	mGifView.RunMethod("_seekTo", Array(RelTime))
End Sub

' Get the current frame as a Bitmap
Public Sub GetCurrentFrameAsBitmap As Bitmap
	Dim bmp As JavaObject = mGifView.RunMethod("_getCurrentFrame", Null)
	If bmp <> Null And bmp.IsInitialized Then

		Return bmp
	Else
		Return Null
	End If
End Sub
' Get a frame at specific time (in milliseconds)
Public Sub GetFrameAtTime(RelTime As Int) As Bitmap
	Dim bmp As JavaObject = mGifView.RunMethod("_getFrameAtTime", Array(RelTime))
	If bmp <> Null And bmp.IsInitialized Then
		Return bmp
	Else
		Return Null
	End If
End Sub
' Get estimated frame count
Public Sub GetFrameCount As Int
	Return mGifView.RunMethod("_getFrameCount", Null)
End Sub

' Get all frame times in milliseconds
Public Sub GetAllFrameTimes As Int()
	Dim times() As Int = mGifView.RunMethod("_getAllFrameTimes", Null)
	Return times
End Sub
' Get estimated frame count


' Display sequential frames in an ImageView
Public Sub DisplayFrameRange(StartFrame As Int, EndFrame As Int, ImageView As ImageView, FrameInterval As Int)
    Dim frameTimes() As Int = GetAllFrameTimes
    If frameTimes.Length = 0 Then Return
    
    ' Validate frame range
    If StartFrame < 1 Then StartFrame = 1
    If EndFrame > frameTimes.Length Then EndFrame = frameTimes.Length
    If StartFrame > EndFrame Then
        Dim temp As Int = StartFrame
        StartFrame = EndFrame
        EndFrame = temp
    End If
    
    For i = StartFrame - 1 To EndFrame - 1 ' Convert to 0-based index
        If i >= 0 And i < frameTimes.Length Then
            Dim frame As Bitmap = GetFrameAtTime(frameTimes(i))
            If frame <> Null Then
                ImageView.Bitmap = frame
            End If
            Sleep(FrameInterval)
        End If
    Next
End Sub

' Display frames with callback for more control
Public Sub DisplayFrameRangeWithCallback(StartFrame As Int, EndFrame As Int, FrameInterval As Int, Callback As Object, EventName As String)
    Dim frameTimes() As Int = GetAllFrameTimes
    If frameTimes.Length = 0 Then Return
    
    ' Validate frame range
    If StartFrame < 1 Then StartFrame = 1
    If EndFrame > frameTimes.Length Then EndFrame = frameTimes.Length
    If StartFrame > EndFrame Then
        Dim temp As Int = StartFrame
        StartFrame = EndFrame
        EndFrame = temp
    End If
    
    For i = StartFrame - 1 To EndFrame - 1
        If i >= 0 And i < frameTimes.Length Then
            Dim frame As Bitmap = GetFrameAtTime(frameTimes(i))
            If frame <> Null Then
                ' Use callback to handle the frame display
                CallSub3(Callback, EventName, frame, i + 1) ' Pass frame number (1-based)
            End If
			Sleep(FrameInterval)
		End If
	Next
End Sub

#if Extra_Functions
Sub GifView_Stop
    
    If B4XGifView1.GifDrawable.IsInitialized=True Then
         B4XGifView1.GifDrawable.RunMethod("stop",Null)
    End If
    
End Sub

Sub GifView_CurrentDuration As Int
    
    If B4XGifView1.GifDrawable.IsInitialized=True Then
        Return B4XGifView1.GifDrawable.RunMethod("getCurrentPosition",Null)
    Else
        Return Null   
    End If
    
End Sub

Sub GifView_GetDuration As Int
    
    If B4XGifView1.GifDrawable.IsInitialized=True Then
        Return B4XGifView1.GifDrawable.RunMethod("getDuration",Null)
    Else
        Return Null
    End If
    
End Sub

Sub GifView_IsRunnig As Boolean
    
    If B4XGifView1.GifDrawable.IsInitialized=True Then
        Return B4XGifView1.GifDrawable.RunMethod("isRunning",Null)
    Else
        Return Null
    End If
    
End Sub
#End If