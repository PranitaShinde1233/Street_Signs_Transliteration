package com.example.streettranslitbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import java.io.File;

@RestController
@RequestMapping("/api/transliteration")
public class TransliterationController {

    @CrossOrigin(origins = "*") // temporary for dev
    @PostMapping("/processImage")
    public ResponseEntity<String> processImage(@RequestParam("file") MultipartFile file) {
        try {
            // Save file temporarily
            File convFile = new File(System.getProperty("java.io.tmpdir") + "/" + file.getOriginalFilename());
            file.transferTo(convFile);

            // OCR using Tesseract
            ITesseract tesseract = new Tesseract();
            tesseract.setDatapath("C:\\tessdata_best"); // path where your .traineddata files are
            tesseract.setLanguage("eng"); // or "hin" for Hindi

            String extractedText = tesseract.doOCR(convFile);
            System.out.println("Extracted Text: " + extractedText);

            // TODO: Transliteration logic (convert Hindi text to English phonetic)
            String transliteratedText = extractedText; // placeholder

            return ResponseEntity.ok(transliteratedText);

        } catch (TesseractException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("OCR Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
