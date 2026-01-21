package com.pw.m6;

import com.microsoft.playwright.junit.UsePlaywright;
import org.example.TestScriptBase;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.nio.file.Paths;

import static org.example.Constants.LOANS_WEB;

public class Uploads extends TestScriptBase {

    @Test
    void uploadTry(){
        page.navigate(LOANS_WEB);
        page.locator("input[type='file']").setInputFiles(Paths.get("state.json"));
//        page.locator("input[type='file']").setInputFiles(new Path[] {Paths.get("state.json"), Paths.get("chromium.png")});
        page.locator("input[type='file']").setInputFiles(new Path[0]); //remove selected files
    }
}
