package com.example.microphone_zakurin.datas.records;

import android.media.MediaRecorder;
import android.util.Log;

import java.io.File;

public class RecordHelper {
    public MediaRecorder MediaRecorder;
    public Boolean isPause = false;
    public void ResumeRecord(){
        if(MediaRecorder != null){
            MediaRecorder.resume();
            isPause = false;
        }
    }
    public void StopRecord(){
        if (MediaRecorder != null){
            MediaRecorder.release();
            MediaRecorder = null;
        }
    }
    public void PauseRecord(){
        if (MediaRecorder != null){
            MediaRecorder.pause();
            isPause = true;
        }
    }
    public void StartRecord(String pathFile){
        try {
            File OutFile = new File(pathFile);
            if (OutFile.exists()) OutFile.delete();
            MediaRecorder = new MediaRecorder();
            MediaRecorder.setAudioSource(android.media.MediaRecorder.AudioSource.MIC);
            MediaRecorder.setOutputFormat(android.media.MediaRecorder.OutputFormat.THREE_GPP);
            MediaRecorder.setAudioEncoder(android.media.MediaRecorder.AudioEncoder.AMR_NB);
            MediaRecorder.setOutputFile(pathFile);
            MediaRecorder.prepare();
            MediaRecorder.start();
        } catch (Exception exp){
            Log.e("REXORD", exp.getMessage());
        }
    }
}
